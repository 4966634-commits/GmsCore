package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import androidx.work.ListenableWorker;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcny;
import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcxy;
import com.google.android.gms.internal.wear_companion.zzcyc;
import com.google.android.gms.internal.wear_companion.zzjoj;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzas extends SuspendLambda implements Function2 {
    boolean zza;
    int zzb;
    final /* synthetic */ ContactsSyncPeriodicWorker zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzas(ContactsSyncPeriodicWorker contactsSyncPeriodicWorker, Continuation continuation) {
        super(2, continuation);
        this.zzc = contactsSyncPeriodicWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzas(this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzas) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c3, code lost:
    
        if (r1.zza(r14) != r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0111, code lost:
    
        if (r1.zzb(r15, r14) != r0) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f8 A[PHI: r1 r15
  0x00f8: PHI (r1v13 boolean) = (r1v12 boolean), (r1v17 boolean) binds: [B:47:0x00f6, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
  0x00f8: PHI (r15v24 java.lang.Object) = (r15v22 java.lang.Object), (r15v0 java.lang.Object) binds: [B:47:0x00f6, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        boolean z;
        zzcxc zzcxcVar;
        zzcxb zzcxbVar;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        zzcxc zzcxcVar2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ContactsSyncPeriodicWorker contactsSyncPeriodicWorker = this.zzc;
            zzcyc zzcycVar = contactsSyncPeriodicWorker.zzc;
            if (zzcycVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("watchSyncEligibilityChecker");
                zzcycVar = null;
            }
            this.zzb = 1;
            obj = contactsSyncPeriodicWorker.zzf(zzcycVar, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue) {
                    ContactsSyncPeriodicWorker contactsSyncPeriodicWorker2 = this.zzc;
                    if (contactsSyncPeriodicWorker2.zzc().getEnableFullSyncV2()) {
                        zzbpj.zzb(contactsSyncPeriodicWorker2.zza(), zzcny.zzn, null, 0L, 6, null);
                    }
                } else {
                    zzcxy zzcxyVarZzb = this.zzc.zzb();
                    this.zza = true;
                    this.zzb = 3;
                }
                z = zBooleanValue;
                zzcxcVar = this.zzc.zzb;
                if (zzcxcVar == null) {
                }
                this.zza = z;
                this.zzb = 4;
                obj = zzcxcVar2.zzb(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 3) {
                z = this.zza;
                ResultKt.throwOnFailure(obj);
                zzcxcVar = this.zzc.zzb;
                if (zzcxcVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactsSyncer");
                } else {
                    zzcxcVar2 = zzcxcVar;
                }
                this.zza = z;
                this.zzb = 4;
                obj = zzcxcVar2.zzb(this);
                if (obj != coroutine_suspended) {
                    zzcxbVar = (zzcxb) obj;
                    if (zzcxbVar.zzd() != zzjoj.SYNC_STATUS_SUCCESS) {
                    }
                    zzcxy zzcxyVarZzb2 = this.zzc.zzb();
                    this.zzb = 5;
                }
                return coroutine_suspended;
            }
            if (i != 4) {
                ResultKt.throwOnFailure(obj);
                zzbpj.zzb(this.zzc.zza(), zzcny.zzk, null, 0L, 6, null);
                str = zzau.zza;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("Finished periodic full sync task.", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                return ListenableWorker.Result.success();
            }
            z = this.zza;
            ResultKt.throwOnFailure(obj);
            zzcxbVar = (zzcxb) obj;
            if (zzcxbVar.zzd() != zzjoj.SYNC_STATUS_SUCCESS || z) {
                zzcxy zzcxyVarZzb22 = this.zzc.zzb();
                this.zzb = 5;
            }
            str = zzau.zza;
            if (Log.isLoggable(str, 4)) {
            }
            return ListenableWorker.Result.success();
        }
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            zzbpj.zzb(this.zzc.zza(), zzcny.zzl, null, 0L, 6, null);
            String str2 = zzau.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Rescheduling periodic full sync task.", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            return ListenableWorker.Result.retry();
        }
        ContactsSyncPeriodicWorker contactsSyncPeriodicWorker3 = this.zzc;
        this.zzb = 2;
        obj = contactsSyncPeriodicWorker3.zzc().getEnableFullSyncV2() ? contactsSyncPeriodicWorker3.zzd().zzb(this) : Boxing.boxBoolean(false);
        if (obj != coroutine_suspended) {
            zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue) {
            }
            z = zBooleanValue;
            zzcxcVar = this.zzc.zzb;
            if (zzcxcVar == null) {
            }
            this.zza = z;
            this.zzb = 4;
            obj = zzcxcVar2.zzb(this);
            if (obj != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }
}
