package com.google.android.gms.internal.wear_companion;

import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjcv extends zzjcz {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzjcv(zzjcw zzjcwVar) {
        super(zzjcwVar.zza);
        Objects.requireNonNull(zzjcwVar);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return zza();
    }
}
