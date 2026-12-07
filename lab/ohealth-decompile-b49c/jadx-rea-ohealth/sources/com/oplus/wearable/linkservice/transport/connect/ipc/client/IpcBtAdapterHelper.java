package com.oplus.wearable.linkservice.transport.connect.ipc.client;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.ParcelUuid;
import android.os.RemoteException;
import com.oplus.aiunit.vision.r6p;
import com.oplus.wearable.linkservice.transport.connect.ipc.IpcBtAdapter;
import com.oplus.wearable.linkservice.transport.connect.ipc.IpcBtAdapterListener;
import com.oplus.wearable.linkservice.transport.connect.ipc.client.a;
import com.oplus.wearable.linkservice.transport.connect.ipc.server.IpcBtService;
import java.io.IOException;

/* loaded from: classes12.dex */
public class IpcBtAdapterHelper implements a.d {
    public static IpcBtAdapterHelper c;
    public final a<IpcBtAdapter> a;
    public final IpcBtAdapterListener b = new IpcBtAdapterListener.Stub() { // from class: com.oplus.wearable.linkservice.transport.connect.ipc.client.IpcBtAdapterHelper.1
    };

    public IpcBtAdapterHelper(Context context) {
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setClass(context, IpcBtService.class);
        a<IpcBtAdapter> aVar = new a<>("bt", context, intent, new a.e() { // from class: com.oplus.aiunit.vision.kga
            @Override // com.oplus.wearable.linkservice.transport.connect.ipc.client.a.e
            public final Object a(IBinder iBinder) {
                return IpcBtAdapter.Stub.asInterface(iBinder);
            }
        }, new a.f() { // from class: com.oplus.aiunit.vision.lga
            @Override // com.oplus.wearable.linkservice.transport.connect.ipc.client.a.f
            public final void a(IBinder iBinder) {
                this.a.f(iBinder);
            }
        });
        this.a = aVar;
        aVar.p(this);
    }

    public static IpcBtAdapterHelper d(Context context) {
        if (c == null) {
            synchronized (IpcBtAdapterHelper.class) {
                try {
                    if (c == null) {
                        c = new IpcBtAdapterHelper(context);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    @Override // com.oplus.wearable.linkservice.transport.connect.ipc.client.a.d
    public void a() {
    }

    public void c(BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid) throws IOException {
        IpcBtAdapter ipcBtAdapter = (IpcBtAdapter) this.a.s();
        if (ipcBtAdapter == null) {
            r6p.k("IpcBtAdapterHelper", "connect: api is null");
            return;
        }
        try {
            ipcBtAdapter.socketConnect(bluetoothDevice, parcelUuid);
        } catch (RemoteException e) {
            r6p.k("IpcBtAdapterHelper", "socketClose: re " + e);
        } catch (IllegalStateException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public int e(BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid) throws IOException {
        IpcBtAdapter ipcBtAdapter = (IpcBtAdapter) this.a.s();
        if (ipcBtAdapter == null) {
            r6p.k("IpcBtAdapterHelper", "inAvailable: api is null");
            return 0;
        }
        try {
            return ipcBtAdapter.inAvailable(bluetoothDevice, parcelUuid);
        } catch (RemoteException e) {
            r6p.k("IpcBtAdapterHelper", "inAvailable: re " + e);
            return 0;
        } catch (IllegalStateException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public final /* synthetic */ void f(IBinder iBinder) {
        try {
            IpcBtAdapter.Stub.asInterface(iBinder).setListener(this.b);
        } catch (RemoteException unused) {
        }
    }

    public void g(BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid) throws IOException {
        IpcBtAdapter ipcBtAdapter = (IpcBtAdapter) this.a.s();
        if (ipcBtAdapter == null) {
            r6p.k("IpcBtAdapterHelper", "socketClose: api is null");
            return;
        }
        try {
            ipcBtAdapter.socketClose(bluetoothDevice, parcelUuid);
        } catch (RemoteException e) {
            r6p.k("IpcBtAdapterHelper", "socketClose: re " + e);
        } catch (IllegalStateException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public int h(BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid, byte[] bArr, int i, int i2) throws IOException {
        IpcBtAdapter ipcBtAdapter = (IpcBtAdapter) this.a.s();
        if (ipcBtAdapter == null) {
            r6p.k("IpcBtAdapterHelper", "socketRead: api is null");
            return -1;
        }
        try {
            return ipcBtAdapter.socketRead(bluetoothDevice, parcelUuid, bArr, i, i2);
        } catch (RemoteException e) {
            r6p.k("IpcBtAdapterHelper", "socketClose: re " + e);
            return -1;
        } catch (IllegalStateException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public void i(BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid, byte[] bArr, int i, int i2, boolean z) throws IOException {
        IpcBtAdapter ipcBtAdapter = (IpcBtAdapter) this.a.s();
        if (ipcBtAdapter == null) {
            r6p.k("IpcBtAdapterHelper", "socketWrite: api is null");
            return;
        }
        try {
            ipcBtAdapter.socketWrite(bluetoothDevice, parcelUuid, bArr, i, i2, z);
        } catch (RemoteException e) {
            r6p.k("IpcBtAdapterHelper", "socketClose: re " + e);
        } catch (IllegalStateException e2) {
            throw new IOException(e2.getMessage());
        }
    }
}
