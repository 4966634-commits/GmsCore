package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import androidx.work.ExistingWorkPolicy;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcyc;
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
import kotlinx.coroutines.DelayKt;

/* loaded from: classes4.dex */
final class zzu extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzv zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzu(long j, zzv zzvVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = j;
        this.zzc = zzvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzu(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:
    
        if (r10.zza(r9) == r0) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0 A[PHI: r10
  0x00a0: PHI (r10v10 java.lang.Object) = (r10v3 java.lang.Object), (r10v0 java.lang.Object) binds: [B:28:0x009e, B:6:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0102  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009e -> B:29:0x00a0). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jM6224getInWholeMillisecondsimpl;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzv zzvVar = this.zzc;
            jM6224getInWholeMillisecondsimpl = zzvVar.zzg + Duration.m6224getInWholeMillisecondsimpl(zzv.zzm);
            j = this.zzb;
            if (j >= jM6224getInWholeMillisecondsimpl) {
            }
            zzcyc zzcycVar = this.zzc.zzd;
            this.zza = 2;
            obj = zzcycVar.zza(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        if (i == 1) {
            zzcyc zzcycVar2 = this.zzc.zzd;
            this.zza = 2;
            obj = zzcycVar2.zza(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 2) {
        }
        if (!this.zzc.zzi.getAndSet(false)) {
            return Unit.INSTANCE;
        }
        zzv zzvVar2 = this.zzc;
        jM6224getInWholeMillisecondsimpl = zzvVar2.zzg + Duration.m6224getInWholeMillisecondsimpl(zzv.zzm);
        j = this.zzb;
        if (j >= jM6224getInWholeMillisecondsimpl) {
            String str = zzv.zzl;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Delaying contacts sync", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            long j2 = zzv.zzm;
            this.zza = 1;
            if (DelayKt.m6353delayVtjQ1oo(j2, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        String str2 = zzv.zzl;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Syncing contacts.", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzvVar2.zzg = j;
        zzcyc zzcycVar22 = this.zzc.zzd;
        this.zza = 2;
        obj = zzcycVar22.zza(this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        if (((Boolean) obj).booleanValue()) {
            String str3 = zzv.zzl;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it3 = StringsKt.chunked("Enqueuing contacts incremental sync work request.", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str3, it3.next());
                }
            }
            zzv zzvVar3 = this.zzc;
            zzvVar3.zze.enqueueUniqueWork("ContactsSyncOneTimeWorker", ExistingWorkPolicy.KEEP, zzvVar3.zzk);
        } else {
            zzcxc zzcxcVar = this.zzc.zzc;
            this.zza = 3;
        }
        if (!this.zzc.zzi.getAndSet(false)) {
        }
        zzv zzvVar22 = this.zzc;
        jM6224getInWholeMillisecondsimpl = zzvVar22.zzg + Duration.m6224getInWholeMillisecondsimpl(zzv.zzm);
        j = this.zzb;
        if (j >= jM6224getInWholeMillisecondsimpl) {
        }
        zzcyc zzcycVar222 = this.zzc.zzd;
        this.zza = 2;
        obj = zzcycVar222.zza(this);
        if (obj != coroutine_suspended) {
            if (((Boolean) obj).booleanValue()) {
            }
            if (!this.zzc.zzi.getAndSet(false)) {
            }
            zzv zzvVar222 = this.zzc;
            jM6224getInWholeMillisecondsimpl = zzvVar222.zzg + Duration.m6224getInWholeMillisecondsimpl(zzv.zzm);
            j = this.zzb;
            if (j >= jM6224getInWholeMillisecondsimpl) {
            }
            zzcyc zzcycVar2222 = this.zzc.zzd;
            this.zza = 2;
            obj = zzcycVar2222.zza(this);
            if (obj != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }
}
