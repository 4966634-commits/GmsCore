package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.companion.remoteevent.RemoteEventHandler;
import com.google.android.libraries.wear.companion.remoteevent.RemoteEventResponse;
import com.google.android.libraries.wear.companion.remoteevent.RemoteEventResponseFailureCode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfxf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfxg zzb;
    final /* synthetic */ zzafq zzc;
    final /* synthetic */ MessageEvent zzd;
    final /* synthetic */ zzafc zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfxf(zzfxg zzfxgVar, zzafq zzafqVar, MessageEvent messageEvent, zzafc zzafcVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfxgVar;
        this.zzc = zzafqVar;
        this.zzd = messageEvent;
        this.zze = zzafcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfxf(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfxf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzfxg zzfxgVar = this.zzb;
            zzafq zzafqVar = this.zzc;
            zzfxv zzfxvVar = zzfxgVar.zze;
            String strZza = zzafqVar.zza();
            String strZzb = zzafqVar.zzb();
            this.zza = 1;
            obj = zzfxvVar.zza(strZza, strZzb, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((zzafs) obj) == zzafs.RESULT_NO_ERROR) {
            zzfxg zzfxgVar2 = this.zzb;
            MessageEvent messageEvent = this.zzd;
            RemoteEventHandler remoteEventHandler = zzfxgVar2.zzd;
            String sourceNodeId = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
            String strZzc = this.zze.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc, "getEventId(...)");
            remoteEventHandler.sendResponse(sourceNodeId, new RemoteEventResponse(strZzc, true, null, null));
        } else {
            zzfxg zzfxgVar3 = this.zzb;
            MessageEvent messageEvent2 = this.zzd;
            RemoteEventHandler remoteEventHandler2 = zzfxgVar3.zzd;
            String sourceNodeId2 = messageEvent2.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId2, "getSourceNodeId(...)");
            String strZzc2 = this.zze.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc2, "getEventId(...)");
            remoteEventHandler2.sendResponse(sourceNodeId2, new RemoteEventResponse(strZzc2, false, RemoteEventResponseFailureCode.RESPONSE_FAILURE, "Remote event failed to send."));
        }
        return Unit.INSTANCE;
    }
}
