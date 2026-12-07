package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzcm;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class c0r extends e1r {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final zzcm e;

    @Override // com.oplus.aiunit.vision.e1r
    public final nzq a() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.e1r
    public final mzq b() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.e1r
    public final zzcm c() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.e1r
    public final String d() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.e1r
    public final boolean e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e1r) {
            e1r e1rVar = (e1r) obj;
            if (this.b.equals(e1rVar.d()) && this.c == e1rVar.e() && this.d == e1rVar.f()) {
                e1rVar.a();
                e1rVar.b();
                if (this.e.equals(e1rVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.e1r
    public final boolean f() {
        return this.d;
    }

    public final int hashCode() {
        return this.e.hashCode() ^ ((((((this.b.hashCode() ^ 1000003) * 1000003) ^ (this.c ? 1231 : 1237)) * 1000003) ^ (this.d ? 1231 : 1237)) * 583896283);
    }

    public final String toString() {
        return "FileComplianceOptions{fileOwner=" + this.b + ", hasDifferentDmaOwner=" + this.c + ", skipChecks=" + this.d + ", dataForwardingNotAllowedResolver=" + AbstractJsonLexerKt.NULL + ", multipleProductIdGroupsResolver=" + AbstractJsonLexerKt.NULL + ", filePurpose=" + String.valueOf(this.e) + "}";
    }

    public c0r(String str, boolean z, boolean z2, nzq nzqVar, mzq mzqVar, zzcm zzcmVar) {
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = zzcmVar;
    }
}
