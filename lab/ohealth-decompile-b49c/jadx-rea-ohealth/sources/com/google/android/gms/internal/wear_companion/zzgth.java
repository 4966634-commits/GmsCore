package com.google.android.gms.internal.wear_companion;

import android.content.IntentSender;
import androidx.activity.ComponentActivity;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zzgth implements zzdsv {
    final /* synthetic */ IntentSender zza;
    final /* synthetic */ CancellableContinuation zzb;

    public zzgth(IntentSender intentSender, CancellableContinuation cancellableContinuation) {
        this.zza = intentSender;
        this.zzb = cancellableContinuation;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsv
    public final void zza(ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        registry.zza("cdm_permission_sync_consent_result_key", activity, new ActivityResultContracts.StartIntentSenderForResult(), new zzgtg(activity, this.zzb)).launch(new IntentSenderRequest.Builder(this.zza).build());
    }
}
