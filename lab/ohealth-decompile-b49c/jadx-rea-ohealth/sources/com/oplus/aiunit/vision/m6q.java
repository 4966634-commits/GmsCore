package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class m6q extends n3q {
    public static m6q i;
    public baq e;
    public x9q h = new u6q(this);
    public Map d = new HashMap();
    public HandlerThread g = null;
    public Handler f = null;

    @SuppressLint({"UseSparseArrays"})
    public m6q() {
    }

    public static synchronized m6q o() {
        try {
            if (i == null) {
                i = new m6q();
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    public void b() {
        Map map = this.d;
        if (map == null) {
            return;
        }
        map.clear();
    }

    public boolean p(int i2, s3q s3qVar) {
        Map map = this.d;
        if (map == null) {
            return false;
        }
        map.put(Integer.valueOf(i2), s3qVar);
        if (this.d.size() <= 300) {
            return true;
        }
        try {
            this.d.remove(Integer.valueOf(i2 - 300));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public Handler r() {
        if (this.g == null) {
            HandlerThread handlerThread = new HandlerThread("MessageCentreHanlder");
            this.g = handlerThread;
            handlerThread.start();
            this.f = new p8q(this, this.g.getLooper());
        }
        return this.f;
    }
}
