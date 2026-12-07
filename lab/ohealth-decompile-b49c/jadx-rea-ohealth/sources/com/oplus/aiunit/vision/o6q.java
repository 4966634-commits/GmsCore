package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDisconnectStatus;
import com.lifesense.plugin.ble.data.LSProtocolType;

/* loaded from: classes7.dex */
public class o6q extends y8q {
    public final /* synthetic */ e6q a;

    public o6q(e6q e6qVar) {
        this.a = e6qVar;
    }

    @Override // com.oplus.aiunit.vision.y8q
    public void a(String str, q8q q8qVar) throws Throwable {
        if (q8qVar == null) {
            e6q e6qVar = this.a;
            e6qVar.m(e6qVar.j(e6qVar.g, "failed to upgrade device,package exception.....", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            this.a.G2(LSDisconnectStatus.Cancel);
            return;
        }
        if (this.a.U == LSProtocolType.UpgradeOfApollo) {
            String str2 = "warning,repeat receive measure data from device....." + q8qVar.toString();
            x5q.a().d(this.a.f, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, true, str2, null);
            m5q.c(this, str2, 2);
            return;
        }
        this.a.m0 = q8qVar.u();
        this.a.P0(LSConnectState.ConnectSuccess);
        if (this.a.y == com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE_FOR_WECHAT) {
            e6q e6qVar2 = this.a;
            e6qVar2.y = e6qVar2.z1();
        }
        if (this.a.y == com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_MODE_TO_DEVICE && this.a.h0) {
            e6q e6qVar3 = this.a;
            e6qVar3.i2(e6qVar3.y);
        }
    }

    @Override // com.oplus.aiunit.vision.y8q
    public void c(String str, q8q q8qVar) throws Throwable {
        if (q8qVar == null) {
            e6q e6qVar = this.a;
            e6qVar.m(e6qVar.j(e6qVar.g, "failed to upgrade device,login package exception.....", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            this.a.G2(LSDisconnectStatus.Cancel);
            return;
        }
        if (!q8qVar.s()) {
            e6q e6qVar2 = this.a;
            e6qVar2.m(e6qVar2.j(e6qVar2.g, "login packet verification failed.", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            byte[] bArrI = x6q.i("00", this.a.m0);
            this.a.s2(this.a.S.x(q8qVar.f(), bArrI, this.a.m0), p9q.v, 2);
            return;
        }
        this.a.T = q8qVar;
        e6q e6qVar3 = this.a;
        e6qVar3.m0 = e6qVar3.T.u();
        this.a.V = true;
        if (this.a.W) {
            if (this.a.y == com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS) {
                e6q e6qVar4 = this.a;
                e6qVar4.y = e6qVar4.z1();
            }
            com.lifesense.plugin.ble.device.proto.a aVar = this.a.y;
            com.lifesense.plugin.ble.device.proto.a aVar2 = com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE_FOR_WECHAT;
            e6q e6qVar5 = this.a;
            if (aVar == aVar2) {
                e6qVar5.i2(e6qVar5.y);
            } else {
                e6qVar5.G2(LSDisconnectStatus.Cancel);
            }
        }
    }
}
