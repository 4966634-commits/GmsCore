package com.google.android.gms.internal.wear_companion;

import com.google.common.base.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzcxm extends zzcxu {
    private int zza;
    private String zzb;
    private String zzc;
    private String zzd;

    public zzcxm() {
        super(null);
    }

    public final String toString() {
        a.b bVarC = a.c(this);
        String str = AbstractJsonLexerKt.NULL;
        a.b bVarB = bVarC.d("sourceId", AbstractJsonLexerKt.NULL).d("sourceVersion", AbstractJsonLexerKt.NULL).b("phoneType", this.zza);
        String str2 = this.zzb;
        if (str2 == null) {
            str2 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD = bVarB.d("customLabel", str2);
        String str3 = this.zzc;
        if (str3 == null) {
            str3 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD2 = bVarD.d("number", str3);
        String str4 = this.zzd;
        if (str4 != null) {
            str = str4;
        }
        String string = bVarD2.d("normalizedNumber", str).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final int zza() {
        return this.zza;
    }

    public final void zzb(int i) {
        this.zza = i;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final void zzd(String str) {
        this.zzb = str;
    }

    public final String zze() {
        return this.zzc;
    }

    public final void zzf(String str) {
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxu
    public final void zzg(zzcxg visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.zzc(this);
    }

    public final String zzh() {
        return this.zzd;
    }

    public final void zzi(String str) {
        this.zzd = str;
    }
}
