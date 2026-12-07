package com.oplus.aiunit.vision;

import android.os.Message;
import android.telephony.PhoneStateListener;

/* loaded from: classes7.dex */
public class v8q extends PhoneStateListener {
    public final /* synthetic */ o8q a;

    public v8q(o8q o8qVar) {
        this.a = o8qVar;
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i, String str) {
        this.a.A.removeCallbacks(this.a.R);
        if (i == 1) {
            this.a.A.postDelayed(this.a.R, 60000L);
        }
        Message messageObtainMessage = this.a.A.obtainMessage();
        messageObtainMessage.obj = str;
        messageObtainMessage.arg2 = i;
        messageObtainMessage.arg1 = 6;
        this.a.A.sendMessage(messageObtainMessage);
    }
}
