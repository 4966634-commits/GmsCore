package com.google.android.gms.internal.wear_companion;

import com.google.android.clockwork.api.common.settings.NotificationSettingsApi;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes3.dex */
final class zzfbz extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfca zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfbz(zzfca zzfcaVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfcaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfbz(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfbz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzfca zzfcaVar = this.zzb;
            a aVar = zzfcaVar.zza;
            SharedSetting<Boolean> sharedSetting = NotificationSettingsApi.SETTING_SILENCE_WATCH_NOTIFICATION_WHILE_USING_PHONE;
            Intrinsics.checkNotNullExpressionValue(sharedSetting, "SETTING_SILENCE_WATCH_NO…ICATION_WHILE_USING_PHONE");
            Flow flowOnEach = FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.transformLatest(zzfsc.zza(aVar, sharedSetting), new zzfbv(null, zzfcaVar))), new zzfbu(null));
            MutableStateFlow mutableStateFlowZzb = zzfcaVar.zzb();
            this.zza = 1;
            if (flowOnEach.collect(mutableStateFlowZzb, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
