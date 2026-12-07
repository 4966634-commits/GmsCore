package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.match;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsAnimImageBean;
import com.heytap.health.watch.watchface.business.outfits.view.zoomview.PickImageView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.delete.DeleteActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeVideoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.match.OutfitsWatchFaceGridView2Adapter;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.bf0;
import com.oplus.aiunit.vision.bwd;
import com.oplus.aiunit.vision.cwd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kwd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.rlp;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.xlo;
import java.io.IOException;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceMatch2Activity extends BaseWatchFaceActivity<cwd, bwd> implements cwd, View.OnClickListener, PickImageView.a, OutfitsWatchFaceGridView2Adapter.a {
    public OutfitsAnimImageBean A;
    public int B;
    public int C;
    public int D;
    public io.reactivex.rxjava3.disposables.a E;
    public AlertDialog F;
    public View G;
    public COUIButton H;
    public View l;
    public View m;
    public View n;
    public View o;
    public PickImageView p;
    public ImageView q;
    public LottieAnimationView r;
    public TextView s;
    public View t;
    public WatchFaceView u;
    public View v;
    public TextView w;
    public ProgressView x;
    public RecyclerView y;
    public OutfitsWatchFaceGridView2Adapter z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OutfitsWatchFaceMatch2Activity.this.bb();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatch2Activity.this.p.setPickVisible(false);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatch2Activity.this.u.setVisibility(0);
        }
    }

    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatch2Activity.this.v.setVisibility(0);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatch2Activity.this.u.setVisibility(0);
        }
    }

    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OutfitsWatchFaceMatch2Activity.this.Xa();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatch2Activity.this.v.setVisibility(0);
        }
    }

    private void Ia(OutfitsAnimImageBean outfitsAnimImageBean) {
        int radius = outfitsAnimImageBean.getRadius();
        int i = radius * 2;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        layoutParams.setMarginStart(outfitsAnimImageBean.getCenterX() - radius);
        layoutParams.topMargin = outfitsAnimImageBean.getCenterY() - radius;
        ImageView imageView = this.q;
        if (imageView == null) {
            ImageView imageView2 = new ImageView(this);
            this.q = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.q.setImageResource(R$drawable.watch_face_outfits_selected_side);
        } else {
            ((RelativeLayout) this.m).removeView(imageView);
        }
        this.q.setLayoutParams(layoutParams);
        ((RelativeLayout) this.m).addView(this.q);
    }

    private void Ma() {
        this.r = (LottieAnimationView) findViewById(R$id.lav_anim);
        this.s = (TextView) findViewById(R$id.tv_generate_title);
    }

    private void Na() {
        this.t = findViewById(R$id.v_page_pick_content);
        this.p = (PickImageView) findViewById(R$id.ziv_photo);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.iv_back);
        COUIButton cOUIButton2 = (COUIButton) findViewById(R$id.iv_submit);
        this.p.setOnPickPictureListener(this);
        cOUIButton.setOnClickListener(this);
        cOUIButton2.setOnClickListener(this);
    }

    private void Pa() {
        this.u = (WatchFaceView) findViewById(R$id.wfv_watch);
        this.w = (TextView) findViewById(R$id.tv_select_tips);
        this.v = findViewById(R$id.v_control_select);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.cb_repeat_select);
        this.H = cOUIButton;
        cOUIButton.setOnClickListener(this);
        ProgressView progressView = (ProgressView) findViewById(R$id.cb_select_finish);
        this.x = progressView;
        progressView.setState(0);
        this.x.f(this.mContext.getString(R$string.watch_face_add_new_watch_face), 0.0f);
        this.x.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wvd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Sa(view);
            }
        });
        this.y = (RecyclerView) findViewById(R$id.crv_photo);
        OutfitsWatchFaceGridView2Adapter outfitsWatchFaceGridView2Adapter = new OutfitsWatchFaceGridView2Adapter(this);
        this.z = outfitsWatchFaceGridView2Adapter;
        this.y.setAdapter(outfitsWatchFaceGridView2Adapter);
        this.z.setOnItemClickListener(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.y.setLayoutManager(linearLayoutManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ta(NearUIConfig.Status status) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void Xa() {
        this.n.setVisibility(8);
        this.n.setAlpha(1.0f);
        this.o.setVisibility(8);
        this.m.setVisibility(0);
        this.p.setPickVisible(true);
        this.t.setAlpha(1.0f);
        ImageView imageView = this.q;
        if (imageView != null) {
            ((RelativeLayout) this.m).removeView(imageView);
            this.q = null;
            Ia(this.A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya, reason: merged with bridge method [inline-methods] */
    public void Wa(ValueAnimator valueAnimator, int i, float f, float f2, float f3, float f4, float f5) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i2 = (int) (i * 2 * fFloatValue);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        float f6 = 1.0f - f;
        if (f6 == 0.0f) {
            return;
        }
        float f7 = (1.0f - fFloatValue) / f6;
        layoutParams.setMarginStart((int) (f2 - (f4 * f7)));
        layoutParams.topMargin = (int) (f3 - (f5 * f7));
        this.q.setRotation(f7 * 90.0f);
        this.q.setLayoutParams(layoutParams);
    }

    private void Za(View view, int i, int i2) {
        view.setVisibility(i == i2 ? 0 : 8);
    }

    private void ab() throws Resources.NotFoundException {
        OutfitsAnimImageBean outfitsAnimImageBean = this.A;
        if (outfitsAnimImageBean == null) {
            return;
        }
        final int radius = outfitsAnimImageBean.getRadius();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.watch_face_radius_18);
        float fE = (oth.e(this) / 2) - dimensionPixelSize;
        float dimensionPixelSize2 = (getResources().getDimensionPixelSize(R$dimen.watch_face_side_240) + getResources().getDimensionPixelSize(R$dimen.watch_face_margin_60)) - dimensionPixelSize;
        final float centerX = this.A.getCenterX() - radius;
        final float centerY = (this.A.getCenterY() - radius) + getResources().getDimensionPixelSize(R$dimen.watch_face_outfits_pick_photo_margin_top);
        final float f = dimensionPixelSize / radius;
        final float f2 = centerX - fE;
        final float f3 = centerY - dimensionPixelSize2;
        bf0.c(f, new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.vvd
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.Wa(radius, f, centerX, centerY, f2, f3, valueAnimator);
            }
        }, new a());
        bf0.a(this.t, 0.0f);
        ((bwd) this.k).q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bb() {
        ((RelativeLayout) this.m).removeView(this.q);
        this.n.setVisibility(0);
        this.s.setVisibility(0);
        this.m.setVisibility(8);
        bf0.d(this.r);
    }

    private void cb() throws Resources.NotFoundException {
        bf0.h(this.u, 1.1f, new b());
        this.s.setVisibility(8);
        bf0.e(this.n, 0.0f);
        bf0.a(this.w, 1.0f);
        bf0.a(this.G, 1.0f);
        bf0.f(this.mContext, this.y);
        bf0.j(this.v, getResources().getDimensionPixelSize(R$dimen.watch_face_margin_68), 0.0f, new c());
    }

    @Override // com.heytap.health.watch.watchface.business.outfits.view.zoomview.PickImageView.a
    public void C(Bitmap bitmap, int i, int i2, int i3) {
        hnp.a("OutfitsWatchFaceMatch2Activity", "onPick centerX " + i2 + " centerY " + i3);
        this.B = i;
        this.C = i2;
        this.D = i3;
        OutfitsAnimImageBean outfitsAnimImageBean = new OutfitsAnimImageBean(bitmap, i, i2, i3);
        this.A = outfitsAnimImageBean;
        Ia(outfitsAnimImageBean);
        ((bwd) this.k).w(bitmap);
    }

    public final boolean Ja() {
        AlertDialog alertDialog = this.F;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return false;
        }
        this.F.dismiss();
        return true;
    }

    public final void Ka() {
        ((bwd) this.k).v();
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void L1() throws IllegalStateException {
        this.u.m();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.match.OutfitsWatchFaceGridView2Adapter.a
    public void L4(int i) {
        if (Qa()) {
            iin.e(getString(R$string.watch_face_transferring_tip));
            return;
        }
        this.z.z(i);
        ((bwd) this.k).u(i, false);
        u1o.c(1, i + "");
    }

    public void La() throws Resources.NotFoundException {
        bf0.h(this.u, 0.0f, new d());
        bf0.g(this.mContext, this.y);
        bf0.a(this.w, 0.0f);
        bf0.a(this.G, 0.0f);
        bf0.j(this.v, 0.0f, getResources().getDimensionPixelSize(R$dimen.watch_face_margin_68), new e());
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Oa, reason: merged with bridge method [inline-methods] */
    public bwd sa() {
        return new kwd(this);
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void P8(OutfitAlternativeBean outfitAlternativeBean) {
        if (outfitAlternativeBean == null || outfitAlternativeBean.imgs.size() == 0) {
            return;
        }
        this.z.t(outfitAlternativeBean);
        this.z.z(0);
        this.y.scrollToPosition(0);
        r(outfitAlternativeBean.imgs.get(0).previewBitmap);
    }

    public final boolean Qa() {
        return rlp.l().r();
    }

    public final /* synthetic */ void Ra(boolean z) {
        this.H.setEnabled(z);
    }

    public final /* synthetic */ void Sa(View view) {
        if (rlp.l().r()) {
            iin.e(getString(R$string.watch_face_transferring_tip));
        } else if (lo4.managerApi.isCurrentConnected()) {
            Ka();
        } else {
            iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            hnp.g("OutfitsWatchFaceMatch2Activity", "Device disconnected,and operate failed.");
        }
    }

    public final /* synthetic */ void Ua(int i, boolean z) {
        hnp.a("OutfitsWatchFaceMatch2Activity", "[setFileTransProgress] --> progress=" + i);
        ProgressView progressView = this.x;
        if (progressView == null) {
            return;
        }
        if (z) {
            progressView.setState(1);
            this.x.f(this.mContext.getString(R$string.watch_face_online_dial_syncing), i);
        } else {
            progressView.setState(0);
            this.x.f(this.mContext.getString(R$string.watch_face_add_new_watch_face), i);
        }
    }

    public final /* synthetic */ void Va(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this, (Class<?>) DeleteActivity.class);
        intent.putExtra("tag_type", 1);
        intent.putExtra("tag_name", getString(R$string.watch_face_my_outfit));
        startActivityForResult(intent, 10020);
        dialogInterface.dismiss();
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void Z(Proto.DeviceInfo deviceInfo) {
        hnp.a("OutfitsWatchFaceMatch2Activity", "[updateDeviceInfoUI] deviceInfo " + deviceInfo);
        this.u.setWatchFaceInfo(deviceInfo);
        this.u.l();
        this.z.y(deviceInfo);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void l9(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.zvd
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ra(z);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void n0(final boolean z, final int i) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.awd
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ua(i, z);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_outfits_match_2, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 292) {
                ab();
            } else if (i == 10020) {
                Ja();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (Ja()) {
            return;
        }
        if (!((bwd) this.k).t()) {
            ((bwd) this.k).s();
            return;
        }
        io.reactivex.rxjava3.disposables.a aVar = this.E;
        if (aVar != null && !aVar.isDisposed()) {
            this.E.dispose();
        }
        ((bwd) this.k).x();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ph6.d(view);
        int id = view.getId();
        if (id == R$id.iv_back) {
            ((bwd) this.k).s();
            return;
        }
        if (id == R$id.iv_submit) {
            if (Qa()) {
                iin.e(getString(R$string.watch_face_transferring_tip));
                return;
            } else {
                ab();
                u1o.b(3, 2);
                return;
            }
        }
        if (id == R$id.cb_repeat_select) {
            if (Qa()) {
                iin.e(getString(R$string.watch_face_transferring_tip));
            } else {
                La();
                u1o.b(3, 1);
            }
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((bwd) this.k).r();
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void q(Bitmap bitmap) {
        this.p.setImageBitmap(bitmap);
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void q5(OutfitAlternativeVideoBean outfitAlternativeVideoBean, String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.u.n(outfitAlternativeVideoBean, str);
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void r(Bitmap bitmap) {
        this.u.setWatchFaceImage(bitmap);
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void s0() {
        this.w.setText(R$string.watch_face_outfits_ai_watch_face_start_off);
        P p = this.k;
        if (p != 0) {
            ((bwd) p).x();
        }
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void t0() {
        AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(this);
        int i = R$string.watch_face_delete_style;
        AlertDialog alertDialogCreate = builder.setTitle(getString(i)).setMessage(getResources().getString(R$string.watch_face_delete_style_tips, Integer.valueOf(onp.l().g().f().a().a()))).setPositiveButton(getString(i), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.xvd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.i.Va(dialogInterface, i2);
            }
        }).setNegativeButton(getString(R$string.watch_face_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.yvd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }).create();
        this.F = alertDialogCreate;
        alertDialogCreate.show();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        changeStatusBarStyle(0);
        fitStatusBar(false, isFullScreen());
        this.l = findViewById(R$id.v_root);
        this.m = findViewById(R$id.v_page_pick);
        this.n = findViewById(R$id.v_page_generate);
        this.o = findViewById(R$id.v_page_select);
        this.G = findViewById(R$id.tv_static_tips);
        Na();
        Ma();
        Pa();
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.uvd
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ta((NearUIConfig.Status) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.cwd
    public void w(int i) throws Resources.NotFoundException {
        hnp.a("OutfitsWatchFaceMatch2Activity", " [changePage] pageType " + i);
        this.l.setBackgroundResource(i == 0 ? R$color.watch_face_base_black : R$color.watch_face_outfits_generate_background_color);
        if (i != 2) {
            Za(this.m, 0, i);
            Za(this.n, 1, i);
            Za(this.o, 2, i);
        } else {
            bf0.i(this.r);
            Za(this.m, 0, i);
            this.n.setVisibility(0);
            this.o.setVisibility(0);
            this.u.setVisibility(4);
            cb();
        }
    }
}
