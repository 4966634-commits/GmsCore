package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSManagerStatus;
import com.lifesense.plugin.ble.data.LSProtocolType;
import com.lifesense.plugin.ble.data.other.BroadcastType;
import com.lifesense.plugin.ble.data.other.ScanMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListMap;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public class lbq extends p3q {
    public static lbq D;
    public List A;
    public HandlerThread o;
    public Handler p;
    public LSManagerStatus q;
    public Map r;
    public Map s;
    public boolean t;
    public BroadcastType v;
    public rgd w;
    public int x;
    public LSManagerStatus y;
    public List z;
    public final int f = 1;
    public final int g = 2;
    public final int h = 3;
    public final int i = 4;
    public final int j = 5;
    public final int k = 7;
    public final int l = 12;
    public final int m = 16;
    public final int n = 17;
    public e5q B = new mbq(this);
    public e5q C = new nbq(this);
    public List u = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void F(boolean z) {
        if (this.t || I() != LSManagerStatus.Syncing) {
            m(k("no permission to start up data sync service again,status=" + I() + "; isStop=" + this.t, 1));
            return;
        }
        if (this.r.size() == this.s.size()) {
            m(k("there is no other deivce,size=" + this.r.size(), 1));
            return;
        }
        if (this.s.size() <= 1) {
            if (z && this.s.size() == 1) {
                try {
                    Thread.sleep(5000L);
                } catch (InterruptedException unused) {
                }
                if (this.t || I() != LSManagerStatus.Syncing) {
                    m(k("no permission to start up data sync service again,status=" + I() + "; isStop=" + this.t, 1));
                    return;
                }
                m(k("start scan again,connection device size=" + this.r.size() + "; devices size=" + this.s.size(), 1));
            }
        }
        m(k("start scan again,there has other deivce,connection device size=" + this.r.size() + "; devices size=" + this.s.size(), 1));
        b0();
    }

    private synchronized boolean b0() throws Throwable {
        try {
            try {
                if (!p6q.p().M()) {
                    m(j(null, "faield to startup syncing service,bluetooth unavailiable..", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    return false;
                }
                LSManagerStatus lSManagerStatusI = I();
                LSManagerStatus lSManagerStatus = LSManagerStatus.Syncing;
                if (lSManagerStatusI == lSManagerStatus && kaq.s().r0()) {
                    m(j(null, "try to startup syncing service again,isScanning.....", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    return true;
                }
                u(lSManagerStatus, "start up data sync");
                this.v = BroadcastType.ALL;
                kaq.s().x(this.v, this.u);
                kaq.s().F(this.s);
                List listA = n6q.o().A(this.s);
                if (listA != null && listA.size() != 0) {
                    Set setE0 = p6q.p().e0();
                    if (setE0 != null && setE0.size() > 0) {
                        Iterator it = setE0.iterator();
                        while (it.hasNext()) {
                            m(l(null, "system bond device= " + d5q.c((BluetoothDevice) it.next()), com.lifesense.plugin.ble.b.a.a.Check_Connected, null, true));
                        }
                    }
                    List<flc> listQ = n6q.o().q(listA, setE0);
                    if (listQ != null && listQ.size() != 0) {
                        for (flc flcVar : listQ) {
                            String address = flcVar.a().getAddress();
                            String protocolType = flcVar.b().getProtocolType();
                            m(j(address, "system connected devices:" + flcVar.b().formatStringValue(), com.lifesense.plugin.ble.b.a.a.Check_Connected, null, true));
                            if (LSProtocolType.A5.toString().equalsIgnoreCase(protocolType) || LSProtocolType.WechatCallAT.toString().equalsIgnoreCase(protocolType)) {
                                w(flcVar, true);
                            }
                        }
                        if (this.s.size() != listQ.size()) {
                            m(j(null, "scan other device broadcast....", com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
                            kaq.s().y(ScanMode.SCAN_FOR_SYNC, this.B);
                        }
                        return true;
                    }
                    m(j(null, "no system connected devices,startup syncing service:" + this.s.size(), com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
                    kaq.s().y(ScanMode.SCAN_FOR_SYNC, this.B);
                    return true;
                }
                m(j(null, "startup syncing service:" + this.s.size(), com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
                kaq.s().y(ScanMode.SCAN_FOR_SYNC, this.B);
                return true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static synchronized lbq s() {
        lbq lbqVar = D;
        if (lbqVar != null) {
            return lbqVar;
        }
        lbq lbqVar2 = new lbq();
        D = lbqVar2;
        return lbqVar2;
    }

    private synchronized void u(LSManagerStatus lSManagerStatus, String str) {
        m(k("set manager status in device centre >> " + str, 3));
        this.q = lSManagerStatus;
    }

    public final void D(Object obj) {
        lbq lbqVar;
        b5q b5qVarJ;
        if (obj == null) {
            return;
        }
        if (this.w == null) {
            b5qVarJ = j(null, "failed to callback device's measure data,no listener >> " + obj.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true);
            lbqVar = this;
        } else {
            lbqVar = this;
            b5qVarJ = lbqVar.j(null, "failed to callback undefine measure data >> " + obj.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true);
        }
        lbqVar.m(b5qVarJ);
    }

    public final void E(String str, LSConnectState lSConnectState, saq saqVar) {
        if (d5q.g(str) == null || this.w == null) {
            return;
        }
        m(j(str, "onStateChanged=" + lSConnectState + "; mac=" + str, com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
        this.w.c(str, lSConnectState);
    }

    public synchronized boolean G(rgd rgdVar) throws Throwable {
        try {
            if (rgdVar == null) {
                try {
                    m(j(null, "failed to start data syncing service,no callback...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    return false;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
            if (I() != LSManagerStatus.Free) {
                m(j(null, "failed to start data syncing service,working status=" + this.q, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                return false;
            }
            u(LSManagerStatus.Syncing, "start data sync service");
            this.w = rgdVar;
            this.t = false;
            x5q.a().o();
            x5q.a().g(this.s);
            x5q.a().l();
            this.A = n6q.r(this.s);
            m(j(null, "start data syncing service now...", com.lifesense.plugin.ble.b.a.a.Start_Service, null, true));
            return b0();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized LSDeviceInfo H(LSDeviceInfo lSDeviceInfo) {
        LSDeviceInfo lSDeviceInfo2;
        try {
            Map map = this.s;
            if (map == null || map.size() <= 0) {
                lSDeviceInfo2 = null;
            } else {
                for (String str : this.s.keySet()) {
                    String str2 = lSDeviceInfo.getDeviceType() + lSDeviceInfo.getBroadcastID();
                    if (str2 == null || lSDeviceInfo.getBroadcastID() == null || (!str.contains(lSDeviceInfo.getBroadcastID()) && !str.contains(str2))) {
                    }
                    m5q.c(this, "success to get device from map with key=" + str, 3);
                    lSDeviceInfo2 = (LSDeviceInfo) this.s.get(str);
                }
                lSDeviceInfo2 = null;
            }
            if (lSDeviceInfo2 == null) {
                m5q.c(this, "find device by broacast name(" + lSDeviceInfo.getBroadcastID() + ") has device ? no", 3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return lSDeviceInfo2;
    }

    public synchronized LSManagerStatus I() {
        return this.q;
    }

    public synchronized Map O() {
        return this.s;
    }

    public final synchronized void P(LSDeviceInfo lSDeviceInfo) {
        if (lSDeviceInfo == null) {
            m(k("faield to create connection,is null...", 1));
            return;
        }
        if (TextUtils.isEmpty(lSDeviceInfo.getBroadcastID())) {
            m(k("faield to create connection with device=" + lSDeviceInfo.getBroadcastID(), 1));
            return;
        }
        String macAddress = lSDeviceInfo.getMacAddress();
        Queue queueB = r5q.b(lSDeviceInfo);
        if (queueB != null) {
            saq saqVarP = v4q.o().p(this.d, lSDeviceInfo);
            saqVarP.g(this.C);
            this.r.put(lSDeviceInfo.getBroadcastID().toUpperCase(), saqVarP);
            saqVarP.a(macAddress, queueB, com.lifesense.plugin.ble.device.a.c.SYNCING);
        }
    }

    public saq R(String str) {
        Map map;
        String strG = d5q.g(str);
        if (strG == null || (map = this.r) == null || map.size() == 0) {
            return null;
        }
        return (saq) this.r.get(strG.replace(":", "").toUpperCase());
    }

    public final synchronized void S(LSDeviceInfo lSDeviceInfo) throws Throwable {
        lbq lbqVar;
        try {
            try {
                if (I() != LSManagerStatus.Syncing) {
                    lbqVar = this;
                } else {
                    if (X(lSDeviceInfo.getBroadcastID())) {
                        m(j(lSDeviceInfo.getMacAddress(), "no permission to connect again with scan results,mac=" + lSDeviceInfo.getBroadcastID() + ";protocol=" + lSDeviceInfo.getProtocolType(), com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
                        return;
                    }
                    lbqVar = this;
                    LSDeviceInfo lSDeviceInfoH = lbqVar.H(lSDeviceInfo);
                    if (lSDeviceInfoH != null) {
                        lSDeviceInfoH.setMacAddress(lSDeviceInfo.getMacAddress());
                        if (lSDeviceInfo.getProtocolType() != null && lSDeviceInfo.getProtocolType().length() > 0) {
                            x5q.a().d(lSDeviceInfo.getMacAddress(), com.lifesense.plugin.ble.b.a.a.Reset_Protocol, true, "source protocol=" + lSDeviceInfoH.getProtocolType() + ";target protcol=" + lSDeviceInfo.getProtocolType(), null);
                            lSDeviceInfoH.setProtocolType(lSDeviceInfo.getProtocolType());
                        }
                        kaq.s().V();
                        lbqVar.P(lSDeviceInfoH);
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

    public synchronized boolean T() throws Throwable {
        lbq lbqVar;
        LSManagerStatus lSManagerStatusI;
        LSManagerStatus lSManagerStatus;
        try {
            try {
                lSManagerStatusI = I();
                lSManagerStatus = LSManagerStatus.Free;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Exception unused) {
            lbqVar = this;
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        if (lSManagerStatusI == lSManagerStatus && this.t) {
            return true;
        }
        lbqVar = this;
        try {
            lbqVar.m(lbqVar.j(null, "stop data syncing service now...", com.lifesense.plugin.ble.b.a.a.Stop_Service, null, true));
            lbqVar.u(lSManagerStatus, "stop data sync service");
            lbqVar.t = true;
            p6q.p().S();
            lbqVar.W();
            kaq.s().V();
            l5q.p().b();
            m6q.o().b();
        } catch (Exception unused2) {
        }
        return true;
    }

    public synchronized void U() throws Throwable {
        lbq lbqVar;
        try {
            try {
                if (this.w != null) {
                    this.x++;
                    m(j(null, "restart data sync service,count >>" + this.x, com.lifesense.plugin.ble.b.a.a.Restart_Service, null, true));
                    T();
                    G(this.w);
                    return;
                }
                try {
                    m(j(null, "faield to restart data sync service,call back obj is null..." + this.w, com.lifesense.plugin.ble.b.a.a.Restart_Service, null, false));
                    T();
                } catch (Throwable th) {
                    th = th;
                    lbqVar = this;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                lbqVar = this;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public synchronized boolean V(String str) {
        List list;
        String strG = d5q.g(str);
        if (strG != null && (list = this.z) != null && list.size() != 0) {
            return this.z.contains(strG);
        }
        return false;
    }

    public synchronized void W() {
        try {
            Map map = this.r;
            if (map != null && !map.isEmpty()) {
                m5q.c(this, "cancel all protocol handler connection now...", 2);
                Iterator it = this.r.entrySet().iterator();
                while (it.hasNext()) {
                    saq saqVar = (saq) ((Map.Entry) it.next()).getValue();
                    if (saqVar != null) {
                        saqVar.b();
                    }
                }
                this.r.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean X(String str) {
        Map map = this.r;
        if (map == null || map.size() == 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        return this.r.containsKey(str.toUpperCase());
    }

    public final synchronized void Y(String str) {
        try {
            Map map = this.r;
            if (map != null && !map.isEmpty()) {
                if (str != null && str.length() > 0) {
                    String upperCase = str.toUpperCase();
                    if (this.r.containsKey(upperCase)) {
                        m(k("cancel protocol handler with broadcastID=" + upperCase, 1));
                        saq saqVar = (saq) this.r.get(upperCase);
                        if (saqVar != null) {
                            saqVar.b();
                        }
                        this.r.remove(upperCase);
                    }
                }
            }
        } finally {
        }
    }

    public Handler Z() {
        return this.p;
    }

    public final LSDeviceInfo a0(String str) {
        Map map;
        if (!TextUtils.isEmpty(str) && (map = this.s) != null && map.size() != 0) {
            for (String str2 : this.s.keySet()) {
                String strReplace = str.replace(":", "");
                if (str2 != null && (str2.contains(strReplace) || str2.equalsIgnoreCase(strReplace))) {
                    return (LSDeviceInfo) this.s.get(str2);
                }
            }
        }
        return null;
    }

    public synchronized void b(rgd rgdVar) {
        this.w = rgdVar;
    }

    @Override // com.oplus.aiunit.vision.p3q
    @SuppressLint({"NewApi"})
    public synchronized void n(Context context, e5q e5qVar) {
        super.n(context, e5qVar);
        LSManagerStatus lSManagerStatus = LSManagerStatus.Free;
        u(lSManagerStatus, "init device centre");
        this.y = lSManagerStatus;
        this.x = 0;
        this.z = new ArrayList();
        this.r = new ConcurrentSkipListMap();
        this.s = new ConcurrentSkipListMap();
        HandlerThread handlerThread = new HandlerThread("DataSyncCentreHandler");
        this.o = handlerThread;
        handlerThread.start();
        this.p = new obq(this, this.o.getLooper());
    }

    public LSConnectState p(String str) {
        if (TextUtils.isEmpty(str)) {
            return LSConnectState.Unknown;
        }
        Map map = this.r;
        if (map == null || map.size() <= 0) {
            return LSConnectState.Unknown;
        }
        String upperCase = str.toUpperCase();
        if (str.lastIndexOf(":") != -1) {
            upperCase = str.replace(":", "").toUpperCase();
        }
        if (!this.r.containsKey(upperCase)) {
            return LSConnectState.Unknown;
        }
        saq saqVar = (saq) this.r.get(upperCase);
        LSConnectState lSConnectStateH = LSConnectState.Unknown;
        if (saqVar != null) {
            lSConnectStateH = saqVar.h();
        }
        m5q.c(this, "check device connect status with mac:[" + str + "] >> state=" + lSConnectStateH, 3);
        return lSConnectStateH;
    }

    public synchronized void t(LSDeviceInfo lSDeviceInfo, rgd rgdVar) throws Throwable {
        lbq lbqVar;
        try {
            if (lSDeviceInfo != null) {
                try {
                    if (lSDeviceInfo.getProtocolType() != null && lSDeviceInfo.getMacAddress() != null) {
                        this.w = rgdVar;
                        if (X(lSDeviceInfo.getBroadcastID())) {
                            saq saqVarR = R(lSDeviceInfo.getMacAddress());
                            if (saqVarR != null && saqVarR.h() == LSConnectState.ConnectSuccess) {
                                m(j(lSDeviceInfo.getMacAddress(), "no permission to connect again on scan failure,mac =" + lSDeviceInfo.getBroadcastID(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                                return;
                            }
                            lbqVar = this;
                            if (saqVarR != null) {
                                saqVarR.b();
                            }
                        } else {
                            lbqVar = this;
                        }
                        lbqVar.m(lbqVar.j(lSDeviceInfo.getMacAddress(), "connect device without scan process,mac=" + lSDeviceInfo.getMacAddress() + "; protocol=" + lSDeviceInfo.getProtocolType(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                        lbqVar.P(lSDeviceInfo);
                        return;
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
            m(j(null, "no permission to connect device,info invalid...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(qo8 qo8Var) {
        lbq lbqVar;
        p2 p2VarA;
        lbq lbqVar2;
        if (this.w == null || qo8Var == null || qo8Var.a() == null) {
            m(j(null, "failed to callback device data,no listener..." + this.w, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            return;
        }
        try {
            LSDeviceInfo lSDeviceInfoC = qo8Var.c();
            if (qo8Var.a() instanceof String) {
                byte[] bArrS = o3q.s((String) qo8Var.a());
                if (qo8Var.e() == 65533) {
                    String broadcastID = lSDeviceInfoC.getBroadcastID();
                    p2VarA = l3.m(bArrS, broadcastID);
                    lbqVar2 = broadcastID;
                } else {
                    String broadcastID2 = lSDeviceInfoC.getBroadcastID();
                    p2VarA = o2.a(bArrS, broadcastID2);
                    lbqVar2 = broadcastID2;
                }
            } else {
                p2VarA = qo8Var.a() instanceof n2 ? (n2) qo8Var.a() : null;
            }
            try {
                if (p2VarA == null) {
                    m(j(null, "undefined data:" + qo8Var.a(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    return;
                }
                m(j(lSDeviceInfoC.getBroadcastID(), "# " + p2VarA.toString(), com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
                l6q l6qVarP = r3q.o().p(lSDeviceInfoC.getMacAddress());
                if (l6qVarP != null) {
                    l6qVarP.o().a(lSDeviceInfoC.getBroadcastID(), p2VarA.f(), p2VarA);
                }
                this.w.a(lSDeviceInfoC.getBroadcastID(), p2VarA.f(), p2VarA);
            } catch (Exception e) {
                e = e;
                lbqVar = lbqVar2;
                lbq lbqVar3 = lbqVar;
                lbqVar3.m(lbqVar3.j(null, "failed to parse measure data,has exception...data obj >> {" + qo8Var.toString() + "}; exception obj >> { " + e.toString() + " }", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            }
        } catch (Exception e2) {
            e = e2;
            lbqVar = this;
        }
    }

    public final void w(flc flcVar, boolean z) {
        if (flcVar == null || flcVar.a() == null || flcVar.b() == null) {
            m(j(null, "failed to connect again,no system obj...", com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
            return;
        }
        BluetoothDevice bluetoothDeviceA = flcVar.a();
        LSDeviceInfo lSDeviceInfoB = flcVar.b();
        if (TextUtils.isEmpty(lSDeviceInfoB.getBroadcastID())) {
            m(j(null, "failed to connect again,unknown device=" + lSDeviceInfoB.formatStringValue(), com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
            return;
        }
        if (X(lSDeviceInfoB.getBroadcastID())) {
            m(j(lSDeviceInfoB.getMacAddress(), "no permission to connect again:" + lSDeviceInfoB.getBroadcastID() + "; device=" + bluetoothDeviceA, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            return;
        }
        m(j(lSDeviceInfoB.getMacAddress(), "try to connect again,device[" + bluetoothDeviceA.getAddress() + "]", com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
        String address = bluetoothDeviceA.getAddress();
        Queue queueB = r5q.b(lSDeviceInfoB);
        jaq jaqVar = new jaq(address, lSDeviceInfoB, this.d);
        this.r.put(lSDeviceInfoB.getBroadcastID().toUpperCase(), jaqVar);
        jaqVar.g(this.C);
        jaqVar.f(bluetoothDeviceA, queueB, true, com.lifesense.plugin.ble.device.a.c.SYNCING);
    }
}
