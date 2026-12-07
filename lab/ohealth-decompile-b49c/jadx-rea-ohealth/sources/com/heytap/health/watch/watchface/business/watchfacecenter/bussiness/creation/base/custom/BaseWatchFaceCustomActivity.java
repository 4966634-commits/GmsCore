package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomSettingAdapter;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ac0;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.ay1;
import com.oplus.aiunit.vision.eg1;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fp9;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.sv0;
import com.oplus.aiunit.vision.wdd;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseWatchFaceCustomActivity<V extends fp9, P extends eg1<V>> extends BaseDeviceInfoActivity<V, P> implements BaseWatchFaceCustomSettingAdapter.a, fp9 {
    public LinearLayout m;
    public ImageView n;
    public RoundedImageView o;
    public View p;
    public WatchFaceView q;
    public ProgressView r;
    public BaseWatchFaceCustomSettingAdapter s;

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

    @NonNull
    public View Da(WatchFaceCustomSettingBean watchFaceCustomSettingBean) {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.watch_face_custom_setting_layout, (ViewGroup) this.m, false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_title);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.rv_content);
        View viewFindViewById = viewInflate.findViewById(R$id.view_bottom_line);
        textView.setText(watchFaceCustomSettingBean.getTitle());
        viewFindViewById.setVisibility(watchFaceCustomSettingBean.isShowBottomLine() ? 0 : 8);
        BaseWatchFaceCustomSettingAdapter baseWatchFaceCustomSettingAdapter = new BaseWatchFaceCustomSettingAdapter(watchFaceCustomSettingBean.getIndex(), watchFaceCustomSettingBean.getType(), watchFaceCustomSettingBean.getItemBeanList());
        this.s = baseWatchFaceCustomSettingAdapter;
        baseWatchFaceCustomSettingAdapter.setOnItemClickListener(this);
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.s);
        return viewInflate;
    }

    public void Ea() {
        ml0.v(this.o, true);
        if (ml0.o(this)) {
            this.o.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        } else {
            this.o.setBackgroundColor(-1);
        }
    }

    public void Fa() {
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.uf1
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.Ja(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(sv0.b(ac0.j(this, Lifecycle.Event.ON_DESTROY)))).b(new a04() { // from class: com.oplus.aiunit.vision.wf1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Ka((List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.yf1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.La((Throwable) obj);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ga */
    public abstract P sa();

    public final void Ha() {
        Q4(0, getString(R$string.watch_face_set_it_as_cur_watch_face), 0.0f);
        this.r.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ag1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ma(view);
            }
        });
    }

    public final void Ia() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.q.getLayoutParams();
        marginLayoutParams.topMargin = oth.g();
        this.q.setLayoutParams(marginLayoutParams);
        Ta(onp.l().h());
    }

    public final /* synthetic */ void Ja(add addVar) throws Throwable {
        addVar.onNext(((eg1) this.k).t());
    }

    public final /* synthetic */ void Ka(List list) throws Throwable {
        if (list.isEmpty()) {
            f2b.v(this.l, "custom settings data bean list is empty");
            return;
        }
        this.m.removeAllViews();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.m.addView(Da((WatchFaceCustomSettingBean) it.next()));
        }
    }

    public final /* synthetic */ void La(Throwable th) throws Throwable {
        f2b.g(this.l, th.getMessage());
    }

    public final /* synthetic */ void Ma(View view) {
        Ra();
    }

    public final /* synthetic */ void Na(Bitmap bitmap, add addVar) throws Throwable {
        addVar.onNext(ay1.a(this.mContext, in1.o(bitmap, oth.e(this.mContext), oth.a(this.mContext, 225.0f)), 10.0f));
    }

    public final /* synthetic */ void Oa(Bitmap bitmap) throws Throwable {
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
            this.n.setColorFilter(Color.parseColor("#4D000000"));
        }
    }

    public final /* synthetic */ void Pa(int i, String str, float f) {
        ProgressView progressView = this.r;
        if (progressView != null) {
            progressView.setState(i);
            this.r.f(str, f);
        }
    }

    @Override // com.oplus.aiunit.vision.fp9
    public void Q4(final int i, final String str, final float f) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.sf1
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Pa(i, str, f);
            }
        });
    }

    public void Qa(final Bitmap bitmap) {
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bg1
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.Na(bitmap, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this))).d(new a04() { // from class: com.oplus.aiunit.vision.cg1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Oa((Bitmap) obj);
            }
        });
    }

    public abstract void Ra();

    public void Sa(int i) {
        BaseWatchFaceCustomSettingAdapter baseWatchFaceCustomSettingAdapter = this.s;
        if (baseWatchFaceCustomSettingAdapter != null) {
            baseWatchFaceCustomSettingAdapter.x(i);
        }
    }

    public void Ta(Proto.DeviceInfo deviceInfo) {
        this.q.setWatchFaceInfo(deviceInfo);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_base_custom, null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        changeStatusBarStyle(0);
        fitStatusBar(false, isFullScreen());
        this.n = (ImageView) findViewById(R$id.iv_background);
        this.o = (RoundedImageView) findViewById(R$id.iv_content_background);
        this.p = findViewById(R$id.bottom_alpha_view);
        this.q = (WatchFaceView) findViewById(R$id.wfv_watch);
        this.m = (LinearLayout) findViewById(R$id.ly_custom_settings_root);
        this.r = (ProgressView) findViewById(R$id.progress_view);
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        initToolbar();
        Ia();
        Ha();
        Fa();
        Ea();
    }
}
