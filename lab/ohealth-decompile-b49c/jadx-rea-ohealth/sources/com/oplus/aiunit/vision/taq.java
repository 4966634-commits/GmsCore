package com.oplus.aiunit.vision;

import android.os.Message;
import com.lifesense.plugin.ble.data.LSDisconnectStatus;
import java.util.Collection;

/* loaded from: classes7.dex */
public class taq extends y8q {
    public final /* synthetic */ jaq a;

    public taq(jaq jaqVar) {
        this.a = jaqVar;
    }

    @Override // com.oplus.aiunit.vision.y8q
    public void a(String str, q8q q8qVar) throws NumberFormatException {
        if (q8qVar == null) {
            return;
        }
        m5q.c(this, "receive data package=" + q8qVar.toString(), 3);
        this.a.C = q8qVar.u();
        String strA = q8qVar.a();
        String strF = q8qVar.f();
        if (!q8qVar.s()) {
            m5q.c(this, "Error! failed to receive data packet...reason crc error.", 1);
            this.a.F2(this.a.T.o(strF, x6q.f("00", strA), this.a.C), false, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_A5_DATA_CONFIRM);
            return;
        }
        this.a.e3(q8qVar);
        Message messageObtainMessage = this.a.F.obtainMessage();
        messageObtainMessage.arg1 = 1;
        messageObtainMessage.obj = q8qVar;
        this.a.F.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.aiunit.vision.y8q
    public void b(String str, Collection collection) {
        if (collection != null) {
            m5q.c(this, "PedometerProtocolHandler Warning....receive untreated packet" + collection.toString(), 3);
        }
    }

    @Override // com.oplus.aiunit.vision.y8q
    public void c(String str, q8q q8qVar) throws Throwable {
        if (q8qVar == null) {
            m5q.c(this, "Error ,failed to parse login request package=" + q8qVar, 3);
            this.a.p3(LSDisconnectStatus.Cancel);
            return;
        }
        this.a.U = q8qVar;
        jaq jaqVar = this.a;
        jaqVar.C = jaqVar.U.u();
        if (!q8qVar.s()) {
            m5q.c(this, "Error,failed to receive auth request packet...reason crc error", 1);
            this.a.F2(this.a.T.o(q8qVar.f(), x6q.i("00", this.a.C), this.a.C), false, 1, com.lifesense.plugin.ble.a.a.u.RESPONSE_A5_AUTH);
            return;
        }
        m5q.c(this, "receive login request package=" + q8qVar.toString(), 3);
        this.a.S = true;
        if (this.a.w && this.a.y == com.lifesense.plugin.ble.device.proto.a.SET_INDICATE_FOR_CHARACTERISTICS) {
            jaq jaqVar2 = this.a;
            jaqVar2.y = jaqVar2.z1();
            com.lifesense.plugin.ble.device.proto.a aVar = this.a.y;
            com.lifesense.plugin.ble.device.proto.a aVar2 = com.lifesense.plugin.ble.device.proto.a.WRITE_AUTH_RESPONSE;
            jaq jaqVar3 = this.a;
            if (aVar == aVar2) {
                jaqVar3.m2(jaqVar3.y);
            } else {
                jaqVar3.p3(LSDisconnectStatus.Cancel);
            }
        }
    }
}
