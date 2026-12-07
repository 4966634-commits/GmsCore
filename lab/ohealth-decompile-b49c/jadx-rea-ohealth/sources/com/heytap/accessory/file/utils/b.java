package com.heytap.accessory.file.utils;

import android.os.HandlerThread;
import android.os.Looper;

/* loaded from: classes3.dex */
public class b {
    public static volatile HandlerThread a;
    public static volatile HandlerThread b;

    public static Looper a() {
        if (a == null) {
            synchronized (b.class) {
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
            synchronized (b.class) {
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
