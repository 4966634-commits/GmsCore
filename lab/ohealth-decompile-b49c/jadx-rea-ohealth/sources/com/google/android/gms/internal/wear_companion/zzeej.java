package com.google.android.gms.internal.wear_companion;

import android.util.LruCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class zzeej {
    private final LruCache zza;

    public zzeej(int i) {
        this.zza = new LruCache(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(int i, Function1 function1, Continuation continuation) {
        zzeei zzeeiVar;
        if (continuation instanceof zzeei) {
            zzeeiVar = (zzeei) continuation;
            int i2 = zzeeiVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzeeiVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzeeiVar = new zzeei(this, continuation);
            }
        }
        Object objInvoke = zzeeiVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzeeiVar.zzd;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            zzeeh zzeehVar = (zzeeh) this.zza.get(Boxing.boxInt(i));
            if (zzeehVar != null) {
                if (zzeehVar instanceof zzeef) {
                    return null;
                }
                if (zzeehVar instanceof zzeeg) {
                    return ((zzeeg) zzeehVar).zza();
                }
                throw new NoWhenBranchMatchedException();
            }
            zzeeiVar.zza = i;
            zzeeiVar.zzd = 1;
            objInvoke = function1.invoke(zzeeiVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = zzeeiVar.zza;
            ResultKt.throwOnFailure(objInvoke);
        }
        zzedv zzedvVar = (zzedv) objInvoke;
        this.zza.put(Boxing.boxInt(i), zzedvVar != null ? new zzeeg(zzedvVar) : zzeef.zza);
        return objInvoke;
    }
}
