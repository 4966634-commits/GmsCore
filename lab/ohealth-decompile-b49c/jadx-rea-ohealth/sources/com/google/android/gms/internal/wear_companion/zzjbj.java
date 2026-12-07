package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzjbj implements zzjbk {
    DOUBLE,
    LAZILY_PARSED_NUMBER,
    LONG_OR_DOUBLE,
    BIG_DECIMAL;

    @Override // com.google.android.gms.internal.wear_companion.zzjbk
    public final /* synthetic */ Number zza(zzjgw zzjgwVar) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return Double.valueOf(zzjgwVar.zzm());
        }
        if (iOrdinal == 1) {
            return new zzjct(zzjgwVar.zzj());
        }
        if (iOrdinal == 2 || iOrdinal != 3) {
            throw null;
        }
        throw null;
    }
}
