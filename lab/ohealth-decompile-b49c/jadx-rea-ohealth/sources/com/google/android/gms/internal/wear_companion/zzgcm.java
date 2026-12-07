package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.heytap.accessory.utils.XmlReader;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgcm extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ zzgcn zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgcm(boolean z, zzbpe zzbpeVar, zzgcn zzgcnVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = z;
        this.zzc = zzbpeVar;
        this.zzd = zzgcnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgcm(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgcm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZza = ((Result) obj).getZza();
        } else {
            int i2 = Build.VERSION.SDK_INT < 30 ? 1 : 3;
            boolean z = this.zzb;
            int i3 = true != z ? 2 : 1;
            String str = zzgcn.zzh;
            long jM6224getInWholeMillisecondsimpl = Duration.m6224getInWholeMillisecondsimpl(zzgcn.zzi);
            long jM6224getInWholeMillisecondsimpl2 = Duration.m6224getInWholeMillisecondsimpl(zzgcn.zzj);
            zzgcl zzgclVar = new zzgcl(this.zzd, i3, i2, z, null);
            this.zza = 1;
            objZza = zzcjl.zza(str, jM6224getInWholeMillisecondsimpl, jM6224getInWholeMillisecondsimpl2, 2.0d, zzgclVar, this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzgcn zzgcnVar = this.zzd;
        boolean z2 = this.zzb;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl == null) {
            zzgcnVar.zza();
        } else {
            RuntimeException runtimeException = (RuntimeException) objM4798errorOrNullimpl;
            String str2 = zzgcn.zzh;
            if (Log.isLoggable(str2, 6)) {
                String str3 = true != z2 ? XmlReader.VALUE_DISABLE : XmlReader.VALUE_ENABLE;
                StringBuilder sb = new StringBuilder(str3.length() + 33);
                sb.append("Could not ");
                sb.append(str3);
                sb.append(" notification listener.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str2, it.next(), runtimeException);
                }
            }
        }
        this.zzc.zzb(Result.m4803isSuccessimpl(objZza) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE);
        return Unit.INSTANCE;
    }
}
