package com.google.android.gms.internal.wear_companion;

import com.google.android.clockwork.api.common.settings.NotificationSettingsApi;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzgdn implements zzgcv {
    private final String[] zza;
    private final Flow zzb;
    private final Flow zzc;
    private final zzfrx zzd;
    private final MutableStateFlow zze;

    public zzgdn(zzbib capabilityManager, zzhws configurationManager, a settingManager, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(configurationManager, "configurationManager");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zza = zzbng.zza.zza("ConsistentBlocking", "[Model]:".concat(String.valueOf(zzdtv.zza.zza())));
        String strA = com.google.android.clockwork.api.common.settings.zzat.zza.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getCapability(...)");
        Flow flowCallbackFlow = FlowKt.callbackFlow(new zzgdr(capabilityManager, strA, true, null));
        this.zzb = flowCallbackFlow;
        this.zzc = FlowKt.combine(configurationManager.zzb(), flowCallbackFlow, new zzgdm(this, null));
        SharedSetting<Boolean> SETTING_ALLOW_CONSISTENT_BLOCKING = NotificationSettingsApi.SETTING_ALLOW_CONSISTENT_BLOCKING;
        Intrinsics.checkNotNullExpressionValue(SETTING_ALLOW_CONSISTENT_BLOCKING, "SETTING_ALLOW_CONSISTENT_BLOCKING");
        zzfsb zzfsbVarZza = zzfsc.zza(settingManager, SETTING_ALLOW_CONSISTENT_BLOCKING);
        Boolean bool = Boolean.FALSE;
        this.zzd = zzfsbVarZza.zza(bool);
        this.zze = StateFlowKt.MutableStateFlow(bool);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(dispatcher), null, null, new zzgdl(this, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcv
    public final /* synthetic */ StateFlow zza() {
        return this.zze;
    }

    public final MutableStateFlow zzb() {
        return this.zze;
    }
}
