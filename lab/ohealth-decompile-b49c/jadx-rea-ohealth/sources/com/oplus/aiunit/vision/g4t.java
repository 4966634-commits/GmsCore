package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjm;

/* loaded from: classes3.dex */
public final class g4t extends k4t {
    public final String a;
    public final boolean b;
    public final int c;

    public /* synthetic */ g4t(String str, boolean z, int i, f4t f4tVar) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    @Override // com.oplus.aiunit.vision.k4t
    public final int a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.k4t
    public final String b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.k4t
    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k4t) {
            k4t k4tVar = (k4t) obj;
            if (this.a.equals(k4tVar.b()) && this.b == k4tVar.c() && this.c == k4tVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        return this.c ^ (((iHashCode * 1000003) ^ (true != this.b ? 1237 : zzfjm.zzp)) * 1000003);
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.a + ", enableFirelog=" + this.b + ", firelogEventType=" + this.c + "}";
    }
}
