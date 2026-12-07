package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zzbmg {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zza(List list, boolean z, Continuation continuation) {
        zzbmd zzbmdVar;
        if (continuation instanceof zzbmd) {
            zzbmdVar = (zzbmd) continuation;
            int i = zzbmdVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbmdVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbmdVar = new zzbmd(continuation);
            }
        }
        Object objCoroutineScope = zzbmdVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbmdVar.zzd;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objCoroutineScope);
                zzbmf zzbmfVar = new zzbmf(list, null);
                zzbmdVar.zza = list;
                zzbmdVar.zzb = z;
                zzbmdVar.zzd = 1;
                objCoroutineScope = CoroutineScopeKt.coroutineScope(zzbmfVar, zzbmdVar);
                if (objCoroutineScope == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = zzbmdVar.zzb;
                list = (List) zzbmdVar.zza;
                ResultKt.throwOnFailure(objCoroutineScope);
            }
            return (List) objCoroutineScope;
        } catch (zzbmj e) {
            if (z) {
                for (Deferred deferred : list) {
                    Object objZza = e.zza();
                    new StringBuilder(String.valueOf(objZza).length() + 23);
                    Objects.toString(objZza);
                    JobKt__JobKt.cancel$default(deferred, "Other task failed with ".concat(String.valueOf(objZza)), null, 2, null);
                }
            }
            Result.Companion companion = Result.INSTANCE;
            Object objZza2 = e.zza();
            Intrinsics.checkNotNull(objZza2, "null cannot be cast to non-null type E of com.google.android.libraries.wear.common.coroutine.DeferredResultExtensionsKt.awaitResults");
            return companion.createFailure(objZza2);
        }
    }
}
