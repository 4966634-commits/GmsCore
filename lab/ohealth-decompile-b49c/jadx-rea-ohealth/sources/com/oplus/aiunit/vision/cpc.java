package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public class cpc {
    public static volatile cpc d;
    public Context a;
    public final ReentrantLock b;
    public final Condition c;

    public cpc() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.b = reentrantLock;
        this.c = reentrantLock.newCondition();
        if (this.a == null) {
            this.a = jf8.a();
        }
    }

    public static cpc a() {
        if (d == null) {
            synchronized (cpc.class) {
                try {
                    if (d == null) {
                        d = new cpc();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public void b(int i, MessageEvent messageEvent) {
        this.b.lock();
        try {
            y1b.d("NFCTransmitManger", "messageEvent    " + messageEvent.toString());
        } finally {
            this.b.unlock();
        }
    }

    public void c(Context context) {
        if (context != null) {
            this.a = context.getApplicationContext();
        }
    }
}
