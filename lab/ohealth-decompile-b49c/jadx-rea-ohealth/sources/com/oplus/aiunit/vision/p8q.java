package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.lifesense.plugin.ble.data.LSAppCategory;

/* loaded from: classes7.dex */
public class p8q extends Handler {
    public final /* synthetic */ m6q a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8q(m6q m6qVar, Looper looper) {
        super(looper);
        this.a = m6qVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message == null || message.obj == null || this.a.e == null || message.arg1 != 1) {
            return;
        }
        Object obj = message.obj;
        if (obj instanceof s3q) {
            s3q s3qVar = (s3q) obj;
            LSAppCategory.getMessageID(s3qVar.G());
            s3qVar.I();
            s3qVar.J();
            this.a.p(s3qVar.H(), s3qVar);
            if (this.a.e != null) {
                this.a.e.a(s3qVar);
            }
        }
    }
}
