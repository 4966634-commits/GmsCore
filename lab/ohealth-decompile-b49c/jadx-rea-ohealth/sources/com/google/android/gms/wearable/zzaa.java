package com.google.android.gms.wearable;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzaa extends com.google.android.gms.internal.wearable_oem.zzq {
    final /* synthetic */ WearableListenerService zza;
    private boolean zzb;
    private final zzz zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaa(WearableListenerService wearableListenerService, Looper looper) {
        super(looper);
        Objects.requireNonNull(wearableListenerService);
        this.zza = wearableListenerService;
        this.zzc = new zzz(wearableListenerService, null);
    }

    private final synchronized void zzc() {
        try {
            if (this.zzb) {
                return;
            }
            if (Log.isLoggable("WearableLS", 2)) {
                Log.v("WearableLS", "bindService: ".concat(String.valueOf(this.zza.zza())));
            }
            WearableListenerService wearableListenerService = this.zza;
            wearableListenerService.bindService(wearableListenerService.zzc(), this.zzc, 1);
            this.zzb = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void zzd(String str) {
        if (this.zzb) {
            if (Log.isLoggable("WearableLS", 2)) {
                WearableListenerService wearableListenerService = this.zza;
                int length = str.length();
                String strValueOf = String.valueOf(wearableListenerService.zza());
                StringBuilder sb = new StringBuilder(length + 17 + strValueOf.length());
                sb.append("unbindService: ");
                sb.append(str);
                sb.append(Consistents.SPLIT_DOS);
                sb.append(strValueOf);
                Log.v("WearableLS", sb.toString());
            }
            try {
                this.zza.unbindService(this.zzc);
            } catch (RuntimeException e) {
                Log.e("WearableLS", "Exception when unbinding from local service", e);
            }
            this.zzb = false;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzq
    public final void zza(Message message) {
        zzc();
        try {
            super.zza(message);
            if (hasMessages(0)) {
                return;
            }
            zzd("dispatch");
        } catch (Throwable th) {
            if (!hasMessages(0)) {
                zzd("dispatch");
            }
            throw th;
        }
    }

    public final void zzb() {
        getLooper().quit();
        zzd("quit");
    }
}
