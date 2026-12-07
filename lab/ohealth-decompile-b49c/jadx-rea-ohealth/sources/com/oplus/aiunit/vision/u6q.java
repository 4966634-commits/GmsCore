package com.oplus.aiunit.vision;

import android.os.Message;

/* loaded from: classes7.dex */
public class u6q implements x9q {
    public final /* synthetic */ m6q a;

    public u6q(m6q m6qVar) {
        this.a = m6qVar;
    }

    @Override // com.oplus.aiunit.vision.x9q
    public synchronized void a(Object obj, s3q s3qVar) {
        if (this.a.f == null) {
            return;
        }
        Message messageObtainMessage = this.a.f.obtainMessage();
        messageObtainMessage.arg1 = 1;
        messageObtainMessage.obj = s3qVar;
        this.a.f.sendMessage(messageObtainMessage);
    }
}
