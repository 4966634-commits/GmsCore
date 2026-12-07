package com.google.android.gms.internal.wear_companion;

import com.google.common.base.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzcxs extends zzcxu {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private String zzi;

    public zzcxs() {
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
        a.b bVarD2 = bVarD.d("displayName", str2);
        String str3 = this.zzb;
        if (str3 == null) {
            str3 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD3 = bVarD2.d("firstName", str3);
        String str4 = this.zzc;
        if (str4 == null) {
            str4 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD4 = bVarD3.d("middleName", str4);
        String str5 = this.zzd;
        if (str5 == null) {
            str5 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD5 = bVarD4.d("lastName", str5);
        String str6 = this.zze;
        if (str6 == null) {
            str6 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD6 = bVarD5.d("prefix", str6);
        String str7 = this.zzf;
        if (str7 == null) {
            str7 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD7 = bVarD6.d("suffix", str7);
        String str8 = this.zzg;
        if (str8 == null) {
            str8 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD8 = bVarD7.d("phoneticGiven", str8);
        String str9 = this.zzh;
        if (str9 == null) {
            str9 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD9 = bVarD8.d("phoneticMiddle", str9);
        String str10 = this.zzi;
        if (str10 != null) {
            str = str10;
        }
        String string = bVarD9.d("phoneticFamily", str).toString();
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
        visitor.zzb(this);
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

    public final String zzn() {
        return this.zzg;
    }

    public final void zzo(String str) {
        this.zzg = str;
    }

    public final String zzp() {
        return this.zzh;
    }

    public final void zzq(String str) {
        this.zzh = str;
    }

    public final String zzr() {
        return this.zzi;
    }

    public final void zzs(String str) {
        this.zzi = str;
    }
}
