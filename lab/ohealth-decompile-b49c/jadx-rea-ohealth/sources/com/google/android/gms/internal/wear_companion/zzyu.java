package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzyu {
    public static final zzyt zza = new zzyt(null);
    private final zzyr zzb;

    public /* synthetic */ zzyu(zzyr zzyrVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzyrVar;
    }

    @PublishedApi
    public final /* synthetic */ zzys zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzys) zzjjoVarZzR;
    }

    public final /* synthetic */ zzjnj zzb() {
        List listZza = this.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(listZza, "getSessionStatesList(...)");
        return new zzjnj(listZza);
    }

    @JvmName(name = "addAllSessionStates")
    public final /* synthetic */ void zzc(zzjnj zzjnjVar, Iterable values) {
        Intrinsics.checkNotNullParameter(zzjnjVar, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        this.zzb.zzb(values);
    }
}
