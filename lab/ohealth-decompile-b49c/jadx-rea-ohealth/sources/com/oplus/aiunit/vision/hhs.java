package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjm;

/* loaded from: classes3.dex */
public final class hhs extends vhs {
    public final String a;
    public final boolean b;
    public final int c;

    public /* synthetic */ hhs(String str, boolean z, int i, lgs lgsVar) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    @Override // com.oplus.aiunit.vision.vhs
    public final int a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.vhs
    public final String b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.vhs
    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vhs) {
            vhs vhsVar = (vhs) obj;
            if (this.a.equals(vhsVar.b()) && this.b == vhsVar.c() && this.c == vhsVar.a()) {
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
