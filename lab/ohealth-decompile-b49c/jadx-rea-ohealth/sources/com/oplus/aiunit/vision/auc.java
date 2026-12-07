package com.oplus.aiunit.vision;

import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.utn;

/* loaded from: classes9.dex */
public class auc<R> implements utn<R> {
    public static final auc<?> a = new auc<>();
    public static final vtn<?> b = new a();

    public static class a<R> implements vtn<R> {
        @Override // com.oplus.aiunit.vision.vtn
        public utn<R> a(DataSource dataSource, boolean z) {
            return auc.a;
        }
    }

    public static <R> utn<R> b() {
        return a;
    }

    public static <R> vtn<R> c() {
        return (vtn<R>) b;
    }

    @Override // com.oplus.aiunit.vision.utn
    public boolean a(Object obj, utn.a aVar) {
        return false;
    }
}
