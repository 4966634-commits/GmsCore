package com.google.android.gms.internal.wear_companion;

import android.content.Intent;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhfs extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ zzhfv zza;
    final /* synthetic */ Intent zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhfs(zzhfv zzhfvVar, Intent intent, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzhfvVar;
        this.zzb = intent;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhfs(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhfs) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final zzhfv zzhfvVar = this.zza;
        SingleValueStream singleValueStreamZza = zzhfvVar.zzb.zza();
        final Intent intent = this.zzb;
        final zzbpe zzbpeVar = this.zzc;
        return singleValueStreamZza.subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhfr
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj2) {
                final Result result = (Result) obj2;
                boolean zM4896isSuccessimpl = Result.m4896isSuccessimpl(result.getValue());
                zzhfv zzhfvVar2 = zzhfvVar;
                Intent intent2 = intent;
                if (zM4896isSuccessimpl) {
                    Object value = result.getValue();
                    zzhfvVar2.zzd(intent2, (StyleConfiguration) (true != Result.m4895isFailureimpl(value) ? value : null));
                } else {
                    zzhfvVar2.zzd(intent2, null);
                    zzhfw.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhfq
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(result.getValue());
                            StringBuilder sb = new StringBuilder(String.valueOf(thM4892exceptionOrNullimpl).length() + 73);
                            sb.append("Received failure ");
                            sb.append(thM4892exceptionOrNullimpl);
                            sb.append(" trying to get app theme from GMS, setting default theme");
                            return sb.toString();
                        }
                    });
                }
                zzbpeVar.zzb(intent2);
                return Unit.INSTANCE;
            }
        });
    }
}
