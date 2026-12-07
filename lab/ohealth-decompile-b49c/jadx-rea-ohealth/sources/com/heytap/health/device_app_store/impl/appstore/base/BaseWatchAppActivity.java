package com.heytap.health.device_app_store.impl.appstore.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.ep9;
import com.oplus.aiunit.vision.qf1;

/* loaded from: classes10.dex */
public abstract class BaseWatchAppActivity<V extends ep9, P extends qf1<V>> extends BaseActivity implements ep9 {
    public final String i = getClass().getSimpleName();
    public Activity j;
    public P k;

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public abstract int oa();

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.j = this;
        setContentView(oa());
        P p = (P) ra();
        this.k = p;
        if (p != null) {
            p.a(this);
        }
        pa(getIntent());
        sa(bundle);
        qa(bundle);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        P p = this.k;
        if (p != null) {
            p.b();
        }
    }

    public void pa(Intent intent) {
        P p = this.k;
        if (p != null) {
            p.e(intent);
        }
    }

    public void qa(Bundle bundle) {
        P p = this.k;
        if (p != null) {
            p.f(bundle);
        }
    }

    public abstract P ra();

    public abstract void sa(Bundle bundle);
}
