package com.heytap.health.watch.contactsync;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import com.heytap.health.base.base.BaseIntentService;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.q44;

/* loaded from: classes2.dex */
public class CMDMainIntentService extends BaseIntentService {
    public CMDMainIntentService() {
        super("CMDMainIntentService");
    }

    public static void a(Context context, String str, boolean z) {
        q44.d("CMDMainIntentService", "sendPairResult: " + str, new Object[0]);
        Intent intent = new Intent(context, (Class<?>) CMDMainIntentService.class);
        intent.putExtra("CMD", 1);
        intent.putExtra("ACTION", str);
        intent.putExtra("RESULT", z);
        context.startService(intent);
    }

    @Override // android.app.IntentService
    public void onHandleIntent(@Nullable Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("CMD", 0);
            q44.d("CMDMainIntentService", "onHandleIntent() called with: cmd = [" + intExtra + "]", new Object[0]);
            if (intExtra != 1) {
                return;
            }
            ContactSyncPairReceiver.a(this, oea.h(intent, "ACTION"), oea.b(intent, "RESULT", false));
        }
    }
}
