package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjdo extends zzjdp {
    @Override // com.google.android.gms.internal.wear_companion.zzjdp
    public final Object zza(Class cls) {
        String strValueOf = String.valueOf(cls);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 132);
        sb.append("Cannot allocate ");
        sb.append(strValueOf);
        sb.append(". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        throw new UnsupportedOperationException(sb.toString());
    }
}
