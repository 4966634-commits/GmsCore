package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.manager.SettingResult;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzevx implements FlowCollector {
    final /* synthetic */ zzewe zza;

    public zzevx(zzewe zzeweVar) {
        this.zza = zzeweVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Object emit(SettingResult settingResult, Continuation continuation) {
        Object objZzj = this.zza.zzj((com.google.android.clockwork.api.common.settings.zzaq) settingResult.getValue(), continuation);
        return objZzj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzj : Unit.INSTANCE;
    }
}
