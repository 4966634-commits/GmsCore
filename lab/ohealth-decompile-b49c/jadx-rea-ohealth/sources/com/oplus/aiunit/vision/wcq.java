package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;

/* loaded from: classes3.dex */
public final class wcq {
    public final bg0 a;
    public final Feature b;

    public /* synthetic */ wcq(bg0 bg0Var, Feature feature, byte[] bArr) {
        this.a = bg0Var;
        this.b = feature;
    }

    public final /* synthetic */ bg0 a() {
        return this.a;
    }

    public final /* synthetic */ Feature b() {
        return this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof wcq) {
            wcq wcqVar = (wcq) obj;
            if (icd.a(this.a, wcqVar.a) && icd.a(this.b, wcqVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.a, this.b);
    }

    public final String toString() {
        return icd.c(this).a("key", this.a).a("feature", this.b).toString();
    }
}
