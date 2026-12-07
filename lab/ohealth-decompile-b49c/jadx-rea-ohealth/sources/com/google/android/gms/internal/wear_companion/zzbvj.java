package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.selects.OnTimeoutKt;
import kotlinx.coroutines.selects.SelectImplementation;

/* loaded from: classes3.dex */
final class zzbvj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbvt zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ Job zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbvj(zzbvt zzbvtVar, long j, Job job, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbvtVar;
        this.zzc = j;
        this.zzd = job;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbvj(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbvj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x01a0, code lost:
    
        if (r1.doSelect(r13) == r0) goto L39;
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
        zzbvt zzbvtVar = this.zzb;
        String str = zzbvtVar.zzi;
        this.zza = 1;
        obj = zzbvtVar.zzu(str, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        Boolean bool = (Boolean) obj;
        if (Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
            zzbvt zzbvtVar2 = this.zzb;
            String[] strArrZzg = zzbvtVar2.zzg();
            if (Log.isLoggable(strArrZzg[0], 4)) {
                for (String str2 : StringsKt.chunked("GMS confirmed no restore session ongoing", (4063 - strArrZzg[1].length()) - strArrZzg[0].length())) {
                    String str3 = strArrZzg[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.i(strArrZzg[0], sb.toString());
                }
            }
            zzbvtVar2.zzv();
            return Unit.INSTANCE;
        }
        zzbvt zzbvtVar3 = this.zzb;
        long jZzt = zzbvtVar3.zzt(this.zzc, bool);
        if (!Duration.m6240isPositiveimpl(jZzt)) {
            String[] strArrZzg2 = zzbvtVar3.zzg();
            if (Log.isLoggable(strArrZzg2[0], 4)) {
                for (String str4 : StringsKt.chunked("Force status to be FINISHED due to non-positive timeout: ".concat(String.valueOf(Duration.m6253toStringimpl(jZzt))), (4063 - strArrZzg2[1].length()) - strArrZzg2[0].length())) {
                    String str5 = strArrZzg2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.i(strArrZzg2[0], sb2.toString());
                }
            }
            zzbvtVar3.zzv();
            return Unit.INSTANCE;
        }
        String[] strArrZzg3 = zzbvtVar3.zzg();
        if (Log.isLoggable(strArrZzg3[0], 4)) {
            for (String str6 : StringsKt.chunked("Schedule timeout for restore finish: ".concat(String.valueOf(Duration.m6253toStringimpl(jZzt))), (4063 - strArrZzg3[1].length()) - strArrZzg3[0].length())) {
                String str7 = strArrZzg3[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb3.append(str7);
                sb3.append(" ");
                sb3.append(str6);
                Log.i(strArrZzg3[0], sb3.toString());
            }
        }
        Job job = this.zzd;
        SelectImplementation selectImplementation = new SelectImplementation(get$context());
        selectImplementation.invoke(job.getOnJoin(), new zzbvh(zzbvtVar3, null));
        OnTimeoutKt.m6439onTimeout8Mi8wO0(selectImplementation, jZzt, new zzbvi(zzbvtVar3, null));
        this.zza = 2;
    }
}
