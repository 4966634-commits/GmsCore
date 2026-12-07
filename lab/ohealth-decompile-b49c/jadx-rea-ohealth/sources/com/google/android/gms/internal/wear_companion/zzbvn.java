package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Intent;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zzbvn implements zzdsv {
    final /* synthetic */ zzbvt zza;
    final /* synthetic */ CancellableContinuation zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ boolean zzd;

    public zzbvn(zzbvt zzbvtVar, CancellableContinuation cancellableContinuation, String str, boolean z, boolean z2) {
        this.zza = zzbvtVar;
        this.zzb = cancellableContinuation;
        this.zzc = str;
        this.zzd = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsv
    public final void zza(ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
        zzbvt zzbvtVar = this.zza;
        ActivityResultLauncher activityResultLauncherZza = registry.zza("GMS_RESTORE_FLOW_KEY", activity, startActivityForResult, new zzbvm(activity, zzbvtVar, this.zzb));
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.wearable.backup.phone.RestoreFlowActivity"));
        intent.putExtra("nodeId", zzbvtVar.zzi);
        intent.putExtra(AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, this.zzc);
        intent.putExtra("resume", zzbvtVar.zzk().getValue() == zzbuv.zzd);
        intent.putExtra("requireWifi", !this.zzd);
        intent.putExtra("requireCharging", true);
        activityResultLauncherZza.launch(intent);
    }
}
