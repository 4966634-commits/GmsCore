package com.heytap.sports.move.treadmill.ui.treadmill;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.base.BaseActivity;

@Route(path = "/sports/TreadmillRunningActivity")
/* loaded from: classes7.dex */
public class TreadmillRunningActivity extends BaseActivity implements Runnable {
    public String i = "TreadmillRunningActivity";

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // java.lang.Runnable
    public void run() {
    }
}
