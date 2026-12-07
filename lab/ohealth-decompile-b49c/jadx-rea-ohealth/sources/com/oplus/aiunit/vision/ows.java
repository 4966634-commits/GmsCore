package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjm;

/* loaded from: classes3.dex */
public final class ows extends qxs {
    public final String a;
    public final boolean b;
    public final int c;

    public /* synthetic */ ows(String str, boolean z, int i, mws mwsVar) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    @Override // com.oplus.aiunit.vision.qxs
    public final int a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.qxs
    public final String b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.qxs
    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qxs) {
            qxs qxsVar = (qxs) obj;
            if (this.a.equals(qxsVar.b()) && this.b == qxsVar.c() && this.c == qxsVar.a()) {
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
