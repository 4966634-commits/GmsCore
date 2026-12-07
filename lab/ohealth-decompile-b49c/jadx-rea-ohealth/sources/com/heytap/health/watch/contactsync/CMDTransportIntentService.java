package com.heytap.health.watch.contactsync;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.base.BaseIntentService;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.q44;

/* loaded from: classes2.dex */
public class CMDTransportIntentService extends BaseIntentService {
    public CMDTransportIntentService() {
        super("CMDTransportIntentService");
    }

    public static void a(Context context) {
        Intent intent = new Intent(context, (Class<?>) CMDTransportIntentService.class);
        intent.putExtra("CMD", 2);
        context.startService(intent);
    }

    public static void b(Context context) {
        Intent intent = new Intent(context, (Class<?>) CMDTransportIntentService.class);
        intent.putExtra("CMD", 1);
        context.startService(intent);
    }

    public static void c(Context context) {
        Intent intent = new Intent(context, (Class<?>) CMDTransportIntentService.class);
        intent.putExtra("CMD", 7);
        context.startService(intent);
    }

    public static void d(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) CMDTransportIntentService.class);
        intent.putExtra("CMD", 6);
        intent.putExtra(IDeviceEvent.FLAG_MAC, str);
        context.startService(intent);
    }

    public static void e(Context context) {
        Intent intent = new Intent(context, (Class<?>) CMDTransportIntentService.class);
        intent.putExtra("CMD", 8);
        context.startService(intent);
    }

    public static void f(Context context) {
        Intent intent = new Intent(context, (Class<?>) CMDTransportIntentService.class);
        intent.putExtra("CMD", 5);
        context.startService(intent);
    }

    public static void g(Context context) {
        Intent intent = new Intent(context, (Class<?>) CMDTransportIntentService.class);
        intent.putExtra("CMD", 4);
        context.startService(intent);
    }

    public static void h(Context context) {
        Intent intent = new Intent(context, (Class<?>) CMDTransportIntentService.class);
        intent.putExtra("CMD", 3);
        context.startService(intent);
    }

    @Override // android.app.IntentService
    public void onHandleIntent(@Nullable Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("CMD", 0);
            q44.d("CMDTransportIntentService", "onHandleIntent() called with: cmd = [" + intExtra + "]", new Object[0]);
            switch (intExtra) {
                case 1:
                    a.t(this).G();
                    a.t(this).l(6);
                    break;
                case 3:
                    a.t(this).G();
                    a.t(this).l(1);
                    break;
                case 4:
                    a.t(this).k(1);
                    break;
                case 5:
                    a.t(this).o(1);
                    break;
                case 6:
                    String strH = oea.h(intent, IDeviceEvent.FLAG_MAC);
                    if (!TextUtils.isEmpty(strH)) {
                        a.t(this).p(strH, true, 14);
                        break;
                    }
                    break;
                case 7:
                    a.t(this).l(8);
                    break;
                case 8:
                    a.t(this).R();
                    break;
                case 9:
                    a.t(this).S(intent.getIntExtra("syncmodel", 0));
                    break;
                case 10:
                    a.t(this).X(14);
                    a.t(this).S(intent.getIntExtra("syncmodel", 0));
                    break;
            }
        }
    }
}
