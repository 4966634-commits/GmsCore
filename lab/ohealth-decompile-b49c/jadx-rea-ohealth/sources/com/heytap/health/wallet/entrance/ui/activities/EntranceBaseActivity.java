package com.heytap.health.wallet.entrance.ui.activities;

import android.os.Bundle;
import android.view.View;
import com.heytap.health.wallet.NfcBaseActivity;
import com.oplus.aiunit.vision.stc;

/* loaded from: classes10.dex */
public abstract class EntranceBaseActivity extends NfcBaseActivity implements View.OnClickListener {

    public class a extends stc {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.stc
        public void a(View view) {
            EntranceBaseActivity.this.onClick(view);
        }
    }

    private void init() {
        ra();
        sa();
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        init();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public abstract void ra();

    public abstract void sa();

    public void ta(View view) {
        if (view != null) {
            view.setOnClickListener(new a());
        }
    }
}
