package com.google.android.gms.internal.wear_companion;

import com.google.common.base.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzcxo extends zzcxu {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;

    public zzcxo() {
        super(null);
    }

    public final String toString() {
        a.b bVarC = a.c(this);
        String str = AbstractJsonLexerKt.NULL;
        a.b bVarD = bVarC.d("sourceId", AbstractJsonLexerKt.NULL).d("sourceVersion", AbstractJsonLexerKt.NULL);
        String str2 = this.zza;
        if (str2 == null) {
            str2 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD2 = bVarD.d("mimeType", str2);
        String str3 = this.zzb;
        if (str3 == null) {
            str3 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD3 = bVarD2.d("userId", str3);
        String str4 = this.zzc;
        if (str4 == null) {
            str4 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD4 = bVarD3.d("label", str4);
        String str5 = this.zzd;
        if (str5 == null) {
            str5 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD5 = bVarD4.d("data2", str5);
        String str6 = this.zze;
        if (str6 == null) {
            str6 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD6 = bVarD5.d("data4", str6);
        String str7 = this.zzf;
        if (str7 != null) {
            str = str7;
        }
        String string = bVarD6.d("data5", str).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String zza() {
        return this.zza;
    }

    public final void zzb(String str) {
        this.zza = str;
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
        visitor.zzf(this);
    }

    public final String zzh() {
        return this.zzd;
    }

    public final void zzi(String str) {
        this.zzd = str;
    }

    public final String zzj() {
        return this.zze;
    }

    public final void zzk(String str) {
        this.zze = str;
    }

    public final String zzl() {
        return this.zzf;
    }

    public final void zzm(String str) {
        this.zzf = str;
    }
}
