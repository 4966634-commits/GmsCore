package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode.zzfd;

/* loaded from: classes3.dex */
public final class tfr implements qhr {
    public final int a;
    public final zzfd b;

    public tfr(int i, zzfd zzfdVar) {
        this.a = i;
        this.b = zzfdVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return qhr.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qhr)) {
            return false;
        }
        qhr qhrVar = (qhr) obj;
        return this.a == qhrVar.zza() && this.b.equals(qhrVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (this.b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.b + ')';
    }

    @Override // com.oplus.aiunit.vision.qhr
    public final int zza() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.qhr
    public final zzfd zzb() {
        return this.b;
    }
}
