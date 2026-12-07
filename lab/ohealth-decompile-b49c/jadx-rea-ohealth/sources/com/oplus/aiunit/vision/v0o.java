package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.rcc;

/* loaded from: classes9.dex */
public class v0o<Model> implements rcc<Model, Model> {
    public static final v0o<?> a = new v0o<>();

    public static class a<Model> implements scc<Model, Model> {
        public static final a<?> a = new a<>();

        @Deprecated
        public a() {
        }

        public static <T> a<T> a() {
            return (a<T>) a;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Model, Model> d(okc okcVar) {
            return v0o.c();
        }
    }

    public static class b<Model> implements fy4<Model> {
        public final Model i;

        public b(Model model) {
            this.i = model;
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public Class<Model> a() {
            return (Class<Model>) this.i.getClass();
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public DataSource b() {
            return DataSource.LOCAL;
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void cancel() {
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void cleanup() {
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void e(@NonNull Priority priority, @NonNull fy4.a<? super Model> aVar) {
            aVar.c(this.i);
        }
    }

    @Deprecated
    public v0o() {
    }

    public static <T> v0o<T> c() {
        return (v0o<T>) a;
    }

    @Override // com.oplus.aiunit.vision.rcc
    public rcc.a<Model> a(@NonNull Model model, int i, int i2, @NonNull npd npdVar) {
        return new rcc.a<>(new gcd(model), new b(model));
    }

    @Override // com.oplus.aiunit.vision.rcc
    public boolean b(@NonNull Model model) {
        return true;
    }
}
