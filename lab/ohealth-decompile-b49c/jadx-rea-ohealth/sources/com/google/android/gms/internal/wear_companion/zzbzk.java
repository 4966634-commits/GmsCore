package com.google.android.gms.internal.wear_companion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.Iterator;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbzk extends BroadcastReceiver {
    final /* synthetic */ zzbzl zza;

    public zzbzk(zzbzl zzbzlVar) {
        this.zza = zzbzlVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        zzbza zzbzaVar = null;
        if (!StringsKt.equals$default(intent.getAction(), "android.bluetooth.adapter.action.STATE_CHANGED", false, 2, null)) {
            throw new IllegalArgumentException("Invalid receiver action ".concat(String.valueOf(intent.getAction())));
        }
        zzbyz zzbyzVar = zzbza.zza;
        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
        if (intExtra == Integer.MIN_VALUE) {
            zzbzaVar = zzbza.zzd;
        } else if (intExtra == 10) {
            zzbzaVar = zzbza.zzc;
        } else if (intExtra == 12) {
            zzbzaVar = zzbza.zzb;
        }
        if (zzbzaVar != null) {
            String str = zzbzl.zze;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                new StringBuilder(zzbzaVar.toString().length() + 18);
                zzbzaVar.toString();
                Iterator<String> it = StringsKt.chunked("Bluetooth status: ".concat(zzbzaVar.toString()), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            this.zza.zzc.zzb(zzbzaVar);
        }
    }
}
