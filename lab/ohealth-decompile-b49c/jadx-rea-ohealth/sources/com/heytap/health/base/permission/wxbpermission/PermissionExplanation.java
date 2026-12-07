package com.heytap.health.base.permission.wxbpermission;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jde;
import com.oplus.aiunit.vision.orf;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@SuppressLint({"InlinedApi"})
/* loaded from: classes8.dex */
public class PermissionExplanation extends BroadcastReceiver {
    public static final Map<String, String[]> a = new HashMap();

    static {
        a();
    }

    public static void a() {
        Map<String, String[]> map = a;
        map.put("android.permission.ACTIVITY_RECOGNITION", new String[]{jde.e("android.permission.ACTIVITY_RECOGNITION"), jde.f("android.permission.ACTIVITY_RECOGNITION")});
        map.put("android.permission.WRITE_EXTERNAL_STORAGE", new String[]{jde.e("android.permission.WRITE_EXTERNAL_STORAGE"), jde.f("android.permission.WRITE_EXTERNAL_STORAGE")});
        map.put("android.permission.READ_EXTERNAL_STORAGE", new String[]{jde.e("android.permission.READ_EXTERNAL_STORAGE"), jde.f("android.permission.READ_EXTERNAL_STORAGE")});
        map.put("android.permission.READ_MEDIA_AUDIO", new String[]{jde.e("android.permission.READ_MEDIA_AUDIO"), jde.f("android.permission.READ_MEDIA_AUDIO")});
        map.put("android.permission.READ_MEDIA_IMAGES", new String[]{jde.e("android.permission.READ_MEDIA_IMAGES"), jde.f("android.permission.READ_MEDIA_IMAGES")});
        map.put("android.permission.READ_MEDIA_VIDEO", new String[]{jde.e("android.permission.READ_MEDIA_VIDEO"), jde.f("android.permission.READ_MEDIA_VIDEO")});
        map.put("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", new String[]{jde.e("android.permission.READ_MEDIA_VISUAL_USER_SELECTED"), jde.f("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")});
        map.put("android.permission.CAMERA", new String[]{jde.e("android.permission.CAMERA"), jde.f("android.permission.CAMERA")});
        map.put("android.permission.ACCESS_FINE_LOCATION", new String[]{jde.e("android.permission.ACCESS_FINE_LOCATION"), jde.f("android.permission.ACCESS_FINE_LOCATION")});
        map.put("android.permission.ACCESS_COARSE_LOCATION", new String[]{jde.e("android.permission.ACCESS_COARSE_LOCATION"), jde.f("android.permission.ACCESS_COARSE_LOCATION")});
        map.put("android.permission.ACCESS_BACKGROUND_LOCATION", new String[]{jde.e("android.permission.ACCESS_BACKGROUND_LOCATION"), jde.f("android.permission.ACCESS_BACKGROUND_LOCATION")});
        map.put("android.permission.RECORD_AUDIO", new String[]{jde.e("android.permission.RECORD_AUDIO"), jde.f("android.permission.RECORD_AUDIO")});
        map.put("android.permission.CALL_PHONE", new String[]{jde.e("android.permission.CALL_PHONE"), jde.f("android.permission.CALL_PHONE")});
        map.put("android.permission.READ_PHONE_STATE", new String[]{jde.e("android.permission.READ_PHONE_STATE"), jde.f("android.permission.READ_PHONE_STATE")});
        map.put("android.permission.ANSWER_PHONE_CALLS", new String[]{jde.e("android.permission.ANSWER_PHONE_CALLS"), jde.f("android.permission.ANSWER_PHONE_CALLS")});
        map.put("android.permission.READ_CONTACTS", new String[]{jde.e("android.permission.READ_CONTACTS"), jde.f("android.permission.READ_CONTACTS")});
        map.put("android.permission.READ_CALL_LOG", new String[]{jde.e("android.permission.READ_CALL_LOG"), jde.f("android.permission.READ_CALL_LOG")});
        map.put("android.permission.SEND_SMS", new String[]{jde.e("android.permission.SEND_SMS"), jde.f("android.permission.SEND_SMS")});
        map.put("android.permission.READ_CALENDAR", new String[]{jde.e("android.permission.READ_CALENDAR"), jde.f("android.permission.READ_CALENDAR")});
        map.put("android.permission.WRITE_CALENDAR", new String[]{jde.e("android.permission.WRITE_CALENDAR"), jde.f("android.permission.WRITE_CALENDAR")});
        map.put("android.permission.BLUETOOTH_CONNECT", new String[]{jde.e("android.permission.BLUETOOTH_CONNECT"), jde.f("android.permission.BLUETOOTH_CONNECT")});
        map.put("android.permission.BLUETOOTH_SCAN", new String[]{jde.e("android.permission.BLUETOOTH_SCAN"), jde.f("android.permission.BLUETOOTH_SCAN")});
        map.put("android.permission.SYSTEM_ALERT_WINDOW", new String[]{jde.e("android.permission.SYSTEM_ALERT_WINDOW"), jde.f("android.permission.SYSTEM_ALERT_WINDOW")});
    }

    public static String[] b(String str, int i) {
        String[] strArr = a.get(str);
        if (strArr != null) {
            try {
                strArr[1] = jde.d(i, str);
            } catch (Exception e) {
                f2b.g("PermissionExplanation", "Error is " + e.toString());
                return strArr;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[mapContent] featureId = ");
        sb.append(i);
        sb.append(",permission = ");
        sb.append(str);
        sb.append(",content = ");
        sb.append(strArr == null ? AbstractJsonLexerKt.NULL : strArr[1]);
        f2b.c("PermissionExplanation", sb.toString());
        return strArr;
    }

    public void c(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        orf.a(context, this, intentFilter, 2);
    }

    public void d(Context context) {
        context.unregisterReceiver(this);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.LOCALE_CHANGED")) {
            a.clear();
            a();
        }
    }
}
