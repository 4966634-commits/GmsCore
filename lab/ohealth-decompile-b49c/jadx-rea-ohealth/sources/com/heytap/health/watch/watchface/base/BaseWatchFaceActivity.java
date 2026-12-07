package com.heytap.health.watch.watchface.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.business.main.widget.ErrorPageView;
import com.oplus.aiunit.vision.ip9;
import com.oplus.aiunit.vision.kv4;
import com.oplus.aiunit.vision.rg1;

/* loaded from: classes2.dex */
public abstract class BaseWatchFaceActivity<V extends ip9, P extends rg1<V>> extends BaseActivity implements ErrorPageView.a, ip9 {
    public final String i = getClass().getSimpleName();
    public Activity j;
    public P k;

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        if (ua()) {
            kv4.a.c(this);
        }
        super.finish();
    }

    @Override // com.oplus.aiunit.vision.ip9
    public void h() {
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.ip9
    public void l() {
    }

    public abstract View oa();

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (ua()) {
            kv4.a.a(this);
        }
        changeFullScreenState(isFullScreen());
        super.onCreate(bundle);
        this.j = this;
        View viewOa = oa();
        if (viewOa != null) {
            setContentView(viewOa);
        }
        P p = (P) sa();
        this.k = p;
        if (p != null) {
            p.g(this);
        }
        qa(getIntent());
        ta(bundle);
        ra(bundle);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        P p = this.k;
        if (p != null) {
            p.h();
        }
    }

    @Override // com.heytap.health.watch.watchface.business.main.widget.ErrorPageView.a
    public void onRetryConnectServer(View view) {
    }

    public P pa() {
        return this.k;
    }

    public void qa(Intent intent) {
        P p = this.k;
        if (p != null) {
            p.k(intent);
        }
    }

    public void ra(Bundle bundle) {
        P p = this.k;
        if (p != null) {
            p.l(bundle);
        }
    }

    public abstract P sa();

    public abstract void ta(Bundle bundle);

    public boolean ua() {
        return va() && kv4.a.b();
    }

    public boolean va() {
        return true;
    }
}
