package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.gms.wearable.WearBackupClient;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.settings.backup.BackupSettingsModel;
import com.oplus.aiunit.vision.nkm;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfzi implements BackupSettingsModel {
    private static final zzfzf zzd = new zzfzf(null);
    public WearBackupClient zza;
    public zzdsw zzb;
    public PackageManager zzc;
    private final String zze;
    private final CoroutineDispatcher zzf;
    private final String[] zzg;
    private final zzdrl zzh;

    public zzfzi(String nodeId, CoroutineDispatcher mainDispatcher, zzdrl featureFlags) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zze = nodeId;
        this.zzf = mainDispatcher;
        this.zzh = featureFlags;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzg = zzbnfVar.zza("BackupSettingsModel", sb.toString());
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzfzi.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
    }

    private final SingleValueStream zzf(nkm nkmVar, Object obj) {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzf), null, null, new zzfzh(zzbpeVar, nkmVar, obj, null), 3, null);
        return zzbpeVar.zzc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzg(ComponentActivity componentActivity, zzfzi zzfziVar, zzbpe zzbpeVar, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        componentActivity.finish();
        int resultCode = activityResult.getResultCode();
        if (resultCode == -1 || resultCode == 0) {
            String[] strArr = zzfziVar.zzg;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                for (String str : StringsKt.chunked("Backup settings activity finished.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zzbpeVar.zzb(SuccessOrFailure.SUCCESS);
            return;
        }
        String[] strArr2 = zzfziVar.zzg;
        if (Log.isLoggable(strArr2[0], 6)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(resultCode).length() + 59);
            sb2.append("Backup settings activity returned with error. Result code: ");
            sb2.append(resultCode);
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.e(strArr2[0], sb3.toString());
            }
        }
        zzbpeVar.zzb(SuccessOrFailure.FAILURE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzh(final zzfzi zzfziVar, final zzbpe zzbpeVar, final ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher activityResultLauncherZza = registry.zza("GMS_BACKUP_SETTING_KEY", activity, new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzfzb
            @Override // androidx.activity.result.ActivityResultCallback
            public final /* synthetic */ void onActivityResult(Object obj) {
                zzfzi.zzg(activity, zzfziVar, zzbpeVar, (ActivityResult) obj);
            }
        });
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.wearable.backup.phone.BackupSettingsActivity"));
        intent.addFlags(67108864);
        intent.putExtra("node_id", zzfziVar.zze);
        String[] strArr = zzfziVar.zzg;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Launching backup settings activity.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        activityResultLauncherZza.launch(intent);
    }

    @Override // com.google.android.libraries.wear.companion.settings.backup.BackupSettingsModel
    public final SingleValueStream<Boolean> isBackupEnabled() {
        if (zzcpw.zza(zzb(), 231912000L)) {
            nkm<Boolean> nkmVarIsBackupEnabled = zza().isBackupEnabled(this.zze);
            Intrinsics.checkNotNullExpressionValue(nkmVarIsBackupEnabled, "isBackupEnabled(...)");
            return zzf(nkmVarIsBackupEnabled, Boolean.FALSE);
        }
        String[] strArr = this.zzg;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("GMS version too low, isBackupEnabled=false", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        return new zzbpe(Boolean.FALSE).zzc();
    }

    @Override // com.google.android.libraries.wear.companion.settings.backup.BackupSettingsModel
    public final SingleValueStream<Boolean> isBackupSettingsSupported() {
        if (!zzcpw.zza(zzb(), 231905000L)) {
            String[] strArr = this.zzg;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("GMS version too low, isBackupSettingsSupported=false", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            return new zzbpe(Boolean.FALSE).zzc();
        }
        String[] strArr2 = this.zzg;
        if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
            for (String str3 : StringsKt.chunked("Calling WearBackupClient#isCompanionBackupSettingsSupported", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.d(strArr2[0], sb2.toString());
            }
        }
        nkm<Boolean> nkmVarIsCompanionBackupSettingsSupported = zza().isCompanionBackupSettingsSupported(this.zze);
        Intrinsics.checkNotNullExpressionValue(nkmVarIsCompanionBackupSettingsSupported, "isCompanionBackupSettingsSupported(...)");
        return zzf(nkmVarIsCompanionBackupSettingsSupported, Boolean.FALSE);
    }

    @Override // com.google.android.libraries.wear.companion.settings.backup.BackupSettingsModel
    public final SingleValueStream<SuccessOrFailure> startBackupSettingsActivity() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzf), null, null, new zzfzg(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    public final WearBackupClient zza() {
        WearBackupClient wearBackupClient = this.zza;
        if (wearBackupClient != null) {
            return wearBackupClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wearBackupClient");
        return null;
    }

    public final PackageManager zzb() {
        PackageManager packageManager = this.zzc;
        if (packageManager != null) {
            return packageManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("packageManager");
        return null;
    }
}
