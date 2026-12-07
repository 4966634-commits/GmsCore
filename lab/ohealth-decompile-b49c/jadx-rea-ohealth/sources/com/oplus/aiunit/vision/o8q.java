package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.telephony.PhoneStateListener;
import android.text.TextUtils;
import androidx.camera.core.RetryPolicy;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.lifesense.plugin.ble.data.LSAppCategory;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSErrorCode;
import com.lifesense.plugin.ble.data.LSPhoneCallState;
import com.lifesense.plugin.ble.data.tracker.ATGattServiceType;
import com.lifesense.plugin.ble.data.tracker.setting.ATGpsStatus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public class o8q extends p3q {
    public static o8q T;
    public static final ATGattServiceType U = ATGattServiceType.All;
    public Handler A;
    public Map B;
    public Map D;
    public Map E;
    public Map F;
    public Map G;
    public int H;
    public List I;
    public Map J;
    public ATGpsStatus K;
    public int M;
    public Context y;
    public HandlerThread z;
    public final int f = 1;
    public final int g = 8;
    public final int h = 2;
    public final int i = 3;
    public final int j = 4;
    public final int k = 5;
    public final int l = 6;
    public final int m = 7;
    public final String n = IDeviceEvent.FLAG_MAC;
    public final String o = "data";
    public final String p = "cmdVersion";
    public final String q = "pushCmd";
    public final String r = "errorCode";
    public final String s = "PEDOMETER_USER_INFO";
    public final String t = "PEDOMETER_ALARM_CLOCK";
    public final String u = "WEIGHT_USER_INFO";
    public final String v = "VIBRATION_VOICE";
    public final long w = RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS;
    public final int x = 1;
    public String L = "未知";
    public PhoneStateListener N = new v8q(this);
    public baq O = new f9q(this);
    public y8q P = new m9q(this);
    public e5q Q = new s9q(this);
    public Runnable R = new w9q(this);
    public Runnable S = new aaq(this);
    public boolean C = false;

    public static synchronized o8q t() {
        o8q o8qVar = T;
        if (o8qVar != null) {
            return o8qVar;
        }
        o8q o8qVar2 = new o8q();
        T = o8qVar2;
        return o8qVar2;
    }

    public void H(String str) {
        Map map;
        String strG = d5q.g(str);
        if (strG == null || (map = this.G) == null) {
            return;
        }
        if (map.containsKey(strG)) {
            this.G.remove(strG);
        }
        this.G.put(strG, new com.lifesense.plugin.ble.device.proto.A5.parser.a(str, this.P));
    }

    public void I(String str, n4 n4Var) {
        String strG = d5q.g(str);
        List listP0 = p0(strG);
        if (listP0 == null || n4Var == null) {
            return;
        }
        if (n4Var.a() == LSAppCategory.All) {
            listP0.clear();
            listP0 = new ArrayList();
        } else {
            if (n4Var.a() == LSAppCategory.Other && TextUtils.isEmpty(n4Var.e())) {
                m(k("failed to set custom app message,is null:" + n4Var.c(), 1));
                return;
            }
            n4 n4VarP = p(str, n4Var, listP0);
            if (n4VarP != null) {
                listP0.remove(n4VarP);
            }
            listP0.add(n4Var);
        }
        this.J.remove(strG);
        this.J.put(strG, listP0);
    }

    public void J(String str, g5q g5qVar, jgd jgdVar) {
        b6q b6qVarM0 = m0(str);
        if (b6qVarM0 == null || !P(g5qVar)) {
            if (jgdVar != null) {
                m(l(str, "failed to send push msg,device is no connected >> " + b6qVarM0, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
                jgdVar.b(LSErrorCode.DeviceNotConnected.getCode());
                return;
            }
            if (g5qVar != null) {
                m(k("failed to set push command,device is no found >> " + g5qVar.toString(), 1));
                return;
            }
            return;
        }
        M(str, Integer.toHexString(g5qVar.h()), jgdVar);
        if (3 == g5qVar.h()) {
            g5qVar.i().v(str);
            g5qVar.i().u(b6qVarM0);
            z(g5qVar.i());
            return;
        }
        if (2 == g5qVar.h()) {
            g5qVar.i().v(str);
            g5qVar.i().u(b6qVarM0);
            V(g5qVar.i());
            b6qVarM0.c(g5qVar);
            return;
        }
        if (249 != g5qVar.h() && 65535 != g5qVar.h()) {
            b6qVarM0.c(g5qVar);
            return;
        }
        int i = this.M;
        if (i != 65535 && i != 249) {
            this.M = g5qVar.h();
            b6qVarM0.c(g5qVar);
            return;
        }
        m(l(str, "failed to download dial file or upgrade again." + this.M, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
        jgdVar.b(LSErrorCode.DeviceUnsupported.getCode());
    }

    public void K(String str, b6q b6qVar) {
        Map map;
        String strG = d5q.g(str);
        if (strG == null || b6qVar == null || (map = this.E) == null) {
            return;
        }
        if (map.containsKey(strG)) {
            this.E.remove(strG);
        }
        this.E.put(strG, b6qVar);
    }

    public final void L(String str, String str2, int i, boolean z) {
        jgd jgdVarR = r(str, str2);
        if (jgdVarR == null) {
            Map map = this.D;
            m(l(str, "failed to callback push results=" + str2 + "[" + str + "]; no listener=" + (map != null ? map.toString() : AbstractJsonLexerKt.NULL) + "; code=" + i, com.lifesense.plugin.ble.b.a.a.Push_Message, null, false));
            return;
        }
        boolean zA0 = a0(str, str2);
        String str3 = "failed to write push command to device,status =" + i + "; listener=" + zA0;
        if (z) {
            str3 = "Done,listener=" + zA0;
            jgdVarR.e(str);
        } else {
            jgdVarR.b(i);
        }
        x5q.a().d(str, com.lifesense.plugin.ble.b.a.a.Write_Push_Msg, z, str3, str2);
    }

    public final void M(String str, String str2, jgd jgdVar) {
        Map map;
        if (jgdVar == null) {
            return;
        }
        if (str != null) {
            str = str.replace(":", "");
        }
        String strG = d5q.g(str2 + "-" + str);
        if (strG == null || (map = this.D) == null) {
            return;
        }
        if (map.containsKey(strG)) {
            this.D.remove(strG);
        }
        this.D.put(strG, jgdVar);
    }

    public final void N(String str, String str2, Object obj) {
        jgd jgdVarR = r(str, str2);
        if (jgdVarR == null) {
            System.err.println("error,failed to get push listener,is null......");
        } else {
            jgdVarR.a(obj);
            a0(str, str2);
        }
    }

    public final void O(String str, byte[] bArr, String str2) {
        Map map;
        com.lifesense.plugin.ble.device.proto.A5.parser.a aVar;
        String strG = d5q.g(str);
        if (strG == null || (map = this.G) == null || bArr == null || (aVar = (com.lifesense.plugin.ble.device.proto.A5.parser.a) map.get(strG)) == null) {
            return;
        }
        if (bArr.length >= 20) {
            aVar.I(null, bArr, str2);
        } else {
            System.arraycopy(bArr, 0, new byte[20], 0, bArr.length);
            aVar.I(null, bArr, str2);
        }
    }

    public final boolean P(g5q g5qVar) {
        return (g5qVar == null || g5qVar.h() == 0) ? false : true;
    }

    public e5q T() {
        return this.Q;
    }

    public final void U(int i, s3q s3qVar) {
        try {
            Handler handler = this.A;
            if (handler != null) {
                handler.removeMessages(i, s3qVar);
            }
        } catch (Exception e) {
            m(j(null, "failed to remove timeout of message," + e.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        }
    }

    public final void V(s3q s3qVar) {
        try {
            Handler handler = this.A;
            if (handler != null) {
                this.A.sendMessageDelayed(handler.obtainMessage(s3qVar.H(), 8, 0, s3qVar), RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS);
            }
        } catch (Exception e) {
            m(j(null, "failed to init timeout of incoming call message," + e.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        }
    }

    public void Y(String str) {
        this.A.removeCallbacksAndMessages(str);
    }

    public final void Z(String str, n4 n4Var) {
        if (d5q.g(str) == null || n4Var == null) {
            return;
        }
        s3q s3qVar = new s3q(n4Var.g(), n4Var.d(), n4Var.a().getValue());
        s3qVar.x(n4Var.f().getValue());
        g5q g5qVar = new g5q();
        g5qVar.c(s3qVar);
        g5qVar.b(2);
        J(str, g5qVar, null);
    }

    public final boolean a0(String str, String str2) {
        Map map;
        if (str != null) {
            str = str.replace(":", "");
        }
        String strG = d5q.g(str2 + "-" + str);
        if (strG == null || (map = this.D) == null || !map.containsKey(strG)) {
            return false;
        }
        this.D.remove(strG);
        return true;
    }

    public final void d0(s3q s3qVar) {
        List listA;
        o8q o8qVar;
        if (s3qVar == null || (listA = n6q.o().A(lbq.s().O())) == null || listA.size() <= 0) {
            return;
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            String macAddress = ((LSDeviceInfo) it.next()).getMacAddress();
            if (lbq.s().p(macAddress) == LSConnectState.ConnectSuccess) {
                g5q g5qVar = new g5q();
                g5qVar.c(s3qVar);
                g5qVar.e(macAddress);
                g5qVar.b(3);
                this.J(macAddress, g5qVar, null);
                o8qVar = this;
            } else {
                o8qVar = this;
                o8qVar.m(o8qVar.i(macAddress, "failed to send message notify to pedometer,not connected...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            }
            this = o8qVar;
        }
    }

    public boolean f0(String str) {
        Map map;
        try {
            if (TextUtils.isEmpty(str) && (map = this.J) != null && map.size() != 0) {
                for (Object obj : this.J.values().toArray()) {
                    if ((obj instanceof n4) && str.equalsIgnoreCase(((n4) obj).e())) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void j0(String str) {
        this.M = 0;
        l6q l6qVarP = r3q.o().p(str);
        if (l6qVarP != null) {
            l6qVarP.s(str);
        }
    }

    public int k0() {
        return this.H;
    }

    public final b6q m0(String str) {
        Map map;
        String strG = d5q.g(str);
        if (strG != null && (map = this.E) != null && map.size() > 0) {
            for (String str2 : this.E.keySet()) {
                if (str2.replace(":", "").equalsIgnoreCase(strG.replace(":", ""))) {
                    return (b6q) this.E.get(str2);
                }
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.p3q
    @SuppressLint({"NewApi"})
    public void n(Context context, e5q e5qVar) {
        if (this.C) {
            return;
        }
        this.y = context;
        this.C = true;
        this.D = new ConcurrentSkipListMap();
        this.E = new ConcurrentSkipListMap();
        this.F = new HashMap();
        this.G = new ConcurrentSkipListMap();
        this.I = new ArrayList();
        this.B = new HashMap();
        this.J = new HashMap();
        HandlerThread handlerThread = this.z;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.z = null;
        }
        HandlerThread handlerThread2 = new HandlerThread("PushCentreThread");
        this.z = handlerThread2;
        handlerThread2.start();
        this.A = new eaq(this, this.z.getLooper());
        this.z.setPriority(10);
        this.H = 0;
        y(s6q.c(this.y) ? ATGpsStatus.PositioningFailure : ATGpsStatus.Unavailable);
    }

    public final synchronized n4 p(String str, n4 n4Var, List list) {
        if (list != null) {
            if (list.size() != 0 && n4Var != null) {
                if (n4Var.a() == null) {
                    return null;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    n4 n4Var2 = (n4) it.next();
                    if (n4Var.a() != LSAppCategory.Other) {
                        if (n4Var2.a() == n4Var.a()) {
                            return n4Var2;
                        }
                    } else if (n4Var2.a() == n4Var.a() && !TextUtils.isEmpty(n4Var.e()) && n4Var.e().equalsIgnoreCase(n4Var2.e())) {
                        return n4Var2;
                    }
                }
                return null;
            }
        }
        return null;
    }

    public final synchronized List p0(String str) {
        Map map;
        String strG = d5q.g(str);
        if (strG != null && (map = this.J) != null) {
            List list = (List) map.get(strG);
            return (list == null || list.size() == 0) ? new ArrayList() : list;
        }
        return null;
    }

    public final jgd r(String str, String str2) {
        Map map;
        if (str != null) {
            str = str.replace(":", "");
        }
        String strG = d5q.g(str2 + "-" + str);
        if (strG == null || (map = this.D) == null || !map.containsKey(strG)) {
            return null;
        }
        return (jgd) this.D.get(strG);
    }

    public String s0() {
        return this.L;
    }

    public final void v(int i, s3q s3qVar) {
        try {
            Handler handler = this.A;
            if (handler != null) {
                this.A.sendMessageDelayed(handler.obtainMessage(i, 1, 0, s3qVar), RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS);
            }
        } catch (Exception e) {
            m(j(null, "failed to init timeout of message," + e.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        }
    }

    public final void w(int i, String str) {
        StringBuilder sb;
        List<LSDeviceInfo> listA = n6q.o().A(lbq.s().O());
        if (listA == null || listA.size() <= 0) {
            return;
        }
        if (1 == i) {
            if (1 != this.H) {
                this.H = i;
                String strS0 = s0();
                if (str != null && str.length() > 0 && ((strS0 = s6q.e(this.y, str)) == null || strS0.length() == 0)) {
                    strS0 = str;
                }
                for (LSDeviceInfo lSDeviceInfo : listA) {
                    x5q.a().d(lSDeviceInfo.getMacAddress(), com.lifesense.plugin.ble.b.a.a.Warning_Message, true, "check device connect state >>" + lbq.s().p(lSDeviceInfo.getMacAddress()) + "; disconnect list >>" + this.I.toString(), null);
                    x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Call_State_Changed, true, strS0 + "(" + str + ")", "Ring");
                    n4 n4Var = new n4(LSAppCategory.IncomingCall);
                    n4Var.l(strS0);
                    n4Var.k(LSPhoneCallState.Ringing);
                    Z(lSDeviceInfo.getMacAddress(), n4Var);
                }
                return;
            }
            sb = new StringBuilder();
        } else {
            if (2 != i && i != 0) {
                return;
            }
            int i2 = this.H;
            if (2 != i2 && i2 != 0) {
                this.H = i;
                x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Call_State_Changed, true, str, "Idle");
                for (LSDeviceInfo lSDeviceInfo2 : listA) {
                    x5q.a().d(lSDeviceInfo2.getMacAddress(), com.lifesense.plugin.ble.b.a.a.Warning_Message, true, "check device connect state >>" + lbq.s().p(lSDeviceInfo2.getMacAddress()) + "; disconnect list >>" + this.I.toString(), null);
                    n4 n4Var2 = new n4(LSAppCategory.IncomingCall);
                    n4Var2.l(null);
                    n4Var2.k(LSPhoneCallState.Offhook);
                    Z(lSDeviceInfo2.getMacAddress(), n4Var2);
                }
                return;
            }
            sb = new StringBuilder();
        }
        sb.append("Wraning,repeat receive call state change with number:");
        sb.append(str);
        sb.append("; status:");
        sb.append(i);
        m5q.c(this, sb.toString(), 3);
    }

    public void x(BluetoothDevice bluetoothDevice, LSConnectState lSConnectState) {
        String strG;
        if (LSConnectState.ConnectSuccess == lSConnectState) {
            this.I = new ArrayList();
        } else {
            if (LSConnectState.Disconnect != lSConnectState || (strG = d5q.g(bluetoothDevice.getAddress())) == null) {
                return;
            }
            if (this.I.contains(strG)) {
                this.I.remove(strG);
            }
            this.I.add(strG);
        }
    }

    public void y(ATGpsStatus aTGpsStatus) {
        m(j(null, "Gps Status:" + aTGpsStatus, com.lifesense.plugin.ble.b.a.a.Update_Gps_Status, null, true));
        this.K = aTGpsStatus;
    }

    public final void z(s3q s3qVar) {
        try {
            v(s3qVar.H(), s3qVar);
            g5q g5qVar = new g5q();
            g5qVar.e(s3qVar.w());
            g5qVar.b(3);
            g5qVar.c(s3qVar);
            s3qVar.A().c(g5qVar);
        } catch (Exception unused) {
        }
    }
}
