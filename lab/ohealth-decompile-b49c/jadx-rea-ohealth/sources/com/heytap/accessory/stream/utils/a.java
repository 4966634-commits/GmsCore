package com.heytap.accessory.stream.utils;

import android.os.HandlerThread;
import android.os.Looper;

/* loaded from: classes8.dex */
public class a {
    public static volatile HandlerThread a;
    public static volatile HandlerThread b;

    public static Looper a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new HandlerThread("Receiver-Thread");
                        a.start();
                    }
                } finally {
                }
            }
        }
        return a.getLooper();
    }

    public static Looper b() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new HandlerThread("Sender-Thread");
                        b.start();
                    }
                } finally {
                }
            }
        }
        return b.getLooper();
    }
}
