package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.media3.common.C;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSDeviceType;
import com.lifesense.plugin.ble.data.LSManagerStatus;
import com.lifesense.plugin.ble.data.LSProtocolType;
import com.lifesense.plugin.ble.data.other.BroadcastType;
import com.lifesense.plugin.ble.data.other.ScanMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentSkipListMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public class kaq extends p3q {
    public static List N;
    public static BroadcastType O;
    public static ScanMode P;
    public static kaq Q;
    public List A;
    public int B;
    public int C;
    public boolean D;
    public LSManagerStatus E;
    public int F;
    public Map G;
    public cqa H;
    public cqa I;
    public e5q n;
    public BroadcastType o;
    public List p;
    public ScanMode q;
    public boolean r;
    public List s;
    public HandlerThread t;
    public jbq u;
    public boolean v;
    public List w;
    public Map y;
    public List z;
    public final int f = 1;
    public final int g = 2;
    public final int h = 3;
    public final int i = 4;
    public final int j = 5;
    public final String k = "kScanRssi";
    public final String l = "kScanRecord";
    public boolean m = true;
    public f6q J = new maq(this);
    public Runnable K = new qaq(this);
    public Runnable L = new vaq(this);
    public Runnable M = new yaq(this);
    public boolean x = false;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(LSDeviceType.FatScale);
        arrayList.add(LSDeviceType.WeightScale);
        arrayList.add(LSDeviceType.HeightMeter);
        arrayList.add(LSDeviceType.ActivityTracker);
        arrayList.add(LSDeviceType.KitchenScale);
        arrayList.add(LSDeviceType.BloodPressureMeter);
        arrayList.add(LSDeviceType.BloodGlucoseMeter);
        N = Collections.unmodifiableList(arrayList);
        O = BroadcastType.ALL;
        P = ScanMode.SCAN_FOR_NORMAL;
    }

    public static /* synthetic */ int E0(kaq kaqVar) {
        int i = kaqVar.B;
        kaqVar.B = i + 1;
        return i;
    }

    private synchronized void G(boolean z) {
        this.r = z;
    }

    private synchronized boolean J(List list) {
        boolean zI0 = false;
        if (list != null) {
            if (list.size() > 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zI0 = i0(((UUID) it.next()).toString());
                    if (zI0) {
                        return true;
                    }
                }
                return zI0;
            }
        }
        return false;
    }

    private void g(e5q e5qVar) {
        List<LSDeviceInfo> listV = v(this.z, this.y);
        if (listV == null || listV.size() == 0) {
            return;
        }
        for (LSDeviceInfo lSDeviceInfo : listV) {
            if (lSDeviceInfo == null || !LSProtocolType.A3.toString().equalsIgnoreCase(lSDeviceInfo.getProtocolType())) {
                if (e5qVar != null) {
                    e5qVar.l(lSDeviceInfo.getMacAddress(), lSDeviceInfo);
                }
            }
        }
    }

    private synchronized boolean i0(String str) {
        List list = this.w;
        if (list == null || list.isEmpty()) {
            return true;
        }
        Iterator it = this.w.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                return true;
            }
        }
        return false;
    }

    private synchronized boolean m0(String str) {
        Map map = this.G;
        if (map != null && map.size() != 0) {
            List list = (List) this.G.get(this.q.toString().toUpperCase());
            if (list != null && list.size() != 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (d5q.n(str, (mv5) it.next())) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static synchronized kaq s() {
        kaq kaqVar = Q;
        if (kaqVar != null) {
            return kaqVar;
        }
        kaq kaqVar2 = new kaq();
        Q = kaqVar2;
        return kaqVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u0() throws Throwable {
        kaq kaqVar;
        kaq kaqVar2;
        e5q e5qVar;
        kaq kaqVar3;
        try {
            try {
                if (this.n != null && ScanMode.SCAN_FOR_SYNC == this.q) {
                    if (this.m) {
                        List<LSDeviceInfo> listV = v(this.z, this.y);
                        if (listV == null || listV.size() <= 0) {
                            kaqVar2 = this;
                            if (kaqVar2.z0()) {
                                kaqVar2.m(kaqVar2.j(null, "no permission to callback scan results from caching;filter info=" + kaqVar2.G, com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
                            } else {
                                kaqVar2.m(kaqVar2.j(null, "no scan caching, call back scan response:" + kaqVar2.B, com.lifesense.plugin.ble.b.a.a.Scan_Message, null, false));
                                e5qVar = kaqVar2.n;
                            }
                        } else {
                            boolean z = false;
                            for (LSDeviceInfo lSDeviceInfo : listV) {
                                boolean zX = lbq.s().X(lSDeviceInfo.getBroadcastID());
                                if (!this.m0(lSDeviceInfo.getDeviceName()) || zX) {
                                    kaqVar3 = this;
                                    kaqVar3.m(kaqVar3.j(null, "no permission to callback scan results from caching:" + lSDeviceInfo.getDeviceName() + "[" + lSDeviceInfo.getMacAddress() + "];filter:" + kaqVar3.G, com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
                                } else {
                                    kaq kaqVar4 = this;
                                    try {
                                        kaqVar3 = kaqVar4;
                                        kaqVar3.m(kaqVar4.j(lSDeviceInfo.getMacAddress(), "get device from scan caching,scan count =" + this.B, com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
                                        kaqVar3.n.l(lSDeviceInfo.getMacAddress(), lSDeviceInfo);
                                        z = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        kaqVar = kaqVar4;
                                        Throwable th2 = th;
                                        throw th2;
                                    }
                                }
                                this = kaqVar3;
                            }
                            kaqVar2 = this;
                            if (!z && kaqVar2.z.size() != listV.size() && !kaqVar2.z0()) {
                                kaqVar2.m(kaqVar2.j(null, "no scan caching,scan count =" + kaqVar2.B + "; tarDevices=" + kaqVar2.z.size() + "; cacheDevices=" + listV.size(), com.lifesense.plugin.ble.b.a.a.Scan_Message, null, false));
                                kaqVar2.n.a();
                                return;
                            }
                        }
                        return;
                    }
                    kaqVar2 = this;
                    kaqVar2.m(kaqVar2.j(null, "no permission to use scan caching,call back scan failure, scan count =" + kaqVar2.B, com.lifesense.plugin.ble.b.a.a.Scan_Message, null, false));
                    e5qVar = kaqVar2.n;
                    e5qVar.a();
                    return;
                }
                m(j(null, "failed to handle scan failure event, scanMode=" + this.q, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            } catch (Throwable th3) {
                th = th3;
                kaqVar = this;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void x0() {
        jbq jbqVar = this.u;
        if (jbqVar != null) {
            this.D = false;
            jbqVar.removeCallbacks(this.K);
            this.u.removeCallbacks(this.L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void z(ao1 ao1Var) {
        try {
            if (S(ao1Var)) {
                byte[] bArrE = ao1Var.e();
                String strA = ao1Var.a();
                List listF = o5q.f(bArrE);
                String strG = o5q.g(o5q.h(bArrE), listF);
                String strE = o5q.e(bArrE, strG, strA);
                if (K(listF, strE)) {
                    LSDeviceInfo lSDeviceInfoP = p(ao1Var, strG, strE, listF);
                    if (lSDeviceInfoP == null) {
                        return;
                    }
                    lSDeviceInfoP.setDiscoveryTime(System.currentTimeMillis());
                    if (lSDeviceInfoP.getProtocolType() != null && !LSProtocolType.A3.toString().equalsIgnoreCase(lSDeviceInfoP.getProtocolType())) {
                        if (this.y.containsKey(lSDeviceInfoP.getMacAddress())) {
                            this.y.remove(lSDeviceInfoP.getMacAddress());
                        }
                        this.y.put(lSDeviceInfoP.getMacAddress(), lSDeviceInfoP);
                    }
                    if (lSDeviceInfoP.getProtocolType() != null && LSProtocolType.A6.toString().equalsIgnoreCase(lSDeviceInfoP.getProtocolType())) {
                        lSDeviceInfoP.setRegisterStatus(o5q.k(bArrE));
                        lSDeviceInfoP.setCompanyID(o5q.m(bArrE));
                        lSDeviceInfoP.setManufactureId(o5q.o(bArrE));
                    }
                    if (this.n == null || !m0(lSDeviceInfoP.getDeviceName())) {
                        m(k("failed to callback scan resutls:" + lSDeviceInfoP.getDeviceName() + ";filter:" + this.G, 1));
                    } else {
                        x5q.a().d(lSDeviceInfoP.getMacAddress(), com.lifesense.plugin.ble.b.a.a.Scan_Results, true, lSDeviceInfoP.getBroadcastData(), null);
                        this.n.l(strA, lSDeviceInfoP);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void A(zo9 zo9Var) {
        if (zo9Var == null) {
            this.H = null;
            this.I = null;
        } else if (zo9Var instanceof cqa) {
            cqa cqaVar = (cqa) zo9Var;
            if (cqaVar.b() != null) {
                this.I = cqaVar;
            } else {
                this.H = cqaVar;
            }
        }
    }

    public final void B0() {
        cqa cqaVar = this.H;
        long jD = 10000;
        if (cqaVar != null) {
            if (!cqaVar.e()) {
                return;
            }
            if (this.H.d() > 10000) {
                jD = this.H.d();
            }
        }
        this.u.postDelayed(this.L, jD);
    }

    public final void D0() {
        cqa cqaVar = this.H;
        long jC = 10000;
        if (cqaVar != null) {
            if (!cqaVar.e()) {
                return;
            }
            if (this.H.c() > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                jC = this.H.c();
            }
        }
        this.u.postDelayed(this.K, jC);
    }

    public void E(String str) {
        Map map;
        String strG = d5q.g(str);
        if (strG == null || (map = this.y) == null || map.size() <= 0 || !this.y.containsKey(strG)) {
            return;
        }
        this.y.remove(strG);
    }

    public synchronized void F(Map map) {
        if (map != null) {
            if (map.size() > 0) {
                Set<String> setKeySet = map.keySet();
                this.z = new ArrayList(setKeySet);
                for (String str : setKeySet) {
                    LSDeviceInfo lSDeviceInfo = (LSDeviceInfo) map.get(str);
                    if (lSDeviceInfo.getMacAddress() != null) {
                        String strReplace = lSDeviceInfo.getMacAddress().replace(":", "");
                        if (!str.equalsIgnoreCase(strReplace)) {
                            this.z.remove(str);
                            this.z.add(strReplace);
                        }
                    }
                }
            }
        }
    }

    public final long F0() {
        cqa cqaVar = this.H;
        if (cqaVar != null) {
            return cqaVar.c();
        }
        return 10000L;
    }

    public final long G0() {
        cqa cqaVar = this.H;
        if (cqaVar != null) {
            return cqaVar.d();
        }
        return 10000L;
    }

    public final boolean I(String str, String str2) {
        int length;
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && str2.startsWith("0") && str2.length() - 8 >= 0 && length <= str2.length()) {
                String upperCase = str2.substring(length).toUpperCase();
                if (!upperCase.equalsIgnoreCase(str) && !str.contains(upperCase)) {
                    if (!str.endsWith(upperCase)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final synchronized boolean K(List list, String str) {
        if (str != null) {
            if (str.length() != 0) {
                char cCharAt = str.charAt(0);
                BroadcastType broadcastType = this.o;
                if (broadcastType == BroadcastType.UNKNOWN) {
                    return true;
                }
                if (broadcastType == BroadcastType.ALL) {
                    return J(list) | o5q.j(str);
                }
                if (broadcastType == BroadcastType.PAIR && cCharAt == '1') {
                    if (d0(str.length() > 6 ? str.substring(1, 6) : str.substring(1))) {
                        return J(list);
                    }
                    return false;
                }
                if (broadcastType == BroadcastType.NORMAL && cCharAt == '0') {
                    return J(list);
                }
                return false;
            }
        }
        return false;
    }

    public LSDeviceInfo M(String str) {
        Map map;
        String strG = d5q.g(str);
        if (strG != null && (map = this.y) != null && map.size() != 0) {
            for (String str2 : this.y.keySet()) {
                if (strG.equalsIgnoreCase(str2)) {
                    return (LSDeviceInfo) this.y.get(str2);
                }
            }
        }
        return null;
    }

    public final void O(e5q e5qVar) {
        kaq kaqVar;
        if (this.q != ScanMode.SCAN_FOR_UPGRADE || e5qVar == null) {
            return;
        }
        List<BluetoothDevice> listU = p6q.p().U();
        if (listU != null && !listU.isEmpty()) {
            for (BluetoothDevice bluetoothDevice : listU) {
                if (bluetoothDevice == null || bluetoothDevice.getAddress() == null) {
                    kaqVar = this;
                } else {
                    ao1 ao1Var = new ao1();
                    ao1Var.g(bluetoothDevice);
                    ao1Var.f(bluetoothDevice.getAddress());
                    ao1Var.h(bluetoothDevice.getName());
                    kaq kaqVar2 = this;
                    kaqVar = kaqVar2;
                    kaqVar.m(kaqVar2.j(null, "scan connected device for ota =" + bluetoothDevice.getName() + "[" + bluetoothDevice.getAddress() + "]", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    e5qVar.f(ao1Var);
                }
                this = kaqVar;
            }
        }
        kaq kaqVar3 = this;
        Set<BluetoothDevice> setE0 = p6q.p().e0();
        if (setE0 == null || setE0.isEmpty()) {
            return;
        }
        for (BluetoothDevice bluetoothDevice2 : setE0) {
            if (bluetoothDevice2 != null && bluetoothDevice2.getAddress() != null) {
                ao1 ao1Var2 = new ao1();
                ao1Var2.g(bluetoothDevice2);
                ao1Var2.f(bluetoothDevice2.getAddress());
                ao1Var2.h(bluetoothDevice2.getName());
                kaqVar3.m(kaqVar3.j(null, "scan bond device for ota=" + bluetoothDevice2.getName() + "[" + bluetoothDevice2.getAddress() + "]", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                e5qVar.f(ao1Var2);
            }
        }
    }

    public final synchronized void R(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LSDeviceType lSDeviceType = (LSDeviceType) it.next();
            if (lSDeviceType != null && lSDeviceType != LSDeviceType.Unknown) {
                List listD = n6q.o().D(n6q.o().p(lSDeviceType));
                if (listD != null && !this.w.containsAll(listD)) {
                    this.w.addAll(listD);
                }
            }
        }
    }

    @SuppressLint({"DefaultLocale"})
    public final synchronized boolean S(ao1 ao1Var) {
        if (ao1Var == null) {
            return false;
        }
        if (ao1Var.a() != null && ao1Var.a().length() != 0) {
            if (ao1Var.e() != null && ao1Var.e().length != 0) {
                if (ScanMode.SCAN_FOR_SYNC != this.q) {
                    return true;
                }
                List list = this.z;
                if (list == null || list.size() <= 0) {
                    return false;
                }
                for (String str : this.z) {
                    String upperCase = str.toUpperCase();
                    String upperCase2 = ao1Var.a().replace(":", "").toUpperCase();
                    if (!upperCase.contains(upperCase2) && !upperCase.equalsIgnoreCase(upperCase2)) {
                        if (I(str, ao1Var.c())) {
                            return true;
                        }
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public String U(String str) {
        LSDeviceInfo lSDeviceInfoM = M(str);
        return (lSDeviceInfoM == null || lSDeviceInfoM.getDiscoveryTime() <= 0) ? AbstractJsonLexerKt.NULL : d5q.b(lSDeviceInfoM.getDiscoveryTime());
    }

    public void V() throws Throwable {
        this.F = 0;
        this.u.removeCallbacks(this.M);
        x0();
        p6q.p().S();
        if (r0()) {
            G(false);
            Message messageObtainMessage = this.u.obtainMessage();
            messageObtainMessage.arg1 = 2;
            this.u.sendMessage(messageObtainMessage);
        }
    }

    public final void W(e5q e5qVar) {
        kaq kaqVar;
        if (this.q != ScanMode.SCAN_FOR_SYNC || e5qVar == null) {
            return;
        }
        List<BluetoothDevice> listU = p6q.p().U();
        if (listU != null && !listU.isEmpty()) {
            for (BluetoothDevice bluetoothDevice : listU) {
                if (bluetoothDevice == null || bluetoothDevice.getAddress() == null) {
                    kaqVar = this;
                } else {
                    ao1 ao1Var = new ao1();
                    ao1Var.g(bluetoothDevice);
                    ao1Var.f(bluetoothDevice.getAddress());
                    ao1Var.h(bluetoothDevice.getName());
                    kaq kaqVar2 = this;
                    kaqVar = kaqVar2;
                    kaqVar.m(kaqVar2.j(null, "scan connected device for sync=" + bluetoothDevice.getName() + "[" + bluetoothDevice.getAddress() + "]", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    e5qVar.f(ao1Var);
                }
                this = kaqVar;
            }
        }
        kaq kaqVar3 = this;
        Set<BluetoothDevice> setE0 = p6q.p().e0();
        if (setE0 == null || setE0.isEmpty()) {
            return;
        }
        for (BluetoothDevice bluetoothDevice2 : setE0) {
            if (bluetoothDevice2 != null && bluetoothDevice2.getAddress() != null) {
                ao1 ao1Var2 = new ao1();
                ao1Var2.g(bluetoothDevice2);
                ao1Var2.f(bluetoothDevice2.getAddress());
                ao1Var2.h(bluetoothDevice2.getName());
                kaqVar3.m(kaqVar3.j(null, "scan bond device for sync=" + bluetoothDevice2.getName() + "[" + bluetoothDevice2.getAddress() + "]", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                e5qVar.f(ao1Var2);
            }
        }
    }

    @SuppressLint({"NewApi"})
    public synchronized void b0() {
        try {
            List list = this.z;
            if (list != null) {
                list.clear();
            }
            Map map = this.y;
            if (map != null) {
                map.clear();
                this.y = new ConcurrentSkipListMap();
            }
            jbq jbqVar = this.u;
            if (jbqVar != null) {
                jbqVar.removeCallbacks(this.K);
                this.u.removeCallbacks(this.L);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean d0(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    if (!this.v) {
                        return true;
                    }
                    List list = this.s;
                    if (list == null || list.size() <= 0) {
                        return false;
                    }
                    if (str.length() > 5) {
                        str = str.substring(0, 5);
                    }
                    return this.s.contains(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }

    public synchronized void f0() {
        this.F = 0;
        jbq jbqVar = this.u;
        if (jbqVar != null) {
            jbqVar.removeCallbacks(this.M);
        }
    }

    @Override // com.oplus.aiunit.vision.p3q
    @SuppressLint({"NewApi"})
    public synchronized void n(Context context, e5q e5qVar) {
        super.n(context, e5qVar);
        if (this.x) {
            return;
        }
        this.E = LSManagerStatus.Free;
        HandlerThread handlerThread = new HandlerThread("ScanCentreThread");
        this.t = handlerThread;
        handlerThread.start();
        this.u = new jbq(this, this.t.getLooper());
        G(false);
        this.F = 0;
        this.D = false;
        this.C = 0;
        this.B = 0;
        this.x = true;
        this.v = false;
        this.s = null;
        this.q = P;
        this.o = O;
        this.p = N;
        this.w = null;
        this.y = new ConcurrentSkipListMap();
        this.z = null;
        this.A = new ArrayList();
    }

    public Map o0() {
        return this.G;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075 A[Catch: all -> 0x004f, Exception -> 0x0242, TryCatch #0 {Exception -> 0x0242, blocks: (B:9:0x0021, B:11:0x002e, B:13:0x0034, B:15:0x0043, B:16:0x004b, B:23:0x006f, B:25:0x0075, B:27:0x008d, B:28:0x0091, B:29:0x0094, B:31:0x00ab, B:33:0x00b7, B:36:0x00eb, B:38:0x00f1, B:41:0x00f9, B:43:0x0105, B:46:0x0112, B:48:0x011e, B:50:0x0124, B:54:0x013e, B:76:0x01e4, B:78:0x01f0, B:80:0x01f6, B:82:0x0207, B:81:0x01fb, B:83:0x020f, B:85:0x021b, B:87:0x0227, B:89:0x022d, B:91:0x023e, B:90:0x0232, B:53:0x0132, B:55:0x0143, B:57:0x014b, B:59:0x0153, B:60:0x0160, B:64:0x0176, B:63:0x016a, B:65:0x017d, B:67:0x01a7, B:69:0x01ac, B:71:0x01be, B:72:0x01c8, B:73:0x01cc, B:75:0x01da, B:35:0x00bf, B:19:0x0052, B:20:0x0057, B:22:0x005f), top: B:98:0x0021, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab A[Catch: all -> 0x004f, Exception -> 0x0242, TryCatch #0 {Exception -> 0x0242, blocks: (B:9:0x0021, B:11:0x002e, B:13:0x0034, B:15:0x0043, B:16:0x004b, B:23:0x006f, B:25:0x0075, B:27:0x008d, B:28:0x0091, B:29:0x0094, B:31:0x00ab, B:33:0x00b7, B:36:0x00eb, B:38:0x00f1, B:41:0x00f9, B:43:0x0105, B:46:0x0112, B:48:0x011e, B:50:0x0124, B:54:0x013e, B:76:0x01e4, B:78:0x01f0, B:80:0x01f6, B:82:0x0207, B:81:0x01fb, B:83:0x020f, B:85:0x021b, B:87:0x0227, B:89:0x022d, B:91:0x023e, B:90:0x0232, B:53:0x0132, B:55:0x0143, B:57:0x014b, B:59:0x0153, B:60:0x0160, B:64:0x0176, B:63:0x016a, B:65:0x017d, B:67:0x01a7, B:69:0x01ac, B:71:0x01be, B:72:0x01c8, B:73:0x01cc, B:75:0x01da, B:35:0x00bf, B:19:0x0052, B:20:0x0057, B:22:0x005f), top: B:98:0x0021, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized LSDeviceInfo p(ao1 ao1Var, String str, String str2, List list) {
        String strSubstring = null;
        if (ao1Var == null) {
            return null;
        }
        try {
            LSDeviceInfo lSDeviceInfo = new LSDeviceInfo();
            lSDeviceInfo.setMacAddress(ao1Var.a());
            lSDeviceInfo.setRssi(ao1Var.d());
            lSDeviceInfo.setServiceUuid(d5q.x(list));
            try {
                lSDeviceInfo.setDeviceName(str2);
            } catch (Exception unused) {
                m(k("faield to parse scan results,has exception >>" + ao1Var.toString(), 1));
            }
            if (str2.charAt(0) != '0' || str2.length() <= 6) {
                if (str2.charAt(0) == '1') {
                    lSDeviceInfo.setDeviceName(o5q.h(ao1Var.e()).substring(1));
                }
                if (str2.length() >= 6) {
                    String strY = n6q.o().y(str2.substring(1, 6));
                    if (LSProtocolType.A3_1.toString().equals(str)) {
                        strY = str2.substring(1);
                    }
                    lSDeviceInfo.setModelNumber(strY);
                }
                lSDeviceInfo.setDeviceType(o5q.d(list));
                lSDeviceInfo.setProtocolType(str);
                lSDeviceInfo.setManufactureData(o5q.q(ao1Var.e()));
                if (str != null) {
                    if (LSProtocolType.UpgradeOfApollo.toString().equalsIgnoreCase(str) || str2.startsWith("LsD")) {
                        String strB = o5q.b(lSDeviceInfo.getMacAddress());
                        m5q.c(this, "Warning,reset mac address on upgrade model,old address=" + ao1Var.a() + "; new address=" + strB, 3);
                        lSDeviceInfo.setMacAddress(strB);
                    }
                    if (n6q.v(str) || o5q.j(str2)) {
                        lSDeviceInfo.setDeviceName(o5q.h(ao1Var.e()));
                        lSDeviceInfo.setDeviceType(o5q.c(lSDeviceInfo.getDeviceName(), list));
                        lSDeviceInfo.setBroadcastID(str2);
                        lSDeviceInfo.setPairStatus(0);
                        byte[] bArrS = o3q.s(lSDeviceInfo.getManufactureData());
                        String strS = o5q.s(bArrS);
                        if (bArrS == null || bArrS.length < 11) {
                            String strK = x6q.k(strS, ao1Var.a());
                            if (!TextUtils.isEmpty(strK)) {
                                lSDeviceInfo.setDeviceId(strK);
                                lSDeviceInfo.setDeviceSn(x6q.m(strK));
                            }
                        } else {
                            int iR = o5q.r(bArrS);
                            String strK2 = x6q.k(strS, ao1Var.a());
                            if (!TextUtils.isEmpty(strK2)) {
                                lSDeviceInfo.setDeviceId(strK2);
                                lSDeviceInfo.setDeviceSn(x6q.m(strK2));
                            }
                            lSDeviceInfo.setHeartRate(iR);
                        }
                    } else if (str.equals(LSProtocolType.Kitchen.toString()) || str.equals(LSProtocolType.Universal.toString())) {
                        lSDeviceInfo.setDeviceName(str2);
                        if (ao1Var.a() != null) {
                            str2 = ao1Var.a().replace(":", "");
                        }
                        lSDeviceInfo.setBroadcastID(str2);
                        lSDeviceInfo.setPairStatus(0);
                    } else if (str.equals(LSProtocolType.BPMStart.toString()) && str2.charAt(0) == '0') {
                        lSDeviceInfo.setDeviceName(str2.substring(1));
                        if (ao1Var.a() != null) {
                            str2 = ao1Var.a().replace(":", "");
                        }
                        lSDeviceInfo.setBroadcastID(str2);
                    } else if (str2.startsWith("0") || str2.startsWith("1")) {
                        lSDeviceInfo.setPairStatus(Integer.parseInt(str2.substring(0, 1)));
                    }
                    if (str.equals(LSProtocolType.WechatGlucoseMeter.toString())) {
                        lSDeviceInfo.setBroadcastID(ao1Var.a() == null ? lSDeviceInfo.getBroadcastID() : ao1Var.a().replace(":", ""));
                        lSDeviceInfo.setDeviceType("06");
                    }
                    if (str.equals(LSProtocolType.Standard.toString()) || str.equalsIgnoreCase(LSProtocolType.OP.toString())) {
                        lSDeviceInfo.setBroadcastID(ao1Var.a() == null ? lSDeviceInfo.getBroadcastID() : ao1Var.a().replace(":", ""));
                    }
                }
                return lSDeviceInfo;
            }
            lSDeviceInfo.setDeviceName(str2.substring(1));
            int length = str2.length() - 8;
            strSubstring = length >= 0 ? str2.substring(length, str2.length()) : str2.substring(6);
            lSDeviceInfo.setBroadcastID(strSubstring);
            if (str2.length() >= 6) {
            }
            lSDeviceInfo.setDeviceType(o5q.d(list));
            lSDeviceInfo.setProtocolType(str);
            lSDeviceInfo.setManufactureData(o5q.q(ao1Var.e()));
            if (str != null) {
            }
            return lSDeviceInfo;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean r0() {
        return this.r;
    }

    public String t0() {
        cqa cqaVar = this.H;
        return cqaVar == null ? "LSScanIntervalConfig: default" : cqaVar.toString();
    }

    @SuppressLint({"DefaultLocale"})
    public final List v(List list, Map map) {
        kaq kaqVar;
        if (list == null || list.size() == 0 || map == null || map.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Set<String> setKeySet = map.keySet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            for (String str2 : setKeySet) {
                String upperCase = str.toUpperCase();
                String upperCase2 = str2.replace(":", "").toUpperCase();
                if (upperCase.contains(upperCase2) || upperCase.equalsIgnoreCase(upperCase2)) {
                    kaqVar = this;
                    kaqVar.m(kaqVar.l(str2, "success to get device form scan caching,mac = " + str2, com.lifesense.plugin.ble.b.a.a.Scan_Caching, null, true));
                    arrayList.add(map.get(str2));
                } else {
                    kaqVar = this;
                }
                this = kaqVar;
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    public synchronized void w(int i, com.lifesense.plugin.ble.device.a.c cVar) throws Throwable {
        kaq kaqVar;
        try {
            try {
                this.F = 0;
                if (com.lifesense.plugin.ble.device.a.c.UPGRADING != cVar || this.u == null) {
                    kaqVar = this;
                } else {
                    kaqVar = this;
                    kaqVar.m(kaqVar.j(null, "init upgrading scan timeout...", com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
                    kaqVar.u.removeCallbacks(kaqVar.M);
                    kaqVar.F = i;
                    kaqVar.u.postDelayed(kaqVar.M, i);
                }
                return;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    public synchronized void x(BroadcastType broadcastType, List list) {
        try {
            this.o = O;
            if (broadcastType != null) {
                this.o = broadcastType;
            }
            this.p = N;
            if (list != null && list.size() > 0) {
                this.p = list;
            }
            this.w = new ArrayList();
            R(this.p);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void y(ScanMode scanMode, e5q e5qVar) throws Throwable {
        kaq kaqVar;
        Throwable th;
        try {
            try {
                G(true);
                this.n = e5qVar;
                if (scanMode != null) {
                    try {
                        this.q = scanMode;
                    } catch (Throwable th2) {
                        th = th2;
                        kaqVar = this;
                        throw th;
                    }
                }
                if (ScanMode.SCAN_FOR_SYNC == scanMode && this.m) {
                    g(e5qVar);
                    cqa cqaVar = this.I;
                    if (cqaVar != null && cqaVar.b() != null) {
                        m(j(null, "skip scanning and connect the device directly = " + this.I.b().getBroadcastID(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                        this.I = null;
                        this.n.a();
                        return;
                    }
                }
                Message messageObtainMessage = this.u.obtainMessage();
                messageObtainMessage.arg1 = 1;
                this.u.sendMessage(messageObtainMessage);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            kaqVar = this;
            th = th;
            throw th;
        }
    }

    public final synchronized boolean z0() {
        Map map = this.G;
        if (map != null && map.size() != 0) {
            List list = (List) this.G.get(this.q.toString().toUpperCase());
            if (list != null) {
                if (list.size() != 0) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
