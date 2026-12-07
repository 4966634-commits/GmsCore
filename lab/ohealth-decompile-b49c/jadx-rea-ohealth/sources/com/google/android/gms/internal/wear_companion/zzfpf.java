package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfpf extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zzhxk zzb;
    final /* synthetic */ zzfph zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfpf(zzhxk zzhxkVar, zzfph zzfphVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhxkVar;
        this.zzc = zzfphVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfpf(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfpf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        if (r8.zzi(r1, r7) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        SingleValueStream<Long> androidId = this.zzb.getAndroidId();
        this.zza = 1;
        obj = androidId.await(this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        long jLongValue = ((Number) obj).longValue();
        zzfph zzfphVar = this.zzc;
        final boolean z = jLongValue != 0;
        zzfphVar.zzd.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfpe
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 22);
                sb.append("Android Id available: ");
                sb.append(z2);
                return sb.toString();
            }
        });
        if (jLongValue != 0) {
            zzfphVar.zza.zzr(true);
            zzfphVar.zze = true;
            String str = this.zzd;
            this.zza = 2;
        }
        return Unit.INSTANCE;
    }
}
