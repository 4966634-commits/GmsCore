package com.oplus.wearable.linkservice.transport.connect.ipc.server;

import android.bluetooth.BluetoothDevice;
import android.os.Binder;
import android.os.IBinder;
import android.os.ParcelUuid;
import android.os.RemoteException;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.kkc;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.tx3;
import com.oplus.wearable.linkservice.transport.connect.ipc.IOExceptionWrapper;
import com.oplus.wearable.linkservice.transport.connect.ipc.IpcBtAdapter;
import com.oplus.wearable.linkservice.transport.connect.ipc.IpcBtAdapterListener;
import com.oplus.wearable.linkservice.transport.connect.ipc.server.IpcBtAdapterImpl;
import java.io.IOException;
import java.util.UUID;

/* loaded from: classes12.dex */
public class IpcBtAdapterImpl extends IpcBtAdapter.Stub {
    private static final String TAG = "IpcBtAdapterImpl";
    private final kkc<BluetoothDevice, UUID, tx3> mBluetoothSocketMap = new kkc<>();
    private final IBinder.DeathRecipient mDeathRecipient = new a();
    private IpcBtAdapterListener mListener;

    public class a implements IBinder.DeathRecipient {
        public a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            IpcBtAdapterListener ipcBtAdapterListener = IpcBtAdapterImpl.this.mListener;
            if (ipcBtAdapterListener != null) {
                ipcBtAdapterListener.asBinder().unlinkToDeath(this, 0);
            }
            IpcBtAdapterImpl.this.handleClientDied();
            IpcBtAdapterImpl.this.mListener = null;
        }
    }

    public static /* synthetic */ tx3 a(BluetoothDevice bluetoothDevice, UUID uuid) {
        return new tx3(bluetoothDevice, uuid);
    }

    public static /* synthetic */ tx3 b(BluetoothDevice bluetoothDevice, UUID uuid) {
        return new tx3(bluetoothDevice, uuid);
    }

    public static /* synthetic */ boolean c(BluetoothDevice bluetoothDevice, UUID uuid, tx3 tx3Var) {
        r6p.d(TAG, "handleClientDied: close " + d7b.a(bluetoothDevice.getAddress()));
        tx3Var.a();
        return true;
    }

    public static /* synthetic */ tx3 d(BluetoothDevice bluetoothDevice, UUID uuid) {
        return new tx3(bluetoothDevice, uuid);
    }

    public void handleClientDied() {
        r6p.d(TAG, "handleClientDied: client died");
        this.mBluetoothSocketMap.a(new kkc.b() { // from class: com.oplus.aiunit.vision.mga
            @Override // com.oplus.aiunit.vision.kkc.b
            public final boolean a(Object obj, Object obj2, Object obj3) {
                return IpcBtAdapterImpl.c((BluetoothDevice) obj, (UUID) obj2, (tx3) obj3);
            }
        });
    }

    @Override // com.oplus.wearable.linkservice.transport.connect.ipc.IpcBtAdapter
    public int inAvailable(final BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid) throws RemoteException {
        r6p.d(TAG, "inAvailable: ");
        final UUID uuid = parcelUuid.getUuid();
        try {
            return this.mBluetoothSocketMap.c(bluetoothDevice, uuid, new kkc.a() { // from class: com.oplus.aiunit.vision.pga
                @Override // com.oplus.aiunit.vision.kkc.a
                public final Object create() {
                    return IpcBtAdapterImpl.a(bluetoothDevice, uuid);
                }
            }).d();
        } catch (IOException e) {
            throw new IOExceptionWrapper(e);
        }
    }

    @Override // com.oplus.wearable.linkservice.transport.connect.ipc.IpcBtAdapter
    public void setListener(IpcBtAdapterListener ipcBtAdapterListener) throws RemoteException {
        r6p.d(TAG, "setListener: listener = " + ipcBtAdapterListener.asBinder());
        this.mListener = ipcBtAdapterListener;
        try {
            ipcBtAdapterListener.asBinder().linkToDeath(this.mDeathRecipient, 0);
        } catch (RemoteException unused) {
        }
    }

    @Override // com.oplus.wearable.linkservice.transport.connect.ipc.IpcBtAdapter
    public void socketClose(BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid) throws RemoteException {
        r6p.d(TAG, "socketClose: ");
        tx3 tx3VarE = this.mBluetoothSocketMap.e(bluetoothDevice, parcelUuid.getUuid());
        if (tx3VarE != null) {
            tx3VarE.a();
        }
    }

    @Override // com.oplus.wearable.linkservice.transport.connect.ipc.IpcBtAdapter
    public void socketConnect(BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid) throws RemoteException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        r6p.d(TAG, "socketConnect: ");
        try {
            UUID uuid = parcelUuid.getUuid();
            tx3 tx3VarB = this.mBluetoothSocketMap.b(bluetoothDevice, uuid);
            if (tx3VarB != null) {
                tx3VarB.a();
            }
            tx3 tx3Var = new tx3(bluetoothDevice, uuid);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                tx3Var.c();
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                this.mBluetoothSocketMap.d(bluetoothDevice, uuid, tx3Var);
                r6p.d(TAG, "socketConnect: success delay=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                throw th;
            }
        } catch (IOException e) {
            r6p.b(TAG, "socketConnect: failed delay=" + (System.currentTimeMillis() - jCurrentTimeMillis) + " " + e.getMessage());
            throw new IOExceptionWrapper(e);
        }
    }

    @Override // com.oplus.wearable.linkservice.transport.connect.ipc.IpcBtAdapter
    public int socketRead(final BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid, byte[] bArr, int i, int i2) throws RemoteException {
        r6p.d(TAG, "socketRead: ");
        final UUID uuid = parcelUuid.getUuid();
        try {
            return this.mBluetoothSocketMap.c(bluetoothDevice, uuid, new kkc.a() { // from class: com.oplus.aiunit.vision.nga
                @Override // com.oplus.aiunit.vision.kkc.a
                public final Object create() {
                    return IpcBtAdapterImpl.b(bluetoothDevice, uuid);
                }
            }).e(bArr, i, i2);
        } catch (IOException e) {
            throw new IOExceptionWrapper(e);
        }
    }

    @Override // com.oplus.wearable.linkservice.transport.connect.ipc.IpcBtAdapter
    public void socketWrite(final BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid, byte[] bArr, int i, int i2, boolean z) throws RemoteException {
        r6p.d(TAG, "socketWrite: ");
        final UUID uuid = parcelUuid.getUuid();
        try {
            this.mBluetoothSocketMap.c(bluetoothDevice, uuid, new kkc.a() { // from class: com.oplus.aiunit.vision.oga
                @Override // com.oplus.aiunit.vision.kkc.a
                public final Object create() {
                    return IpcBtAdapterImpl.d(bluetoothDevice, uuid);
                }
            }).f(bArr, i, i2, z);
        } catch (IOException e) {
            throw new IOExceptionWrapper(e);
        }
    }
}
