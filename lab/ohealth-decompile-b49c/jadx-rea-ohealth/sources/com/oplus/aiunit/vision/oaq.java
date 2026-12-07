package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothGatt;
import android.os.Message;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSErrorCode;
import com.lifesense.plugin.ble.data.LSProtocolType;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import com.lifesense.plugin.ble.data.other.CallerServiceState;
import com.lifesense.plugin.ble.data.other.TimePeriod;
import com.lifesense.plugin.ble.data.tracker.ATGattServiceType;
import com.lifesense.plugin.ble.data.tracker.setting.ATRHeartRateSyncState;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Queue;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class oaq extends naq {
    public final /* synthetic */ jaq a;

    public oaq(jaq jaqVar) {
        this.a = jaqVar;
    }

    @Override // com.oplus.aiunit.vision.naq
    public void a(BluetoothGatt bluetoothGatt, int i, int i2) throws Throwable {
        if (LSUpgradeState.Upgrading == this.a.c0) {
            if (this.a.i0 != null) {
                this.a.i0.J().a(bluetoothGatt, i, i2);
                return;
            }
            return;
        }
        this.a.h0 = i - 3;
        jaq jaqVar = this.a;
        jaqVar.h0 = jaqVar.h0 > 0 ? this.a.h0 : 20;
        String str = "A5SyncWorker.onMtuChanged:" + i + "(" + this.a.h0 + "); staus=" + i2;
        jaq jaqVar2 = this.a;
        jaqVar2.m(jaqVar2.j(jaqVar2.f, str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        if (this.a.y == com.lifesense.plugin.ble.device.proto.a.RESET_MTU) {
            jaq jaqVar3 = this.a;
            jaqVar3.m2(jaqVar3.z1());
        }
    }

    @Override // com.oplus.aiunit.vision.naq
    public void b(com.lifesense.plugin.ble.a.a.o oVar, boolean z, UUID uuid, UUID uuid2) throws Throwable {
        if (com.lifesense.plugin.ble.a.a.o.DisableDone == oVar) {
            this.a.Z(oVar, uuid, uuid2);
            return;
        }
        if (com.lifesense.plugin.ble.a.a.o.EnableDone == oVar) {
            this.a.o3(oVar, uuid, uuid2);
            return;
        }
        if (com.lifesense.plugin.ble.a.a.o.ReadDone == oVar) {
            this.a.J();
            return;
        }
        if (com.lifesense.plugin.ble.a.a.o.EnableCharacteristic == oVar && uuid != null && uuid.equals(p9q.x)) {
            this.a.V = true;
            if (this.a.S || this.a.D != ATGattServiceType.AncsService) {
                if (this.a.y1() != null) {
                    this.a.y1().m(this.a.f, CallerServiceState.AVAILABLE);
                }
            } else {
                this.a.b3(LSConnectState.ConnectSuccess);
                this.a.y = com.lifesense.plugin.ble.device.proto.a.WAITING_TO_RECEIVE_DATA;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.naq
    public void c(xaq xaqVar) throws Throwable {
        o8q.t().j0(this.a.f);
        this.a.i0 = null;
        jaq.f2(this.a, null);
        this.a.c0 = LSUpgradeState.Unknown;
        this.a.R = n6q.o().n(xaqVar.a());
        if (this.a.R == LSProtocolType.Unknown) {
            String str = "failed to parse protocol,undefined service = " + (xaqVar.a() == null ? AbstractJsonLexerKt.NULL : xaqVar.a().toString());
            jaq jaqVar = this.a;
            jaqVar.m(jaqVar.j(jaqVar.f, str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            this.a.b3(LSConnectState.ConnectSuccess);
            return;
        }
        this.a.i.setProtocolType(this.a.R.toString());
        this.a.T = new com.lifesense.plugin.ble.device.proto.A5.parser.a(this.a.f, this.a.l0);
        LSProtocolType lSProtocolType = LSProtocolType.A5;
        if (lSProtocolType == this.a.R) {
            if (LSProtocolType.WechatCallAT == this.a.W || LSProtocolType.WechatActivityTracker == this.a.W) {
                this.a.D = ATGattServiceType.All;
                m5q.c(this, "Warning,reset enable gatt service type  >>>>" + this.a.D, 3);
            }
            this.a.z = r5q.c(lSProtocolType);
        } else {
            this.a.z = r5q.c(LSProtocolType.WechatActivityTracker);
        }
        m5q.c(this, "Warning,reset the protocol process queue  >>>>", 3);
        Queue queueL = d5q.l(xaqVar.f(), this.a.R);
        this.a.e.b(queueL);
        String str2 = "protocol=" + this.a.R + "; characteristics{" + d5q.t(queueL) + "}; type=" + this.a.D;
        jaq jaqVar2 = this.a;
        jaqVar2.m(jaqVar2.j(jaqVar2.f, str2, com.lifesense.plugin.ble.b.a.a.Data_Parse, null, true));
        if (lbq.s().V(this.a.f)) {
            this.a.m2(this.a.z1());
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("A501");
        arrayList.add("FEC8");
        this.a.V(arrayList, queueL);
    }

    @Override // com.oplus.aiunit.vision.naq
    public void d(String str) {
        this.a.G0();
    }

    @Override // com.oplus.aiunit.vision.naq
    public void e(String str, LSConnectState lSConnectState) throws InterruptedException {
        this.a.b3(lSConnectState);
        if (LSConnectState.Disconnect == lSConnectState) {
            if (this.a.w1() == TimePeriod.PERIOD_MAX) {
                this.a.w0();
            }
            if (LSUpgradeState.Upgrading == this.a.c0) {
                this.a.c0 = LSUpgradeState.Unknown;
                int code = LSErrorCode.AbnormalDisconnect.getCode();
                boolean zM = p6q.p().M();
                if (this.a.K0()) {
                    code = LSErrorCode.UserCancel.getCode();
                }
                if (!zM) {
                    code = LSErrorCode.BluetoothUnavailable.getCode();
                }
                jaq jaqVar = this.a;
                jaqVar.m(jaqVar.j(jaqVar.f, "file update failed,errorCode=" + code, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
                e5q e5qVarT1 = this.a.t1();
                jaq jaqVar2 = this.a;
                e5qVarT1.h(jaqVar2, jaqVar2.f, LSUpgradeState.UpgradeFailure.getValue(), code);
            }
            this.a.L1();
        }
    }

    @Override // com.oplus.aiunit.vision.naq
    public void f(UUID uuid, UUID uuid2, byte[] bArr) throws Throwable {
        if (uuid.equals(p9q.t)) {
            this.a.T.n(uuid2, bArr, "AA01");
            return;
        }
        if (uuid.equals(p9q.M)) {
            if (ATRHeartRateSyncState.Start == this.a.e0) {
                this.a.y1().e(this.a.i, o3q.y(bArr), uuid, uuid2);
                return;
            } else {
                jaq jaqVar = this.a;
                jaqVar.m(jaqVar.j(jaqVar.g, "failed to callback realtime heart rate data...", com.lifesense.plugin.ble.b.a.a.Program_Exception, null, true));
                return;
            }
        }
        if (uuid.equals(p9q.q)) {
            this.a.T.n(uuid2, bArr, null);
            return;
        }
        if (!uuid.equals(p9q.x)) {
            if (!uuid.equals(p9q.I) || this.a.i0 == null) {
                return;
            }
            this.a.i0.J().f(uuid, uuid2, bArr);
            return;
        }
        if (this.a.i0 != null && this.a.c0 == LSUpgradeState.Upgrading) {
            jaq jaqVar2 = this.a;
            jaqVar2.m(jaqVar2.j(jaqVar2.f, "no permission to handle msg req, updating...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        } else if (p9q.z.equals(uuid2)) {
            this.a.D2(bArr, uuid2);
        } else if (p9q.C.equals(uuid2)) {
            this.a.i3(bArr, uuid2);
        }
    }

    @Override // com.oplus.aiunit.vision.naq
    public void g(UUID uuid, UUID uuid2, byte[] bArr, com.lifesense.plugin.ble.a.a.u uVar) throws Throwable {
        UUID uuid3;
        UUID uuid4;
        byte[] bArr2;
        if (com.lifesense.plugin.ble.a.a.u.RESPONSE_PUSH_COMMAND == uVar) {
            uuid3 = uuid;
            uuid4 = uuid2;
            bArr2 = bArr;
            this.a.t1().o(this.a.f, bArr2, uuid3, uuid4, this.a.C);
        } else {
            uuid3 = uuid;
            uuid4 = uuid2;
            bArr2 = bArr;
        }
        if (uuid3.equals(p9q.t)) {
            com.lifesense.plugin.ble.device.proto.a aVar = this.a.y;
            com.lifesense.plugin.ble.device.proto.a aVar2 = com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE;
            jaq jaqVar = this.a;
            if (aVar == aVar2) {
                jaqVar.m2(jaqVar.z1());
                return;
            } else {
                jaqVar.J();
                return;
            }
        }
        if (uuid3.equals(p9q.x)) {
            this.a.J();
        } else if (uuid3.equals(p9q.I)) {
            this.a.J();
            if (this.a.i0 != null) {
                this.a.i0.J().g(uuid3, uuid4, bArr2, uVar);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.naq
    public void h(UUID uuid, UUID uuid2, byte[] bArr) throws Throwable {
        if (p9q.x.equals(uuid)) {
            if (uuid2.equals(p9q.D)) {
                n3 n3Var = new n3(bArr);
                Message messageObtainMessage = this.a.F.obtainMessage();
                messageObtainMessage.arg1 = 5;
                messageObtainMessage.obj = n3Var;
                this.a.F.sendMessage(messageObtainMessage);
            } else {
                Message messageObtainMessage2 = this.a.F.obtainMessage();
                messageObtainMessage2.arg1 = 3;
                messageObtainMessage2.obj = bArr;
                this.a.F.sendMessage(messageObtainMessage2);
            }
        } else if (p9q.t.equals(uuid) && uuid2.equals(p9q.w)) {
            this.a.A3(o3q.j(bArr, ByteOrder.LITTLE_ENDIAN));
        }
        this.a.J();
    }
}
