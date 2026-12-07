package com.google.android.gms.internal.wear_companion;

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
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzgcf extends SuspendLambda implements Function2 {
    final /* synthetic */ zzgch zza;
    private /* synthetic */ Object zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgcf(zzgch zzgchVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzgchVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgcf zzgcfVar = new zzgcf(this.zza, continuation);
        zzgcfVar.zzb = obj;
        return zzgcfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgcf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.zzb;
        zzgch zzgchVar = this.zza;
        FlowKt.launchIn(FlowKt.onEach(zzgchVar.zzk.zza(), new zzgbz(zzgchVar, null)), coroutineScope);
        a aVar = zzgchVar.zzb;
        SharedSetting SETTING_MUTED_APPS = com.google.android.clockwork.api.common.settings.zzat.zzc;
        Intrinsics.checkNotNullExpressionValue(SETTING_MUTED_APPS, "SETTING_MUTED_APPS");
        FlowKt.launchIn(FlowKt.onEach(zzfsc.zza(aVar, SETTING_MUTED_APPS), new zzgca(zzgchVar)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(zzgchVar.zzi.zzc(), new zzgcb(zzgchVar, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(zzgchVar.zzj.getAppUpdates().toFlow(), new zzgcc(zzgchVar, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(zzgchVar.zzh.zza(), new zzgcd(zzgchVar)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(zzgchVar.zzg.zza(), new zzgce(zzgchVar)), coroutineScope);
        return Unit.INSTANCE;
    }
}
