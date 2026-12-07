package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.model.UserInfo;
import com.lifesense.plugin.ble.data.LSManagerStatus;
import com.lifesense.plugin.ble.data.other.PhoneBrand;
import com.platform.account.webview.constant.Constants;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
public final class p6q extends n3q implements BluetoothAdapter.LeScanCallback {
    public static p6q s;
    public Context i;
    public HandlerThread j;
    public y6q k;
    public BluetoothManager l;
    public BluetoothAdapter m;
    public boolean n;
    public f6q o;
    public boolean q;
    public m8q r;
    public final int d = 1;
    public final int e = 3;
    public final int f = 4;
    public final int g = 5;
    public final int h = 7;
    public boolean p = false;

    private synchronized void F(boolean z) {
        this.n = z;
    }

    public static synchronized p6q p() {
        p6q p6qVar = s;
        if (p6qVar != null) {
            return p6qVar;
        }
        p6q p6qVar2 = new p6q();
        s = p6qVar2;
        return p6qVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.bluetooth.BluetoothAdapter] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public synchronized boolean A(f6q f6qVar) throws Throwable {
        ?? r1;
        Throwable th;
        p6q p6qVar;
        p6q p6qVar2;
        boolean zStartLeScan = false;
        try {
            if (f6qVar != null) {
                try {
                    if (g0() != null) {
                        if (!M() || !G()) {
                            m(j(null, "no permission to call start scan,ble status=" + M(), com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
                            F(false);
                            return P();
                        }
                        r1 = 1;
                        F(true);
                        this.o = f6qVar;
                        try {
                            this.m.cancelDiscovery();
                            r1 = this.m;
                            zStartLeScan = r1.startLeScan(this);
                            p6qVar2 = this;
                        } catch (Exception unused) {
                            p6qVar2 = this;
                            p6qVar2.m(p6qVar2.l(null, "failed to calling startLeScan,has exception....", com.lifesense.plugin.ble.b.a.a.Scan_Message, null, false));
                        } catch (Throwable th2) {
                            th = th2;
                            p6qVar = this;
                            throw th;
                        }
                        boolean z = zStartLeScan;
                        if (z) {
                            p6qVar2.m(p6qVar2.j(null, "success to start scanning;" + s6q.j(p6qVar2.i), com.lifesense.plugin.ble.b.a.a.Start_Scan, null, z));
                        } else {
                            p6qVar2.m(p6qVar2.j(null, "failed to start scan,status=" + z, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, z));
                            f6qVar.a();
                        }
                        return z;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r1 = this;
                    th = th;
                    p6qVar = r1;
                    throw th;
                }
            }
            m(j(null, "failed to start scanning,is null=" + this.m, com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
            return false;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final boolean B(String str, BluetoothGatt bluetoothGatt) {
        saq saqVarR;
        if (bluetoothGatt != null && bluetoothGatt.getDevice() != null && str != null) {
            LSManagerStatus lSManagerStatusV = vpa.u().v();
            if (LSManagerStatus.Upgrading == lSManagerStatusV) {
                return q3q.p().F(str) != null;
            }
            if (LSManagerStatus.Syncing == lSManagerStatusV && (saqVarR = lbq.s().R(str)) != null && (saqVarR instanceof jaq) && saqVarR.c() < 2) {
                return true;
            }
        }
        return false;
    }

    public BluetoothDevice C(String str) {
        if (this.m != null && BluetoothAdapter.checkBluetoothAddress(str)) {
            try {
                Set<BluetoothDevice> bondedDevices = this.m.getBondedDevices();
                if (bondedDevices != null && bondedDevices.size() != 0) {
                    for (BluetoothDevice bluetoothDevice : bondedDevices) {
                        if (str.equalsIgnoreCase(bluetoothDevice.getAddress())) {
                            return bluetoothDevice;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public boolean G() {
        p6q p6qVar;
        com.lifesense.plugin.ble.b.a.a aVar;
        String str;
        boolean z;
        String str2;
        String str3;
        Context context = this.i;
        if (context == null) {
            aVar = com.lifesense.plugin.ble.b.a.a.Warning_Message;
            str = null;
            z = true;
            str2 = null;
            str3 = "unsupported low energy,no context...";
            p6qVar = this;
        } else {
            p6qVar = this;
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                try {
                    if (packageManager.hasSystemFeature("android.hardware.bluetooth_le")) {
                        return true;
                    }
                    p6qVar.m(p6qVar.j(null, "unsupported low energy,no system feature...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    return false;
                } catch (Exception e) {
                    p6qVar.m(p6qVar.j(null, e.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    return true;
                }
            }
            aVar = com.lifesense.plugin.ble.b.a.a.Warning_Message;
            str = null;
            z = true;
            str2 = null;
            str3 = "unsupported low energy,failed to get package manager...";
        }
        p6qVar.m(p6qVar.j(str2, str3, aVar, str, z));
        return false;
    }

    public boolean H(BluetoothGatt bluetoothGatt, String str) {
        y6q y6qVar;
        if (bluetoothGatt == null || (y6qVar = this.k) == null) {
            m(j(str, "failed to cancel device's connection,no gattObj", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            return false;
        }
        Message messageObtainMessage = y6qVar.obtainMessage();
        messageObtainMessage.obj = bluetoothGatt;
        messageObtainMessage.arg1 = 4;
        this.k.sendMessage(messageObtainMessage);
        return true;
    }

    public final boolean I(String str, BluetoothGatt bluetoothGatt) throws NoSuchMethodException, SecurityException {
        String str2;
        String str3;
        if (!B(str, bluetoothGatt)) {
            return false;
        }
        try {
            Method method = bluetoothGatt.getClass().getMethod(Constants.JsbConstants.METHOD_REFRESH, null);
            if (method == null) {
                return false;
            }
            boolean zBooleanValue = ((Boolean) method.invoke(bluetoothGatt, null)).booleanValue();
            String str4 = "refresh service=" + d5q.d(bluetoothGatt) + "; device=" + str + "; status=" + zBooleanValue;
            try {
                str2 = str;
            } catch (Exception unused) {
                str2 = str;
            }
            try {
                x5q.a().d(str2, com.lifesense.plugin.ble.b.a.a.Refresh_Service, zBooleanValue, str4, null);
                return zBooleanValue;
            } catch (Exception unused2) {
                str3 = str4;
                x5q.a().d(str2, com.lifesense.plugin.ble.b.a.a.Refresh_Service, false, str3, null);
                return false;
            }
        } catch (Exception unused3) {
            str2 = str;
            str3 = "faield to refresh gatt servie,has exception...";
        }
    }

    public BluetoothDevice J(String str) {
        BluetoothAdapter bluetoothAdapter;
        String strG = d5q.g(str);
        if (!TextUtils.isEmpty(strG) && (bluetoothAdapter = this.m) != null) {
            try {
                return bluetoothAdapter.getRemoteDevice(strG);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public boolean M() {
        p6q p6qVar;
        String str;
        com.lifesense.plugin.ble.b.a.a aVar;
        String str2;
        boolean z;
        String str3;
        if (g0() == null) {
            aVar = com.lifesense.plugin.ble.b.a.a.Warning_Message;
            str2 = null;
            z = true;
            str3 = null;
            str = "bluetooth is unavailable,no context.";
            p6qVar = this;
        } else {
            p6qVar = this;
            int state = p6qVar.m.getState();
            if (p6qVar.m.isEnabled() && state == 12) {
                return true;
            }
            str = "bluetooth is unavailable,state=:" + state + "; isEnable=" + p6qVar.m.isEnabled();
            aVar = com.lifesense.plugin.ble.b.a.a.Warning_Message;
            str2 = null;
            z = true;
            str3 = null;
        }
        p6qVar.m(p6qVar.j(str3, str, aVar, str2, z));
        return false;
    }

    public synchronized boolean P() {
        return this.n;
    }

    public synchronized boolean S() throws Throwable {
        p6q p6qVar;
        try {
            try {
                if (this.m != null) {
                    p6qVar = this;
                    if (!p6qVar.M() || !p6qVar.G()) {
                        p6qVar.F(false);
                        boolean zP = p6qVar.P();
                        return zP;
                    }
                    try {
                        p6qVar.m.stopLeScan(p6qVar);
                    } catch (Exception unused) {
                        x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Scan_Message, true, "failed to calling stopLeScan,has exception....", null);
                    }
                    p6qVar.m(p6qVar.j(null, "stop scan now....", com.lifesense.plugin.ble.b.a.a.Stop_Scan, null, true));
                    p6qVar.F(false);
                    return true;
                }
                m(j(null, "failed to stop scanning,is null...", com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
                this.n = false;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            p6qVar = this;
            Throwable th22 = th;
            throw th22;
        }
        return false;
    }

    public List U() {
        BluetoothManager bluetoothManager;
        try {
            Context context = this.i;
            if (context != null && (bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth")) != null) {
                return bluetoothManager.getConnectedDevices(7);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public synchronized boolean Y() {
        return this.q;
    }

    public String c0() {
        BluetoothAdapter bluetoothAdapter = this.m;
        if (bluetoothAdapter == null) {
            return AbstractJsonLexerKt.NULL;
        }
        try {
            return this.m.getState() + "(" + (bluetoothAdapter.isEnabled() ? ExifInterface.GPS_DIRECTION_TRUE : UserInfo.SEX_FEMALE) + ")";
        } catch (Exception unused) {
            return "exception";
        }
    }

    public synchronized Set e0() {
        BluetoothAdapter bluetoothAdapter = this.m;
        if (bluetoothAdapter == null) {
            return null;
        }
        try {
            return bluetoothAdapter.getBondedDevices();
        } catch (Exception unused) {
            return null;
        }
    }

    public void f0() {
        BluetoothAdapter bluetoothAdapter = this.m;
        if (bluetoothAdapter == null) {
            return;
        }
        try {
            bluetoothAdapter.cancelDiscovery();
        } catch (Exception unused) {
            m(j(null, "failed to cancel bluetooth discovery,has exception....", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        }
    }

    public BluetoothAdapter g0() {
        p6q p6qVar;
        b5q b5qVarJ;
        BluetoothAdapter bluetoothAdapter = this.m;
        if (bluetoothAdapter != null) {
            return bluetoothAdapter;
        }
        if (this.i == null) {
            b5qVarJ = j(null, "failed to get bluetooth adapter,no context.", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true);
            p6qVar = this;
        } else {
            p6qVar = this;
            try {
                p6qVar.m(p6qVar.j(null, "get bluetooth adapter again,state=" + p6qVar.c0(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                BluetoothManager bluetoothManager = (BluetoothManager) p6qVar.i.getSystemService("bluetooth");
                p6qVar.l = bluetoothManager;
                BluetoothAdapter adapter = bluetoothManager.getAdapter();
                p6qVar.m = adapter;
                return adapter;
            } catch (Exception unused) {
                b5qVarJ = p6qVar.j(null, "failed to get bluetooth adapter,has exception....", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true);
            }
        }
        p6qVar.m(b5qVarJ);
        return p6qVar.m;
    }

    public BluetoothDevice n(String str) {
        List<BluetoothDevice> listU;
        String strG = d5q.g(str);
        if (strG != null && (listU = U()) != null && listU.size() > 0) {
            for (BluetoothDevice bluetoothDevice : listU) {
                if (bluetoothDevice != null && strG.equalsIgnoreCase(bluetoothDevice.getAddress())) {
                    return bluetoothDevice;
                }
            }
        }
        return null;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        if (this.o == null || bluetoothDevice == null || bArr == null) {
            return;
        }
        ao1 ao1Var = new ao1();
        ao1Var.g(bluetoothDevice);
        ao1Var.i(i);
        ao1Var.j(bArr);
        this.o.b(ao1Var);
    }

    public void r(BluetoothGatt bluetoothGatt, String str) {
        if (bluetoothGatt == null) {
            m(j(str, "failed to send discover service request,is null...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            return;
        }
        Message messageObtainMessage = this.k.obtainMessage();
        messageObtainMessage.obj = bluetoothGatt;
        messageObtainMessage.arg1 = 3;
        this.k.sendMessage(messageObtainMessage);
    }

    public void s(BluetoothGatt bluetoothGatt, String str, m8q m8qVar) {
        if (bluetoothGatt == null) {
            m(j(str, "faield to close gatt,is null....[" + str + "]", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            m8qVar.d(str, false);
            return;
        }
        this.r = m8qVar;
        m(j(str, "close gatt:" + d5q.d(bluetoothGatt), com.lifesense.plugin.ble.b.a.a.Close_Gatt_Request, null, true));
        qo8 qo8Var = new qo8();
        qo8Var.j(bluetoothGatt);
        qo8Var.l(str);
        Message messageObtainMessage = this.k.obtainMessage();
        messageObtainMessage.obj = qo8Var;
        messageObtainMessage.arg1 = 5;
        this.k.sendMessage(messageObtainMessage);
    }

    public final void t(a5q a5qVar) {
        String strG;
        try {
            BluetoothDevice bluetoothDeviceC = a5qVar.c();
            BluetoothGattCallback bluetoothGattCallbackD = a5qVar.d();
            strG = d5q.g(bluetoothDeviceC.getAddress());
            try {
                BluetoothGatt bluetoothGattConnectGatt = bluetoothDeviceC.connectGatt(this.i, false, bluetoothGattCallbackD);
                if (bluetoothGattConnectGatt == null) {
                    this.r.b(strG, null, false);
                    return;
                }
                w(bluetoothDeviceC.getAddress(), bluetoothGattCallbackD, bluetoothGattConnectGatt, PhoneBrand.MEIZU == d5q.a() ? bluetoothGattConnectGatt.connect() : false);
                I(strG, bluetoothGattConnectGatt);
                this.r.b(strG, bluetoothGattConnectGatt, true);
            } catch (Exception unused) {
                this.r.b(strG, null, false);
            }
        } catch (Exception unused2) {
            strG = null;
        }
    }

    public final void w(String str, BluetoothGattCallback bluetoothGattCallback, BluetoothGatt bluetoothGatt, boolean z) {
        String str2;
        boolean z2;
        if (bluetoothGatt != null) {
            str2 = bluetoothGatt.toString() + "; reconnectStatus=" + z;
            z2 = true;
        } else {
            str2 = "gattObj=null";
            z2 = false;
        }
        String str3 = str2;
        m5q.c(this, "try to connect bluetooth device[" + str + "] ; " + str3, 1);
        x5q.a().d(str, com.lifesense.plugin.ble.b.a.a.Connect_Device, z2, str3, null);
    }

    public synchronized void x(boolean z) {
        this.q = z;
    }

    public synchronized boolean y(Context context) {
        boolean z = this.p;
        if (z) {
            return z;
        }
        if (context == null) {
            return false;
        }
        this.q = false;
        this.p = true;
        this.i = context;
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
        this.l = bluetoothManager;
        this.m = bluetoothManager.getAdapter();
        HandlerThread handlerThread = new HandlerThread("GattHandlerThread");
        this.j = handlerThread;
        handlerThread.start();
        this.k = new y6q(this, context.getMainLooper());
        this.j.setPriority(10);
        F(false);
        return true;
    }

    public boolean z(a5q a5qVar, m8q m8qVar) {
        if (this.k == null) {
            m(j(null, "failed to connect device,has exceptoin...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            m8qVar.b(null, null, false);
            return false;
        }
        if (a5qVar == null || a5qVar.b()) {
            m8qVar.b(null, null, false);
            return false;
        }
        this.r = m8qVar;
        Message messageObtainMessage = this.k.obtainMessage();
        messageObtainMessage.obj = a5qVar;
        messageObtainMessage.arg1 = 1;
        this.k.sendMessage(messageObtainMessage);
        return true;
    }
}
