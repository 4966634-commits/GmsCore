package com.google.android.gms.internal.wear_companion;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.ComponentActivity;
import androidx.annotation.MainThread;
import com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService;
import kotlin.jvm.internal.Intrinsics;

@TargetApi(26)
/* loaded from: classes3.dex */
public final class zzfmv implements zzfmp {
    private static final zzfmt zza = new zzfmt(null);
    private final zzcta zzb;
    private boolean zzc;
    private boolean zzd;
    private final ComponentName zze;
    private final Handler zzf;
    private final Runnable zzg;
    private zzfml zzh;

    public zzfmv(Context appContext, zzcta companionDeviceManagerWrapper) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(companionDeviceManagerWrapper, "companionDeviceManagerWrapper");
        this.zzb = companionDeviceManagerWrapper;
        this.zze = new ComponentName(appContext, (Class<?>) CompanionNotificationListenerService.class);
        this.zzf = new Handler(Looper.getMainLooper());
        this.zzg = new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzfmu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzg();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public final void zzg() {
        zzfml zzfmlVar = this.zzh;
        if (zzfmlVar != null) {
            zzfmlVar.zza.zzg();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfmp
    @MainThread
    public final void zza() {
        if (this.zzc) {
            this.zzd = true;
            this.zzf.removeCallbacks(this.zzg);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfmp
    @MainThread
    public final void zzb() {
        if (this.zzd) {
            zzfml zzfmlVar = this.zzh;
            if (zzfmlVar != null) {
                zzfmlVar.zza.zzf(this.zzb.zzb(this.zze) == zzcsy.zza);
            }
            this.zzc = false;
            this.zzd = false;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfmp
    @MainThread
    public final void zzc(ComponentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        zzcta zzctaVar = this.zzb;
        if (!zzctaVar.zza()) {
            zzg();
        }
        this.zzc = true;
        zzctaVar.zzc(this.zze);
        this.zzf.postDelayed(this.zzg, 250L);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfmp
    @MainThread
    public final void zzd() {
        this.zzh = null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfmp
    @MainThread
    public final void zze(zzfml modelListener) {
        Intrinsics.checkNotNullParameter(modelListener, "modelListener");
        this.zzh = modelListener;
    }
}
