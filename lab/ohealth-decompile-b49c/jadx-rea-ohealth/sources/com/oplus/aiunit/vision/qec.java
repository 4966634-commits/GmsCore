package com.oplus.aiunit.vision;

import androidx.annotation.StringRes;
import com.heytap.health.base.base.BaseActivity;

/* loaded from: classes8.dex */
public class qec {
    @StringRes
    public static int a(boolean z) {
        return z ? com.heytap.health.band.R$string.band_settings_unbind_hint_nfc_new : com.heytap.health.band.R$string.band_settings_unbind_hint_new;
    }

    public static void b(BaseActivity baseActivity, yb1<Object> yb1Var, String str) {
        n21.a().a(baseActivity, str, yb1Var);
        yng.c().h(str);
    }
}
