package com.google.android.gms.internal.wear_companion;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public enum zzira implements zziqz {
    DEFAULT,
    NO_OP,
    SIMPLE_CLASSNAME;

    @Override // com.google.android.gms.internal.wear_companion.zziqz
    public final /* synthetic */ boolean zza(zzipq zzipqVar, StringBuilder sb) {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                throw null;
            }
            throw null;
        }
        if (zzipqVar == zzipq.zza) {
            return false;
        }
        sb.append(zzipqVar.zza());
        sb.append('.');
        sb.append(zzipqVar.zzb());
        sb.append(AbstractJsonLexerKt.COLON);
        sb.append(zzipqVar.zzc());
        return true;
    }
}
