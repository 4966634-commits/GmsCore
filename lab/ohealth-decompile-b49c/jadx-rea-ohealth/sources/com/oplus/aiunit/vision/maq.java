package com.oplus.aiunit.vision;

import android.os.Message;

/* loaded from: classes7.dex */
public class maq extends f6q {
    public final /* synthetic */ kaq a;

    public maq(kaq kaqVar) {
        this.a = kaqVar;
    }

    @Override // com.oplus.aiunit.vision.f6q
    public void a() {
        if (this.a.u != null) {
            Message messageObtainMessage = this.a.u.obtainMessage();
            messageObtainMessage.arg1 = 4;
            this.a.u.sendMessage(messageObtainMessage);
        }
    }

    @Override // com.oplus.aiunit.vision.f6q
    public void b(ao1 ao1Var) {
        if (ao1Var == null) {
            return;
        }
        Message messageObtainMessage = this.a.u.obtainMessage();
        messageObtainMessage.arg1 = 3;
        messageObtainMessage.obj = ao1Var;
        this.a.u.sendMessage(messageObtainMessage);
    }
}
