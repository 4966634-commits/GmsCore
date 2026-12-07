package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothGatt;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDisconnectStatus;
import com.lifesense.plugin.ble.data.LSProtocolType;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import java.util.UUID;

/* loaded from: classes7.dex */
public class w6q extends naq {
    public final /* synthetic */ e6q a;

    public w6q(e6q e6qVar) {
        this.a = e6qVar;
    }

    @Override // com.oplus.aiunit.vision.naq
    public void a(BluetoothGatt bluetoothGatt, int i, int i2) throws Throwable {
        e6q e6qVar = this.a;
        e6qVar.m(e6qVar.j(e6qVar.f, "A5OtaWorker.onMtuChanged:" + i + "; staus=" + i2, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        this.a.g2(i - 3);
    }

    @Override // com.oplus.aiunit.vision.naq
    public void b(com.lifesense.plugin.ble.a.a.o oVar, boolean z, UUID uuid, UUID uuid2) throws Throwable {
        e6q e6qVar;
        com.lifesense.plugin.ble.device.proto.a aVarZ1;
        if (com.lifesense.plugin.ble.a.a.o.DisableDone == oVar && this.a.b0) {
            this.a.b0 = false;
            aVarZ1 = this.a.z1();
            e6qVar = this.a;
        } else {
            if (com.lifesense.plugin.ble.a.a.o.EnableDone != oVar) {
                return;
            }
            this.a.W = true;
            LSProtocolType lSProtocolType = LSProtocolType.UpgradeOfApollo;
            if (lSProtocolType == this.a.U) {
                return;
            }
            com.lifesense.plugin.ble.device.proto.a aVar = this.a.y;
            com.lifesense.plugin.ble.device.proto.a aVar2 = com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_MODE_TO_DEVICE;
            if (aVar == aVar2) {
                this.a.U = lSProtocolType;
                e6qVar = this.a;
                aVarZ1 = e6qVar.z1();
            } else {
                if (!this.a.W || !this.a.V) {
                    return;
                }
                if (this.a.y == com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS) {
                    e6q e6qVar2 = this.a;
                    e6qVar2.y = e6qVar2.z1();
                }
                if (this.a.y != aVar2) {
                    return;
                }
                e6qVar = this.a;
                aVarZ1 = e6qVar.y;
            }
        }
        e6qVar.i2(aVarZ1);
    }

    @Override // com.oplus.aiunit.vision.naq
    public void c(xaq xaqVar) throws Throwable {
        this.a.F.removeCallbacks(this.a.q0);
        this.a.M = 0;
        this.a.n0 = 0;
        this.a.a0 = false;
        String strR = d5q.r(xaqVar.a());
        this.a.U = n6q.o().n(xaqVar.a());
        if (this.a.U == LSProtocolType.Unknown) {
            e6q e6qVar = this.a;
            e6qVar.m(e6qVar.j(e6qVar.g, "failed to parse device's proto from " + strR, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            this.a.P0(LSConnectState.ConnectSuccess);
            this.a.L1();
            return;
        }
        String str = "device's proto=" + this.a.U + "; services=" + strR;
        e6q e6qVar2 = this.a;
        e6qVar2.m(e6qVar2.l(e6qVar2.g, str, com.lifesense.plugin.ble.b.a.a.Data_Parse, null, true));
        this.a.P0(LSConnectState.ConnectSuccess);
        LSUpgradeState lSUpgradeStateL0 = this.a.L0();
        LSUpgradeState lSUpgradeState = LSUpgradeState.Upgrading;
        e6q e6qVar3 = this.a;
        if (lSUpgradeStateL0 == lSUpgradeState) {
            e6qVar3.L1();
        } else {
            e6qVar3.N1();
        }
    }

    @Override // com.oplus.aiunit.vision.naq
    public void d(String str) {
        e6q e6qVar = this.a;
        e6qVar.m(e6qVar.j(str, "#A5OtaWorker.onConnectionRequestNotify >>" + str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        this.a.F.removeCallbacks(this.a.q0);
        this.a.F.postDelayed(this.a.q0, 15000L);
    }

    @Override // com.oplus.aiunit.vision.naq
    public void e(String str, LSConnectState lSConnectState) {
        this.a.F.removeCallbacks(this.a.q0);
        this.a.P0(lSConnectState);
        if (LSConnectState.Disconnect == lSConnectState) {
            if (this.a.K0()) {
                this.a.G2(LSDisconnectStatus.Request);
                this.a.o1();
            } else if (this.a.G != null) {
                this.a.k3();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.naq
    public void f(UUID uuid, UUID uuid2, byte[] bArr) throws Throwable {
        if (uuid == null || uuid2 == null || bArr == null) {
            return;
        }
        if (uuid.equals(p9q.t)) {
            this.a.S.I(uuid2, bArr, "AA01");
        } else if (uuid.equals(p9q.I)) {
            this.a.Q2(uuid, uuid2, bArr);
        }
    }

    @Override // com.oplus.aiunit.vision.naq
    public void g(UUID uuid, UUID uuid2, byte[] bArr, com.lifesense.plugin.ble.a.a.u uVar) throws Throwable {
        if (uuid == null || uuid2 == null) {
            return;
        }
        if (!uuid.equals(p9q.t)) {
            if (uuid.equals(p9q.I)) {
                this.a.r2(bArr, uuid2);
                return;
            }
            return;
        }
        this.a.P0(LSConnectState.ConnectSuccess);
        this.a.h0 = true;
        if (this.a.y == com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE_FOR_WECHAT) {
            e6q e6qVar = this.a;
            e6qVar.y = e6qVar.z1();
        }
        if (this.a.y == com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_MODE_TO_DEVICE) {
            e6q e6qVar2 = this.a;
            e6qVar2.i2(e6qVar2.y);
        }
    }

    @Override // com.oplus.aiunit.vision.naq
    public void h(UUID uuid, UUID uuid2, byte[] bArr) {
    }
}
