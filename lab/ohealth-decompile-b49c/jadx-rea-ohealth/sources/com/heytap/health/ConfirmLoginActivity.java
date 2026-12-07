package com.heytap.health;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.international.R;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.e7o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xs9;

@Route(path = "/app/ConfirmLoginActivity")
/* loaded from: classes8.dex */
public class ConfirmLoginActivity extends BaseActivity implements xs9 {
    public COUIButton i;
    public TextView j;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (wrc.f(((BaseActivity) ConfirmLoginActivity.this).mContext)) {
                bm.a().k(ConfirmLoginActivity.this);
            } else {
                u1.c().a("/app/NetAnomalyActivity").navigation();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(String str) {
        f2b.o("ConfirmLoginActivity", "onLoginFailed" + str);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() {
        bt.j().i();
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Q6() {
        f2b.o("ConfirmLoginActivity", "onLoginSuccess()");
        e7o.h(this);
        hnh.l().D("has_launched", true);
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        bt.j().i();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.app_activity_confirm_login);
        u1.c().e(this);
        bm.a().w(this);
        TextView textView = (TextView) findViewById(R.id.username);
        this.j = textView;
        textView.setText(bm.a().i());
        this.j.setVisibility(TextUtils.isEmpty(bm.a().v()) ? 8 : 0);
        COUIButton cOUIButton = (COUIButton) findViewById(R.id.app_login);
        this.i = cOUIButton;
        cOUIButton.setOnClickListener(new a());
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        bm.a().t(this);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void onLogout() {
        bt.j().i();
    }
}
