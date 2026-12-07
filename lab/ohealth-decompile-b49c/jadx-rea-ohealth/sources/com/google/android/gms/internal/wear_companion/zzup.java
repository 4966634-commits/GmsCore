package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzup {
    public static final zzuo zza = new zzuo(null);
    private final zzum zzb;

    public /* synthetic */ zzup(zzum zzumVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzumVar;
    }

    @PublishedApi
    public final /* synthetic */ zzun zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzun) zzjjoVarZzR;
    }

    public final /* synthetic */ zzjnj zzb() {
        List listZza = this.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(listZza, "getIntValuesList(...)");
        return new zzjnj(listZza);
    }

    @JvmName(name = "addAllIntValues")
    public final /* synthetic */ void zzc(zzjnj zzjnjVar, Iterable values) {
        Intrinsics.checkNotNullParameter(zzjnjVar, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        this.zzb.zzb(values);
    }
}
