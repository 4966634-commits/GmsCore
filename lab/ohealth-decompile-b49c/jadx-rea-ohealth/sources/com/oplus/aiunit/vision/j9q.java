package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes7.dex */
public class j9q implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ Context j;
    public final /* synthetic */ Intent k;
    public final /* synthetic */ com.lifesense.plugin.ble.a.h l;

    public j9q(com.lifesense.plugin.ble.a.h hVar, String str, Context context, Intent intent) {
        this.l = hVar;
        this.i = str;
        this.j = context;
        this.k = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        if ("android.intent.action.SCREEN_ON".equalsIgnoreCase(this.i) || "android.intent.action.SCREEN_OFF".equalsIgnoreCase(this.i)) {
            this.l.b(this.j, this.i);
        } else if ("android.bluetooth.adapter.action.STATE_CHANGED".equalsIgnoreCase(this.i)) {
            this.l.e(this.j, this.k);
        } else {
            this.l.a(this.j, this.k);
        }
    }
}
