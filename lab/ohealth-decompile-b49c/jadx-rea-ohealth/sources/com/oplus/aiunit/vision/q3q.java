package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.Log;
import com.lifesense.plugin.ble.data.LSErrorCode;
import com.lifesense.plugin.ble.data.LSManagerStatus;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import com.lifesense.plugin.ble.data.other.ScanMode;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListMap;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public final class q3q extends p3q {
    public static boolean m = false;
    public static int n = 3;
    public static boolean o = false;
    public static q3q p;
    public e5q f;
    public Map h;
    public Map i;
    public List j;
    public e5q k = new f5q(this);
    public e5q l = new p5q(this);
    public boolean g = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        Map map;
        if (this.f == null || (map = this.i) == null || map.size() != 0) {
            return;
        }
        this.f.g(this, LSManagerStatus.Free);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(String str) {
        Map map;
        saq saqVar;
        try {
            String strG = d5q.g(str);
            if (strG == null || (map = this.h) == null || !map.containsKey(strG) || (saqVar = (saq) this.h.remove(strG)) == null) {
                return;
            }
            saqVar.b();
        } catch (Exception unused) {
        }
    }

    public static synchronized q3q p() {
        q3q q3qVar = p;
        if (q3qVar != null) {
            return q3qVar;
        }
        q3q q3qVar2 = new q3q();
        p = q3qVar2;
        return q3qVar2;
    }

    public final void A(String str, saq saqVar, vgd vgdVar) {
        Map map;
        String strG = d5q.g(str);
        if (strG == null || (map = this.h) == null || this.i == null) {
            return;
        }
        if (map.containsKey(strG)) {
            this.h.remove(strG);
        }
        this.h.put(strG, saqVar);
        if (this.i.containsKey(strG)) {
            this.i.remove(strG);
        }
        m(j(str, "add upgrade listener=" + vgdVar + "; for device=" + strG, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        this.i.put(strG, vgdVar);
    }

    public synchronized void B(String str, File file, vgd vgdVar) throws Throwable {
        String str2;
        try {
            try {
                if (n6q.o().w(str, file, vgdVar)) {
                    if (F(str) != null) {
                        m(l(null, "no permission to send upgrade request,repeatedly...", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, false));
                        return;
                    }
                    saq saqVarQ = v4q.o().q(this.d, str, file);
                    if (saqVarQ == null) {
                        vgdVar.a(str, LSUpgradeState.UpgradeFailure, LSErrorCode.FileFormatError.getCode());
                        return;
                    }
                    saqVarQ.g(this.l);
                    BluetoothDevice bluetoothDeviceN = p6q.p().n(str);
                    if (bluetoothDeviceN != null) {
                        str2 = str;
                        m(l(str2, "success to get the device from system...." + str, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
                    } else {
                        str2 = str;
                        Set<BluetoothDevice> setE0 = p6q.p().e0();
                        if (setE0 != null && setE0.size() > 0) {
                            for (BluetoothDevice bluetoothDevice : setE0) {
                                if (bluetoothDevice.getAddress() != null && bluetoothDevice.getAddress().equalsIgnoreCase(str2)) {
                                    bluetoothDeviceN = bluetoothDevice;
                                }
                            }
                        }
                    }
                    A(str2, saqVarQ, vgdVar);
                    if (bluetoothDeviceN != null) {
                        vgdVar.a(str2, LSUpgradeState.Connect, 0);
                        saqVarQ.f(bluetoothDeviceN, saqVarQ.e(), true, com.lifesense.plugin.ble.device.a.c.ENTER_UPGRADE_MODE);
                    } else {
                        kaq.s().V();
                        kaq.s().w(120000, com.lifesense.plugin.ble.device.a.c.UPGRADING);
                        kaq.s().y(ScanMode.SCAN_FOR_UPGRADE, this.k);
                        vgdVar.a(str2, LSUpgradeState.Search, 0);
                    }
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void C(String str, String str2, LSUpgradeState lSUpgradeState) {
        saq saqVarF = F(str);
        if (saqVarF == null) {
            m(k("faield to connect upgrade device,program exception...", 1));
        } else if (LSUpgradeState.Connect == lSUpgradeState) {
            saqVarF.a(str, saqVarF.e(), com.lifesense.plugin.ble.device.a.c.ENTER_UPGRADE_MODE);
        } else if (LSUpgradeState.ConnectOfUpgradeMode == lSUpgradeState) {
            saqVarF.a(str2, r5q.a(), com.lifesense.plugin.ble.device.a.c.UPGRADING);
        }
    }

    public final boolean D(String str, String str2, String str3) {
        if (str2 == null || str2.length() == 0 || str == null || str.length() == 0) {
            return false;
        }
        String strReplace = str.replace(":", "");
        String strReplace2 = str2.replace(":", "");
        int i = (int) (Long.parseLong(strReplace2, 16) - Long.parseLong(strReplace, 16));
        int i2 = (int) (Long.parseLong(strReplace, 16) - Long.parseLong(strReplace2, 16));
        if (i == 2 || i2 == 254 || i2 == 255) {
            return true;
        }
        return i == 0 && str3 != null && (str3.startsWith("LsDfu") || str3.startsWith("LsD"));
    }

    public saq F(String str) {
        Map map;
        String strG = d5q.g(str);
        if (strG == null || (map = this.h) == null || map.size() == 0 || !this.h.containsKey(strG)) {
            return null;
        }
        return (saq) this.h.get(strG);
    }

    public boolean J() {
        if (this.h == null || this.i == null) {
            return false;
        }
        return this.g;
    }

    public final vgd L(String str) {
        Map map;
        String strG = d5q.g(str);
        if (strG == null || (map = this.i) == null || map.size() == 0 || !this.i.containsKey(strG)) {
            return null;
        }
        return (vgd) this.i.get(strG);
    }

    public final vgd T(String str) {
        Map map;
        String strG = d5q.g(str);
        if (strG == null || (map = this.i) == null || !map.containsKey(strG)) {
            return null;
        }
        return (vgd) this.i.remove(strG);
    }

    public final String V(String str) {
        Map map = this.h;
        if (map != null && map.size() > 0) {
            for (String str2 : this.h.keySet()) {
                if (str2.equalsIgnoreCase(str)) {
                    return str;
                }
                if (new String(str2).toUpperCase().replace(":", "").contains(str.toUpperCase().replace(":", "").substring(0, r2.length() - 2))) {
                    return str2;
                }
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.p3q
    @SuppressLint({"NewApi"})
    public void n(Context context, e5q e5qVar) {
        super.n(context, e5qVar);
        this.f = e5qVar;
        this.g = true;
        this.h = new ConcurrentSkipListMap();
        this.i = new ConcurrentSkipListMap();
        this.j = new ArrayList();
    }

    public void t(LSErrorCode lSErrorCode) {
        kaq.s().f0();
        kaq.s().V();
        Map map = this.h;
        if (map == null || map.size() <= 0) {
            return;
        }
        Iterator it = this.h.keySet().iterator();
        while (it.hasNext()) {
            saq saqVar = (saq) this.h.get((String) it.next());
            if (saqVar != null) {
                this.l.h(saqVar, saqVar.a(), LSUpgradeState.UpgradeFailure.getValue(), lSErrorCode.getCode());
            }
        }
        this.h.clear();
    }

    public final void u(ao1 ao1Var) throws Throwable {
        String strV = V(ao1Var.a());
        byte[] bArrE = ao1Var.e();
        if (strV == null || bArrE == null || bArrE.length == 0) {
            return;
        }
        String strH = o5q.h(bArrE);
        if (!strV.equalsIgnoreCase(ao1Var.a())) {
            if (D(strV, ao1Var.a(), strH)) {
                kaq.s().f0();
                m(i(strV, "sourceMac=(" + strV + "),upgrade mode mac=(" + ao1Var.a() + ")", com.lifesense.plugin.ble.b.a.a.Scan_Results, null, true));
                kaq.s().V();
                C(strV, ao1Var.a(), LSUpgradeState.ConnectOfUpgradeMode);
                return;
            }
            return;
        }
        saq saqVarF = F(strV);
        if (saqVarF != null && saqVarF.d() == LSUpgradeState.EnterUpgradeMode) {
            m(j(strV, "no permissio to upgrade device,status error:" + saqVarF.d(), com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            return;
        }
        kaq.s().f0();
        m(i(strV, "normal model mac=" + strV, com.lifesense.plugin.ble.b.a.a.Scan_Results, null, true));
        kaq.s().V();
        C(strV, ao1Var.a(), LSUpgradeState.Connect);
    }

    public void y(String str) throws Throwable {
        saq saqVarF = F(str);
        if (saqVarF != null) {
            this.l.h(saqVarF, str, LSUpgradeState.UpgradeFailure.getValue(), LSErrorCode.UserCancel.getCode());
        }
        Map map = this.h;
        if (map == null || map.size() == 0) {
            kaq.s().f0();
            kaq.s().V();
        }
    }

    public final synchronized void z(String str, vgd vgdVar, LSUpgradeState lSUpgradeState, int i) throws Throwable {
        Throwable th;
        q3q q3qVar;
        q3q q3qVar2;
        try {
            if (vgdVar != null) {
                try {
                    String str2 = "";
                    if (LSUpgradeState.UpgradeFailure == lSUpgradeState) {
                        try {
                            str2 = "; code:" + i + "(" + LSErrorCode.toErrorCode(i) + ")";
                        } catch (Throwable th2) {
                            th = th2;
                            q3qVar = this;
                            throw th;
                        }
                    }
                    String str3 = "#OnUpgradeStatedChanged=" + lSUpgradeState + str2;
                    Log.e("LS-BLE", str3 + "; forDevice=" + str);
                    q3qVar2 = this;
                    q3qVar2.m(q3qVar2.j(str, str3, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
                    vgdVar.a(str, lSUpgradeState, i);
                } catch (Throwable th3) {
                    th = th3;
                    q3qVar = this;
                    th = th;
                    throw th;
                }
            } else {
                q3qVar2 = this;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
