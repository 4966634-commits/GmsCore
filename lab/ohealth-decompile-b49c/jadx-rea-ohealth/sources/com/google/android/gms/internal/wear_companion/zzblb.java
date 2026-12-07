package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nlm;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzblb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbld zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ byte[] zze;
    final /* synthetic */ nlm zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzblb(zzbld zzbldVar, String str, String str2, byte[] bArr, nlm nlmVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbldVar;
        this.zzc = str;
        this.zzd = str2;
        this.zze = bArr;
        this.zzf = nlmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzblb(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzblb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzb = ((Result) obj).getZza();
        } else {
            zzbld zzbldVar = this.zzb;
            String str = this.zzc;
            Intrinsics.checkNotNull(str);
            String str2 = this.zzd;
            Intrinsics.checkNotNull(str2);
            byte[] bArr = this.zze;
            Intrinsics.checkNotNull(bArr);
            this.zza = 1;
            objZzb = zzbldVar.zzb(str, str2, bArr, this);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        nlm nlmVar = this.zzf;
        if (Result.m4803isSuccessimpl(objZzb)) {
            nlmVar.c((byte[]) objZzb);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            nlmVar.b(new Exception("Request failed"));
        }
        return Unit.INSTANCE;
    }
}
