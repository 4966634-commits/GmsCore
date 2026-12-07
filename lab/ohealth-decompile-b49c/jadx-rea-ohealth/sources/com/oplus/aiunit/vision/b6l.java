package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.international.R;

/* loaded from: classes11.dex */
public class b6l {
    public static String a() {
        return v9k.a().getString(R.string.app_ua_privacy_content_common_v1);
    }

    public static void b(Context context, int i) {
        f2b.c("StatementUtils", "start() called with: context = [" + context + "], flag = [" + i + "]");
        if (i == 0) {
            c();
        } else if (i == 1) {
            d();
        }
    }

    public static void c() {
        u1.c().a("/settings/AgreementActivity").navigation();
    }

    public static void d() {
        u1.c().a("/settings/PrivacyStatementActivity").navigation();
    }
}
