/*
 * SPDX-FileCopyrightText: 2015, microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;

import org.microg.gms.profile.Build;
import org.microg.gms.wearable.ConnectHandshake;
import org.microg.gms.wearable.WearDebugPreferences;
import org.microg.gms.wearable.WearableConnection;
import org.microg.gms.wearable.diag.WearDiagnostics;
import org.microg.gms.wearable.diag.WearHandshakeDiagnostics;
import org.microg.gms.wearable.diag.WearRfcommTiming;
import org.microg.gms.wearable.proto.Connect;
import org.microg.gms.wearable.proto.MessagePiece;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.PushbackInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

public class BluetoothWearableConnection extends WearableConnection {
    private static final String TAG = "BtWearableConnection";
    private static final long HANDSHAKE_TIMEOUT_MS = 30000;
    private static final long WRITE_STUCK_TIMEOUT_MS = 15000;
    private final int MAX_PIECE_SIZE = DEFAULT_MAX_PIECE_SIZE + 4096;
    private final BluetoothSocket socket;
    private final PushbackInputStream pushback;
    private final DataInputStream is;
    private final DataOutputStream os;
    private final Listener listener;
    private final String localNodeId;
    private final AtomicBoolean isClosed = new AtomicBoolean(false);
    private final HandlerThread watchdogThread;
    private final Handler watchdogHandler;
    private final Runnable writeStuckRunnable;
    private final long androidId;
    private final ConnectHandshake.LocalIdentity localIdentity;
    private final String rfcommOpenMethod;
    /** Longer RFCOMM peek when watch has no node id yet (WearSetup WatchConnectionStep). */
    private final boolean oobeUnprovisionedPeer;
    private String peerNodeId;
    private boolean handshakeComplete = false;
    private int handshakePreambleBytes;
    private volatile Thread readerThread;

    public BluetoothWearableConnection(BluetoothSocket socket,
            ConnectHandshake.LocalIdentity localIdentity, Listener listener)             throws IOException {
        this(socket, localIdentity, listener, "unknown", false);
    }

    public BluetoothWearableConnection(BluetoothSocket socket,
            ConnectHandshake.LocalIdentity localIdentity, Listener listener, String rfcommOpenMethod)
            throws IOException {
        this(socket, localIdentity, listener, rfcommOpenMethod, false);
    }

    public BluetoothWearableConnection(BluetoothSocket socket,
            ConnectHandshake.LocalIdentity localIdentity, Listener listener, String rfcommOpenMethod,
            boolean oobeUnprovisionedPeer) throws IOException {
        super(listener);
        this.socket = socket;
        this.rfcommOpenMethod = rfcommOpenMethod != null ? rfcommOpenMethod : "unknown";
        this.oobeUnprovisionedPeer = oobeUnprovisionedPeer;
        this.pushback = new PushbackInputStream(socket.getInputStream(), 128);
        this.is = new DataInputStream(pushback);
        this.os = new DataOutputStream(socket.getOutputStream());
        this.localIdentity = localIdentity;
        this.localNodeId = localIdentity.nodeId;
        this.listener = listener;
        this.androidId = localIdentity.androidId;

        this.watchdogThread = new HandlerThread("BtWatchdog-" + localNodeId);
        this.watchdogThread.start();
        this.watchdogHandler = new Handler(watchdogThread.getLooper());

        this.writeStuckRunnable = () -> {
            if (isClosed.get())
                return;

            Log.e(TAG, "Write stuck for more than " + WRITE_STUCK_TIMEOUT_MS
                    + "ms - closing socket");
            isClosed.set(true);
            try {
                socket.close();
            } catch (IOException e) {
                Log.w(TAG, "Error closing socket on write-stuck", e);
            }
        };
    }

    public boolean handshake() {
        return handshake(null);
    }

    public boolean handshake(Context context) {
        Log.d(TAG, "Starting handshake, local node ID: " + localNodeId);
        String address = socket.getRemoteDevice().getAddress();
        try {
            // UKEY2 before peek (see HANDSHAKE-PROTOCOL-NOTES.md) so peek cannot delay first byte.
            if (context != null) {
                WearUkey2BeforeConnect.runIfEnabled(context, address, is, os);
            }
            boolean skipPeek = context != null
                    && WearDebugPreferences.isSkipHandshakePeek(context)
                    && !oobeUnprovisionedPeer;
            handshakePreambleBytes = 0;
            if (skipPeek) {
                WearDiagnostics.info("handshake_preamble address=" + address + " rfcomm="
                        + rfcommOpenMethod + " skipped=true (immediate_write)");
            } else {
                if (oobeUnprovisionedPeer && context != null
                        && WearDebugPreferences.isSkipHandshakePeek(context)) {
                    WearDiagnostics.info("handshake_preamble address=" + address
                            + " oobe_forced_peek=true (ignore skip_handshake_peek)");
                }
                int peekMs = oobeUnprovisionedPeer ? 280 : 100;
                handshakePreambleBytes = WearHandshakeDiagnostics.quickPeekPushback(pushback,
                        address, rfcommOpenMethod, peekMs);
                if (oobeUnprovisionedPeer && handshakePreambleBytes == 0) {
                    handshakePreambleBytes = WearHandshakeDiagnostics.quickPeekPushback(pushback,
                            address, rfcommOpenMethod, 180);
                }
            }
        } catch (IOException e) {
            WearRfcommTiming.logSocketEnd(address, "prep_failed",
                    "err=" + e.getMessage() + " rfcomm=" + rfcommOpenMethod);
            WearHandshakeDiagnostics.stage(address, "failed",
                    "prep err=" + e.getMessage() + " rfcomm=" + rfcommOpenMethod);
            return false;
        }

        final AtomicBoolean timedOut = new AtomicBoolean(false);

        Runnable timeoutWatchdog = () -> {
            if (!handshakeComplete) {
                Log.e(TAG, "Handshake timeout after " + HANDSHAKE_TIMEOUT_MS + "ms - forcing close");
                timedOut.set(true);
                try {
                    socket.close();
                } catch (IOException e) {
                    Log.w(TAG, "Error closing socket on timeout", e);
                }
            }
        };

        watchdogHandler.postDelayed(timeoutWatchdog, HANDSHAKE_TIMEOUT_MS);

        try {
            int oobeWaitMs = oobeUnprovisionedPeer && handshakePreambleBytes == 0 ? 900 : 0;
            Connect peer = ConnectHandshake.perform(this, localIdentity, handshakePreambleBytes,
                    oobeWaitMs);

            if (timedOut.get()) {
                return false;
            }
            setPeerConnect(peer);
            this.peerNodeId = peer.id;
            handshakeComplete = true;
            return true;

        } catch (IOException e) {
            String addr = socket.getRemoteDevice().getAddress();
            WearRfcommTiming.logSocketEnd(addr, "handshake_failed",
                    "err=" + e.getMessage() + " rfcomm=" + rfcommOpenMethod);
            WearHandshakeDiagnostics.stage(addr, "failed",
                    "exception=" + e.getMessage() + " rfcomm=" + rfcommOpenMethod);
            if (timedOut.get()) {
                Log.e(TAG, "Handshake failed due to timeout", e);
            } else {
                Log.e(TAG, "Handshake failed", e);
            }
            return false;
        } finally {
            watchdogHandler.removeCallbacks(timeoutWatchdog);
        }
    }

    public String getPeerNodeId() {
        return peerNodeId;
    }

    public String getLocalNodeId() {
        return localNodeId;
    }

    public boolean isHandshakeComplete() {
        return handshakeComplete;
    }

    @Override
    public void logInboundBytesBeforeFailure(String address, String phase) {
        try {
            int avail = pushback.available();
            if (avail <= 0) {
                WearHandshakeDiagnostics.logInboundBeforeEof(address, phase, null);
                return;
            }
            int cap = Math.min(avail, 128);
            byte[] buf = new byte[cap];
            int read = pushback.read(buf);
            if (read > 0) {
                byte[] peek = new byte[read];
                System.arraycopy(buf, 0, peek, 0, read);
                for (int i = read - 1; i >= 0; i--) {
                    pushback.unread(peek[i] & 0xff);
                }
                WearHandshakeDiagnostics.logInboundBeforeEof(address, phase, peek);
            }
        } catch (IOException e) {
            WearDiagnostics.info("handshake_inbound_eof address=" + address + " phase=" + phase
                    + " err=" + e.getMessage());
        }
    }

    protected void writeMessagePiece(MessagePiece piece) throws IOException {
        byte[] bytes = MessagePiece.ADAPTER.encode(piece);

        synchronized (os) {
            if (isClosed.get()) {
                throw new IOException("Socket not connected");
            }
            watchdogHandler.postDelayed(writeStuckRunnable, WRITE_STUCK_TIMEOUT_MS);

            try {
                os.writeInt(bytes.length);
                os.write(bytes);
                os.flush();
            } catch (IOException e) {
                Log.e(TAG, "Write failed, socket may be closed", e);
                throw e;
            } finally {
                watchdogHandler.removeCallbacks(writeStuckRunnable);
            }
        }
    }

    @Override
    public void run() {
        readerThread = Thread.currentThread();

        try {
            // Perform handshake first
            if (!handshake(null)) {
                Log.e(TAG, "Handshake failed, closing connection");
                try {
                    close();
                } catch (IOException e) {
                    Log.e(TAG, "Error closing connection after handshake failure", e);
                }
                return;
            }

            super.run();

        } catch (Exception e) {
            Log.e(TAG, "Error in connection run loop", e);
        } finally {
            readerThread = null;
        }
    }

    protected MessagePiece readMessagePiece() throws IOException {
        if (isClosed.get()) {
            throw new IOException("Socket not connected");
        }

        try {
            int len = is.readInt();

            if (len <= 0 || len > MAX_PIECE_SIZE) {
                WearDiagnostics.info("handshake_read_invalid_len address=" + getRemoteAddress()
                        + " len=" + len + " rfcomm=" + rfcommOpenMethod);
                throw new IOException("Invalid piece length: " + len);
            }

            byte[] bytes = new byte[len];

            try {
                is.readFully(bytes);
            } catch (EOFException e) {
                throw new IOException("Socket closed by peer while reading data", e);
            }

            return MessagePiece.ADAPTER.decode(bytes);
        } catch (IOException e) {
            if (isClosed.get()) {
                throw new IOException("Connection closed during read", e);
            }

            String msg = e.getMessage();
            if (msg != null && msg.contains("bt socket closed")) {
                Log.d(TAG, "Bluetooth socket closed during read");
                isClosed.set(true);
            }

            throw new IOException("Connection closed by peer", e);
        }
    }

    @Override
    public void close() throws IOException {
        if (isClosed.getAndSet(true)) {
            Log.d(TAG, "Connection already closed");
            return;
        }

        Log.d(TAG, "Closing Bluetooth wearable connection");

        watchdogHandler.removeCallbacksAndMessages(null);
        watchdogThread.quitSafely();

        Thread reader = readerThread;
        if (reader != null && reader != Thread.currentThread()) {
            reader.interrupt();
        }

        IOException exception = null;

        try {
            if (is != null) {
                is.close();
            }
        } catch (IOException e) {
            Log.w(TAG, "Error closing input stream", e);
            exception = e;
        }

        try {
            if (os != null) {
                os.close();
            }
        } catch (IOException e) {
            Log.w(TAG, "Error closing output stream", e);
            if (exception == null) exception = e;
        }

        try {
            socket.close();
        } catch (IOException e) {
            Log.w(TAG, "Error closing socket", e);
            if (exception == null) exception = e;
        }

        if (exception != null) {
            throw exception;
        }
    }

    public boolean isClosed() {
        return isClosed.get();
    }

    @Override
    public String getRemoteAddress() {
        return socket.getRemoteDevice().getAddress();
    }

    @Override
    public org.microg.gms.wearable.proto.Connect tryReadPeerConnectWithin(long waitMs)
            throws IOException {
        if (waitMs <= 0 || isClosed.get()) {
            return null;
        }
        long deadline = System.currentTimeMillis() + waitMs;
        String address = getRemoteAddress();
        while (System.currentTimeMillis() < deadline && !isClosed.get()) {
            try {
                if (pushback.available() >= 4) {
                    return ConnectHandshake.readValidatedPeerConnect(this, localIdentity);
                }
                Thread.sleep(25);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        WearDiagnostics.info("handshake_oobe_wait_peer address=" + address
                + " elapsed_ms=" + waitMs + " inbound_avail=" + pushback.available());
        return null;
    }
}