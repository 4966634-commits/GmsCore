package com.lifesense.plugin.ble.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.autofill.HintConstants;
import androidx.media3.common.C;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.k5q;
import com.oplus.aiunit.vision.m5q;
import com.oplus.aiunit.vision.m6q;
import com.oplus.aiunit.vision.o8q;
import com.oplus.aiunit.vision.x5q;
import com.oplus.aiunit.vision.z4q;
import com.oplus.aiunit.vision.z5q;
import java.util.Date;

/* loaded from: classes7.dex */
public class a extends BroadcastReceiver {
    public static PhoneStateListener b;
    public static PhoneStateListener c;
    public static String d;
    public static String e;
    public static long f;
    public static a a = new a();
    public static Runnable g = new k5q();

    public final String c(int i, int i2, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            String str2 = z5q.a.format(new Date(System.currentTimeMillis()));
            stringBuffer.append("phoneState=" + i);
            stringBuffer.append("(" + k() + Consistents.CONTACT_DOS + i2 + ")");
            StringBuilder sb = new StringBuilder();
            sb.append("number=");
            sb.append(str);
            stringBuffer.append(sb.toString());
            stringBuffer.append("(" + l() + ")");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" >> time=");
            sb2.append(str2);
            stringBuffer.append(sb2.toString());
            return stringBuffer.toString();
        } catch (Exception unused) {
            return "phone state message exception...";
        }
    }

    public final synchronized void e(String str, String str2) {
        d = str;
        e = str2;
    }

    public final boolean f(int i) {
        return (1 == i || 1 == o8q.t().k0()) ? false : true;
    }

    public final void i(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            if (c == null && telephonyManager != null) {
                z4q z4qVar = new z4q(this, telephonyManager);
                c = z4qVar;
                telephonyManager.listen(z4qVar, 32);
            }
        } catch (Exception unused) {
            x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Broadcast_Message, true, "failed to parse phone state broadcast,has exception...", null);
        }
    }

    public final synchronized String k() {
        return d;
    }

    public final synchronized String l() {
        return e;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || b == null) {
            return;
        }
        try {
            String stringExtra = intent.getStringExtra("state");
            String stringExtra2 = intent.getStringExtra("incoming_number");
            e(stringExtra, stringExtra2);
            if (!TelephonyManager.EXTRA_STATE_RINGING.equals(stringExtra)) {
                if (m6q.o().r() != null) {
                    m6q.o().r().removeCallbacks(g);
                }
                f = 0L;
                TelephonyManager.EXTRA_STATE_OFFHOOK.equals(stringExtra);
                i(context);
                return;
            }
            String str = "phoneState=1(" + stringExtra + "),incomingNumber=" + stringExtra2 + " >>time=" + z5q.a.format(new Date(System.currentTimeMillis()));
            m5q.c(this, str, 3);
            x5q x5qVarA = x5q.a();
            com.lifesense.plugin.ble.b.a.a aVar = com.lifesense.plugin.ble.b.a.a.Broadcast_Message;
            x5qVarA.d(null, aVar, true, str, null);
            if (!TextUtils.isEmpty(stringExtra2)) {
                if (m6q.o().r() != null) {
                    m6q.o().r().removeCallbacks(g);
                }
                f = 0L;
                b.onCallStateChanged(1, stringExtra2);
                return;
            }
            if (m6q.o().r() == null) {
                x5q.a().d(null, aVar, true, "failed to handle broadcast event,is null.", null);
                return;
            }
            m6q.o().r().removeCallbacks(g);
            f = System.currentTimeMillis() / 1000;
            m6q.o().r().postDelayed(g, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        } catch (Exception e2) {
            x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Broadcast_Message, true, "failed to handle phone state broadcast.exception >>" + e2.toString(), null);
        }
    }
}
