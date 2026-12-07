package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzdqy extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdrc zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdqy(zzdrc zzdrcVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdrcVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdqy zzdqyVar = new zzdqy(this.zzb, this.zzc, continuation);
        zzdqyVar.zzd = obj;
        return zzdqyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdqy) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (r1.emit(r8, r7) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        if (r1.emit(r8, r7) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        zzbjb zzbjbVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.zzd;
            zzdrc zzdrcVar = this.zzb;
            String str = this.zzc;
            zzbjd zzbjdVar = zzdrcVar.zzc;
            String strZza = zzpw.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            this.zzd = flowCollector;
            this.zza = 1;
            obj = zzbjdVar.zzf(str, strZza, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        flowCollector = (FlowCollector) this.zzd;
        ResultKt.throwOnFailure(obj);
        List listZzb = ((zzbja) obj).zzb();
        if (listZzb == null || (zzbjbVar = (zzbjb) CollectionsKt.firstOrNull(listZzb)) == null || (r8 = this.zzb.zzc(zzbjbVar)) == null) {
            List listEmptyList = CollectionsKt.emptyList();
            this.zzd = null;
            this.zza = 3;
        } else {
            this.zzd = flowCollector;
            this.zza = 2;
        }
    }
}
