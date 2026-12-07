package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzelk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ MessageEvent zzb;
    final /* synthetic */ zzell zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzelk(MessageEvent messageEvent, zzell zzellVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = messageEvent;
        this.zzc = zzellVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzelk(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzelk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r1.zza(r3, r7, r6) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b1, code lost:
    
        if (r1.zza(r2, r7, r6) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b3, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003a, code lost:
    
        if (r1.zza(r2, r7, r6) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            MessageEvent messageEvent = this.zzb;
            String path = messageEvent.getPath();
            if (Intrinsics.areEqual(path, zzaav.zza.zza())) {
                zzemi zzemiVar = this.zzc.zzc;
                String sourceNodeId = messageEvent.getSourceNodeId();
                Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
                byte[] data = messageEvent.getData();
                this.zza = 1;
            } else if (Intrinsics.areEqual(path, zzaav.zze.zza())) {
                zzelx zzelxVar = this.zzc.zzd;
                String sourceNodeId2 = messageEvent.getSourceNodeId();
                Intrinsics.checkNotNullExpressionValue(sourceNodeId2, "getSourceNodeId(...)");
                byte[] data2 = messageEvent.getData();
                this.zza = 2;
            } else if (Intrinsics.areEqual(path, zzaav.zzc.zza())) {
                zzemq zzemqVar = this.zzc.zze;
                String sourceNodeId3 = messageEvent.getSourceNodeId();
                Intrinsics.checkNotNullExpressionValue(sourceNodeId3, "getSourceNodeId(...)");
                byte[] data3 = messageEvent.getData();
                Intrinsics.checkNotNullExpressionValue(data3, "getData(...)");
                zzemqVar.zza(sourceNodeId3, data3);
            } else if (Intrinsics.areEqual(path, zzaav.zzg.zza())) {
                zzelh zzelhVar = this.zzc.zzf;
                String sourceNodeId4 = messageEvent.getSourceNodeId();
                Intrinsics.checkNotNullExpressionValue(sourceNodeId4, "getSourceNodeId(...)");
                byte[] data4 = messageEvent.getData();
                Intrinsics.checkNotNullExpressionValue(data4, "getData(...)");
                this.zza = 3;
            }
        }
        return Unit.INSTANCE;
    }
}
