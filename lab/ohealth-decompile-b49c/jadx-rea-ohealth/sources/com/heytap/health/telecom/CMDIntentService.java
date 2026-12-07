package com.heytap.health.telecom;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes11.dex */
public class CMDIntentService extends IntentService {
    public CMDIntentService() {
        super("TelHealth.CMDIntentService");
    }

    public static void a(Context context) {
        try {
            Intent intent = new Intent(context, (Class<?>) CMDIntentService.class);
            intent.putExtra("CMD", 1);
            context.startService(intent);
        } catch (Exception e) {
            f2b.c("TelHealth.CMDIntentService", "sendPhonePermGrantedCMD() error " + e.getMessage());
        }
    }

    public static void b(Context context) {
        try {
            Intent intent = new Intent(context, (Class<?>) CMDIntentService.class);
            intent.putExtra("CMD", 2);
            context.startService(intent);
        } catch (Exception e) {
            f2b.c("TelHealth.CMDIntentService", "sendSmsPermGrantedCMD() error " + e.getMessage());
        }
    }

    @Override // android.app.IntentService
    public void onHandleIntent(@Nullable Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("CMD", 0);
            f2b.o("TelHealth.CMDIntentService", "onHandleIntent() called with: cmd = [" + intExtra + "]");
            if (intExtra != 1) {
                return;
            }
            PhoneTelecomUtils.e(this, true);
            PhoneTelecomUtils.h(this);
        }
    }
}
