package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjme extends zzjmh {
    final /* synthetic */ zzjmi zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zzjme(zzjmi zzjmiVar, byte[] bArr) {
        super(zzjmiVar, null);
        Objects.requireNonNull(zzjmiVar);
        this.zza = zzjmiVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjmh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzjmd(this.zza, null);
    }
}
