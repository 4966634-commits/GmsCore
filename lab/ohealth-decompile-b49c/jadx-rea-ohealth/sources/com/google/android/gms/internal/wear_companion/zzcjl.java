package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
public final class zzcjl {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Deprecated(message = "Use retry from com.google.android.libraries.wear.common.result", replaceWith = @ReplaceWith(expression = "com.google.android.libraries.wear.common.result.retry(attempts, delay = startDelayMillis.milliseconds, backoffFactor = backoffFactor, log = logger.w, block)", imports = {}))
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zza(String str, long j, long j2, double d, Function1 function1, Continuation continuation) {
        zzcjg zzcjgVar;
        if (continuation instanceof zzcjg) {
            zzcjgVar = (zzcjg) continuation;
            int i = zzcjgVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcjgVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzcjgVar = new zzcjg(continuation);
            }
        }
        zzcjg zzcjgVar2 = zzcjgVar;
        Object obj = zzcjgVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcjgVar2.zzb;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        zzcjh zzcjhVar = new zzcjh(zzbni.zzc(str));
        zzcjgVar2.zzb = 1;
        Object objZze = zze(zzcjhVar, j, j2, d, function1, zzcjgVar2);
        return objZze == coroutine_suspended ? coroutine_suspended : objZze;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Deprecated(message = "Use retry from com.google.android.libraries.wear.common.result", replaceWith = @ReplaceWith(expression = "com.google.android.libraries.wear.common.result.retry(attempts, delay = startDelayMillis.milliseconds, backoffFactor = backoffFactor, log = logger.w, block)", imports = {}))
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzdbp zzdbpVar, long j, long j2, double d, Function1 function1, Continuation continuation) {
        zzcji zzcjiVar;
        if (continuation instanceof zzcji) {
            zzcjiVar = (zzcji) continuation;
            int i = zzcjiVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcjiVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzcjiVar = new zzcji(continuation);
            }
        }
        zzcji zzcjiVar2 = zzcjiVar;
        Object obj = zzcjiVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcjiVar2.zzb;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        zzcjj zzcjjVar = new zzcjj(zzdbpVar);
        zzcjiVar2.zzb = 1;
        Object objZze = zze(zzcjjVar, j, j2, d, function1, zzcjiVar2);
        return objZze == coroutine_suspended ? coroutine_suspended : objZze;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [T, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0116 -> B:32:0x0117). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zze(Function1 function1, long j, long j2, double d, Function1 function12, Continuation continuation) {
        zzcjk zzcjkVar;
        final Ref.LongRef longRef;
        long j3;
        Object objInvoke;
        final Ref.ObjectRef objectRef;
        Function1 function13;
        Function1 function14;
        double d2;
        Ref.ObjectRef objectRef2;
        long j4;
        double d3;
        Ref.ObjectRef objectRef3;
        if (continuation instanceof zzcjk) {
            zzcjkVar = (zzcjk) continuation;
            int i = zzcjkVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcjkVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzcjkVar = new zzcjk(continuation);
            }
        }
        Object objInvoke2 = zzcjkVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcjkVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke2);
            longRef = new Ref.LongRef();
            longRef.element = j;
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            zzcjkVar.zza = function1;
            zzcjkVar.zzb = function12;
            zzcjkVar.zzg = longRef;
            zzcjkVar.zzh = objectRef4;
            zzcjkVar.zzi = objectRef4;
            j3 = j2;
            zzcjkVar.zzc = j3;
            zzcjkVar.zzd = d;
            zzcjkVar.zzf = 1;
            objInvoke = function12.invoke(zzcjkVar);
            if (objInvoke != coroutine_suspended) {
                objectRef = objectRef4;
                function13 = function12;
                function14 = function1;
                d2 = d;
                objectRef2 = objectRef;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d3 = zzcjkVar.zzd;
                j4 = zzcjkVar.zzc;
                objectRef3 = zzcjkVar.zzh;
                Ref.LongRef longRef2 = zzcjkVar.zzg;
                Function1 function15 = (Function1) zzcjkVar.zzb;
                Function1 function16 = (Function1) zzcjkVar.zza;
                ResultKt.throwOnFailure(objInvoke2);
                function14 = function16;
                function13 = function15;
                longRef = longRef2;
                longRef.element = (long) (longRef.element * d3);
                zzcjkVar.zza = function14;
                zzcjkVar.zzb = function13;
                zzcjkVar.zzg = longRef;
                zzcjkVar.zzh = objectRef3;
                zzcjkVar.zzi = objectRef3;
                zzcjkVar.zzc = j4;
                zzcjkVar.zzd = d3;
                zzcjkVar.zzf = 3;
                objInvoke2 = function13.invoke(zzcjkVar);
                if (objInvoke2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d3 = zzcjkVar.zzd;
            j4 = zzcjkVar.zzc;
            objectRef3 = zzcjkVar.zzi;
            Ref.ObjectRef objectRef5 = zzcjkVar.zzh;
            longRef = zzcjkVar.zzg;
            function13 = (Function1) zzcjkVar.zzb;
            function14 = (Function1) zzcjkVar.zza;
            ResultKt.throwOnFailure(objInvoke2);
            objectRef3.element = ((Result) objInvoke2).getZza();
            d2 = d3;
            j3 = j4;
            objectRef = objectRef5;
            if (Result.m4802isFailureimpl(objectRef.element) || longRef.element > j3) {
                return objectRef.element;
            }
            function14.invoke(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzcjf
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objectRef.element);
                    long j5 = longRef.element;
                    StringBuilder sb = new StringBuilder(String.valueOf(objM4798errorOrNullimpl).length() + 25 + String.valueOf(j5).length());
                    sb.append("Failed: ");
                    sb.append(objM4798errorOrNullimpl);
                    sb.append(". Retrying after ");
                    sb.append(j5);
                    return sb.toString();
                }
            });
            long j5 = longRef.element;
            zzcjkVar.zza = function14;
            zzcjkVar.zzb = function13;
            zzcjkVar.zzg = longRef;
            zzcjkVar.zzh = objectRef;
            zzcjkVar.zzi = null;
            zzcjkVar.zzc = j3;
            zzcjkVar.zzd = d2;
            zzcjkVar.zzf = 2;
            if (DelayKt.delay(j5, zzcjkVar) != coroutine_suspended) {
                double d4 = d2;
                objectRef3 = objectRef;
                j4 = j3;
                d3 = d4;
                longRef.element = (long) (longRef.element * d3);
                zzcjkVar.zza = function14;
                zzcjkVar.zzb = function13;
                zzcjkVar.zzg = longRef;
                zzcjkVar.zzh = objectRef3;
                zzcjkVar.zzi = objectRef3;
                zzcjkVar.zzc = j4;
                zzcjkVar.zzd = d3;
                zzcjkVar.zzf = 3;
                objInvoke2 = function13.invoke(zzcjkVar);
                if (objInvoke2 != coroutine_suspended) {
                    objectRef5 = objectRef3;
                    objectRef3.element = ((Result) objInvoke2).getZza();
                    d2 = d3;
                    j3 = j4;
                    objectRef = objectRef5;
                    if (Result.m4802isFailureimpl(objectRef.element)) {
                    }
                    return objectRef.element;
                }
            }
            return coroutine_suspended;
        }
        double d5 = zzcjkVar.zzd;
        long j6 = zzcjkVar.zzc;
        Ref.ObjectRef objectRef6 = zzcjkVar.zzi;
        Ref.ObjectRef objectRef7 = zzcjkVar.zzh;
        longRef = zzcjkVar.zzg;
        function13 = (Function1) zzcjkVar.zzb;
        function14 = (Function1) zzcjkVar.zza;
        ResultKt.throwOnFailure(objInvoke2);
        objectRef2 = objectRef6;
        objInvoke = objInvoke2;
        d2 = d5;
        j3 = j6;
        objectRef = objectRef7;
        objectRef2.element = ((Result) objInvoke).getZza();
        if (Result.m4802isFailureimpl(objectRef.element)) {
        }
        return objectRef.element;
    }
}
