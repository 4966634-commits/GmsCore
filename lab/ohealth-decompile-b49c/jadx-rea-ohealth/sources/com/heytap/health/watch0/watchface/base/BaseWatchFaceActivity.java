package com.heytap.health.watch0.watchface.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.hp9;
import com.oplus.aiunit.vision.qg1;

/* loaded from: classes2.dex */
public abstract class BaseWatchFaceActivity<V extends hp9, P extends qg1<V>> extends BaseActivity implements hp9 {
    public Activity i;
    public P j;

    @Override // com.oplus.aiunit.vision.hp9
    public void h() {
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.hp9
    public void l() {
    }

    public abstract View oa();

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        changeFullScreenState(isFullScreen());
        super.onCreate(bundle);
        this.i = this;
        View viewOa = oa();
        if (viewOa != null) {
            setContentView(viewOa);
        }
        P p = (P) ra();
        this.j = p;
        if (p != null) {
            p.f(this);
        }
        pa(getIntent());
        sa(bundle);
        qa(bundle);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        P p = this.j;
        if (p != null) {
            p.g();
        }
    }

    public void pa(Intent intent) {
        P p = this.j;
        if (p != null) {
            p.j(intent);
        }
    }

    public void qa(Bundle bundle) {
        P p = this.j;
        if (p != null) {
            p.k(bundle);
        }
    }

    public abstract P ra();

    public abstract void sa(Bundle bundle);
}
