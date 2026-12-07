package com.google.android.libraries.wear.companion.contacts.impl;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcyc;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/google/android/libraries/wear/companion/contacts/impl/ContactsSyncOneTimeWorker;", "Landroidx/work/CoroutineWorker;", "appContext", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "contactsSyncer", "Lcom/google/android/libraries/wear/companion/contacts/ContactsSyncer;", "getContactsSyncer", "()Lcom/google/android/libraries/wear/companion/contacts/ContactsSyncer;", "setContactsSyncer", "(Lcom/google/android/libraries/wear/companion/contacts/ContactsSyncer;)V", "watchSyncEligibilityChecker", "Lcom/google/android/libraries/wear/companion/contacts/internal/WatchSyncEligibilityChecker;", "getWatchSyncEligibilityChecker", "()Lcom/google/android/libraries/wear/companion/contacts/internal/WatchSyncEligibilityChecker;", "setWatchSyncEligibilityChecker", "(Lcom/google/android/libraries/wear/companion/contacts/internal/WatchSyncEligibilityChecker;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "WorkerSubcomponent", "java.com.google.android.libraries.wear.companion.contacts.impl_impl"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ContactsSyncOneTimeWorker extends CoroutineWorker {
    public zzcxc zza;
    public zzcyc zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsSyncOneTimeWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        if (r3.zza(r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doWork(Continuation continuation) {
        zzao zzaoVar;
        zzdss zzdssVar;
        if (continuation instanceof zzao) {
            zzaoVar = (zzao) continuation;
            int i = zzaoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzaoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzaoVar = new zzao(this, continuation);
            }
        }
        Object objZza = zzaoVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzaoVar.zzc;
        zzcxc zzcxcVar = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(ContactsSyncOneTimeWorker.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            zzcyc zzcycVar = this.zzb;
            if (zzcycVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("watchSyncEligibilityChecker");
                zzcycVar = null;
            }
            zzaoVar.zzc = 1;
            objZza = zzcycVar.zza(zzaoVar);
            if (objZza != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZza);
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
            return resultSuccess;
        }
        ResultKt.throwOnFailure(objZza);
        if (!((Boolean) objZza).booleanValue()) {
            ListenableWorker.Result resultRetry = ListenableWorker.Result.retry();
            Intrinsics.checkNotNullExpressionValue(resultRetry, "retry(...)");
            return resultRetry;
        }
        zzcxc zzcxcVar2 = this.zza;
        if (zzcxcVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactsSyncer");
        } else {
            zzcxcVar = zzcxcVar2;
        }
        zzaoVar.zzc = 2;
    }
}
