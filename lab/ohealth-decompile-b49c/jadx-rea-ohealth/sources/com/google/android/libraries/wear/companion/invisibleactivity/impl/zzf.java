package com.google.android.libraries.wear.companion.invisibleactivity.impl;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
final class zzf extends ActivityResultLauncher {
    final /* synthetic */ zzg zza;
    private final ActivityResultLauncher zzb;

    public zzf(zzg zzgVar, ActivityResultLauncher launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.zza = zzgVar;
        this.zzb = launcher;
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public final ActivityResultContract getContract() {
        return this.zzb.getContract();
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public final void launch(Object obj, ActivityOptionsCompat activityOptionsCompat) {
        zzg zzgVar = this.zza;
        if (zzgVar.zzd) {
            return;
        }
        zzgVar.zzd = true;
        this.zzb.launch(obj, activityOptionsCompat);
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public final void unregister() {
        this.zzb.unregister();
    }
}
