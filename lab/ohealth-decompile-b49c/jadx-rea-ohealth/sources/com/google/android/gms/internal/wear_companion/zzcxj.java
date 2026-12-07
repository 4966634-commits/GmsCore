package com.google.android.gms.internal.wear_companion;

import com.google.common.base.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzcxj extends zzcxu {
    private String zza;

    public zzcxj() {
        super(null);
    }

    public final String toString() {
        a.b bVarC = a.c(this);
        String str = AbstractJsonLexerKt.NULL;
        a.b bVarD = bVarC.d("sourceId", AbstractJsonLexerKt.NULL).d("sourceVersion", AbstractJsonLexerKt.NULL);
        String str2 = this.zza;
        if (str2 != null) {
            str = str2;
        }
        String string = bVarD.d("nickName", str).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String zza() {
        return this.zza;
    }

    public final void zzb(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxu
    public final void zzg(zzcxg visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.zza(this);
    }
}
