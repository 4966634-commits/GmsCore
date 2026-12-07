package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.util.LruCache;

/* loaded from: classes2.dex */
public class d1h {
    public LruCache<String, Resources> a;

    public static class a {
        public static final d1h a = new d1h();
    }

    public static d1h d() {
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

    public d1h() {
        this.a = new LruCache<>(18);
    }
}
