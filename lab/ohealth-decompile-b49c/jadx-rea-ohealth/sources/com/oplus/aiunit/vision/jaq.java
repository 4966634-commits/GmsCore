package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Message;
import androidx.media3.extractor.WavUtil;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.lifesense.plugin.ble.data.LSAppCategory;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSDisconnectStatus;
import com.lifesense.plugin.ble.data.LSErrorCode;
import com.lifesense.plugin.ble.data.LSPhoneCallState;
import com.lifesense.plugin.ble.data.LSProtocolType;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import com.lifesense.plugin.ble.data.other.CallerServiceState;
import com.lifesense.plugin.ble.data.tracker.ATDialSyncStatus;
import com.lifesense.plugin.ble.data.tracker.ATGattServiceType;
import com.lifesense.plugin.ble.data.tracker.setting.ATRHeartRateSyncState;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentSkipListMap;

@SuppressLint({"DefaultLocale", "InlinedApi"})
/* loaded from: classes7.dex */
public class jaq extends u9q {
    public LSProtocolType R;
    public boolean S;
    public i9q T;
    public q8q U;
    public boolean V;
    public LSProtocolType W;
    public boolean X;
    public boolean Y;
    public jgd Z;
    public b2 a0;
    public boolean b0;
    public LSUpgradeState c0;
    public File d0;
    public ATRHeartRateSyncState e0;
    public c3 f0;
    public Map g0;
    public int h0;
    public t3q i0;
    public File j0;
    public naq k0;
    public y8q l0;

    public jaq(String str, LSDeviceInfo lSDeviceInfo, Context context) {
        super(str);
        this.h0 = 20;
        this.k0 = new oaq(this);
        this.l0 = new taq(this);
        super.T0(str, lSDeviceInfo, context);
        this.E = 0;
        this.Y = false;
        this.z = null;
        this.A = null;
        this.V = false;
        this.a0 = null;
        this.e0 = ATRHeartRateSyncState.Unknown;
    }

