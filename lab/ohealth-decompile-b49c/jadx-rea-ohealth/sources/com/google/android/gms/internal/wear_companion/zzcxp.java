package com.google.android.gms.internal.wear_companion;

import com.google.common.base.a;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzcxp extends zzcxu {
    private String zza;
    private int zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private String zzi;
    private String zzj;

    public zzcxp() {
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
        a.b bVarB = bVarD.d("formattedAddress", str2).b("addressType", this.zzb);
        String str3 = this.zzc;
        if (str3 == null) {
            str3 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD2 = bVarB.d("customLabel", str3);
        String str4 = this.zzd;
        if (str4 == null) {
            str4 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD3 = bVarD2.d("neighborhood", str4);
        String str5 = this.zze;
        if (str5 == null) {
            str5 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD4 = bVarD3.d("poBox", str5);
        String str6 = this.zzf;
        if (str6 == null) {
            str6 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD5 = bVarD4.d("street", str6);
        String str7 = this.zzg;
        if (str7 == null) {
            str7 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD6 = bVarD5.d("postCode", str7);
        String str8 = this.zzh;
        if (str8 == null) {
            str8 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD7 = bVarD6.d("city", str8);
        String str9 = this.zzi;
        if (str9 == null) {
            str9 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD8 = bVarD7.d("region", str9);
        String str10 = this.zzj;
        if (str10 != null) {
            str = str10;
        }
        String string = bVarD8.d(AcOpenGetTokenExecutor.COUNTRY_KEY, str).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String zza() {
        return this.zza;
    }

    public final void zzb(String str) {
        this.zza = str;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final void zzd(int i) {
        this.zzb = i;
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
        visitor.zzg(this);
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

    public final String zzt() {
        return this.zzj;
    }

    public final void zzu(String str) {
        this.zzj = str;
    }
}
