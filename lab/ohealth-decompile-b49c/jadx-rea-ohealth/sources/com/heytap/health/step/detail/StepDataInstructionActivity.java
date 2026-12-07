package com.heytap.health.step.detail;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$string;
import com.oplus.aiunit.vision.pqc;

@Route(path = "/step/StepDataInstructionActivity")
/* loaded from: classes11.dex */
public class StepDataInstructionActivity extends BaseActivity {
    public COUIToolbar i;

    public class a implements View.OnScrollChangeListener {
        public a() {
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            if (i2 + view.getHeight() >= ((ViewGroup) view).getChildAt(0).getHeight()) {
                pqc.d().a("moduleid", 1).b();
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.step_data_instruction);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.i = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.step_steps_explain));
        initToolbar(this.i, true);
        ((ScrollView) findViewById(R$id.step_instruction_scroll)).setOnScrollChangeListener(new a());
    }
}
