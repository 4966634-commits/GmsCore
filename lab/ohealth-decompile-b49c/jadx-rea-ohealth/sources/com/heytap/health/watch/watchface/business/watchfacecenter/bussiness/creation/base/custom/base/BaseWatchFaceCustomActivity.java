package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.base;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ac0;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.dg1;
import com.oplus.aiunit.vision.gp9;
import com.oplus.aiunit.vision.gto;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.sv0;
import com.oplus.aiunit.vision.wdd;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseWatchFaceCustomActivity<E extends gto, V, P extends dg1<E, V>> extends BaseWatchFaceSyncActivity<V, P> implements gp9 {
    public LinearLayout o;
    public ImageView p;
    public RoundedImageView q;
    public View r;
    public WatchFaceView s;
    public ProgressView t;

    private void Ia() {
        Q4(0, getString(R$string.watch_face_set_it_as_cur_watch_face), 0.0f);
        this.t.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rf1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Na(view);
            }
        });
    }

    private void Ja() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.s.getLayoutParams();
        marginLayoutParams.topMargin = oth.g();
        this.s.setLayoutParams(marginLayoutParams);
        this.s.setWatchFaceInfo(((dg1) this.k).s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ka(add addVar) throws Throwable {
        addVar.onNext(((dg1) this.k).P());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void La(List list) throws Throwable {
        if (list.isEmpty()) {
            hnp.g(this.m, "custom settings data bean list is empty");
            return;
        }
        this.o.removeAllViews();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.o.addView(Pa((gto) it.next()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ma(Throwable th) throws Throwable {
        hnp.b(this.m, th.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Na(View view) {
        Qa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Oa(int i, String str, float f) {
        ProgressView progressView = this.t;
        if (progressView != null) {
            progressView.setState(i);
            this.t.f(str, f);
        }
    }

    private void initToolbar() {
        this.mToolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        Drawable navigationIcon = this.mToolbar.getNavigationIcon();
        if (navigationIcon != null) {
            DrawableCompat.setTint(navigationIcon, -1);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mToolbar.getLayoutParams();
        marginLayoutParams.topMargin = oth.g();
        this.mToolbar.setLayoutParams(marginLayoutParams);
    }

    public void Fa() {
        ml0.v(this.q, true);
        if (ml0.o(this)) {
            this.q.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        } else {
            this.q.setBackgroundColor(-1);
        }
    }

    public void Ga() {
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.tf1
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.Ka(addVar);
            }
        }).D0(pz8.a()).h0(oc0.b()).P0(sv0.b(ac0.j(this, Lifecycle.Event.ON_DESTROY)))).b(new a04() { // from class: com.oplus.aiunit.vision.vf1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.La((List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.xf1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Ma((Throwable) obj);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ha, reason: merged with bridge method [inline-methods] */
    public abstract P sa();

    @NonNull
    public abstract View Pa(E e);

    public void Q4(final int i, final String str, final float f) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.zf1
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Oa(i, str, f);
            }
        });
    }

    public void Qa() {
        ((dg1) this.k).Q();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_base_device_sync_no_toolbar, null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public View wa() {
        return View.inflate(this, R$layout.watch_face_activity_base_custom, null);
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void z6(Bundle bundle) {
        this.p = (ImageView) findViewById(R$id.iv_background);
        this.q = (RoundedImageView) findViewById(R$id.iv_content_background);
        this.r = findViewById(R$id.bottom_alpha_view);
        this.s = (WatchFaceView) findViewById(R$id.wfv_watch);
        this.o = (LinearLayout) findViewById(R$id.ly_custom_settings_root);
        this.t = (ProgressView) findViewById(R$id.progress_view);
        this.mToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        initToolbar();
        Ja();
        Ia();
        Ga();
        Fa();
    }
}
