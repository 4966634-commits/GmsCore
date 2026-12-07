package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhol extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzhou zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhol(zzhou zzhouVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhouVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhol(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhol) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzfld zzfldVar = this.zzb.zzf;
            this.zza = 1;
            obj = zzfldVar.zzc(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzhov.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhok
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z = zBooleanValue;
                StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 26);
                sb.append("Cloud sync opt-in result: ");
                sb.append(z);
                return sb.toString();
            }
        });
        return Unit.INSTANCE;
    }
}
