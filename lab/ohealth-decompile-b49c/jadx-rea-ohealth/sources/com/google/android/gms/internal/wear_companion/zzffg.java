package com.google.android.gms.internal.wear_companion;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
final class zzffg extends Handler {
    final /* synthetic */ zzffh zza;
    private final AtomicBoolean zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzffg(zzffh zzffhVar, Looper looper) {
        super(looper);
        this.zza = zzffhVar;
        this.zzb = new AtomicBoolean(false);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            OdsaLog.d("START_TIMER");
            this.zzb.compareAndSet(false, true);
            sendMessageDelayed(obtainMessage(2, message.arg1, 0), 15000L);
        } else {
            if (i != 2) {
                return;
            }
            OdsaLog.d("STOP_TIMER");
            if (this.zzb.get()) {
                zzffh zzffhVar = this.zza;
                zzffhVar.zzb();
                zzffhVar.zzg.sendEmptyMessage(message.arg1);
            }
        }
    }

    public final void zza() {
        this.zzb.compareAndSet(true, false);
    }
}
