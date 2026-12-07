package com.google.android.gms.internal.wear_companion;

import android.content.Intent;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zzcwf implements zzdsv {
    final /* synthetic */ zzcwm zza;
    final /* synthetic */ StyleConfiguration zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ CancellableContinuation zzf;
    final /* synthetic */ String zzg;

    public zzcwf(zzcwm zzcwmVar, StyleConfiguration styleConfiguration, String str, boolean z, boolean z2, CancellableContinuation cancellableContinuation, String str2) {
        this.zza = zzcwmVar;
        this.zzb = styleConfiguration;
        this.zzc = str;
        this.zzd = z;
        this.zze = z2;
        this.zzf = cancellableContinuation;
        this.zzg = str2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsv
    public final void zza(ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher activityResultLauncherZza = registry.zza("GMS_PRIVACY_SETTINGS_KEY", activity, new ActivityResultContracts.StartActivityForResult(), new zzcwe(activity, this.zzf));
        zzcwm zzcwmVar = this.zza;
        Intent intentZzc = zzcwx.zzc(zzcwmVar.zzf.zza(), this.zzb, zzcwmVar.zzo, this.zzc, this.zzd, this.zze);
        String str = zzcwn.zza;
        if (Log.isLoggable(str, 4)) {
            String str2 = this.zzg;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 13 + intentZzc.toString().length() + 13);
            sb.append("[");
            sb.append(str2);
            sb.append("] Launching ");
            sb.append(intentZzc);
            sb.append(" for consents");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        activityResultLauncherZza.launch(intentZzc);
    }
}
