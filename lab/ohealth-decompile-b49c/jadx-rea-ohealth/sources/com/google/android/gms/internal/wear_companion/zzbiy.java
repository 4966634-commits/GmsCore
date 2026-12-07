package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.common.util.concurrent.h;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.nkm;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes3.dex */
public final class zzbiy {
    public static final Object zza(nkm nkmVar) {
        Intrinsics.checkNotNullParameter(nkmVar, "<this>");
        return zzh(nkmVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @JvmName(name = "awaitVoidTask")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(nkm nkmVar, Continuation continuation) {
        zzbiu zzbiuVar;
        Object objZzi;
        if (continuation instanceof zzbiu) {
            zzbiuVar = (zzbiu) continuation;
            int i = zzbiuVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbiuVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzbiuVar = new zzbiu(continuation);
            }
        }
        Object obj = zzbiuVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbiuVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzbiuVar.zzb = 1;
            objZzi = zzi(nkmVar, zzbiuVar);
            if (objZzi == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzi = ((Result) obj).getZza();
        }
        if (!Result.m4803isSuccessimpl(objZzi)) {
            return objZzi;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzc(nkm nkmVar, Continuation continuation) {
        zzbiv zzbivVar;
        if (continuation instanceof zzbiv) {
            zzbivVar = (zzbiv) continuation;
            int i = zzbivVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbivVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzbivVar = new zzbiv(continuation);
            }
        }
        Object obj = zzbivVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbivVar.zzb;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        zzbivVar.zzb = 1;
        Object objZzi = zzi(nkmVar, zzbivVar);
        return objZzi == coroutine_suspended ? coroutine_suspended : objZzi;
    }

    @JvmName(name = "addOnCompleteUnitResultListener")
    public static final nkm zzd(nkm nkmVar, final Function1 block) {
        Intrinsics.checkNotNullParameter(nkmVar, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        nkmVar.c(h.a(), new lfd() { // from class: com.google.android.gms.internal.wear_companion.zzbit
            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm nkmVar2) {
                zzbiy.zzg(block, nkmVar2);
            }
        });
        return nkmVar;
    }

    public static final nkm zze(nkm nkmVar, final Function1 block) {
        Intrinsics.checkNotNullParameter(nkmVar, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        nkmVar.c(h.a(), new lfd() { // from class: com.google.android.gms.internal.wear_companion.zzbis
            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm task) {
                Intrinsics.checkNotNullParameter(task, "task");
                block.invoke(Result.m4794boximpl(zzbiy.zza(task)));
            }
        });
        return nkmVar;
    }

    public static /* synthetic */ void zzg(Function1 function1, nkm task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(task, "<this>");
        Object objZzh = zzh(task);
        if (Result.m4803isSuccessimpl(objZzh)) {
            objZzh = Unit.INSTANCE;
        }
        function1.invoke(Result.m4794boximpl(objZzh));
    }

    private static final Object zzh(nkm nkmVar) {
        if (!nkmVar.o()) {
            throw new IllegalStateException("Task is incomplete so cannot have a result.");
        }
        if (nkmVar.p()) {
            return nkmVar.l();
        }
        if (nkmVar.n()) {
            Result.Companion companion = Result.INSTANCE;
            new StringBuilder(String.valueOf(nkmVar).length() + 16);
            nkmVar.toString();
            return companion.createFailure(new CancellationException("Task cancelled: ".concat(String.valueOf(nkmVar))));
        }
        Result.Companion companion2 = Result.INSTANCE;
        Exception excK = nkmVar.k();
        Intrinsics.checkNotNull(excK);
        return companion2.createFailure(excK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzi(nkm nkmVar, Continuation continuation) {
        zzbiw zzbiwVar;
        if (continuation instanceof zzbiw) {
            zzbiwVar = (zzbiw) continuation;
            int i = zzbiwVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbiwVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbiwVar = new zzbiw(continuation);
            }
        }
        Object result = zzbiwVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbiwVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(result);
            zzbiwVar.zza = nkmVar;
            zzbiwVar.zzc = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(zzbiwVar), 1);
            cancellableContinuationImpl.initCancellability();
            nkmVar.c(h.a(), new zzbix(cancellableContinuationImpl));
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(zzbiwVar);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        return ((Result) result).getZza();
    }
}
