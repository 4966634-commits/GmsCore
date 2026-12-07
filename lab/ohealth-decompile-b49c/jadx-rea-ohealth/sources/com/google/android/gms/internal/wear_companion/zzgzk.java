package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes3.dex */
public final class zzgzk extends ObservableProperty {
    final /* synthetic */ zzgzq zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgzk(Object obj, zzgzq zzgzqVar) {
        super(obj);
        this.zza = zzgzqVar;
    }

    @Override // kotlin.properties.ObservableProperty
    public final void afterChange(KProperty property, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        zzgzq.zzan(this.zza);
    }
}
