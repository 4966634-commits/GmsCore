package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_common.zzah;

/* loaded from: classes3.dex */
public final class yjq implements gmq {
    public final int a;
    public final zzah b;

    public yjq(int i, zzah zzahVar) {
        this.a = i;
        this.b = zzahVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return gmq.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gmq)) {
            return false;
        }
        gmq gmqVar = (gmq) obj;
        return this.a == gmqVar.zza() && this.b.equals(gmqVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (this.b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.b + ')';
    }

    @Override // com.oplus.aiunit.vision.gmq
    public final int zza() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.gmq
    public final zzah zzb() {
        return this.b;
    }
}
