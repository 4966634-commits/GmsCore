package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import com.heytap.health.settings.me.setting.LocalPrivacyStatementActivity;

/* loaded from: classes11.dex */
public class c6l {
    public static Intent a(Context context) {
        String strA = nl0.a(context);
        nl0.e(strA);
        Intent intent = new Intent(context, (Class<?>) LocalPrivacyStatementActivity.class);
        intent.putExtra("statement_type_extra", 0);
        intent.putExtra("country_code_extra", strA);
        return intent;
    }

    public static Intent b(Context context) {
        String strA = nl0.a(context);
        nl0.e(strA);
        Intent intent = new Intent(context, (Class<?>) LocalPrivacyStatementActivity.class);
        intent.putExtra("statement_type_extra", 1);
        intent.putExtra("country_code_extra", strA);
        return intent;
    }
}
