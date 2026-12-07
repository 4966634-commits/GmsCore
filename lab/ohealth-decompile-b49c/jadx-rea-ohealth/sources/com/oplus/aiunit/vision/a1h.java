package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.util.LruCache;

/* loaded from: classes2.dex */
public class a1h {
    public LruCache<String, Resources> a;

    public static class a {
        public static final a1h a = new a1h();
    }

    public static a1h d() {
        return a.a;
    }

    public void a(String str, Resources resources) {
        this.a.put(str, resources);
    }

    public void b() {
        this.a.evictAll();
    }

    public Resources c(String str) {
        return this.a.get(str);
    }

    public a1h() {
        this.a = new LruCache<>(18);
    }
}
