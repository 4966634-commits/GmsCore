package com.google.android.gms.internal.wear_companion;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.pm.PackageInfoCompat;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.selects.OnTimeoutKt;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectImplementation;

/* loaded from: classes3.dex */
public final class zzcgy implements zzcgs {
    public static final zzcgv zza = new zzcgv(null);
    private static final String zzd;
    private static final long zze;
    private final zzdsw zzb;
    private final PackageManager zzc;
    private final zzdrl zzf;

    static {
        String strZzb = zzbne.zzb("LePersistent");
        zzbni.zzb(strZzb);
        zzd = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        zze = DurationKt.toDuration(10, durationUnit);
        DurationKt.toDuration(60, durationUnit);
    }

    public zzcgy(zzdsw invisibleActivityProvider, PackageManager packageManager, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzb = invisibleActivityProvider;
        this.zzc = packageManager;
        this.zzf = featureFlags;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzf(CompletableDeferred completableDeferred, ComponentActivity componentActivity, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getResultCode() == -1) {
            String str = zzd;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Successfully started LE service", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str, it2.next());
                }
            }
            completableDeferred.complete(SuccessOrFailure.SUCCESS);
        } else {
            String str2 = zzd;
            if (Log.isLoggable(str2, 6)) {
                int resultCode = it.getResultCode();
                StringBuilder sb = new StringBuilder(String.valueOf(resultCode).length() + 41);
                sb.append("Failed starting LE service. Result code: ");
                sb.append(resultCode);
                Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str2, it3.next());
                }
            }
            completableDeferred.complete(SuccessOrFailure.FAILURE);
        }
        componentActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzg(zzcgy zzcgyVar, final CompletableDeferred completableDeferred, final ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher activityResultLauncherZza = registry.zza("PERSISTENT_SERVICE_START_RESULT_KEY", activity, new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzcgt
            @Override // androidx.activity.result.ActivityResultCallback
            public final /* synthetic */ void onActivityResult(Object obj) {
                zzcgy.zzf(completableDeferred, activity, (ActivityResult) obj);
            }
        });
        Intent intent = new Intent("com.google.android.wearable.app.cn.LAUNCH_PERSISTENT_NOTIFICATION");
        intent.setPackage("com.google.android.wearable.app.cn");
        try {
            activityResultLauncherZza.launch(intent);
        } catch (ActivityNotFoundException unused) {
            String str = zzd;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Could not find LE activity", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgs
    public final boolean zza() {
        try {
            return PackageInfoCompat.getLongVersionCode(this.zzc.getPackageInfo("com.google.android.wearable.app.cn", 0)) >= 764133314;
        } catch (PackageManager.NameNotFoundException e) {
            String str = zzd;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Could not find package", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
            return false;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcgs
    public final Object zzb(Continuation continuation) {
        String str = zzd;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Triggering LE persistent service", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzdsw zzdswVar = this.zzb;
        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        zzdswVar.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzcgu
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                zzcgy.zzg(this.zza, completableDeferredCompletableDeferred$default, componentActivity, zzeVar);
            }
        });
        SelectImplementation selectImplementation = new SelectImplementation(continuation.get$context());
        selectImplementation.invoke((SelectClause1) completableDeferredCompletableDeferred$default.getOnAwait(), (Function2) new zzcgw(null));
        OnTimeoutKt.m6439onTimeout8Mi8wO0(selectImplementation, zze, new zzcgx(null));
        return selectImplementation.doSelect(continuation);
    }
}
