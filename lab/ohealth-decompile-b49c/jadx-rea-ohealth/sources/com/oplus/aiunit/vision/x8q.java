package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.lifesense.plugin.ble.device.ancs.MediaPlayerService;

/* loaded from: classes7.dex */
public class x8q extends BroadcastReceiver {
    public final /* synthetic */ MediaPlayerService a;

    public x8q(MediaPlayerService mediaPlayerService) {
        this.a = mediaPlayerService;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws IllegalStateException {
        StringBuilder sb = new StringBuilder();
        sb.append("Broadcast >> ");
        sb.append(intent);
        MediaPlayerService.h(sb.toString() != null ? intent.getAction() : " null");
        this.a.i();
    }
}
