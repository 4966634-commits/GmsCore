package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzbqm extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbqq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbnk zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbqm(zzbqq zzbqqVar, String str, zzbnk zzbnkVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbqqVar;
        this.zzc = str;
        this.zzd = zzbnkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbqm(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbqm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzbqq zzbqqVar = this.zzb;
            String str = this.zzc;
            zzbnk zzbnkVar = this.zzd;
            long j = zzbqq.zzC;
            zzbql zzbqlVar = new zzbql(zzbqqVar, str, zzbnkVar, null);
            this.zza = 1;
            obj = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzbqlVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((SuccessOrFailure) obj) == null) {
            String str2 = zzbqq.zzB;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it = StringsKt.chunked("Timed out waiting to acquire connection to watch", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str2, it.next());
                }
            }
            this.zzb.zzA();
        }
        return Unit.INSTANCE;
    }
}
