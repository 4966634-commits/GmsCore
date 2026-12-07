package com.heytap.health;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.international.R;

@Route(path = "/app/FAQ")
/* loaded from: classes8.dex */
public class FaqActivity extends BaseActivity implements View.OnClickListener {
    public ImageView i;
    public ImageView j;
    public ImageView k;

    private void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R.string.settings_common_questions);
        initToolbar(this.mToolbar, true);
    }

    private void initView() {
        this.i = (ImageView) findViewById(R.id.faq_6_1_img);
        this.j = (ImageView) findViewById(R.id.faq_6_2_img);
        ImageView imageView = (ImageView) findViewById(R.id.big_img);
        this.k = imageView;
        imageView.setVisibility(8);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.big_img /* 2131362066 */:
                this.k.setVisibility(8);
                break;
            case R.id.faq_6_1_img /* 2131362926 */:
                this.k.setImageResource(R.drawable.app_faq_6_1);
                this.k.setVisibility(0);
                break;
            case R.id.faq_6_2_img /* 2131362927 */:
                this.k.setImageResource(R.drawable.app_faq_6_2);
                this.k.setVisibility(0);
                break;
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.app_faq);
        initToolbar();
        initView();
    }
}
