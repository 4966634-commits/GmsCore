package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainActivity;

/* loaded from: classes11.dex */
public final /* synthetic */ class yhh implements Observer {
    public final /* synthetic */ SHSettingMainActivity i;

    public /* synthetic */ yhh(SHSettingMainActivity sHSettingMainActivity) {
        this.i = sHSettingMainActivity;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.i.wb(((Integer) obj).intValue());
    }
}
