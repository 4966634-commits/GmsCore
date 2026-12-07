package com.oplus.aiunit.vision;

import android.os.Message;

/* loaded from: classes7.dex */
public class f9q extends baq {
    public final /* synthetic */ o8q a;

    public f9q(o8q o8qVar) {
        this.a = o8qVar;
    }

    @Override // com.oplus.aiunit.vision.baq
    public void a(s3q s3qVar) {
        Message messageObtainMessage = this.a.A.obtainMessage();
        messageObtainMessage.obj = s3qVar;
        messageObtainMessage.arg1 = 7;
        this.a.A.sendMessage(messageObtainMessage);
    }
}
