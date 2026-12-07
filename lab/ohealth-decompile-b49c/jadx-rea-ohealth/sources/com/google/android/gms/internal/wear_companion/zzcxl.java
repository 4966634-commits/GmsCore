package com.google.android.gms.internal.wear_companion;

import com.google.common.base.a;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzcxl extends zzcxu {
    private String zza;
    private int zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;

    public zzcxl() {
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
        a.b bVarB = bVarD.d("company", str2).b("type", this.zzb);
        String str3 = this.zzc;
        if (str3 == null) {
            str3 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD2 = bVarB.d("customLabel", str3);
        String str4 = this.zzd;
        if (str4 == null) {
            str4 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD3 = bVarD2.d(DBHealthReviewPlan.TITLE, str4);
        String str5 = this.zze;
        if (str5 == null) {
            str5 = AbstractJsonLexerKt.NULL;
        }
        a.b bVarD4 = bVarD3.d("phoneticName", str5);
        String str6 = this.zzf;
        if (str6 != null) {
            str = str6;
        }
        String string = bVarD4.d(DBHealthReviewPlan.DEPARTMENT, str).toString();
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
        visitor.zzh(this);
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
