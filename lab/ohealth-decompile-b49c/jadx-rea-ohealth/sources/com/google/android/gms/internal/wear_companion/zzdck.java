package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.enterprise.EnterpriseApi;
import com.google.android.libraries.wear.companion.watch.Watch;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class zzdck implements EnterpriseApi {
    private final zzbmi zza;
    private final zzgfy zzb;
    private final zzhxi zzc;

    public zzdck(zzbmi mainCoroutineDispatcher, zzgfy setupChannelController, zzhxi watchApi) {
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(setupChannelController, "setupChannelController");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        this.zza = mainCoroutineDispatcher;
        this.zzb = setupChannelController;
        this.zzc = watchApi;
    }

    @Override // com.google.android.libraries.wear.companion.enterprise.EnterpriseApi
    public final SingleValueStream<EnterpriseApi.SendEnrollmentIntentResult> sendEnrollmentInfo(String json) {
        Intrinsics.checkNotNullParameter(json, "enrollmentIntent");
        zzbpe zzbpeVar = new zzbpe(null);
        try {
            com.google.android.libraries.wear.companion.enterprise.zza zzaVar = com.google.android.libraries.wear.companion.enterprise.zzb.zza;
            Intrinsics.checkNotNullParameter(json, "json");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zza.zza()), null, null, new zzdcj(this, new com.google.android.libraries.wear.companion.enterprise.zzb(new JSONObject(json)), zzbpeVar, null), 3, null);
        } catch (JSONException unused) {
            zzbpeVar.zzb(EnterpriseApi.SendEnrollmentIntentResult.JSON_PARSE_FAILED);
        }
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.enterprise.EnterpriseApi
    public final SingleValueStream<EnterpriseApi.DetachResult> unpairWithoutFactoryReset(Watch watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        return this.zzc.zzf((zzhxk) watch, false, (4 & 4) != 0, ((4 & 8) == 0) & true).map((Function1) zzdci.zza);
    }
}
