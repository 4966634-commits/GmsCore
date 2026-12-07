package com.google.android.gms.internal.wear_companion;

import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjcx extends zzjcz {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzjcx(zzjcy zzjcyVar) {
        super(zzjcyVar.zza);
        Objects.requireNonNull(zzjcyVar);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return zza().zzf;
    }
}
