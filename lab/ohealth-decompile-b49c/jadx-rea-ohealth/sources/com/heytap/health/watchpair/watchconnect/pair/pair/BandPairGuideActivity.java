package com.heytap.health.watchpair.watchconnect.pair.pair;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicepair.ui.wearospair.PairGuideActivity;
import com.heytap.health.watchpair.R$anim;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.setting.OobeContentFragment;

/* loaded from: classes2.dex */
public class BandPairGuideActivity extends BaseActivity implements View.OnClickListener {
    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.oobe_quit_fade_in_fast, R$anim.oobe_quit_fade_out_fast);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.cancel_btn) {
            finish();
        } else if (id == R$id.health_button) {
            Intent intent = new Intent(this, (Class<?>) PairGuideActivity.class);
            intent.putExtras(getIntent().getExtras());
            startActivity(intent);
            finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(R$anim.oobe_enter_fade_in_fast, R$anim.oobe_enter_fade_out_fast);
        setContentView(R$layout.layout_oobe_pair_fragment_host);
        getSupportFragmentManager().beginTransaction().replace(R$id.oobe_pair_fragment, OobeContentFragment.INSTANCE.a(R$layout.activity_device_pair_guide), "band_pair_guide_content").commitNow();
    }
}
