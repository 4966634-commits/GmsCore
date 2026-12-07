package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjze extends zzjzu {
    final /* synthetic */ zzjzu zza;

    public zzjze(zzjzu zzjzuVar) {
        Objects.requireNonNull(zzjzuVar);
        this.zza = zzjzuVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        if (obj == null) {
            return;
        }
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.zza.zza(zzjzzVar, Array.get(obj, i));
        }
    }
}
