package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public final class cx0 extends ab4 {
    public final Context a;
    public final aa3 b;
    public final aa3 c;
    public final String d;

    public cx0(Context context, aa3 aa3Var, aa3 aa3Var2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.a = context;
        if (aa3Var == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = aa3Var;
        if (aa3Var2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = aa3Var2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    @Override // com.oplus.aiunit.vision.ab4
    public Context b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.ab4
    @NonNull
    public String c() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.ab4
    public aa3 d() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.ab4
    public aa3 e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ab4) {
            ab4 ab4Var = (ab4) obj;
            if (this.a.equals(ab4Var.b()) && this.b.equals(ab4Var.e()) && this.c.equals(ab4Var.d()) && this.d.equals(ab4Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.a + ", wallClock=" + this.b + ", monotonicClock=" + this.c + ", backendName=" + this.d + "}";
    }
}
