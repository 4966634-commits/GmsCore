package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjaw {
    public static zzjar zza(zzjgw zzjgwVar) throws zzjas, zzjba {
        zzjbi zzjbiVarZzb = zzjgwVar.zzb();
        if (zzjbiVarZzb == zzjbi.LEGACY_STRICT) {
            zzjgwVar.zza(zzjbi.LENIENT);
        }
        try {
            try {
                return zzjdk.zza(zzjgwVar);
            } catch (OutOfMemoryError | StackOverflowError e) {
                String string = zzjgwVar.toString();
                StringBuilder sb = new StringBuilder(string.length() + 36);
                sb.append("Failed parsing JSON source: ");
                sb.append(string);
                sb.append(" to Json");
                throw new zzjav(sb.toString(), e);
            }
        } finally {
            zzjgwVar.zza(zzjbiVarZzb);
        }
    }
}
