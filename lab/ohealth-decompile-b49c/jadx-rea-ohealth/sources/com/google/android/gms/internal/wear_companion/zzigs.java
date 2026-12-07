package com.google.android.gms.internal.wear_companion;

import androidx.activity.ComponentActivity;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zzigs implements zzdsv {
    final /* synthetic */ String zza;
    final /* synthetic */ ActivityResultContract zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ zziic zzd;
    final /* synthetic */ CancellableContinuation zze;

    public zzigs(String str, ActivityResultContract activityResultContract, int i, zziic zziicVar, CancellableContinuation cancellableContinuation) {
        this.zza = str;
        this.zzb = activityResultContract;
        this.zzc = i;
        this.zzd = zziicVar;
        this.zze = cancellableContinuation;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsv
    public final void zza(ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        zzigr zzigrVar = new zzigr(activity, this.zzd, this.zze);
        registry.zza(this.zza, activity, this.zzb, zzigrVar).launch(PickVisualMediaRequestKt.PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, this.zzc, true, ActivityResultContracts.PickVisualMedia.DefaultTab.PhotosTab.INSTANCE));
    }
}
