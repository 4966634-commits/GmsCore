package com.heytap.health.watch.watchface.business.outfits.business.match;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsAnimImageBean;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsStyleBean;
import com.heytap.health.watch.watchface.business.outfits.business.match.OutfitsWatchFaceGridViewAdapter;
import com.heytap.health.watch.watchface.business.outfits.view.zoomview.PickImageView;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.axd;
import com.oplus.aiunit.vision.bf0;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hto;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.rwd;
import com.oplus.aiunit.vision.twd;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xlo;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceMatchActivity extends BaseWatchFaceActivity<twd, rwd> implements twd, View.OnClickListener, PickImageView.a, OutfitsWatchFaceGridViewAdapter.a {
    public COUIButton A;
    public RecyclerView B;
    public OutfitsWatchFaceGridViewAdapter C;
    public OutfitsAnimImageBean D;
    public int E;
    public int F;
    public int G;
    public View l;
    public View m;
    public View n;
    public View o;
    public PickImageView p;
    public COUIButton q;
    public COUIButton r;
    public ImageView s;
    public LottieAnimationView t;
    public TextView u;
    public View v;
    public WatchFaceView w;
    public View x;
    public TextView y;
    public COUIButton z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.Qa();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.p.setPickVisible(false);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.w.setVisibility(0);
        }
    }

    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.x.setVisibility(0);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.w.setVisibility(0);
        }
    }

    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.Ma();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.x.setVisibility(0);
        }
    }

    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class g implements DialogInterface.OnClickListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            u1.c().a("/watch_face/main/edit/EditWatchPanelActivity").navigation(OutfitsWatchFaceMatchActivity.this, 2);
            dialogInterface.dismiss();
        }
    }

    private void Ea() throws Resources.NotFoundException {
        bf0.h(this.w, 0.0f, new d());
        bf0.g(this.mContext, this.B);
        bf0.a(this.y, 0.0f);
        bf0.j(this.x, 0.0f, getResources().getDimensionPixelSize(R$dimen.watch_face_margin_68), new e());
    }

    @Override // com.heytap.health.watch.watchface.business.outfits.view.zoomview.PickImageView.a
    public void C(Bitmap bitmap, int i, int i2, int i3) {
        this.E = i;
        this.F = i2;
        this.G = i3;
        OutfitsAnimImageBean outfitsAnimImageBean = new OutfitsAnimImageBean(bitmap, i, i2, i3);
        this.D = outfitsAnimImageBean;
        Da(outfitsAnimImageBean);
        ((rwd) this.k).t(bitmap);
    }

    public final void Da(OutfitsAnimImageBean outfitsAnimImageBean) {
        int radius = outfitsAnimImageBean.getRadius();
        int i = radius * 2;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        f2b.c("OutfitsWatchFaceMatchActivity", "createPickAnimImageView | outfitsAnimImageBean.getCenterX()=" + outfitsAnimImageBean.getCenterX() + " radius=" + radius);
        layoutParams.setMarginStart(outfitsAnimImageBean.getCenterX() - radius);
        layoutParams.topMargin = outfitsAnimImageBean.getCenterY() - radius;
        ImageView imageView = this.s;
        if (imageView == null) {
            ImageView imageView2 = new ImageView(this);
            this.s = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.s.setImageResource(R$drawable.watch_face_outfits_selected_side);
        } else {
            ((RelativeLayout) this.m).removeView(imageView);
        }
        this.s.setLayoutParams(layoutParams);
        ((RelativeLayout) this.m).addView(this.s);
    }

    public final void Fa() {
        this.t = (LottieAnimationView) findViewById(R$id.lav_anim);
        this.u = (TextView) findViewById(R$id.tv_generate_title);
    }

    public final void Ga() {
        this.v = findViewById(R$id.v_page_pick_content);
        this.p = (PickImageView) findViewById(R$id.ziv_photo);
        this.q = (COUIButton) findViewById(R$id.iv_back);
        this.r = (COUIButton) findViewById(R$id.iv_submit);
        this.p.setOnPickPictureListener(this);
        this.q.setOnClickListener(this);
        this.r.setOnClickListener(this);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ha, reason: merged with bridge method [inline-methods] */
    public rwd sa() {
        return new axd(this);
    }

    public final void Ia() {
        this.w = (WatchFaceView) findViewById(R$id.wfv_watch);
        this.y = (TextView) findViewById(R$id.tv_select_tips);
        this.B = (RecyclerView) findViewById(R$id.crv_photo);
        this.x = findViewById(R$id.v_control_select);
        this.z = (COUIButton) findViewById(R$id.cb_select_finish);
        this.A = (COUIButton) findViewById(R$id.cb_repeat_select);
        this.z.setOnClickListener(this);
        this.A.setOnClickListener(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.B.setLayoutManager(linearLayoutManager);
        OutfitsWatchFaceGridViewAdapter outfitsWatchFaceGridViewAdapter = new OutfitsWatchFaceGridViewAdapter(this);
        this.C = outfitsWatchFaceGridViewAdapter;
        this.B.setAdapter(outfitsWatchFaceGridViewAdapter);
        this.w.o();
        this.C.setOnItemClickListener(this);
    }

    public final /* synthetic */ void Ja(NearUIConfig.Status status) {
        View viewFindViewById = findViewById(R$id.v_root);
        View viewFindViewById2 = findViewById(R$id.ll_tips);
        View viewFindViewById3 = findViewById(R$id.v_photo_operate);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.m.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) viewFindViewById2.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) viewFindViewById3.getLayoutParams();
        if (status == NearUIConfig.Status.FOLD) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = oth.e(this);
            ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
            layoutParams3.topToBottom = viewFindViewById2.getId();
            xlo.a.a(this.m, DensityUtil.dp2px(this, 0.0f));
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
            layoutParams3.topToBottom = -1;
            xlo.a.a(this.m, DensityUtil.dp2px(this, 16.0f));
        }
        viewFindViewById.requestLayout();
    }

    public final void La() throws Resources.NotFoundException {
        dxg.f("660304");
        if (this.E != oth.a(this, 60.0f)) {
            dxg.f("660303");
        }
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.watch_face_outfits_pick_photo_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.watch_face_outfits_pick_photo_height);
        if (this.F == dimensionPixelSize / 2 && this.G == dimensionPixelSize2 / 2) {
            return;
        }
        dxg.f("660302");
    }

    public final void Ma() {
        this.n.setVisibility(8);
        this.n.setAlpha(1.0f);
        this.o.setVisibility(8);
        this.m.setVisibility(0);
        this.p.setPickVisible(true);
        this.v.setAlpha(1.0f);
        ImageView imageView = this.s;
        if (imageView != null) {
            ((RelativeLayout) this.m).removeView(imageView);
            this.s = null;
            Da(this.D);
        }
    }

    /* renamed from: Na, reason: merged with bridge method [inline-methods] */
    public final void Ka(ValueAnimator valueAnimator, int i, float f2, float f3, float f4, float f5, float f6) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i2 = (int) (i * 2 * fFloatValue);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        float f7 = 1.0f - f2;
        if (f7 == 0.0f) {
            return;
        }
        float f8 = (1.0f - fFloatValue) / f7;
        layoutParams.setMarginStart((int) (f3 - (f5 * f8)));
        layoutParams.topMargin = (int) (f4 - (f6 * f8));
        this.s.setRotation(f8 * 90.0f);
        this.s.setLayoutParams(layoutParams);
    }

    public final void Oa(View view, int i, int i2) {
        view.setVisibility(i == i2 ? 0 : 8);
    }

    public final void Pa() throws Resources.NotFoundException {
        OutfitsAnimImageBean outfitsAnimImageBean = this.D;
        if (outfitsAnimImageBean == null) {
            return;
        }
        final int radius = outfitsAnimImageBean.getRadius();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.watch_face_radius_18);
        float measuredWidth = (this.m.getMeasuredWidth() / 2) - dimensionPixelSize;
        float measuredHeight = (this.m.getMeasuredHeight() / 2) - dimensionPixelSize;
        final float centerX = this.D.getCenterX() - radius;
        final float centerY = (this.D.getCenterY() - radius) + getResources().getDimensionPixelSize(R$dimen.watch_face_outfits_pick_photo_margin_top);
        final float f2 = dimensionPixelSize / radius;
        final float f3 = centerX - measuredWidth;
        final float f4 = centerY - measuredHeight;
        bf0.c(f2, new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.owd
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.Ka(radius, f2, centerX, centerY, f3, f4, valueAnimator);
            }
        }, new a());
        bf0.a(this.v, 0.0f);
        ((rwd) this.k).v();
    }

    public final void Qa() {
        ((RelativeLayout) this.m).removeView(this.s);
        this.n.setVisibility(0);
        this.u.setVisibility(0);
        this.m.setVisibility(8);
        bf0.d(this.t);
    }

    public final void Ra() throws Resources.NotFoundException {
        bf0.h(this.w, 1.1f, new b());
        this.u.setVisibility(8);
        bf0.e(this.n, 0.0f);
        bf0.a(this.y, 1.0f);
        bf0.f(this.mContext, this.B);
        bf0.j(this.x, getResources().getDimensionPixelSize(R$dimen.watch_face_margin_68), 0.0f, new c());
    }

    @Override // com.oplus.aiunit.vision.twd
    public void T(List<OutfitsStyleBean> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        r(list.get(0).getBitmap());
        this.C.t(list);
        this.C.y(0);
        this.B.scrollToPosition(0);
    }

    @Override // com.heytap.health.watch.watchface.business.outfits.business.match.OutfitsWatchFaceGridViewAdapter.a
    public void a(int i) {
        this.C.y(i);
        ((rwd) this.k).s(i);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.twd
    public void j0() {
        new COUIAlertDialogBuilder(this).setTitle(getResources().getString(R$string.watch_face_watch_face_count_touch_max)).setMessage(String.format(Locale.getDefault(), getString(R$string.watch_face_watch_face_count_touch_max_tips), Integer.valueOf(hto.k().s()))).setPositiveButton(getString(R$string.watch_face_remove_form_my), new g()).setNegativeButton(getString(R$string.watch_face_cancel), new f()).create().show();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_outfits_match, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ((rwd) this.k).r();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ph6.d(view);
        int id = view.getId();
        if (id == R$id.iv_back) {
            ((rwd) this.k).r();
            dxg.f("660305");
            return;
        }
        if (id == R$id.iv_submit) {
            Pa();
            La();
        } else if (id == R$id.cb_select_finish) {
            ((rwd) this.k).u();
            dxg.f("660307");
        } else if (id == R$id.cb_repeat_select) {
            Ea();
            dxg.f("660308");
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((rwd) this.k).q();
    }

    @Override // com.oplus.aiunit.vision.twd
    public void q(Bitmap bitmap) {
        this.p.setImageBitmap(bitmap);
    }

    @Override // com.oplus.aiunit.vision.twd
    public void r(Bitmap bitmap) {
        this.w.setWatchFaceImage(bitmap);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        changeStatusBarStyle(0);
        fitStatusBar(false, this.mFullScreen);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        if (cOUIToolbar != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUIToolbar.getLayoutParams();
            marginLayoutParams.topMargin += oth.g();
            this.mToolbar.setLayoutParams(marginLayoutParams);
            this.mToolbar.setTitle("");
            initToolbar(this.mToolbar, true);
        }
        this.l = findViewById(R$id.v_root);
        this.m = findViewById(R$id.v_page_pick);
        this.n = findViewById(R$id.v_page_generate);
        this.o = findViewById(R$id.v_page_select);
        Ga();
        Fa();
        Ia();
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.mwd
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ja((NearUIConfig.Status) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twd
    public void w(int i) throws Resources.NotFoundException {
        f2b.c("OutfitsWatchFaceMatchActivity", " [changePage] pageType " + i);
        this.l.setBackgroundResource(i == 0 ? R$color.watch_face_base_black : R$color.watch_face_outfits_generate_background_color);
        if (i != 2) {
            Oa(this.m, 0, i);
            Oa(this.n, 1, i);
            Oa(this.o, 2, i);
            return;
        }
        bf0.i(this.t);
        Oa(this.m, 0, i);
        this.n.setVisibility(0);
        this.o.setVisibility(0);
        this.w.setVisibility(4);
        Ra();
        dxg.f("660306");
    }
}
