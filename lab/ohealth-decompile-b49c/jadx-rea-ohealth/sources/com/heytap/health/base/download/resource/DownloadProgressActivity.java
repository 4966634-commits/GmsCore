package com.heytap.health.base.download.resource;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$layout;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gk6;
import com.oplus.aiunit.vision.ik6;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xim;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes8.dex */
public class DownloadProgressActivity extends BaseActivity implements ik6 {
    public DevicePageLayout i;
    public COUIHorizontalProgressBar j;
    public TextView k;
    public boolean l;
    public String m;
    public String n;

    @Override // com.oplus.aiunit.vision.ik6
    public void f5(List<ResourceBean> list, boolean z) {
        f2b.c("DownloadProgressActivity", "onSuccess");
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.l && !xim.z()) {
            getDelegate().setLocalNightMode(-100);
        }
        super.finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.ik6
    public void k4(float f) {
        f2b.c("DownloadProgressActivity", "onProgressChange " + f);
        int i = (int) f;
        this.j.setProgress(i);
        this.k.setText(String.format("%s%%", Integer.valueOf(i)));
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        Serializable serializableG = oea.g(getIntent(), "extra_download_config");
        if (serializableG instanceof DownloadConfig) {
            DownloadConfig downloadConfig = (DownloadConfig) serializableG;
            this.l = downloadConfig.isForceDarkMode();
            this.m = downloadConfig.getDownloadTip();
            this.n = downloadConfig.getUniqueKey();
        }
        if (this.l && !xim.z()) {
            getDelegate().setLocalNightMode(2);
        }
        super.onCreate(bundle);
        setContentView(R$layout.lib_base_activity_download_resource);
        initToolbar(this, (COUIToolbar) findViewById(R$id.toolbar), true);
        this.i = (DevicePageLayout) findViewById(R$id.device_page_layout);
        this.j = (COUIHorizontalProgressBar) findViewById(R$id.progress_bar);
        this.k = (TextView) findViewById(R$id.tv_progress);
        if (wrc.e()) {
            this.i.setCurrentPageType(DevicePageType.NORMAL);
        } else {
            this.i.setCurrentPageType(DevicePageType.NETWORK_ERROR);
        }
        if (!TextUtils.isEmpty(this.m)) {
            ((TextView) findViewById(R$id.tv_loading_tip)).setText(this.m);
        }
        this.i.findViewById(R$id.cb_retry).setVisibility(8);
        gk6.g().i(new Pair<>(this.n, this));
        setTitle("");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        gk6.g().h(this.n);
        gk6.g().i(null);
    }

    @Override // com.oplus.aiunit.vision.ik6
    public void onFail(String str) {
        f2b.c("DownloadProgressActivity", "onFail " + str);
        this.i.setCurrentPageType(DevicePageType.NETWORK_ERROR);
        this.i.findViewById(R$id.cb_retry).setVisibility(8);
    }
}
