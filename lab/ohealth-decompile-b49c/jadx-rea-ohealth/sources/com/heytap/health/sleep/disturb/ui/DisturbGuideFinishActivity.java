package com.heytap.health.sleep.disturb.ui;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.health_base.R$string;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.oplus.aiunit.vision.b4e;
import com.oplus.aiunit.vision.pqc;

/* loaded from: classes11.dex */
public class DisturbGuideFinishActivity extends BaseActivity {
    public COUIButton i;
    public boolean j;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pa(View view) {
        if (this.j) {
            pqc.a().a("moduleid", 2).b();
            finish();
        } else {
            pqc.a().a("moduleid", 1).b();
            b4e.e(this);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.j) {
            setResult(-1);
        }
        super.finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.health_sleep_activity_disturb_guide_finish);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar_disturb_guide_finish);
        cOUIToolbar.setTitle("");
        initToolbar(this, cOUIToolbar, true);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.btn_disturb_guide_finish);
        this.i = cOUIButton;
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.id6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.pa(view);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        boolean zG = b4e.g();
        this.j = zG;
        if (zG) {
            this.i.setText(R$string.health_base_finish);
        } else {
            this.i.setText(R$string.health_base_go_to_authorize);
        }
    }
}
