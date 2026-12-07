package com.heytap.health.watchpair.oversea.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;
import com.oplus.aiunit.vision.dxg;

/* loaded from: classes2.dex */
public class DeviceAddFailedActivity extends BaseActivity {

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceAddFailedActivity.this.finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_device_add_failed);
        TextView textView = (TextView) findViewById(R$id.cancel_btn);
        TextView textView2 = (TextView) findViewById(R$id.title);
        TextView textView3 = (TextView) findViewById(R$id.right_btn);
        textView2.setVisibility(8);
        textView3.setVisibility(8);
        textView.setText(R$string.oobe_pair_fail_close);
        textView.setOnClickListener(new a());
        dxg.f("610130");
    }
}
