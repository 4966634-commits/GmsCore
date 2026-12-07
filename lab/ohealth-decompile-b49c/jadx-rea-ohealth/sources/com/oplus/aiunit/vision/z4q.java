package com.oplus.aiunit.vision;

import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;

/* loaded from: classes7.dex */
public class z4q extends PhoneStateListener {
    public final /* synthetic */ TelephonyManager a;
    public final /* synthetic */ com.lifesense.plugin.ble.a.a b;

    public z4q(com.lifesense.plugin.ble.a.a aVar, TelephonyManager telephonyManager) {
        this.b = aVar;
        this.a = telephonyManager;
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i, String str) {
        if (com.lifesense.plugin.ble.a.a.b == null) {
            return;
        }
        if (!this.b.f(i)) {
            TelephonyManager telephonyManager = this.a;
            String strC = this.b.c(i, telephonyManager != null ? telephonyManager.getCallState() : 100, str);
            m5q.c(this, strC, 3);
            x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Broadcast_Message, true, strC, null);
        }
        if (1 == i) {
            com.lifesense.plugin.ble.a.a.b.onCallStateChanged(1, str);
        } else {
            com.lifesense.plugin.ble.a.a.b.onCallStateChanged(i, str);
        }
    }
}
