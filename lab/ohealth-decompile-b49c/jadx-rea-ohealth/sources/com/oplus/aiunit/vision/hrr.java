package com.oplus.aiunit.vision;

import androidx.collection.LruCache;

/* loaded from: classes3.dex */
public final class hrr extends LruCache<String, hrq> {
    public final /* synthetic */ com.google.android.gms.measurement.internal.d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hrr(com.google.android.gms.measurement.internal.d dVar, int i) {
        super(20);
        this.a = dVar;
    }

    @Override // androidx.collection.LruCache
    public final /* synthetic */ hrq create(String str) {
        String str2 = str;
        ise.f(str2);
        return com.google.android.gms.measurement.internal.d.x(this.a, str2);
    }
}
