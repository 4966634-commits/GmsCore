package com.heytap.health.base.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$layout;

/* loaded from: classes8.dex */
public class ToolbarActivity extends BaseActivity {
    public COUIToolbar i;
    public FrameLayout j;

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void oa() {
        if (this.i != null) {
            return;
        }
        super.setContentView(R$layout.lib_base_activity_toolbar);
        this.i = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.j = (FrameLayout) findViewById(R$id.content_layout);
    }

    public void pa(String str, boolean z) {
        oa();
        this.i.setTitle(str);
        initToolbar(this.i, z);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        oa();
        this.j.removeAllViews();
        LayoutInflater.from(this).inflate(i, this.j);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        oa();
        this.j.removeAllViews();
        this.j.addView(view, -1, -1);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        oa();
        this.j.removeAllViews();
        this.j.addView(view, layoutParams);
    }
}
