package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Environment;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSErrorCode;
import com.lifesense.plugin.ble.data.LSManagerStatus;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import com.lifesense.plugin.ble.data.other.SdkPermission;
import java.io.File;

@SuppressLint({"DefaultLocale", "NewApi"})
/* loaded from: classes7.dex */
public final class vpa extends n3q implements jp9 {
    public static vpa k;
    public static Context l;
    public static int m;
    public boolean d;
    public LSManagerStatus e;
    public boolean f;
    public com.lifesense.plugin.ble.a.h g;
    public wpa h;
    public e5q i = new l3q(this);
    public t8q j = new y4q(this);

    public static synchronized vpa u() {
        vpa vpaVar = k;
        if (vpaVar != null) {
            return vpaVar;
        }
        vpa vpaVar2 = new vpa();
        k = vpaVar2;
        return vpaVar2;
    }

    public boolean A() {
        if (this.d) {
            return p6q.p().M();
        }
        m(j(null, "bluetooth unavailable,uninitilaize...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        return false;
    }

    public void B(String str) {
        m5q.d(str);
    }

    public void C(Context context) {
        if (!this.d || context == null || this.f) {
            return;
        }
        this.f = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(this.g, intentFilter);
    }

    public void D(zo9 zo9Var) {
        if (zo9Var == null) {
            return;
        }
        m(j(null, "update config info = " + zo9Var.toString(), com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
        if (zo9Var instanceof wpa) {
            this.h = (wpa) zo9Var;
            return;
        }
        if (zo9Var instanceof cqa) {
            kaq.s().A(zo9Var);
            return;
        }
        if (zo9Var instanceof bqa) {
            bqa bqaVar = (bqa) zo9Var;
            q3q.m = bqaVar.c();
            q3q.o = bqaVar.b();
            q3q.n = bqaVar.a();
            return;
        }
        if (zo9Var instanceof aqa) {
            if (((aqa) zo9Var).a()) {
                m5q.e();
            } else {
                m5q.b();
            }
        }
    }

    public final synchronized void E(LSManagerStatus lSManagerStatus, String str) throws Throwable {
        try {
            try {
                m(j(null, "reset manager status=" + lSManagerStatus + "; oldStatus=" + this.e + "; " + str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                this.e = lSManagerStatus;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Deprecated
    public synchronized void F(String str, File file, vgd vgdVar) throws Throwable {
        Throwable th;
        vpa vpaVar;
        try {
            if (vgdVar == null) {
                try {
                    m(k("failed to upgrading device's firmware,no callback..", 1));
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    vpaVar = this;
                    throw th;
                }
            }
            try {
                String strQ = d5q.q(str);
                if (!this.d) {
                    m(j(strQ, "failed to upgrading,uninitialized....", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    vgdVar.a(strQ, LSUpgradeState.UpgradeFailure, LSErrorCode.Uninitialized.getCode());
                    return;
                }
                if (TextUtils.isEmpty(strQ)) {
                    m(j(strQ, "failed to upgrading with device[" + strQ + "]", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    vgdVar.a(strQ, LSUpgradeState.UpgradeFailure, LSErrorCode.ParameterError.getCode());
                    return;
                }
                if (!A()) {
                    m(j(strQ, "failed to upgrading,bluetooth unavailable...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    vgdVar.a(strQ, LSUpgradeState.UpgradeFailure, LSErrorCode.BluetoothUnavailable.getCode());
                    return;
                }
                LSConnectState lSConnectStateR = r(strQ);
                LSManagerStatus lSManagerStatusV = v();
                LSConnectState lSConnectState = LSConnectState.ConnectSuccess;
                if (lSConnectState != lSConnectStateR && lSManagerStatusV != LSManagerStatus.Free && lSManagerStatusV != LSManagerStatus.Upgrading) {
                    m(j(strQ, "failed to upgrading,managerStatus=" + lSManagerStatusV + "; connectStatus=" + lSConnectStateR, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
                    vgdVar.a(strQ, LSUpgradeState.UpgradeFailure, LSErrorCode.ManagerStateError.getCode());
                    return;
                }
                E(LSManagerStatus.Upgrading, "upgrade Device Firmware");
                m(j(strQ, "upgrading with device=[" + strQ + "]; connectState=" + lSConnectStateR, com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
                if (!q3q.p().J()) {
                    q3q.p().n(l, this.i);
                }
                kaq.s().b0();
                saq saqVarR = lbq.s().R(strQ);
                if (lSConnectState == lSConnectStateR && saqVarR != null && (saqVarR instanceof jaq)) {
                } else {
                    q3q.p().B(strQ, file, vgdVar);
                }
            } catch (Throwable th3) {
                th = th3;
                vpaVar = this;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void p(int i) throws Throwable {
        if ((10 == i || 13 == i) && v() == LSManagerStatus.Pairing) {
            E(LSManagerStatus.Free, "on bluetooth status change:" + i);
            a6q.o().q();
        }
        if (i == 10) {
            int i2 = m;
            if (i2 == 10) {
                return;
            }
            if (i2 != 13 && !p6q.p().Y()) {
                m = i;
            }
            m = i;
            return;
        }
        if (i == 13) {
            m = i;
            w(i);
        } else {
            if (i != 12 || m == 12) {
                return;
            }
            p6q.p().x(false);
            x(i);
        }
    }

    @Deprecated
    public synchronized void q(String str) throws Throwable {
        vpa vpaVar;
        try {
            try {
                if (!this.d) {
                    try {
                        m(j(null, "failed to cancel device's upgrading,uninitialize.." + str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                        return;
                    } catch (Throwable th) {
                        th = th;
                        vpaVar = this;
                        Throwable th2 = th;
                        throw th2;
                    }
                }
                LSManagerStatus lSManagerStatusV = v();
                if (lSManagerStatusV != LSManagerStatus.Upgrading) {
                    m(j(null, "no permission to cancel device's upgrading,status=" + lSManagerStatusV, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    return;
                }
                E(LSManagerStatus.Free, "cancel upgrade");
                m(j(str, "cancel device's upgrading..." + str, com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
                q3q.p().y(d5q.q(str));
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            vpaVar = this;
        }
    }

    public LSConnectState r(String str) {
        return (!this.d || str == null || str.length() == 0) ? LSConnectState.Unknown : lbq.s().p(str);
    }

    @Override // com.oplus.aiunit.vision.jp9
    public void resetSyncingListener(rgd rgdVar) {
        if (this.d) {
            lbq.s().b(rgdVar);
        }
    }

    public void s(boolean z, String str, String str2) {
        x5q.a().h(z);
        x5q.a().f(str, "", str2);
    }

    public String t() {
        wpa wpaVar = this.h;
        return wpaVar == null ? "LSConnectionConfig: default" : wpaVar.toString();
    }

    public LSManagerStatus v() {
        LSManagerStatus lSManagerStatus;
        if (!this.d || (lSManagerStatus = this.e) == null) {
            return null;
        }
        return lSManagerStatus;
    }

    public final void w(int i) {
        kaq.s().b0();
        if (v() == LSManagerStatus.Syncing) {
            x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Close_Bluetooth, true, "Done", null);
        } else if (v() == LSManagerStatus.Upgrading) {
            x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Close_Bluetooth, true, "close all device upgrade process now.....", null);
            m5q.c(this, "close all device upgrade process now.....", 1);
            q3q.p().t(LSErrorCode.BluetoothUnavailable);
        }
    }

    public final void x(int i) throws Throwable {
        x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Enable_Bluetooth, true, "Done", null);
        int i2 = m;
        if (i2 == 10 || i2 == 13) {
            m = i;
            LSManagerStatus lSManagerStatusI = lbq.s().I();
            LSManagerStatus lSManagerStatusV = v();
            if (lSManagerStatusI == LSManagerStatus.Syncing) {
                wpa wpaVar = this.h;
                if (wpaVar == null || wpaVar.a() <= 0) {
                    m(j(null, "restart device sync without delay; status=" + lSManagerStatusV, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                } else {
                    long jA = this.h.a();
                    m(j(null, "delay " + jA + " to restart device sync; status=" + lSManagerStatusV, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    try {
                        Thread.sleep(jA);
                    } catch (InterruptedException unused) {
                    }
                }
                lbq.s().U();
            } else {
                m(i(null, "no permission to restart device sync,syncStatus=" + lSManagerStatusI + "; workingStatus=" + lSManagerStatusV, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            }
        }
        m = i;
    }

    public boolean y(Context context) throws Throwable {
        if (this.d) {
            return true;
        }
        if (context == null || d5q.o() < 18) {
            m(k("failed to init LSBluetoothManager,unsupported:" + d5q.o(), 1));
            this.d = false;
            return false;
        }
        E(LSManagerStatus.Free, null);
        l = context;
        m = 255;
        this.f = false;
        this.g = new com.lifesense.plugin.ble.a.h(this.j);
        p6q.p().y(context);
        kaq.s().n(l, this.i);
        lbq.s().n(l, this.i);
        a6q.o().n(l, this.i);
        x5q.a().b(l, false);
        o8q.t().n(l, this.i);
        z();
        n6q.o().b();
        this.h = new wpa(5000L);
        this.d = true;
        return true;
    }

    public final void z() {
        try {
            Object objA = j6q.a(new File(Environment.getExternalStorageDirectory().getPath() + File.separator + "AndroidPermission.ser"));
            if (objA != null && (objA instanceof SdkPermission) && ((SdkPermission) objA).isEnablePrintln()) {
                s(true, null, null);
                B("LifesenseBluetooth");
            }
        } catch (Exception unused) {
        }
    }
}
