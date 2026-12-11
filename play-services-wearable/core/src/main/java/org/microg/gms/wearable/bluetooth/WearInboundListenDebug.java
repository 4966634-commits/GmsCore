/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 *
 * Debug RFCOMM server on WearableBt UUID — phone waits for watch-initiated connect.
 * Complements outbound BluetoothClient (#3204 deadYokai); compare with stock GMS role split.
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothServerSocket;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.os.SystemClock;

import androidx.annotation.RequiresPermission;

import org.microg.gms.wearable.diag.WearDiagnostics;
import org.microg.gms.wearable.diag.WearHandshakeDiagnostics;
import org.microg.gms.wearable.diag.WearRfcommAclMonitor;
import org.microg.gms.wearable.diag.WearRfcommTiming;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/** One-shot inbound RFCOMM listen for hardware role experiments. */
public final class WearInboundListenDebug {
    private static final String SERVICE_NAME = "microGWearInboundDbg";
    private static final AtomicBoolean running = new AtomicBoolean(false);

    private WearInboundListenDebug() {}

    public static boolean isRunning() {
        return running.get();
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    public static void startAsync(Context context, int listenTimeoutMs) {
        Context app = context.getApplicationContext();
        WearDiagnostics.ensureInitialized(app);
        WearRfcommAclMonitor.ensureRegistered(app);
        if (!running.compareAndSet(false, true)) {
            WearDiagnostics.info("rfcomm_inbound_listen_skip reason=already_running");
            return;
        }
        new Thread(() -> {
            try {
                runListen(listenTimeoutMs);
            } finally {
                running.set(false);
            }
        }, "WearInboundListenDbg").start();
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    private static void runListen(int listenTimeoutMs) {
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        if (adapter == null || !adapter.isEnabled()) {
            WearDiagnostics.info("rfcomm_inbound_listen_failed reason=bt_off");
            return;
        }
        WearDiagnostics.info("rfcomm_inbound_listen_begin uuid=" + WearableBtUuid.SERVICE
                + " timeout_ms=" + listenTimeoutMs + " service=" + SERVICE_NAME);

        BluetoothServerSocket server = null;
        BluetoothSocket client = null;
        long listenStart = SystemClock.elapsedRealtime();
        try {
            server = adapter.listenUsingRfcommWithServiceRecord(
                    SERVICE_NAME, WearableBtUuid.SERVICE);
            final BluetoothServerSocket serverRef = server;
            AtomicReference<BluetoothSocket> accepted = new AtomicReference<>();
            AtomicReference<IOException> acceptErr = new AtomicReference<>();
            Thread acceptThread = new Thread(() -> {
                try {
                    accepted.set(serverRef.accept());
                } catch (IOException e) {
                    acceptErr.set(e);
                }
            }, "WearInboundAccept");
            acceptThread.start();
            acceptThread.join(listenTimeoutMs);
            if (accepted.get() == null) {
                try {
                    server.close();
                } catch (IOException ignored) {
                }
                acceptThread.join(2000);
                IOException err = acceptErr.get();
                if (err != null) {
                    WearDiagnostics.info("rfcomm_inbound_listen_failed accept err="
                            + err.getMessage());
                } else {
                    WearDiagnostics.info("rfcomm_inbound_listen_timeout ms=" + listenTimeoutMs);
                }
                return;
            }
            client = accepted.get();

            String address = client.getRemoteDevice().getAddress();
            long acceptMs = SystemClock.elapsedRealtime() - listenStart;
            WearDiagnostics.info("rfcomm_inbound_accepted address=" + address
                    + " wait_ms=" + acceptMs);
            WearRfcommTiming.markOutboundConnected(address);

            DataInputStream in = new DataInputStream(client.getInputStream());
            byte[] buf = new byte[128];
            int total = 0;
            long readStart = SystemClock.elapsedRealtime();
            while (total < buf.length && SystemClock.elapsedRealtime() - readStart < 3000) {
                int avail = in.available();
                if (avail > 0) {
                    int n = in.read(buf, total, Math.min(avail, buf.length - total));
                    if (n < 0) break;
                    total += n;
                } else {
                    try {
                        Thread.sleep(20);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
            if (total == 0) {
                WearDiagnostics.info("rfcomm_inbound_first_bytes address=" + address
                        + " bytes=0 since_accept_ms="
                        + WearRfcommTiming.msSinceOutboundConnect(address));
            } else {
                WearDiagnostics.info("rfcomm_inbound_first_bytes address=" + address
                        + " bytes=" + total + " hex="
                        + WearHandshakeDiagnostics.bytesToHex(buf, total));
            }
            WearRfcommTiming.logSocketEnd(address, "inbound_listen_read", "bytes=" + total);
        } catch (IOException | InterruptedException e) {
            WearDiagnostics.info("rfcomm_inbound_listen_failed err=" + e.getMessage());
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
        } finally {
            if (client != null) {
                try {
                    client.close();
                } catch (IOException ignored) {
                }
            }
            if (server != null) {
                try {
                    server.close();
                } catch (IOException ignored) {
                }
            }
            WearDiagnostics.info("rfcomm_inbound_listen_end");
        }
    }
}