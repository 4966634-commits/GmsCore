package com.oplus.aiunit.vision;

import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;

/* loaded from: classes8.dex */
public interface w31 {
    default void initToolbar(BaseActivity baseActivity, COUIToolbar cOUIToolbar, boolean z) {
        if (baseActivity.allowViewSizeControl()) {
            rlo.f(baseActivity, cOUIToolbar);
        }
        baseActivity.setSupportActionBar(cOUIToolbar);
        baseActivity.getSupportActionBar().setDisplayHomeAsUpEnabled(z);
    }
}
