package com.google.android.libraries.wear.companion.invisibleactivity.impl;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

@VisibleForTesting
/* loaded from: classes4.dex */
public final class zze {
    final /* synthetic */ zzg zza;
    private final ActivityResultRegistry zzb;

    public zze(zzg zzgVar, ActivityResultRegistry registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.zza = zzgVar;
        this.zzb = registry;
    }

    public final ActivityResultLauncher zza(String key, LifecycleOwner lifecycleOwner, ActivityResultContract contract, ActivityResultCallback callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new zzf(this.zza, this.zzb.register(key, lifecycleOwner, contract, callback));
    }
}
