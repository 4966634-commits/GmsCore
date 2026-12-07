package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class o3f implements ywg {
    public final ConcurrentHashMap<String, zm6> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, k3f> b = new ConcurrentHashMap<>();

    @Override // com.oplus.aiunit.vision.ywg
    public zm6 a(String str) {
        return this.a.get(str);
    }

    @Override // com.oplus.aiunit.vision.ywg
    public k3f b(String str) {
        return this.b.get(str);
    }
}