    @SuppressLint({"InlinedApi"})
    private synchronized void C2(byte[] bArr) throws Throwable {
        try {
            try {
                b1(bArr, p9q.x, p9q.B, 1, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_CALL_MESSAGE);
                J();
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D2(byte[] bArr, UUID uuid) {
        u4q u4qVar = new u4q(bArr, false);
        String strR = s3q.r(false, u4qVar.x(), u4qVar.q() & 127);
        s3q s3qVar = (s3q) this.g0.get(strR);
        if (u4qVar.q() == 160) {
            if (y1() != null) {
                y1().b(this.i, u4qVar);
            }
            c6q c6qVar = new c6q(u4qVar.v(), true);
            c6qVar.r(192);
            F2(c6qVar.w(), true, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_CALL_MESSAGE);
            return;
        }
        if (u4qVar.q() == 1) {
            s3q s3qVar2 = (s3q) this.g0.get("0001");
            this.g0.remove("0001");
            t1().n(this.f, u4qVar, s3qVar2);
            n2(s3qVar2, true, 0);
            return;
        }
        if (u4qVar.q() == 4) {
            if (u4qVar.x() > 0) {
                return;
            }
            t1().n(this.f, u4qVar, s3qVar);
            this.g0.remove(strR);
            n2(s3qVar, false, LSErrorCode.DeviceUnsupported.getCode());
            return;
        }
        if (u4qVar.q() == 161) {
            if (s3qVar == null) {
                m(j(this.f, "failed to get txt message,msgId=" + u4qVar.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                return;
            }
            if (u4qVar.x() > 0) {
                t1().n(this.f, u4qVar, s3qVar);
            }
            List listS = s3qVar.s(u4qVar);
            if (listS != null && listS.size() > 0) {
                Iterator it = listS.iterator();
                while (it.hasNext()) {
                    List listT = new c6q((byte[]) it.next()).t(this.h0);
                    if (listT != null) {
                        Iterator it2 = listT.iterator();
                        while (it2.hasNext()) {
                            F2((byte[]) it2.next(), true, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_CALL_MESSAGE);
                        }
                    }
                }
            }
            this.g0.remove(strR);
            n2(s3qVar, true, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L1() throws InterruptedException {
        boolean zM = p6q.p().M();
        if (K0() || !zM) {
            m(j(null, "no permission to reconnect,bluetooth is not available=" + zM, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            p3(LSDisconnectStatus.Request);
            o1();
            return;
        }
        if (!super.W0(5, 3)) {
            m(j(this.f, "resume scanning=" + this.E + "; lastCacheTime:" + u1() + "; from[" + this.f + "]", com.lifesense.plugin.ble.b.a.a.Cancel_Reconnect, null, true));
            p3(LSDisconnectStatus.Request);
            o1();
            y1().c(this.i, this);
            return;
        }
        if (this.G != null) {
            I0();
            x5q.a().d(this.f, com.lifesense.plugin.ble.b.a.a.Abnormal_Disconnect, true, I(), null);
            this.x = com.lifesense.plugin.ble.device.a.c.FREE;
            try {
                this.I = false;
                Thread.sleep(5000L);
                if (this.G == null || this.I) {
                    return;
                }
                this.F.post(this.O);
            } catch (InterruptedException unused) {
                x5q.a().d(this.f, com.lifesense.plugin.ble.b.a.a.Warning_Message, false, "failed to reconnect device,has excception when thread sleep...", null);
                if (this.G == null || this.I) {
                    return;
                }
                this.F.postDelayed(this.O, 5000L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void N1() {
        kbq kbqVarI;
        Queue queueK = K();
        if (queueK == null || queueK.size() == 0) {
            return;
        }
        int code = LSErrorCode.AbnormalDisconnect.getCode();
        for (int i = 0; i < queueK.size(); i++) {
            daq daqVar = (daq) queueK.remove();
            if (daqVar != null && com.lifesense.plugin.ble.a.a.o.WriteCharacteristic == daqVar.h() && (kbqVarI = daqVar.i()) != null) {
                if (LSProtocolType.A5 != this.R || com.lifesense.plugin.ble.a.a.u.RESPONSE_PUSH_COMMAND != kbqVarI.a()) {
                    LSProtocolType lSProtocolType = LSProtocolType.WechatCallAT;
                    LSProtocolType lSProtocolType2 = this.R;
                    if ((lSProtocolType == lSProtocolType2 || LSProtocolType.WechatActivityTracker == lSProtocolType2) && 105 == kbqVarI.i()) {
                        t1().j(this.f, kbqVarI.i(), code);
                    }
                }
            }
        }
        L();
    }

    public static /* synthetic */ cgd f2(jaq jaqVar, cgd cgdVar) {
        jaqVar.getClass();
        return cgdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m2(com.lifesense.plugin.ble.device.proto.a aVar) throws Throwable {
        Queue queueM;
        if (aVar == null) {
            m(j(this.f, "failed to handle protocol step,is null", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        }
        switch (waq.a[aVar.ordinal()]) {
            case 1:
                m2(z1());
                break;
            case 2:
                m2(z1());
                break;
            case 3:
                this.C = null;
                this.V = false;
                this.S = false;
                this.w = false;
                if (lbq.s().V(this.f)) {
                    this.D = ATGattServiceType.AncsService;
                }
                if (this.b0) {
                    this.D = ATGattServiceType.DataService;
                    queueM = d5q.m(this.e.f(), this.D);
                    this.D = ATGattServiceType.All;
                    this.V = true;
                } else {
                    ATGattServiceType aTGattServiceType = ATGattServiceType.AncsService;
                    ATGattServiceType aTGattServiceType2 = this.D;
                    queueM = (aTGattServiceType == aTGattServiceType2 || ATGattServiceType.DataService == aTGattServiceType2) ? d5q.m(this.e.f(), this.D) : null;
                }
                e0(null, queueM);
                break;
            case 4:
                m5q.c(this, "Reply logon request..........", 3);
                F2(this.T.o(this.U.f(), x6q.i("01", this.C), this.C), false, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_A5_AUTH);
                break;
            case 5:
                J();
                break;
            case 6:
                J();
                break;
            case 7:
                m5q.c(this, "waiting to receive the measure data ...", 2);
                break;
            default:
                m5q.c(this, "Error,failed to handle next working flow..." + I(), 3);
                p3(LSDisconnectStatus.Cancel);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void p3(LSDisconnectStatus lSDisconnectStatus) {
        super.s1();
        this.Z = null;
        this.b0 = false;
        N1();
        if (this.V && y1() != null) {
            this.V = false;
            y1().m(this.f, CallerServiceState.UNAVAILABLE);
        }
        if (LSDisconnectStatus.Request != lSDisconnectStatus) {
            Q0(lSDisconnectStatus);
        }
        o8q.t().Y(this.f);
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void A(daq daqVar) {
        if (daqVar == null || daqVar.h() != com.lifesense.plugin.ble.a.a.o.EnableCharacteristic || daqVar.m() == null || !p9q.N.equals(daqVar.m())) {
            return;
        }
        m(l(this.g, "failed to sync heart rate,timeout", com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
        B2(false, LSErrorCode.SettingTimeout.getCode());
        J();
    }

    public final void A2(String str, int i) throws Throwable {
        UUID uuid = p9q.x;
        UUID uuid2 = p9q.y;
        com.lifesense.plugin.ble.a.a.u uVar = com.lifesense.plugin.ble.a.a.u.RESPONSE_CALL_MESSAGE;
        if (i != LSPhoneCallState.Ringing.getValue()) {
            V0(new byte[]{1, 4, 1, 2, 0, 3}, uuid, uuid2, 2, 2, uVar);
            if (this.w) {
                J();
                return;
            }
            return;
        }
        List listW = com.lifesense.plugin.ble.device.proto.A5.parser.a.w(str);
        if (listW == null || listW.size() <= 0) {
            return;
        }
        Iterator it = listW.iterator();
        while (it.hasNext()) {
            V0((byte[]) it.next(), uuid, uuid2, 2, 2, uVar);
        }
        if (this.w) {
            J();
        }
    }

    public final void A3(int i) throws Throwable {
        m(j(this.f, "request mtu on syncing:" + i + "; status=" + this.y, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        if (i >= 0 && k0(i + 3)) {
            return;
        }
        m2(z1());
    }

    public final void B2(boolean z, int i) {
        if (this.Z == null) {
            return;
        }
        m(l(this.g, "callback realtime heart rate sync state=" + z + "[" + i + "]", com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
        jgd jgdVar = this.Z;
        if (z) {
            jgdVar.e(this.f);
        } else {
            jgdVar.b(i);
        }
        this.Z = null;
    }

    public void E2(byte[] bArr, UUID uuid, int i) throws Throwable {
        V0(bArr, p9q.I, uuid, 1 != i ? 2 : 1, 0, com.lifesense.plugin.ble.a.a.u.UNKNOWN);
        J();
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void F(daq daqVar) {
        J();
    }

    @SuppressLint({"InlinedApi"})
    public final synchronized void F2(byte[] bArr, boolean z, int i, com.lifesense.plugin.ble.a.a.u uVar) {
        try {
            if (z) {
                UUID uuid = p9q.x;
                UUID uuid2 = p9q.y;
                if (this.h0 > 20) {
                    b1(bArr, uuid, uuid2, 1, i, uVar);
                } else {
                    V0(bArr, uuid, uuid2, 1, i, uVar);
                }
            } else {
                V0(bArr, p9q.t, p9q.v, 2, i, uVar);
            }
            J();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.lifesense.plugin.ble.data.LSUpgradeState] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.File] */
    @Override // com.oplus.aiunit.vision.z9q
    public void G() {
        jaq jaqVar;
        ?? r02;
        jaq jaqVar2;
        b5q b5qVarL;
        try {
            r02 = LSUpgradeState.Upgrading;
            jaqVar = r02;
        } catch (Exception unused) {
            jaqVar = this;
        }
        try {
            if (r02 == this.c0) {
                ?? r03 = this.d0;
                jaqVar = r03;
                if (r03 != 0) {
                    try {
                        b5qVarL = l(this.f, "no permission to reconnect device,upgrade status error >> " + this.c0, com.lifesense.plugin.ble.b.a.a.Reconnect_Message, null, false);
                        jaqVar2 = this;
                        jaqVar2.m(b5qVarL);
                        return;
                    } catch (Exception unused2) {
                        jaqVar = this;
                        x5q.a().d(jaqVar.f, com.lifesense.plugin.ble.b.a.a.Warning_Message, false, "failed to reconnect device,has exception...", null);
                    }
                }
            }
            jaqVar2 = this;
            if (!p6q.p().M()) {
                if (vpa.m == 255) {
                    jaqVar2.m(jaqVar2.j(jaqVar2.f, "bluetooth state reset=" + vpa.m + "; init reconnect[" + jaqVar2.f + "]", com.lifesense.plugin.ble.b.a.a.Reconnect_Message, null, true));
                    jaqVar2.L1();
                }
                b5qVarL = jaqVar2.l(jaqVar2.f, "failed to reconnect device,bluetooth unavailiable=" + vpa.m, com.lifesense.plugin.ble.b.a.a.Reconnect_Message, null, false);
                jaqVar2.m(b5qVarL);
                return;
            }
            if (!super.W0(5, 3)) {
                jaqVar2.m(jaqVar2.j(jaqVar2.f, "resume scanning=" + jaqVar2.E + " ;lastCacheTime:" + jaqVar2.u1() + "; from[" + jaqVar2.f + "]", com.lifesense.plugin.ble.b.a.a.Cancel_Reconnect, null, true));
                jaqVar2.p3(LSDisconnectStatus.Request);
                jaqVar2.o1();
                jaqVar2.y1().c(jaqVar2.i, jaqVar2);
                return;
            }
            jaqVar2.G0();
            jaqVar2.E++;
            String str = "reconnect syncing device[" + jaqVar2.f + "]; count=" + jaqVar2.E;
            m5q.c(jaqVar2, str, 1);
            x5q.a().d(jaqVar2.f, com.lifesense.plugin.ble.b.a.a.Reconnect_Message, true, str, null);
            Queue queueB = r5q.b(jaqVar2.i);
            BluetoothDevice bluetoothDeviceN = p6q.p().n(jaqVar2.f);
            if (bluetoothDeviceN != null) {
                jaqVar2.f(bluetoothDeviceN, queueB, jaqVar2.Y, jaqVar2.x);
            } else {
                jaqVar2.a(jaqVar2.f, queueB, com.lifesense.plugin.ble.device.a.c.SYNCING);
            }
        } catch (Exception unused3) {
            x5q.a().d(jaqVar.f, com.lifesense.plugin.ble.b.a.a.Warning_Message, false, "failed to reconnect device,has exception...", null);
        }
    }

    public boolean G2(int i) {
        return k0(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.aiunit.vision.a9q, com.oplus.aiunit.vision.n3q] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.lifesense.plugin.ble.data.LSConnectState] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.oplus.aiunit.vision.a9q, com.oplus.aiunit.vision.n3q, com.oplus.aiunit.vision.u9q] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.oplus.aiunit.vision.z9q
    public void H() throws Throwable {
        ?? r02;
        b5q b5qVarL;
        jaq jaqVar;
        try {
            r02 = LSConnectState.ConnectSuccess;
            if (r02 == this.h) {
                try {
                    b5qVarL = i(this.f, "no permission to cancel device connection,state=" + this.h, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true);
                    jaqVar = this;
                    jaqVar.m(b5qVarL);
                    return;
                } catch (Exception unused) {
                    r02 = this;
                    r02.m(r02.i(r02.f, "faield to handle connection time out,has exception...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
                }
            }
            try {
                r02 = this;
                if (!p6q.p().M()) {
                    b5qVarL = r02.l(r02.f, "unhandle connection request,bluetooth status error..", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false);
                    jaqVar = r02;
                    jaqVar.m(b5qVarL);
                    return;
                }
                r02.r1();
                r02.I0();
                r02.x = com.lifesense.plugin.ble.device.a.c.FREE;
                try {
                    r02.I = false;
                    Thread.sleep(5000L);
                    if (r02.G == null || r02.I) {
                        return;
                    }
                    int i = r02.E;
                    r02.E = i + (i * 2);
                    r02.F.post(r02.O);
                } catch (InterruptedException unused2) {
                    x5q.a().d(r02.f, com.lifesense.plugin.ble.b.a.a.Warning_Message, false, "failed to reconnect device,has excception when thread sleep...", null);
                    if (r02.G == null || r02.I) {
                        return;
                    }
                    r02.F.postDelayed(r02.O, 5000L);
                }
            } catch (Exception unused3) {
                r02.m(r02.i(r02.f, "faield to handle connection time out,has exception...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            }
        } catch (Exception unused4) {
            r02 = this;
        }
    }

    public void J3() {
        m(j(this.f, "notify next task from plugin.", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        J();
    }

    public final void Z(com.lifesense.plugin.ble.a.a.o oVar, UUID uuid, UUID uuid2) throws Throwable {
        if (uuid2 != null && uuid2.equals(p9q.N)) {
            B2(true, 0);
            J();
        } else {
            if (!this.b0) {
                m2(z1());
                return;
            }
            com.lifesense.plugin.ble.device.proto.a aVar = com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS;
            this.y = aVar;
            m2(aVar);
        }
    }

    public void a(cgd cgdVar) {
        if (LSUpgradeState.Upgrading == this.c0 && this.d0 != null) {
            m(j(this.f, "no permission to read device's voltage,status error >> " + this.c0, com.lifesense.plugin.ble.b.a.a.Read_Character, null, false));
            new b2(null);
            throw null;
        }
        if (h() != LSConnectState.ConnectSuccess && this.y != com.lifesense.plugin.ble.device.proto.a.WAITING_TO_RECEIVE_DATA) {
            m(j(this.f, "failed to read device voltage,status error >> " + h() + " ;flow >> " + this.y, com.lifesense.plugin.ble.b.a.a.Read_Character, null, false));
            new b2(null);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("FCC8");
        if (super.U(arrayList)) {
            return;
        }
        m(j(this.f, "failed to read device voltage,unsupported...." + this.e.d(), com.lifesense.plugin.ble.b.a.a.Read_Character, null, false));
        new b2(null);
        throw null;
    }

    public void a3(int i) {
        t1().i(this.f, i);
    }

    @Override // com.oplus.aiunit.vision.saq
    public void b() throws Throwable {
        super.o1();
        super.q1();
        p3(LSDisconnectStatus.Request);
        this.e0 = ATRHeartRateSyncState.Unknown;
        this.g0 = new ConcurrentSkipListMap();
    }

    public final void b3(LSConnectState lSConnectState) {
        com.lifesense.plugin.ble.device.proto.a aVar;
        P0(lSConnectState);
        LSConnectState lSConnectState2 = LSConnectState.ConnectFailure;
        if (lSConnectState2 == lSConnectState || LSConnectState.Disconnect == lSConnectState) {
            if (y1() != null) {
                y1().m(this.f, CallerServiceState.UNAVAILABLE);
            }
            if (this.x == com.lifesense.plugin.ble.device.a.c.SYNCING && ((aVar = this.y) == com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS || aVar == com.lifesense.plugin.ble.device.proto.a.CONNECT_DEVICE)) {
                return;
            } else {
                B2(false, LSErrorCode.AbnormalDisconnect.getCode());
            }
        }
        if ((LSConnectState.ConnectSuccess == lSConnectState || LSConnectState.Disconnect == lSConnectState || lSConnectState2 == lSConnectState || LSConnectState.Connecting == lSConnectState) && y1() != null) {
            y1().k(x1(), lSConnectState, this);
        }
    }

    @Override // com.oplus.aiunit.vision.b6q
    public void c(g5q g5qVar) throws Throwable {
        if (g5qVar == null) {
            return;
        }
        m(k("push message notify >>" + g5qVar.toString(), 3));
        if (LSConnectState.ConnectSuccess != this.h) {
            t1().j(this.f, g5qVar.h(), LSErrorCode.DeviceNotConnected.getCode());
            return;
        }
        int iH = g5qVar.h();
        if (g5qVar.a() == null) {
            if (this.c0 != LSUpgradeState.Upgrading) {
                v3(g5qVar);
                return;
            }
            m(j(this.f, "no permission to push setting =" + g5qVar.h() + "; updating.", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            t1().j(this.f, g5qVar.h(), LSErrorCode.FileUpdating.getCode());
            return;
        }
        if (g5qVar.h() == 65535) {
            z2(g5qVar.a(), iH);
            return;
        }
        if (g5qVar.h() == 249) {
            this.j0 = g5qVar.a();
            v3(g5qVar);
        } else if (g5qVar.h() == 65534) {
            u3(WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
        } else {
            t1().h(this, this.f, LSUpgradeState.UpgradeFailure.getValue(), LSErrorCode.DeviceUnsupported.getCode());
        }
    }

    public final void c3(s3q s3qVar, boolean z, int i) {
        if (t1() == null) {
            return;
        }
        m(j(this.f, "callback message push resp=[3]; status=" + z + "; errorCode=" + i, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        e5q e5qVarT1 = t1();
        String str = this.f;
        if (z) {
            e5qVarT1.q(str, 3);
        } else {
            e5qVarT1.j(str, 3, i);
        }
    }

    public final void d3(g5q g5qVar) {
        F2(this.T.o(UserGoalInfo.STEPS_GOAL_DEFAULT, g5qVar.g(), this.C), false, 106, com.lifesense.plugin.ble.a.a.u.RESPONSE_PUSH_COMMAND);
    }

    @SuppressLint({"InlinedApi"})
    public final void e3(q8q q8qVar) throws NumberFormatException {
        String strA = q8qVar.a();
        String strF = q8qVar.f();
        if (com.lifesense.plugin.ble.device.proto.A5.parser.a.G(strA) == 255) {
            m(j(this.f, "failed to parse data package command,has exception..." + q8qVar.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            return;
        }
        int i = Integer.parseInt(strA, 16);
        this.U = q8qVar;
        this.C = q8qVar.u();
        if (80 == i) {
            q4 userInfo = this.i.getUserInfo();
            if (userInfo == null) {
                userInfo = x6q.c();
            } else {
                m(j(this.f, "syncing,update user info=" + userInfo.a(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            }
            F2(this.T.o(strF, x6q.e(userInfo), this.C), false, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_A5_DATA_CONFIRM);
            LSConnectState lSConnectState = this.h;
            LSConnectState lSConnectState2 = LSConnectState.ConnectSuccess;
            if (lSConnectState != lSConnectState2) {
                b3(lSConnectState2);
                return;
            }
            return;
        }
        if (225 == i) {
            o2(q8qVar);
            return;
        }
        if (26 != i) {
            F2(this.T.o(strF, x6q.f("01", strA), this.C), false, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_A5_DATA_CONFIRM);
            return;
        }
        p2 p2VarA = o2.a(q8qVar.v(), this.f);
        if (p2VarA == null || !(p2VarA instanceof u4)) {
            F2(this.T.o(strF, x6q.f("01", strA), this.C), false, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_A5_DATA_CONFIRM);
        } else {
            F2(this.T.o(strF, ((u4) p2VarA).l(true), this.C), false, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_A5_DATA_CONFIRM);
        }
    }

    @Override // com.oplus.aiunit.vision.saq
    public void f(BluetoothDevice bluetoothDevice, Queue queue, boolean z, com.lifesense.plugin.ble.device.a.c cVar) {
        if (com.lifesense.plugin.ble.device.a.c.FREE != this.x) {
            m(j(this.i.getMacAddress(), "failed to send connect device request,status error=" + this.x, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            return;
        }
        if (bluetoothDevice == null || bluetoothDevice.getAddress() == null || queue == null) {
            m(j(this.i.getMacAddress(), "failed to send connect device request with BluetoothDevice=" + bluetoothDevice, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            return;
        }
        r3q.o().q(bluetoothDevice.getAddress(), this.F);
        this.e0 = ATRHeartRateSyncState.Unknown;
        this.b0 = false;
        this.D = ATGattServiceType.All;
        this.T = new com.lifesense.plugin.ble.device.proto.A5.parser.a(bluetoothDevice.getAddress(), this.l0);
        this.Y = z;
        this.C = null;
        this.w = false;
        this.W = LSProtocolType.valueOf(this.i.getProtocolType());
        this.X = false;
        this.V = false;
        this.c0 = LSUpgradeState.Unknown;
        this.d0 = null;
        this.g0 = new ConcurrentSkipListMap();
        LSProtocolType lSProtocolType = LSProtocolType.WechatCallAT;
        LSProtocolType lSProtocolType2 = this.W;
        if ((lSProtocolType == lSProtocolType2 || LSProtocolType.WechatActivityTracker == lSProtocolType2) && z) {
            this.D = ATGattServiceType.AncsService;
        }
        b3(LSConnectState.Connecting);
        o8q.t().H(bluetoothDevice.getAddress());
        super.U0(bluetoothDevice.getAddress(), queue, this.k0, cVar);
    }

    public final void i3(byte[] bArr, UUID uuid) throws Throwable {
        u4q u4qVar = new u4q(bArr, true);
        String strR = s3q.r(true, u4qVar.x(), u4qVar.q() & 127);
        s3q s3qVar = (s3q) this.g0.get(strR);
        if (u4qVar.B()) {
            if (s3qVar == null) {
                c3(null, true, 0);
                return;
            }
            t1().n(this.f, u4qVar, s3qVar);
            if (u4qVar.y() == 2) {
                m(j(this.g, "failed to download image info,unsupported=" + u4qVar.A(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                this.g0.remove(strR);
                c3(s3qVar, true, LSErrorCode.DeviceUnsupported.getCode());
                return;
            }
            byte[] bArrZ = s3qVar.z(u4qVar);
            if (bArrZ != null) {
                List listU = new c6q(bArrZ).u(this.h0);
                if (listU != null) {
                    Iterator it = listU.iterator();
                    while (it.hasNext()) {
                        C2((byte[]) it.next());
                    }
                }
                this.g0.remove(strR);
                return;
            }
            m(j(this.g, "failed to download image info,no data" + u4qVar.A(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            this.g0.remove(strR);
            c3(s3qVar, true, 0);
        }
    }

    public void j3(byte[] bArr, UUID uuid, int i) throws Throwable {
        b1(bArr, p9q.I, uuid, 1 != i ? 2 : 1, 0, com.lifesense.plugin.ble.a.a.u.UNKNOWN);
        J();
    }

    public void l2(LSUpgradeState lSUpgradeState, int i) {
        if (LSUpgradeState.UpgradeSuccess != lSUpgradeState) {
            if (LSUpgradeState.UpgradeFailure == lSUpgradeState) {
                this.c0 = LSUpgradeState.Unknown;
                this.i0 = null;
            }
            t1().h(this, this.f, lSUpgradeState.getValue(), i);
            return;
        }
        if (this.j0 == null) {
            this.c0 = LSUpgradeState.Unknown;
            this.i0 = null;
            t1().h(this, this.f, lSUpgradeState.getValue(), i);
            return;
        }
        t2 t2Var = new t2(ATDialSyncStatus.Sent.getValue());
        byte[] bArrO = this.T.o(UserGoalInfo.STEPS_GOAL_DEFAULT, t2Var.a(), this.C);
        com.lifesense.plugin.ble.a.a.u uVar = com.lifesense.plugin.ble.a.a.u.RESPONSE_PUSH_COMMAND;
        m(j(this.f, "sync dial file status,cmd=" + o3q.y(t2Var.a()), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        F2(bArrO, false, t2Var.getCmd(), uVar);
    }

    public final void n2(s3q s3qVar, boolean z, int i) {
        if (t1() == null) {
            return;
        }
        int i2 = (s3qVar == null || s3qVar.K() != LSAppCategory.IncomingCall.getValue()) ? 3 : 2;
        m(j(this.f, "callback message push resp=[" + i2 + "]; status=" + z + "; errorCode=" + i, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        e5q e5qVarT1 = t1();
        if (z) {
            e5qVarT1.q(this.f, i2);
        } else {
            e5qVarT1.j(this.f, i2, i);
        }
    }

    public final void o2(q8q q8qVar) {
        String strQ = q8qVar.q();
        if ("AA01".equalsIgnoreCase(q8qVar.u())) {
            strQ = new String(q8qVar.q().substring(4));
        }
        c3 c3Var = (c3) o2.a(o3q.s(strQ), this.f);
        this.f0 = c3Var;
        if (c3Var == null) {
            m(j(this.f, "failed to parse sports mode,has exception...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            return;
        }
        String strF = q8qVar.f();
        int iL = this.f0.l();
        String str = this.f;
        com.lifesense.plugin.ble.b.a.a aVar = com.lifesense.plugin.ble.b.a.a.Warning_Message;
        if (iL == 1) {
            m(j(str, "waiting for gps state and positioning confirm......", aVar, null, false));
            return;
        }
        m(j(str, "response sport status notify...", aVar, null, false));
        F2(this.T.o(strF, x6q.d(this.f0, null), this.C), false, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_A5_DATA_CONFIRM);
    }

    public final void o3(com.lifesense.plugin.ble.a.a.o oVar, UUID uuid, UUID uuid2) throws Throwable {
        if (uuid2 != null && uuid2.equals(p9q.N)) {
            B2(true, 0);
            J();
            return;
        }
        if (LSUpgradeState.Upgrading != this.c0 || this.d0 == null) {
            this.w = true;
            if (this.S && this.y == com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS) {
                com.lifesense.plugin.ble.device.proto.a aVarZ1 = z1();
                this.y = aVarZ1;
                if (aVarZ1 == com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE || aVarZ1 == com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE_FOR_WECHAT) {
                    m2(aVarZ1);
                    return;
                }
                return;
            }
            return;
        }
        m(j(this.f, "send upgrade notification from sync worker..." + this.i0, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
        if (this.i0 == null) {
            t3q t3qVar = new t3q(this, this.f, this.d0);
            this.i0 = t3qVar;
            t3qVar.o();
        }
    }

    public final void q3(g5q g5qVar) {
        F2(this.T.o(UserGoalInfo.STEPS_GOAL_DEFAULT, g5qVar.g(), this.C), false, g5qVar.h(), com.lifesense.plugin.ble.a.a.u.RESPONSE_PUSH_COMMAND);
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void r(Message message) throws Throwable {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        int i = message.arg1;
        if (3 == i) {
            this.a0 = new b2((byte[]) obj);
        } else if (5 != i && 1 == i) {
            r3((q8q) obj);
        }
    }

    public final void r3(q8q q8qVar) throws Throwable {
        int iC;
        q2 q2Var;
        LSDeviceInfo lSDeviceInfo;
        if (q8qVar == null) {
            m(j(this.f, "failed to call back data package,is null...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            return;
        }
        int iG = com.lifesense.plugin.ble.device.proto.A5.parser.a.G(q8qVar.a());
        if (iG == 255) {
            m(j(this.f, "failed to call back data package,has exception...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            return;
        }
        boolean zEqualsIgnoreCase = "AA01".equalsIgnoreCase(q8qVar.u());
        String strQ = q8qVar.q();
        if (zEqualsIgnoreCase) {
            strQ = strQ.substring(4);
        }
        if (80 == iG && (q2Var = (q2) o2.a(o3q.s(strQ), this.f)) != null && (lSDeviceInfo = this.i) != null) {
            lSDeviceInfo.setModelNumber(q2Var.l());
        }
        boolean z = false;
        if (194 == iG) {
            byte[] bArrS = o3q.s(strQ);
            if (bArrS == null || bArrS.length < 3) {
                iC = 0;
            } else {
                iC = o3q.c(bArrS[2]);
                if (bArrS[2] == 1) {
                    z = true;
                }
            }
            e5q e5qVarT1 = t1();
            String str = this.f;
            if (z) {
                e5qVarT1.q(str, 180);
                return;
            } else {
                e5qVarT1.j(str, 180, iC);
                return;
            }
        }
        if (iG == 249) {
            if (((s2) o2.a(o3q.s(strQ), this.f)).l()) {
                z2(this.j0, iG);
                return;
            } else {
                t1().h(this, this.f, LSUpgradeState.UpgradeFailure.getValue(), LSErrorCode.DeviceUnsupported.getCode());
                return;
            }
        }
        if (iG != 185) {
            if (y1() != null) {
                y1().d(this.i, strQ, iG);
                return;
            }
            return;
        }
        if (this.c0 != LSUpgradeState.Upgrading) {
            y1().d(this.i, strQ, iG);
            return;
        }
        v2 v2Var = (v2) o2.a(o3q.s(strQ), this.f);
        m(j(this.f, "onDialSyncStatusChanged = " + v2Var.l(), com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
        t1().h(this, this.f, v2Var.l().getValue(), 0);
        ATDialSyncStatus aTDialSyncStatusL = v2Var.l();
        ATDialSyncStatus aTDialSyncStatus = ATDialSyncStatus.VerifyFailure;
        if (aTDialSyncStatusL == aTDialSyncStatus || v2Var.l() == ATDialSyncStatus.InstallFailure) {
            this.i0.b();
        }
        if (v2Var.l() == ATDialSyncStatus.InstallSuccess || v2Var.l() == ATDialSyncStatus.InstallFailure || v2Var.l() == ATDialSyncStatus.CancelConfirm || v2Var.l() == aTDialSyncStatus) {
            this.c0 = LSUpgradeState.Unknown;
            this.i0 = null;
        }
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void t(daq daqVar) {
        m(l(this.f, "failed to read character,times out....", com.lifesense.plugin.ble.b.a.a.Read_Character, null, false));
        if (p6q.p().M()) {
            J();
        } else {
            m(l(this.f, "unhandle read character request,bluetooth status error..", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
        }
    }

    public final void u3(int i) {
        t1().h(this, this.f, LSUpgradeState.UpgradeFailure.getValue(), LSErrorCode.UserCancel.getCode());
        t3q t3qVar = this.i0;
        if (t3qVar != null) {
            t3qVar.b();
        }
        this.c0 = LSUpgradeState.Unknown;
        this.i0 = null;
        t1().q(this.f, i);
    }

    @Override // com.oplus.aiunit.vision.z9q
    public boolean v(UUID uuid, int i, byte[] bArr) {
        t3q t3qVar;
        if (this.c0 != LSUpgradeState.Upgrading || (t3qVar = this.i0) == null) {
            return true;
        }
        return t3qVar.C(uuid, i, bArr);
    }

    public final synchronized void v3(g5q g5qVar) throws Throwable {
        jaq jaqVar;
        try {
            try {
                int iH = g5qVar.h();
                if (3 != iH) {
                    jaqVar = this;
                    if (2 == iH) {
                        if (!jaqVar.V) {
                            jaqVar.m(jaqVar.j(jaqVar.f, "no permission to send call message to device,characteristic no enable...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                            return;
                        } else {
                            s3q s3qVarI = g5qVar.i();
                            if (!jaqVar.g0.containsKey(s3qVarI.N())) {
                                jaqVar.g0.put(s3qVarI.N(), s3qVarI);
                            }
                            jaqVar.A2(s3qVarI.I(), s3qVarI.E());
                        }
                    } else if (105 == iH) {
                        jaqVar.q3(g5qVar);
                    } else if (106 == iH) {
                        jaqVar.d3(g5qVar);
                    } else {
                        jaqVar.F2(jaqVar.T.o(UserGoalInfo.STEPS_GOAL_DEFAULT, g5qVar.g(), jaqVar.C), false, iH, com.lifesense.plugin.ble.a.a.u.RESPONSE_PUSH_COMMAND);
                    }
                } else {
                    if (!this.V) {
                        m(j(this.f, "no permission to send ancs message,characteristic no enable...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                        t1().n(this.f, null, g5qVar.i());
                        n2(null, false, LSErrorCode.ParameterError.getCode());
                        return;
                    }
                    jaqVar = this;
                    if (g5qVar.i() == null) {
                        jaqVar.m(jaqVar.j(jaqVar.f, "failed to send ancs message,no data...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                        jaqVar.t1().n(jaqVar.f, null, g5qVar.i());
                        jaqVar.n2(null, false, LSErrorCode.ParameterError.getCode());
                        return;
                    }
                    s3q s3qVarI2 = g5qVar.i();
                    if (!jaqVar.g0.containsKey(s3qVarI2.N())) {
                        jaqVar.g0.put(s3qVarI2.N(), s3qVarI2);
                    }
                    s3qVarI2.D();
                    jaqVar.m(jaqVar.l(jaqVar.f, "push text message,msgId=" + s3qVarI2.H() + "; msgType=" + LSAppCategory.getMessageID(s3qVarI2.K()) + "; title=" + s3qVarI2.I() + "", com.lifesense.plugin.ble.b.a.a.Push_Message, null, true));
                    List listT = new c6q(s3qVarI2.M()).t(jaqVar.h0);
                    if (listT != null) {
                        Iterator it = listT.iterator();
                        while (it.hasNext()) {
                            jaqVar.F2((byte[]) it.next(), true, iH, com.lifesense.plugin.ble.a.a.u.RESPONSE_CALL_MESSAGE);
                        }
                    } else {
                        jaqVar.t1().n(jaqVar.f, null, s3qVarI2);
                        jaqVar.g0.remove(s3qVarI2.N());
                        jaqVar.n2(s3qVarI2, false, LSErrorCode.ParameterError.getCode());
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

    public void w0() {
        m(l(this.f, "reset device's reconnect count:" + this.E + "; time=" + v1(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        this.E = 2;
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void x(daq daqVar) {
        if (daqVar == null || daqVar.h() != com.lifesense.plugin.ble.a.a.o.EnableCharacteristic || daqVar.m() == null || !p9q.N.equals(daqVar.m())) {
            return;
        }
        m(l(this.g, "failed to sync heart rate,timeout", com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
        B2(false, LSErrorCode.ScanTimeout.getCode());
        J();
    }

    public void z2(File file, int i) throws Throwable {
        if (!n6q.o().w(this.f, file, null)) {
            t1().h(this, this.f, LSUpgradeState.UpgradeFailure.getValue(), LSErrorCode.FileFormatError.getCode());
            return;
        }
        m(l(this.f, "enable upgrade service from sync worker,cmd=" + String.format("%X", Integer.valueOf(i)), com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
        this.d0 = file;
        this.c0 = LSUpgradeState.Upgrading;
        ArrayList arrayList = new ArrayList();
        arrayList.add("A701");
        super.e0(arrayList, this.e.h());
    }

    @Override // com.oplus.aiunit.vision.saq
    public void a(String str, Queue queue, com.lifesense.plugin.ble.device.a.c cVar) {
        if (com.lifesense.plugin.ble.device.a.c.FREE != this.x) {
            m(j(this.i.getMacAddress(), "failed to send connect device request,status error=" + this.x, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            return;
        }
        if (!BluetoothAdapter.checkBluetoothAddress(str) || queue == null) {
            m(j(this.i.getMacAddress(), "failed to send connect device request with address=" + str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, false));
            return;
        }
        r3q.o().q(str, this.F);
        this.T = new com.lifesense.plugin.ble.device.proto.A5.parser.a(str, this.l0);
        this.e0 = ATRHeartRateSyncState.Unknown;
        this.b0 = false;
        this.C = null;
        this.w = false;
        this.X = false;
        this.V = false;
        this.W = LSProtocolType.valueOf(this.i.getProtocolType());
        this.c0 = LSUpgradeState.Unknown;
        this.d0 = null;
        this.g0 = new ConcurrentSkipListMap();
        b3(LSConnectState.Connecting);
        o8q.t().H(str);
        super.U0(str, queue, this.k0, cVar);
    }

    public void b(cgd cgdVar) {
        if (LSUpgradeState.Upgrading == this.c0 && this.d0 != null) {
            m(j(this.f, "no permission to read device's image info,status error >> " + this.c0, com.lifesense.plugin.ble.b.a.a.Read_Character, null, false));
            new n3(null);
            throw null;
        }
        if (h() != LSConnectState.ConnectSuccess && this.y != com.lifesense.plugin.ble.device.proto.a.WAITING_TO_RECEIVE_DATA) {
            m(j(this.f, "failed to read device voltage,status error >> " + h() + " ;flow >> " + this.y, com.lifesense.plugin.ble.b.a.a.Read_Character, null, false));
            new n3(null);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("FCCB");
        if (super.U(arrayList)) {
            return;
        }
        m(j(this.f, "failed to read device image info,unsupported...." + this.e.d(), com.lifesense.plugin.ble.b.a.a.Read_Character, null, false));
        new n3(null);
        throw null;
    }
}
