package com.google.android.gms.internal.wear_companion;

import com.google.common.base.a;
import com.platform.account.webview.constant.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzcxt extends zzcxu {
    private String zza;
    private int zzb;
    private String zzc;

    public zzcxt() {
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
        a.b bVarB = bVarD.d(Constants.KEY_WEB_URL, str2).b("websiteType", this.zzb);
        String str3 = this.zzc;
        if (str3 != null) {
            str = str3;
        }
        String string = bVarB.d("customLabel", str).toString();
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
        visitor.zzl(this);
    }
}
