package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzctr extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    long zzc;
    int zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ zzcts zzf;
    final /* synthetic */ int zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzctr(String str, zzcts zzctsVar, int i, Continuation continuation) {
        super(2, continuation);
        this.zze = str;
        this.zzf = zzctsVar;
        this.zzg = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzctr(this.zze, this.zzf, this.zzg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzctr) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.LongRef longRef;
        Ref.LongRef longRef2;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzd != 0) {
            j = this.zzc;
            longRef = (Ref.LongRef) this.zzb;
            longRef2 = (Ref.LongRef) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            String str = this.zze;
            String[] strArr = zzcts.zzg;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str2 : StringsKt.chunked("Trying permission sync for ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.i(strArr[0], sb.toString());
                }
            }
            longRef = new Ref.LongRef();
            zzcts zzctsVar = this.zzf;
            int i = this.zzg;
            long jNanoTime = System.nanoTime();
            this.zza = longRef;
            this.zzb = longRef;
            this.zzc = jNanoTime;
            this.zzd = 1;
            if (zzctsVar.zzh(str, i, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            longRef2 = longRef;
            j = jNanoTime;
        }
        longRef.element = System.nanoTime() - j;
        longRef2.element /= 1000000;
        String[] strArr2 = zzcts.zzg;
        if (Log.isLoggable(strArr2[0], 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            long j2 = longRef2.element;
            StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length() + 28);
            sb2.append("CDM Permission Sync took ");
            sb2.append(j2);
            sb2.append(" ms");
            for (String str4 : StringsKt.chunked(sb2.toString(), length)) {
                String str5 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb3.append(str5);
                sb3.append(" ");
                sb3.append(str4);
                Log.i(strArr2[0], sb3.toString());
            }
        }
        return Unit.INSTANCE;
    }
}
