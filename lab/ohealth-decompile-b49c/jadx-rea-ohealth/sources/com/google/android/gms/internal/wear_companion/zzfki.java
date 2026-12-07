package com.google.android.gms.internal.wear_companion;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes3.dex */
public class zzfki extends Handler {
    private int mState;

    public zzfki(Looper looper) {
        super(looper);
    }

    public int getState() {
        return this.mState;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        this.mState = message.what;
    }
}
