package com.google.android.gms.internal.wear_companion;

import com.google.common.base.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzcxn extends zzcxu {
    private byte[] zza;
    private long zzb;

    public zzcxn() {
        super(null);
    }

    public final String toString() {
        String string = a.c(this).d("sourceId", AbstractJsonLexerKt.NULL).d("sourceVersion", AbstractJsonLexerKt.NULL).d("thumbnailBlob", this.zza).c("displayPhotoId", this.zzb).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final byte[] zza() {
        return this.zza;
    }

    public final void zzb(byte[] bArr) {
        this.zza = bArr;
    }

    public final long zzc() {
        return this.zzb;
    }

    public final void zzd(long j) {
        this.zzb = j;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxu
    public final void zzg(zzcxg visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.zze(this);
    }
}
