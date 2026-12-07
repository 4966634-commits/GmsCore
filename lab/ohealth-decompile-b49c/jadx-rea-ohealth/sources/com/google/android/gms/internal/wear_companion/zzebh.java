package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Node;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzebh extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    /* synthetic */ Object zza;
    final /* synthetic */ zzebk zzb;
    final /* synthetic */ CoroutineScope zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzebh(zzebk zzebkVar, CoroutineScope coroutineScope, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzebkVar;
        this.zzc = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzebh zzebhVar = new zzebh(this.zzb, this.zzc, continuation);
        zzebhVar.zza = obj;
        return zzebhVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzebh) create((Node) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final Node node = (Node) this.zza;
        String id = node.getId();
        StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 41);
        sb.append("Starting adaptive bridging job for node ");
        sb.append(id);
        sb.append(".");
        String string = sb.toString();
        final zzebk zzebkVar = this.zzb;
        zzebkVar.zzh(string);
        zzedm zzedmVarZza = zzebkVar.zzf.zza(node);
        Job jobLaunchIn = FlowKt.launchIn(zzedmVarZza.zzb(), this.zzc);
        jobLaunchIn.invokeOnCompletion(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzebg
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj2) {
                Throwable th = (Throwable) obj2;
                String id2 = node.getId();
                StringBuilder sb2 = new StringBuilder(String.valueOf(id2).length() + 53 + String.valueOf(th).length());
                sb2.append("Adaptive bridging job completed for node ");
                sb2.append(id2);
                sb2.append(" with cause ");
                sb2.append(th);
                zzebkVar.zzh(sb2.toString());
                return Unit.INSTANCE;
            }
        });
        return new zzebd(zzedmVarZza, node, jobLaunchIn);
    }
}
