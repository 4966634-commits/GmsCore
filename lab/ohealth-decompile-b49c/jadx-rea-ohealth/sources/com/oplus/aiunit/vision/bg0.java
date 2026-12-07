package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;

/* loaded from: classes3.dex */
public final class bg0<O extends a.d> {
    public final int a;
    public final com.google.android.gms.common.api.a b;

    @Nullable
    public final a.d c;

    @Nullable
    public final String d;

    public bg0(com.google.android.gms.common.api.a aVar, @Nullable a.d dVar, @Nullable String str) {
        this.b = aVar;
        this.c = dVar;
        this.d = str;
        this.a = icd.b(aVar, dVar, str);
    }

    @NonNull
    public static <O extends a.d> bg0<O> a(@NonNull com.google.android.gms.common.api.a<O> aVar, @Nullable O o, @Nullable String str) {
        return new bg0<>(aVar, o, str);
    }

    @NonNull
    public final String b() {
        return this.b.c();
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bg0)) {
            return false;
        }
        bg0 bg0Var = (bg0) obj;
        return icd.a(this.b, bg0Var.b) && icd.a(this.c, bg0Var.c) && icd.a(this.d, bg0Var.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
