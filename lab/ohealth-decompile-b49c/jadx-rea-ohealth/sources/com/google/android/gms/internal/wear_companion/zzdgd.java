package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.provisioning.odsa.CompletionStatus;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdgd {
    private zzdgd() {
        throw null;
    }

    public final int zza(CompletionStatus completionStatus) {
        Intrinsics.checkNotNullParameter(completionStatus, "completionStatus");
        if (completionStatus instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh) {
            return zziuv.zzb;
        }
        if (completionStatus instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm) {
            return zziuv.zzc;
        }
        if (completionStatus instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzn) {
            return zziuv.zzd;
        }
        if (completionStatus instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzj) {
            return zziuv.zze;
        }
        if (completionStatus instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzi) {
            return zziuv.zzf;
        }
        if (completionStatus instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zze) {
            return zziuv.zzg;
        }
        if (completionStatus instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzl) {
            return zziuv.zzh;
        }
        if (completionStatus instanceof CompletionStatus.WebViewError) {
            return zziuv.zzi;
        }
        if (completionStatus instanceof CompletionStatus.CarrierError) {
            return zziuv.zzj;
        }
        if (completionStatus instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzf) {
            return zziuv.zzk;
        }
        if (completionStatus instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzk) {
            return zziuv.zzl;
        }
        if (completionStatus instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzg) {
            return zziuv.zzm;
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ zzdgd(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
