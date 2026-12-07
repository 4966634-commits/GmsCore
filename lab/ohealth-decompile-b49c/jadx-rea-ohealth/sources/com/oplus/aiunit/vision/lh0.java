package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes12.dex */
public class lh0 {
    public static final String[] d = {"com.coloros.gamespace", "com.oplus.cosa", "com.oppo.launcher", "com.android.launcher", "com.coloros.childrenspace", "com.coloros.digitalwellbeing"};
    public static volatile lh0 e = null;
    public Context a;
    public Set<String> b = Collections.synchronizedSet(new HashSet());
    public Set<String> c = Collections.synchronizedSet(new HashSet());

    public lh0(Context context) {
        this.a = context;
    }

    public static lh0 b(Context context) {
        if (e == null) {
            synchronized (lh0.class) {
                try {
                    if (e == null) {
                        e = new lh0(context);
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public synchronized boolean a(String str) {
        try {
            if (this.c.isEmpty()) {
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b.contains(str) || !this.c.contains(str);
    }

    public synchronized void c() {
        try {
            this.b.clear();
            this.c.clear();
            for (String str : d) {
                this.b.add(str);
            }
            this.b.addAll(e4e.b(this.a));
            this.b.remove("com.android.settings");
            this.c.addAll(e4e.e(this.a));
        } catch (Throwable th) {
            throw th;
        }
    }
}
