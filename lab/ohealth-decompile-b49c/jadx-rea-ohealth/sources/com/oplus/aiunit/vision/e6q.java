package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Message;
import com.lifesense.plugin.ble.data.LSDisconnectStatus;
import com.lifesense.plugin.ble.data.LSErrorCode;
import com.lifesense.plugin.ble.data.LSProtocolType;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.UUID;

@SuppressLint({"InlinedApi"})
/* loaded from: classes7.dex */
public class e6q extends u9q {
    public int R;
    public com.lifesense.plugin.ble.device.proto.A5.parser.a S;
    public q8q T;
    public LSProtocolType U;
    public boolean V;
    public boolean W;
    public boolean X;
    public int Y;
    public LSUpgradeState Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public List d0;
    public File e0;
    public x4q f0;
    public v5q g0;
    public boolean h0;
    public boolean i0;
    public j5q j0;
    public int k0;
    public int l0;
    public String m0;
    public int n0;
    public y8q o0;
    public naq p0;
    public Runnable q0;

    public e6q(Context context, String str, Queue queue, File file) {
        super(str);
        this.R = 10;
        this.k0 = 3;
        this.l0 = 0;
        this.o0 = new o6q(this);
        this.p0 = new w6q(this);
        this.q0 = new r8q(this);
        super.O0(context, str, queue);
        this.Z = LSUpgradeState.Unknown;
        this.E = 0;
        this.z = null;
        this.A = null;
        this.e0 = file;
    }

