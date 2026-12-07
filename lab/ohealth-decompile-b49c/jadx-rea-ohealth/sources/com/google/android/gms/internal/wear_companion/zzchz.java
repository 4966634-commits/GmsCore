package com.google.android.gms.internal.wear_companion;

import java.util.Map;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzchz {
    public static final zzchy zza = new zzchy(null);
    private final zzchv zzb;

    public /* synthetic */ zzchz(zzchv zzchvVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzchvVar;
    }

    @PublishedApi
    public final /* synthetic */ zzchx zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzchx) zzjjoVarZzR;
    }

    @JvmName(name = "getMacAddressToSetupStatesMap")
    public final /* synthetic */ zzjnk zzb() {
        Map mapZzb = this.zzb.zzb();
        Intrinsics.checkNotNullExpressionValue(mapZzb, "getMacAddressToSetupStatesMap(...)");
        return new zzjnk(mapZzb);
    }

    @JvmName(name = "putMacAddressToSetupStates")
    public final void zzc(zzjnk zzjnkVar, String key, zzcht value) {
        Intrinsics.checkNotNullParameter(zzjnkVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzc(key, value);
    }

    @JvmName(name = "removeMacAddressToSetupStates")
    public final /* synthetic */ void zzd(zzjnk zzjnkVar, String key) {
        Intrinsics.checkNotNullParameter(zzjnkVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        this.zzb.zza(key);
    }
}
