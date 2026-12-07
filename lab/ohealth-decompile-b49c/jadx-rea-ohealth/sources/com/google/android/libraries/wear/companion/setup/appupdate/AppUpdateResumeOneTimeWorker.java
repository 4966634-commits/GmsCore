package com.google.android.libraries.wear.companion.setup.appupdate;

import android.content.Context;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzbnu;
import com.google.android.gms.internal.wear_companion.zzbnv;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcoj;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/appupdate/AppUpdateResumeOneTimeWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$Result;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/libraries/wear/common/setup/pauseappupdates/AppUpdatePauser;", "appUpdatePauser", "Lcom/google/android/libraries/wear/common/setup/pauseappupdates/AppUpdatePauser;", "getAppUpdatePauser", "()Lcom/google/android/libraries/wear/common/setup/pauseappupdates/AppUpdatePauser;", "setAppUpdatePauser", "(Lcom/google/android/libraries/wear/common/setup/pauseappupdates/AppUpdatePauser;)V", "Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "eventLogger", "Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "getEventLogger", "()Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "setEventLogger", "(Lcom/google/android/libraries/wear/common/telemetry/EventLogger;)V", "Companion", "WorkerSubcomponent", "java.com.google.android.libraries.wear.companion.setup.appupdate_appupdate"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AppUpdateResumeOneTimeWorker extends CoroutineWorker {
    public static final zza zza = new zza(null);
    private static final String zzd;
    public zzbnv zzb;
    public zzbpj zzc;

    static {
        String strZzb = zzbne.zzb("AppUpdateResumeWorker");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUpdateResumeOneTimeWorker(Context appContext, WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doWork(Continuation continuation) {
        zzd zzdVar;
        zzdss zzdssVar;
        if (continuation instanceof zzd) {
            zzdVar = (zzd) continuation;
            int i = zzdVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdVar = new zzd(this, continuation);
            }
        }
        Object objAwait = zzdVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(AppUpdateResumeOneTimeWorker.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            String str = zzd;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("WorkManager worker resuming app updates", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbnv zzbnvVar = this.zzb;
            if (zzbnvVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appUpdatePauser");
                zzbnvVar = null;
            }
            Deferred deferredZza = zzbnvVar.zza(zzcoj.zze, zzbnu.zza);
            zzdVar.zzc = 1;
            objAwait = deferredZza.await(zzdVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        boolean zBooleanValue = ((Boolean) objAwait).booleanValue();
        String str2 = zzd;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(zBooleanValue).length() + 49);
            sb.append("WorkManager worker resumed app updates, success: ");
            sb.append(zBooleanValue);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
        return resultSuccess;
    }
}
