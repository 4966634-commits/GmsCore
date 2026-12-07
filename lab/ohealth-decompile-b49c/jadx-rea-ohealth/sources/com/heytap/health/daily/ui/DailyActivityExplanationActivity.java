package com.heytap.health.daily.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.daily.R$layout;
import com.heytap.health.daily.R$string;
import com.heytap.health.daily.viewmodel.DailyActivityExplanationViewModel;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.pqc;

/* loaded from: classes10.dex */
public class DailyActivityExplanationActivity extends BaseActivity {
    public DailyActivityExplanationViewModel i;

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
        setContentView(R$layout.health_daily_activity_explanation);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.health_daily_sport_explanation));
        initToolbar(this, cOUIToolbar, true);
        ((TextView) findViewById(com.heytap.health.daily.R$id.tv_daily_explanation_consumption)).setText(fwk.K() ? R$string.health_daily_card_consumption_kilojoule : R$string.health_daily_card_total_calorie);
        ((TextView) findViewById(com.heytap.health.daily.R$id.tv_daily_explanation_consumption_explanation)).setText(fwk.K() ? R$string.health_daily_consumption_explanations_british : R$string.health_daily_consumption_explanations);
        DailyActivityExplanationViewModel dailyActivityExplanationViewModel = (DailyActivityExplanationViewModel) new ViewModelProvider(this).get(DailyActivityExplanationViewModel.class);
        this.i = dailyActivityExplanationViewModel;
        dailyActivityExplanationViewModel.p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.is4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.pa((Boolean) obj);
            }
        });
        this.i.r(qa());
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        pqc.a().a("moduleid", -1).b();
    }

    public final void pa(Boolean bool) {
        TextView textView = (TextView) findViewById(com.heytap.health.daily.R$id.tv_daily_explanation_light_activity);
        TextView textView2 = (TextView) findViewById(com.heytap.health.daily.R$id.tv_daily_explanation_light_activity_content);
        if (textView == null || textView2 == null || bool == null) {
            return;
        }
        int i = bool.booleanValue() ? 0 : 8;
        textView.setVisibility(i);
        textView2.setVisibility(i);
    }

    public final String qa() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("extra_ssoid")) {
            String stringExtra = intent.getStringExtra("extra_ssoid");
            if (!TextUtils.isEmpty(stringExtra)) {
                return stringExtra;
            }
        }
        return bm.a().getSsoid();
    }
}
