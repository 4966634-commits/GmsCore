package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjzd extends zzjzu {
    final /* synthetic */ zzjzu zza;

    public zzjzd(zzjzu zzjzuVar) {
        Objects.requireNonNull(zzjzuVar);
        this.zza = zzjzuVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final /* synthetic */ void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        Iterable iterable = (Iterable) obj;
        if (iterable == null) {
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zza.zza(zzjzzVar, it.next());
        }
    }
}
