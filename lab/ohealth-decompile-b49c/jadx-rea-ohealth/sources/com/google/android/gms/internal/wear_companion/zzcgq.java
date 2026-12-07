package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzcgq extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzcgr zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcgq(zzcgr zzcgrVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzcgrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzcgq zzcgqVar = new zzcgq(this.zzc, continuation);
        zzcgqVar.zzb = obj;
        return zzcgqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcgq) create((zzgpt) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0 && ((zzgpt) this.zzb) == zzgpt.zza) {
            String str = zzcgr.zzd;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Setup started, adding capabilities", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzcgr zzcgrVar = this.zzc;
            this.zza = 1;
            if (zzcgrVar.zze(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
