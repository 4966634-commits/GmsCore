package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes3.dex */
public class flr extends Handler {
    public final Looper a;

    public flr(Looper looper) {
        super(looper);
        this.a = Looper.getMainLooper();
    }

    public flr(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.a = Looper.getMainLooper();
    }
}
