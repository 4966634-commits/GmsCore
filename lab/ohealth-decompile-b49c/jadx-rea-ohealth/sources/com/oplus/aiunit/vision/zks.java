package com.oplus.aiunit.vision;

import android.content.ComponentName;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public final class zks {

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final ComponentName c;
    public final int d;
    public final boolean e;

    public zks(String str, String str2, int i, boolean z) {
        ise.f(str);
        this.a = str;
        ise.f(str2);
        this.b = str2;
        this.c = null;
        this.d = 4225;
        this.e = z;
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    @Nullable
    public final ComponentName c() {
        return this.c;
    }

    public final boolean d() {
        return this.e;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zks)) {
            return false;
        }
        zks zksVar = (zks) obj;
        return icd.a(this.a, zksVar.a) && icd.a(this.b, zksVar.b) && icd.a(this.c, zksVar.c) && this.e == zksVar.e;
    }

    public final int hashCode() {
        return icd.b(this.a, this.b, this.c, 4225, Boolean.valueOf(this.e));
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.c;
        ise.l(componentName);
        return componentName.flattenToString();
    }
}
