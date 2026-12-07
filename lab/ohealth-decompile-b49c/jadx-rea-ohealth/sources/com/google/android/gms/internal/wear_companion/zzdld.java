package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdld extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdlt zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdld(zzdlt zzdltVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdltVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdld(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdld) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdlt zzdltVar = this.zzb;
            this.zza = 1;
            obj = zzdltVar.zzac(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzfdp zzfdpVar = (zzfdp) obj;
        if ((zzfdpVar != null ? zzfdpVar.zzf() : null) == zzfeo.SUCCESS) {
            return SuccessOrFailure.SUCCESS;
        }
        String strZzb = zzdgx.zzb();
        if (Log.isLoggable(strZzb, 6)) {
            Integer numBoxInt = zzfdpVar != null ? Boxing.boxInt(zzfdpVar.zzg()) : null;
            StringBuilder sb = new StringBuilder(String.valueOf(numBoxInt).length() + 37);
            sb.append("Failed to delete auth token (code = ");
            sb.append(numBoxInt);
            sb.append(")");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.e(strZzb, it.next());
            }
        }
        return SuccessOrFailure.FAILURE;
    }
}
