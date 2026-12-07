package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class fdc {
    public final List a;

    @Nullable
    public final nca b;

    @Nullable
    public final Executor c;

    public static class a {
        public final List a = new ArrayList();

        @Nullable
        public nca b;

        @Nullable
        public Executor c;

        @NonNull
        public a a(@NonNull hpd hpdVar) {
            this.a.add(hpdVar);
            return this;
        }

        @NonNull
        public fdc b() {
            return new fdc(this.a, this.b, this.c, true, null);
        }
    }

    public /* synthetic */ fdc(List list, nca ncaVar, Executor executor, boolean z, byte[] bArr) {
        ise.m(list, "APIs must not be null.");
        ise.b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            ise.m(ncaVar, "Listener must not be null when listener executor is set.");
        }
        this.a = list;
        this.b = ncaVar;
        this.c = executor;
    }

    @NonNull
    public static a d() {
        return new a();
    }

    @NonNull
    public List<hpd> a() {
        return this.a;
    }

    @Nullable
    public nca b() {
        return this.b;
    }

    @Nullable
    public Executor c() {
        return this.c;
    }
}
