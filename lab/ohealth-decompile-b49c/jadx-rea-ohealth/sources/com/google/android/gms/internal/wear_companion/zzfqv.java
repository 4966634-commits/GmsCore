package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzfqv extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfrd zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfqv(zzfrd zzfrdVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfrdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(zzfrd zzfrdVar, zzfqu zzfquVar) {
        String[] strArr = zzfrdVar.zzq;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Capability Listener: unregister", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzfrdVar.zzb().zzf(zzfquVar);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfqv zzfqvVar = new zzfqv(this.zzb, continuation);
        zzfqvVar.zzc = obj;
        return zzfqvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfqv) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00d8, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r1, r15, r7) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        zzfqv zzfqvVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope = (ProducerScope) this.zzc;
            zzbib zzbibVarZzb = this.zzb.zzb();
            String strZza = zzagy.zzc.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            this.zzc = producerScope;
            this.zza = 1;
            zzfqvVar = this;
            obj = zzbibVarZzb.zzc(strZza, false, zzfqvVar);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        producerScope = (ProducerScope) this.zzc;
        ResultKt.throwOnFailure(obj);
        zzfqvVar = this;
        final zzfrd zzfrdVar = zzfqvVar.zzb;
        Set set = (Set) obj;
        final zzfqu zzfquVar = new zzfqu(producerScope, zzfrdVar);
        String[] strArr = zzfrdVar.zzq;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Capability Listener: register", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbib zzbibVarZzb2 = zzfrdVar.zzb();
        String strZza2 = zzagy.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza2, "getCapability(...)");
        zzbibVarZzb2.zze(strZza2, zzfquVar);
        ChannelsKt.trySendBlocking(producerScope, Boxing.boxBoolean(set.contains(zzfrdVar.zzp)));
        Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfqt
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzfqv.zzb(zzfrdVar, zzfquVar);
            }
        };
        zzfqvVar.zzc = null;
        zzfqvVar.zza = 2;
    }
}
