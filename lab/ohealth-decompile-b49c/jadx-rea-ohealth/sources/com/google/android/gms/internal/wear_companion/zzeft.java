package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.media3.common.Player;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzeft implements Player.Listener {
    final /* synthetic */ zzegc zza;
    final /* synthetic */ ProducerScope zzb;

    public zzeft(zzegc zzegcVar, ProducerScope producerScope) {
        this.zza = zzegcVar;
        this.zzb = producerScope;
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onEvents(Player player, Player.Events events) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(events, "events");
        zzjmq zzjmqVarZzb = zzjnu.zzb(Instant.now().toEpochMilli());
        Intrinsics.checkNotNullExpressionValue(zzjmqVarZzb, "fromMillis(...)");
        zzegc zzegcVar = this.zza;
        if (events.contains(5)) {
            zzegcVar.zzw = zzjmqVarZzb;
        }
        if (events.contains(7)) {
            zzegcVar.zzx = zzjmqVarZzb;
        }
        String str = zzegc.zzz;
        if (Log.isLoggable(str, 4)) {
            int size = events.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(Integer.valueOf(events.get(i)));
            }
            String strZza = zzegcVar.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 27);
            sb.append("onEvents (");
            sb.append(strZza);
            sb.append(", Player.Events=[");
            Iterator<String> it = StringsKt.chunked(CollectionsKt.joinToString$default(arrayList, null, sb.toString(), "])", 0, null, null, 57, null), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(this.zzb, events);
        if (!ChannelResult.m6388isSuccessimpl(objTrySendBlocking) && !ChannelResult.m6386isClosedimpl(objTrySendBlocking)) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
