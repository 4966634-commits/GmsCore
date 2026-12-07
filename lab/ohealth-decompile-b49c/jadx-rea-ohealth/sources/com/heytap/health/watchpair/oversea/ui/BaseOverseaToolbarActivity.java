package com.heytap.health.watchpair.oversea.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;

/* loaded from: classes2.dex */
public abstract class BaseOverseaToolbarActivity extends BaseOobeActivity {
    public FrameLayout n;
    public View o;
    public View p;

    @LayoutRes
    public abstract int Da();

    public final void Ea() {
        this.p = findViewById(R$id.container_bluetooth_error);
        this.o = findViewById(R$id.container_net_error);
        this.n = (FrameLayout) findViewById(R$id.container_common_view);
        this.n.addView(getLayoutInflater().inflate(Da(), (ViewGroup) null));
        Fa();
    }

    public void Fa() {
        this.p.setVisibility(4);
        this.o.setVisibility(4);
        this.n.setVisibility(0);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public abstract void initView();

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_base_oversea);
        Ea();
        initView();
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.oobe_health_add_device);
        initToolbar(this.mToolbar, true);
        Fa();
    }
}