    @SuppressLint({"InlinedApi"})
    private synchronized void B2(byte[] bArr, UUID uuid, int i) throws Throwable {
        e6q e6qVar;
        Throwable th;
        LSProtocolType lSProtocolType;
        UUID uuid2;
        UUID uuid3;
        int i2 = 1 != i ? 2 : 1;
        try {
            try {
                lSProtocolType = this.U;
            } catch (Throwable th2) {
                th = th2;
                th = th;
                throw th;
            }
            try {
                if (lSProtocolType == LSProtocolType.A5) {
                    uuid2 = p9q.t;
                    uuid3 = p9q.v;
                } else if (lSProtocolType == LSProtocolType.UpgradeOfApollo) {
                    uuid3 = uuid;
                    uuid2 = p9q.I;
                } else {
                    uuid2 = null;
                    uuid3 = null;
                    b1(bArr, uuid2, uuid3, i2, 0, com.lifesense.plugin.ble.a.a.u.UNKNOWN);
                    J();
                }
                b1(bArr, uuid2, uuid3, i2, 0, com.lifesense.plugin.ble.a.a.u.UNKNOWN);
                J();
            } catch (Throwable th3) {
                th = th3;
                e6qVar = this;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            e6qVar = this;
            th = th;
            throw th;
        }
    }

    private void h2(LSUpgradeState lSUpgradeState, int i) {
        e6q e6qVar;
        LSUpgradeState lSUpgradeState2 = LSUpgradeState.UpgradeFailure;
        if (lSUpgradeState2 == this.Z) {
            return;
        }
        if (lSUpgradeState2 == lSUpgradeState) {
            e6qVar = this;
            e6qVar.m(e6qVar.j(this.g, "failed to upgrade device,progress =" + this.M + ",offset=" + this.n0, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, false));
        } else {
            e6qVar = this;
        }
        e6qVar.Z = lSUpgradeState;
        if (e6qVar.y1() != null) {
            e6qVar.y1().h(e6qVar, e6qVar.g, lSUpgradeState.getValue(), i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3() {
        this.F.removeCallbacks(this.O);
        if (i3()) {
            this.F.postDelayed(this.O, 5000L);
            return;
        }
        m(j(this.g, I(), com.lifesense.plugin.ble.b.a.a.Abnormal_Disconnect, null, true));
        if (LSUpgradeState.UpgradeSuccess == this.Z) {
            this.x = com.lifesense.plugin.ble.device.a.c.FREE;
            return;
        }
        int code = LSErrorCode.AbnormalDisconnect.getCode();
        if (!p6q.p().M()) {
            code = LSErrorCode.BluetoothUnavailable.getCode();
            o1();
        }
        h2(LSUpgradeState.UpgradeFailure, code);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"InlinedApi"})
    public synchronized void s2(byte[] bArr, UUID uuid, int i) throws Throwable {
        e6q e6qVar;
        Throwable th;
        LSProtocolType lSProtocolType;
        UUID uuid2;
        UUID uuid3;
        int i2 = 1 != i ? 2 : 1;
        try {
            try {
                lSProtocolType = this.U;
            } catch (Throwable th2) {
                th = th2;
                th = th;
                throw th;
            }
            try {
                if (lSProtocolType == LSProtocolType.A5) {
                    uuid2 = p9q.t;
                    uuid3 = p9q.v;
                } else if (lSProtocolType == LSProtocolType.UpgradeOfApollo) {
                    uuid3 = uuid;
                    uuid2 = p9q.I;
                } else {
                    uuid2 = null;
                    uuid3 = null;
                    V0(bArr, uuid2, uuid3, i2, 0, com.lifesense.plugin.ble.a.a.u.UNKNOWN);
                    J();
                }
                V0(bArr, uuid2, uuid3, i2, 0, com.lifesense.plugin.ble.a.a.u.UNKNOWN);
                J();
            } catch (Throwable th3) {
                th = th3;
                e6qVar = this;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            e6qVar = this;
            th = th;
            throw th;
        }
    }

    private void x2(int i) {
        int i2 = this.M;
        if (i2 == i || i2 >= i) {
            return;
        }
        this.M = i;
        Message messageObtainMessage = this.F.obtainMessage();
        messageObtainMessage.arg1 = 3;
        messageObtainMessage.arg2 = this.M;
        this.F.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void A(daq daqVar) {
    }

    @Override // com.oplus.aiunit.vision.u9q, com.oplus.aiunit.vision.z9q
    public void D(daq daqVar) throws Throwable {
        super.D(daqVar);
        I0();
        if (p6q.p().M()) {
            r1();
            k3();
            return;
        }
        m(j(this.g, "#onWriteCharacteristicTimeout,upgrade failure=" + this.f, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
        h2(LSUpgradeState.UpgradeFailure, LSErrorCode.BluetoothUnavailable.getCode());
        G2(LSDisconnectStatus.Cancel);
    }

    @Override // com.oplus.aiunit.vision.u9q, com.oplus.aiunit.vision.z9q
    public String E() {
        com.lifesense.plugin.ble.device.proto.a aVar = com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_FILE_HEADER;
        com.lifesense.plugin.ble.device.proto.a aVar2 = this.y;
        if (aVar == aVar2) {
            return "write/header";
        }
        if ((aVar2 == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE || aVar2 == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_BLOCK_CONFIRM_COMMAND) && this.l0 <= 0) {
            return null;
        }
        return I().replace("operating/", "").replace("/command", "").replace("/to/device", "");
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void F(daq daqVar) {
        J();
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void G() {
        if (!p6q.p().M()) {
            m(j(this.g, "no permission to reconnect upgrade device,ble status error...", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            h2(LSUpgradeState.UpgradeFailure, LSErrorCode.BluetoothUnavailable.getCode());
            G2(LSDisconnectStatus.Cancel);
            return;
        }
        if (LSUpgradeState.Connect != this.Z) {
            m(j(this.g, "failed to reconnect upgrading device,status error=" + this.Z, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            h2(LSUpgradeState.UpgradeFailure, LSErrorCode.AbnormalDisconnect.getCode());
            G2(LSDisconnectStatus.Cancel);
            return;
        }
        G0();
        this.E++;
        m(j(this.g, "reconnect upgrade device[" + this.f + "]; count=" + this.E, com.lifesense.plugin.ble.b.a.a.Reconnect_Message, null, true));
        this.x = com.lifesense.plugin.ble.device.a.c.FREE;
        super.U0(this.g, r5q.d(), this.p0, com.lifesense.plugin.ble.device.a.c.UPGRADING);
    }

    @SuppressLint({"NewApi"})
    public final synchronized void G2(LSDisconnectStatus lSDisconnectStatus) {
        super.J0();
        super.I0();
        this.E = 0;
        if (LSDisconnectStatus.Request != lSDisconnectStatus) {
            Q0(lSDisconnectStatus);
        }
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void H() throws Throwable {
        I0();
        if (p6q.p().M()) {
            r1();
            k3();
        } else {
            m(j(this.g, "connect timeout,failed to upgrade device,ble status error...", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            h2(LSUpgradeState.UpgradeFailure, LSErrorCode.BluetoothUnavailable.getCode());
            G2(LSDisconnectStatus.Cancel);
        }
    }

    public final void L1() throws Throwable {
        com.lifesense.plugin.ble.device.proto.a aVarZ1 = z1();
        com.lifesense.plugin.ble.device.proto.a aVar = com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_MODE_TO_DEVICE;
        if (aVarZ1 == aVar) {
            this.W = true;
            this.V = true;
            i2(aVarZ1);
            return;
        }
        if (aVarZ1 != com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS) {
            m(j(this.g, "failed to enable upgrade service,work flow error >> " + aVarZ1, com.lifesense.plugin.ble.b.a.a.Program_Exception, null, true));
            G2(LSDisconnectStatus.Cancel);
            return;
        }
        com.lifesense.plugin.ble.device.proto.a aVarZ12 = z1();
        if (aVarZ12 == com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE_FOR_WECHAT) {
            aVarZ12 = z1();
        }
        if (aVarZ12 == aVar) {
            this.W = true;
            this.V = true;
            i2(aVarZ12);
        }
    }

    public final void N1() throws Throwable {
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add("A501");
        arrayList.add("A503");
        V(arrayList, this.e.f());
    }

    public final void Q2(UUID uuid, UUID uuid2, byte[] bArr) throws Throwable {
        int iA;
        String strA = o3q.A(bArr);
        String strK = d5q.k(uuid2);
        byte[] bArrE = v5q.e(bArr);
        if (bArrE[0] == 16) {
            byte b = bArrE[1];
            if (b == 2) {
                p2(bArrE);
                return;
            }
            if (b == 3) {
                if (bArrE.length >= 9) {
                    byte[] bArr2 = new byte[2];
                    System.arraycopy(bArrE, bArrE.length - 2, bArr2, 0, 2);
                    iA = o3q.e(ByteBuffer.wrap(bArr2).order(ByteOrder.BIG_ENDIAN).getShort()) / 100;
                } else {
                    x4q x4qVar = this.f0;
                    v5q v5qVar = this.g0;
                    iA = o5q.a(100, (int) (Math.max(x4qVar.a(v5qVar.c, v5qVar.d, v5qVar.e), 0.01f) * 100.0f));
                }
                x2(iA);
                q2(bArrE, strA, strK);
                return;
            }
            if (b == 4) {
                if (bArrE[2] != 0) {
                    h2(LSUpgradeState.UpgradeFailure, LSErrorCode.FileVerificationFailed.getCode());
                    G2(LSDisconnectStatus.Cancel);
                    return;
                }
                this.X = true;
                com.lifesense.plugin.ble.device.proto.a aVar = this.y;
                if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DOWNLOAD_COMPLETE_COMMAND) {
                    i2(aVar);
                }
                x2(100);
                return;
            }
            if (b == 5) {
                this.X = true;
                com.lifesense.plugin.ble.device.proto.a aVar2 = this.y;
                if (aVar2 == com.lifesense.plugin.ble.device.proto.a.WRITE_START_UPGRADING_NOTIFY_COMMAND) {
                    i2(aVar2);
                    return;
                }
                return;
            }
            if (b == 6) {
                this.X = true;
                byte b2 = bArrE[2];
                if (b2 == 0) {
                    this.y = z1();
                    h2(LSUpgradeState.UpgradeSuccess, 0);
                } else if (b2 == 1) {
                    h2(LSUpgradeState.UpgradeFailure, LSErrorCode.LowBattery.getCode());
                    G2(LSDisconnectStatus.Cancel);
                } else {
                    h2(LSUpgradeState.UpgradeFailure, LSErrorCode.Unknown.getCode());
                    G2(LSDisconnectStatus.Cancel);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.u9q, com.oplus.aiunit.vision.saq
    public String a() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.saq
    public void b() throws Throwable {
        e6q e6qVar;
        String str;
        if (LSUpgradeState.UpgradeSuccess != this.Z) {
            int i = vpa.m;
            if (i == 10 || i == 13) {
                h2(LSUpgradeState.UpgradeFailure, LSErrorCode.BluetoothUnavailable.getCode());
                str = "cancel device upgrade process by bluetooth off...";
            } else {
                h2(LSUpgradeState.UpgradeFailure, LSErrorCode.UserCancel.getCode());
                str = "cancel device upgrade process by user...";
            }
            e6qVar = this;
            e6qVar.m(e6qVar.j(this.g, str, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
        } else {
            e6qVar = this;
        }
        e6qVar.o1();
        super.q1();
        e6qVar.G2(LSDisconnectStatus.Request);
    }

    @Override // com.oplus.aiunit.vision.b6q
    public void c(g5q g5qVar) {
    }

    @Override // com.oplus.aiunit.vision.u9q, com.oplus.aiunit.vision.saq
    public LSUpgradeState d() {
        return this.Z;
    }

    @Override // com.oplus.aiunit.vision.saq
    public void f(BluetoothDevice bluetoothDevice, Queue queue, boolean z, com.lifesense.plugin.ble.device.a.c cVar) {
        if (com.lifesense.plugin.ble.device.a.c.FREE != this.x) {
            m(l(this.g, "no permission to connect device again,status error >>" + cVar + "; currentStatus:" + this.x, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            return;
        }
        File file = this.e0;
        if (file == null || !file.exists() || !this.e0.isFile()) {
            m(l(this.g, "failed to upgrade device,file error...", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            h2(LSUpgradeState.UpgradeFailure, LSErrorCode.FileFormatError.getCode());
            G2(LSDisconnectStatus.Cancel);
            return;
        }
        this.f = bluetoothDevice.getAddress();
        this.f0 = new x4q(this.e0, 120, 20);
        m(j(this.f, "upgrade file=" + this.e0.getName() + "; fileSize=" + this.f0.f(), com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
        this.l0 = 0;
        this.x = cVar;
        LSUpgradeState lSUpgradeState = LSUpgradeState.Connect;
        this.Z = lSUpgradeState;
        h2(lSUpgradeState, 0);
        this.S = new com.lifesense.plugin.ble.device.proto.A5.parser.a(this.g, this.o0);
        super.U0(this.f, queue, this.p0, cVar);
    }

    public final void g2(int i) throws Throwable {
        this.f0.c(i);
        x4q x4qVar = this.f0;
        v5q v5qVar = this.g0;
        j5q j5qVarB = x4qVar.b(v5qVar.d, v5qVar.b);
        this.j0 = j5qVarB;
        if (j5qVarB == null || j5qVarB.c()) {
            i2(z1());
            return;
        }
        com.lifesense.plugin.ble.device.proto.a aVar = this.y;
        if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE) {
            i2(aVar);
        }
    }

    public final void i2(com.lifesense.plugin.ble.device.proto.a aVar) throws Throwable {
        if (aVar == null) {
            m(j(this.g, "failed to handle working flow,program exception....", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, false));
            h2(LSUpgradeState.UpgradeFailure, LSErrorCode.Unknown.getCode());
            G2(LSDisconnectStatus.Cancel);
        }
        switch (z8q.a[aVar.ordinal()]) {
            case 1:
                this.V = false;
                this.W = false;
                ArrayList arrayList = new ArrayList();
                arrayList.add("A501");
                e0(arrayList, this.e.f());
                break;
            case 2:
                byte[] bArrI = x6q.i("01", this.m0);
                s2(this.S.x(this.T.f(), bArrI, this.m0), p9q.v, 2);
                break;
            case 3:
                this.h0 = false;
                m(j(this.g, "try to enable upgrade service now.....", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("A701");
                e0(arrayList2, this.e.f());
                break;
            case 4:
                this.c0 = false;
                List listD = v5q.d(this.f0.d());
                this.d0 = listD;
                s2((byte[]) listD.remove(0), p9q.K, 2);
                break;
            case 5:
                m5q.b();
                this.X = false;
                B2(this.j0.b(), p9q.L, 1);
                break;
            case 6:
                m5q.e();
                this.i0 = false;
                this.X = false;
                byte[] bArrG = this.f0.g(this.g0.d, this.j0.b);
                ByteBuffer byteBufferOrder = ByteBuffer.allocate(20).order(ByteOrder.BIG_ENDIAN);
                byteBufferOrder.put((byte) 3);
                byteBufferOrder.put((byte) 1);
                byteBufferOrder.put((byte) 12);
                byteBufferOrder.putInt(this.j0.b);
                byteBufferOrder.put(bArrG);
                byteBufferOrder.putInt(this.g0.d);
                s2(Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position()), p9q.K, 2);
                break;
            case 7:
                m5q.e();
                this.X = false;
                s2(new byte[]{4, 1, 0}, p9q.K, 2);
                break;
            case 8:
                this.X = false;
                s2(new byte[]{5, 1, 0}, p9q.K, 2);
                break;
            case 9:
                this.X = false;
                s2(new byte[]{6, 1, 0}, p9q.K, 2);
                break;
            case 10:
                m5q.c(this, "waiting to receive the measure data ...", 2);
                break;
            default:
                G2(LSDisconnectStatus.Cancel);
                break;
        }
    }

    public final boolean i3() {
        if (!p6q.p().M() || LSUpgradeState.Connect != this.Z) {
            return false;
        }
        m(j(this.f, "reconnect permission:" + q3q.o + "; count=" + q3q.n + "(" + this.E + "); status=" + this.y, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        com.lifesense.plugin.ble.device.proto.a aVar = this.y;
        return !((aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE || aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_BLOCK_CONFIRM_COMMAND) && q3q.o) && this.E <= q3q.n;
    }

    public final void p2(byte[] bArr) throws Throwable {
        byte b = bArr[2];
        if (b != 0) {
            h2(LSUpgradeState.UpgradeFailure, v5q.a(b));
            G2(LSDisconnectStatus.Cancel);
            return;
        }
        this.c0 = true;
        v5q v5qVarB = v5q.b(bArr);
        this.g0 = v5qVarB;
        v5qVarB.b = Math.min(v5qVarB.b, this.R);
        v5q v5qVar = this.g0;
        this.R = v5qVar.b;
        m(j(this.g, v5qVar.c(), com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
        int i = this.g0.a;
        if (i <= 20 || i > 255) {
            g2(20);
        } else {
            if (k0(i + 3)) {
                return;
            }
            g2(20);
        }
    }

    public final void q2(byte[] bArr, String str, String str2) throws Throwable {
        LSUpgradeState lSUpgradeState;
        LSErrorCode lSErrorCode;
        e6q e6qVar;
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 3, bArr2, 0, 4);
        int iC = o3q.C(bArr2);
        this.g0.d = iC;
        this.n0 = iC;
        byte b = bArr[2];
        if (b == 0) {
            if (this.l0 > 0) {
                e6qVar = this;
                e6qVar.m(e6qVar.j(this.g, str, com.lifesense.plugin.ble.b.a.a.Receive_Data, str2, true));
            } else {
                e6qVar = this;
            }
            e6qVar.l0 = 0;
            e6qVar.X = true;
            e6qVar.Y = 0;
            x4q x4qVar = e6qVar.f0;
            v5q v5qVar = e6qVar.g0;
            j5q j5qVarB = x4qVar.b(v5qVar.d, v5qVar.b);
            e6qVar.j0 = j5qVarB;
            com.lifesense.plugin.ble.device.proto.a aVar = e6qVar.y;
            if (aVar != com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE) {
                if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_START_VERIFY_COMMAND) {
                    e6qVar.i2(aVar);
                    return;
                }
                return;
            } else {
                if (j5qVarB != null && !j5qVarB.c()) {
                    e6qVar.i2(e6qVar.y);
                    return;
                }
                e6qVar.m(e6qVar.j(e6qVar.f, "Update Node=" + o3q.y(bArr) + "; offset=" + iC, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
                e6qVar.i2(e6qVar.z1());
                return;
            }
        }
        m(j(this.g, str, com.lifesense.plugin.ble.b.a.a.Receive_Data, str2, true));
        if (b != 1) {
            byte b2 = bArr[2];
            String str3 = this.g;
            com.lifesense.plugin.ble.b.a.a aVar2 = com.lifesense.plugin.ble.b.a.a.Upgrade_Message;
            if (b2 == 2) {
                m(j(str3, "failed to send file block,device flash exception....", aVar2, null, false));
                lSUpgradeState = LSUpgradeState.UpgradeFailure;
                lSErrorCode = LSErrorCode.FlashSaveFailed;
            } else {
                m(j(str3, "failed to send file block,device exception....", aVar2, null, false));
                lSUpgradeState = LSUpgradeState.UpgradeFailure;
                lSErrorCode = LSErrorCode.Unknown;
            }
            h2(lSUpgradeState, lSErrorCode.getCode());
            G2(LSDisconnectStatus.Cancel);
            return;
        }
        int i = this.l0;
        if (i >= this.k0) {
            this.l0 = 0;
            h2(LSUpgradeState.UpgradeFailure, LSErrorCode.ConfirmTimeout.getCode());
            G2(LSDisconnectStatus.Cancel);
            return;
        }
        this.l0 = i + 1;
        this.X = true;
        this.Y = 0;
        x4q x4qVar2 = this.f0;
        v5q v5qVar2 = this.g0;
        j5q j5qVarB2 = x4qVar2.b(v5qVar2.d, v5qVar2.b);
        this.j0 = j5qVarB2;
        if (j5qVarB2 == null) {
            m(j(this.g, "failed to send file block,exception=" + iC, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            this.l0 = 0;
            h2(LSUpgradeState.UpgradeFailure, LSErrorCode.ConfirmTimeout.getCode());
            G2(LSDisconnectStatus.Cancel);
            return;
        }
        String str4 = "resend file block with offset address:[" + Long.toHexString(iC) + "]; count=" + this.l0;
        String str5 = this.g;
        com.lifesense.plugin.ble.b.a.a aVar3 = com.lifesense.plugin.ble.b.a.a.Upgrade_Message;
        m(j(str5, str4, aVar3, null, true));
        if (this.i0 && this.y == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE) {
            j5q j5qVar = this.j0;
            if (j5qVar != null && !j5qVar.c()) {
                i2(this.y);
                return;
            }
            m(j(this.g, "failed to resend file block,program exception....", aVar3, null, false));
            h2(LSUpgradeState.UpgradeFailure, LSErrorCode.Unknown.getCode());
            G2(LSDisconnectStatus.Cancel);
        }
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void r(Message message) {
        e5q e5qVar;
        if (message == null || (e5qVar = this.J) == null || 3 != message.arg1) {
            return;
        }
        e5qVar.i(this.g, message.arg2);
    }

    public final void r2(byte[] bArr, UUID uuid) throws Throwable {
        j5q j5qVar;
        com.lifesense.plugin.ble.device.proto.a aVar = this.y;
        if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_FILE_HEADER) {
            byte[] bArr2 = this.d0.size() > 0 ? (byte[]) this.d0.remove(0) : null;
            if (bArr2 != null && bArr2.length > 0) {
                s2(bArr2, p9q.K, 2);
                return;
            }
            m(j(this.f, "notify next task,state = " + this.c0, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            J();
            com.lifesense.plugin.ble.device.proto.a aVarZ1 = z1();
            this.y = aVarZ1;
            if (aVarZ1 != com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE || !this.c0 || (j5qVar = this.j0) == null || j5qVar.c()) {
                return;
            }
            i2(this.y);
            return;
        }
        com.lifesense.plugin.ble.device.proto.a aVar2 = com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE;
        if (aVar == aVar2) {
            this.Y++;
            j5q j5qVar2 = this.j0;
            if (j5qVar2 == null || j5qVar2.c()) {
                com.lifesense.plugin.ble.device.proto.a aVar3 = com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_BLOCK_CONFIRM_COMMAND;
                this.y = aVar3;
                i2(aVar3);
                return;
            }
            int i = this.Y;
            if (i <= 0 || i % this.R != 0) {
                i2(this.y);
                return;
            }
            com.lifesense.plugin.ble.device.proto.a aVar4 = com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_BLOCK_CONFIRM_COMMAND;
            this.y = aVar4;
            i2(aVar4);
            return;
        }
        if (aVar != com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_BLOCK_CONFIRM_COMMAND) {
            if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_START_VERIFY_COMMAND) {
                com.lifesense.plugin.ble.device.proto.a aVarZ12 = z1();
                this.y = aVarZ12;
                if (this.X && aVarZ12 == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DOWNLOAD_COMPLETE_COMMAND) {
                    i2(aVarZ12);
                    return;
                }
                return;
            }
            if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DOWNLOAD_COMPLETE_COMMAND) {
                com.lifesense.plugin.ble.device.proto.a aVarZ13 = z1();
                this.y = aVarZ13;
                if (this.X && aVarZ13 == com.lifesense.plugin.ble.device.proto.a.WRITE_START_UPGRADING_NOTIFY_COMMAND) {
                    i2(aVarZ13);
                    return;
                }
                return;
            }
            return;
        }
        this.i0 = true;
        this.y = aVar2;
        j5q j5qVar3 = this.j0;
        if (j5qVar3 != null && !j5qVar3.c()) {
            if (this.X) {
                i2(this.y);
                return;
            }
            return;
        }
        if (this.X) {
            com.lifesense.plugin.ble.device.proto.a aVarZ14 = z1();
            this.y = aVarZ14;
            if (aVarZ14 == com.lifesense.plugin.ble.device.proto.a.WRITE_START_VERIFY_COMMAND) {
                i2(aVarZ14);
                return;
            }
            return;
        }
        if (this.Y == 0) {
            this.y = aVar2;
            j5q j5qVar4 = this.j0;
            if (j5qVar4 == null || j5qVar4.c()) {
                return;
            }
            i2(this.y);
        }
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void t(daq daqVar) {
    }

    @Override // com.oplus.aiunit.vision.z9q
    public boolean v(UUID uuid, int i, byte[] bArr) {
        q8q q8qVarP;
        if (q3q.m || uuid == null) {
            return true;
        }
        int iC = (bArr == null || bArr.length < 1) ? 0 : o3q.c(bArr[0]);
        if (p9q.L.equals(uuid) && 1 == i) {
            return q3q.m;
        }
        if (p9q.K.equals(uuid) && 3 == iC) {
            return q3q.m;
        }
        if (!p9q.J.equals(uuid) || (q8qVarP = k3q.p(bArr, null)) == null || q8qVarP.v() == null || 3 != o3q.c(q8qVarP.v()[0])) {
            return true;
        }
        return q3q.m;
    }

    @Override // com.oplus.aiunit.vision.z9q
    public void x(daq daqVar) {
    }

    @Override // com.oplus.aiunit.vision.saq
    public void a(String str, Queue queue, com.lifesense.plugin.ble.device.a.c cVar) {
        if (com.lifesense.plugin.ble.device.a.c.FREE != this.x) {
            m(l(this.g, "no permission to connect again,status error >>" + cVar + "; currentStatus:" + this.x, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            return;
        }
        File file = this.e0;
        if (file == null || !file.exists() || !this.e0.isFile()) {
            m(l(this.g, "failed to upgrade device,file error...", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            h2(LSUpgradeState.UpgradeFailure, LSErrorCode.FileFormatError.getCode());
            G2(LSDisconnectStatus.Cancel);
            return;
        }
        this.f0 = new x4q(this.e0, 120, 20);
        m(j(str, "upgrade file=" + this.e0.getName() + "; fileSize=" + this.f0.f() + ";", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
        this.l0 = 0;
        this.x = cVar;
        LSUpgradeState lSUpgradeState = LSUpgradeState.Connect;
        this.Z = lSUpgradeState;
        h2(lSUpgradeState, 0);
        this.f = str;
        this.S = new com.lifesense.plugin.ble.device.proto.A5.parser.a(this.g, this.o0);
        super.U0(str, queue, this.p0, cVar);
    }

    @Override // com.oplus.aiunit.vision.u9q, com.oplus.aiunit.vision.saq
    public int c() {
        return this.E;
    }
}
