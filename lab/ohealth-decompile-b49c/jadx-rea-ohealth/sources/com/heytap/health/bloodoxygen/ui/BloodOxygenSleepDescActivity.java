package com.heytap.health.bloodoxygen.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.bloodoxygen.R$layout;
import com.heytap.health.bloodoxygen.R$string;
import com.heytap.health.health_base.R$menu;

/* loaded from: classes8.dex */
public class BloodOxygenSleepDescActivity extends BaseActivity {
    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.lib_base_top_to_bottom_in, R$anim.lib_base_top_to_bottom_out);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(bundle);
        setContentView(R$layout.health_blood_oxygen_activity_respiratory_quality_description);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R$string.health_blood_oxygen_sleep_breath_quality_title);
        cOUIToolbar.setIsTitleCenterStyle(true);
        initToolbar(this, cOUIToolbar, true);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        getMenuInflater().inflate(R$menu.health_base_menu_action_cancel, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == com.heytap.health.health_base.R$id.cancel_select) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
