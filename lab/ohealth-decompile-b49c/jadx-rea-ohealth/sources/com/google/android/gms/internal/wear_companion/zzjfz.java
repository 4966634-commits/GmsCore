package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
final class zzjfz extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() != zzjgx.zzi) {
            return Boolean.valueOf(zzjgwVar.zzj());
        }
        zzjgwVar.zzl();
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        Boolean bool = (Boolean) obj;
        zzjgyVar.zzm(bool == null ? AbstractJsonLexerKt.NULL : bool.toString());
    }
}
