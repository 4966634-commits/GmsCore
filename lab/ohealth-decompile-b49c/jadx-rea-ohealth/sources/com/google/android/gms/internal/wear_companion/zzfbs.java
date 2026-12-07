package com.google.android.gms.internal.wear_companion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzfbs extends BroadcastReceiver {
    final /* synthetic */ ProducerScope zza;
    final /* synthetic */ zzfca zzb;

    public zzfbs(ProducerScope producerScope, zzfca zzfcaVar) {
        this.zza = producerScope;
        this.zzb = zzfcaVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -2128145023) {
                if (iHashCode != -1454123155) {
                    if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                        ChannelResult.m6378boximpl(this.zza.mo6364trySendJP2dKIU(Boolean.FALSE));
                        return;
                    }
                } else if (action.equals("android.intent.action.SCREEN_ON")) {
                    ChannelResult.m6378boximpl(this.zza.mo6364trySendJP2dKIU(Boolean.valueOf(this.zzb.zzd.isKeyguardLocked())));
                    return;
                }
            } else if (action.equals("android.intent.action.SCREEN_OFF")) {
                ChannelResult.m6378boximpl(this.zza.mo6364trySendJP2dKIU(Boolean.TRUE));
                return;
            }
        }
        String str = zzfcb.zza;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Unknown action: ".concat(String.valueOf(intent != null ? intent.getAction() : null)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        Unit unit = Unit.INSTANCE;
    }
}
