package com.google.android.libraries.wear.companion.contacts.impl;

import android.content.Context;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.android.gms.internal.wear_companion.zzbmh;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcny;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcxy;
import com.google.android.gms.internal.wear_companion.zzcyb;
import com.google.android.gms.internal.wear_companion.zzcyc;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u00102\u001a\u000203H\u0096@¢\u0006\u0002\u00104J\u000e\u00105\u001a\u000206H\u0082@¢\u0006\u0002\u00104J\u0016\u00107\u001a\u0002062\u0006\u0010\u0014\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u00108R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006:"}, d2 = {"Lcom/google/android/libraries/wear/companion/contacts/impl/ContactsSyncPeriodicWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "ioCoroutineDispatcher", "Lcom/google/android/libraries/wear/common/coroutine/IoCoroutineDispatcher;", "getIoCoroutineDispatcher", "()Lcom/google/android/libraries/wear/common/coroutine/IoCoroutineDispatcher;", "setIoCoroutineDispatcher", "(Lcom/google/android/libraries/wear/common/coroutine/IoCoroutineDispatcher;)V", "contactsSyncer", "Lcom/google/android/libraries/wear/companion/contacts/ContactsSyncer;", "getContactsSyncer", "()Lcom/google/android/libraries/wear/companion/contacts/ContactsSyncer;", "setContactsSyncer", "(Lcom/google/android/libraries/wear/companion/contacts/ContactsSyncer;)V", "watchSyncEligibilityChecker", "Lcom/google/android/libraries/wear/companion/contacts/internal/WatchSyncEligibilityChecker;", "getWatchSyncEligibilityChecker", "()Lcom/google/android/libraries/wear/companion/contacts/internal/WatchSyncEligibilityChecker;", "setWatchSyncEligibilityChecker", "(Lcom/google/android/libraries/wear/companion/contacts/internal/WatchSyncEligibilityChecker;)V", "eventLogger", "Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "getEventLogger", "()Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "setEventLogger", "(Lcom/google/android/libraries/wear/common/telemetry/EventLogger;)V", "contactsSyncRequestSender", "Lcom/google/android/libraries/wear/companion/contacts/internal/ContactsSyncRequestSender;", "getContactsSyncRequestSender", "()Lcom/google/android/libraries/wear/companion/contacts/internal/ContactsSyncRequestSender;", "setContactsSyncRequestSender", "(Lcom/google/android/libraries/wear/companion/contacts/internal/ContactsSyncRequestSender;)V", "contactSyncConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/ContactSyncConfiguration;", "getContactSyncConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/ContactSyncConfiguration;", "setContactSyncConfiguration", "(Lcom/google/android/libraries/wear/companion/init/configuration/ContactSyncConfiguration;)V", "watchSyncCapabilityChecker", "Lcom/google/android/libraries/wear/companion/contacts/internal/WatchSyncCapabilityChecker;", "getWatchSyncCapabilityChecker", "()Lcom/google/android/libraries/wear/companion/contacts/internal/WatchSyncCapabilityChecker;", "setWatchSyncCapabilityChecker", "(Lcom/google/android/libraries/wear/companion/contacts/internal/WatchSyncCapabilityChecker;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFullSyncV2Supported", "", "shouldReschedulePeriodicFullSync", "(Lcom/google/android/libraries/wear/companion/contacts/internal/WatchSyncEligibilityChecker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "WorkerSubcomponent", "java.com.google.android.libraries.wear.companion.contacts.impl_impl"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ContactsSyncPeriodicWorker extends CoroutineWorker {
    public zzbmh zza;
    public zzcxc zzb;
    public zzcyc zzc;
    public zzbpj zzd;
    public zzcxy zze;
    public ContactSyncConfiguration zzf;
    public zzcyb zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsSyncPeriodicWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009d, code lost:
    
        if (r14 == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(zzcyc zzcycVar, Continuation continuation) {
        zzat zzatVar;
        if (continuation instanceof zzat) {
            zzatVar = (zzat) continuation;
            int i = zzatVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzatVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzatVar = new zzat(this, continuation);
            }
        }
        Object objZza = zzatVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzatVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            zzcyb zzcybVarZzd = zzd();
            zzatVar.zza = zzcycVar;
            zzatVar.zzd = 1;
            objZza = zzcybVarZzd.zza(zzatVar);
            if (objZza != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZza);
            return Boxing.boxBoolean(!((Boolean) objZza).booleanValue());
        }
        zzcycVar = (zzcyc) zzatVar.zza;
        ResultKt.throwOnFailure(objZza);
        if (!((Boolean) objZza).booleanValue()) {
            zzbpj.zzb(zza(), zzcny.zzm, null, 0L, 6, null);
            String str = zzau.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Periodic full sync is not supported on watch.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            return Boxing.boxBoolean(true);
        }
        zzatVar.zza = null;
        zzatVar.zzd = 2;
        objZza = zzcycVar.zzb(zzatVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doWork(Continuation continuation) {
        zzar zzarVar;
        zzdss zzdssVar;
        if (continuation instanceof zzar) {
            zzarVar = (zzar) continuation;
            int i = zzarVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzarVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzarVar = new zzar(this, continuation);
            }
        }
        Object objWithContext = zzarVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzarVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(ContactsSyncPeriodicWorker.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            String str = zzau.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Scheduling periodic sync for all contacts.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbmh zzbmhVar = this.zza;
            if (zzbmhVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ioCoroutineDispatcher");
                zzbmhVar = null;
            }
            CoroutineDispatcher coroutineDispatcherZza = zzbmhVar.zza();
            zzas zzasVar = new zzas(this, null);
            zzarVar.zzc = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherZza, zzasVar, zzarVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return (ListenableWorker.Result) objWithContext;
    }

    public final zzbpj zza() {
        zzbpj zzbpjVar = this.zzd;
        if (zzbpjVar != null) {
            return zzbpjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventLogger");
        return null;
    }

    public final zzcxy zzb() {
        zzcxy zzcxyVar = this.zze;
        if (zzcxyVar != null) {
            return zzcxyVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactsSyncRequestSender");
        return null;
    }

    public final ContactSyncConfiguration zzc() {
        ContactSyncConfiguration contactSyncConfiguration = this.zzf;
        if (contactSyncConfiguration != null) {
            return contactSyncConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactSyncConfiguration");
        return null;
    }

    public final zzcyb zzd() {
        zzcyb zzcybVar = this.zzg;
        if (zzcybVar != null) {
            return zzcybVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("watchSyncCapabilityChecker");
        return null;
    }
}
