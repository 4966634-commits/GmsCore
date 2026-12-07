package com.heytap.health.watch0.watchface.business.outfits.business.match;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$color;
import com.heytap.health.watch0.watchface.R$dimen;
import com.heytap.health.watch0.watchface.R$drawable;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsAnimImageBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsStyleBean;
import com.heytap.health.watch0.watchface.business.outfits.business.match.OutfitsWatchFaceGridViewAdapter;
import com.heytap.health.watch0.watchface.business.outfits.view.zoomview.PickImageView;
import com.heytap.health.watch0.watchface.view.WatchFaceView;
import com.heytap.health.watch0.watchface.view.textprogress.ProgressView;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.af0;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qh6;
import com.oplus.aiunit.vision.qwd;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.swd;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ulp;
import com.oplus.aiunit.vision.zwd;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceMatchActivity extends BaseWatchFaceActivity<swd, qwd> implements swd, View.OnClickListener, PickImageView.a, OutfitsWatchFaceGridViewAdapter.a {
    public OutfitsAnimImageBean A;
    public int B;
    public int C;
    public int D;
    public io.reactivex.rxjava3.disposables.a E;
    public View k;
    public View l;
    public View m;
    public View n;
    public PickImageView o;
    public ImageView p;
    public LottieAnimationView q;
    public TextView r;
    public View s;
    public WatchFaceView t;
    public View u;
    public TextView v;
    public ProgressView w;
    public COUIButton x;
    public RecyclerView y;
    public OutfitsWatchFaceGridViewAdapter z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ulp.g().l()) {
                iin.e(OutfitsWatchFaceMatchActivity.this.getString(R$string.watch_face_album_operate_no_allow));
            } else if (lo4.managerApi.isCurrentConnected()) {
                ((qwd) OutfitsWatchFaceMatchActivity.this.j).w();
            } else {
                iin.e(OutfitsWatchFaceMatchActivity.this.getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
                hnp.g("OutfitsWatchFaceMatchActivity", "Device disconnected,and operate failed.");
            }
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.Ra();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.o.setPickVisible(false);
        }
    }

    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.t.setVisibility(0);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.u.setVisibility(0);
        }
    }

    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.t.setVisibility(0);
        }
    }

    public class f extends AnimatorListenerAdapter {
        public f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.Na();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.u.setVisibility(0);
        }
    }

    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        public final /* synthetic */ void b(Boolean bool) throws Throwable {
            if (OutfitsWatchFaceMatchActivity.this.j != null) {
                ((qwd) OutfitsWatchFaceMatchActivity.this.j).v();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OutfitsWatchFaceMatchActivity.this.E = ocd.d0(Boolean.TRUE).s(1L, TimeUnit.SECONDS).d(new a04() { // from class: com.oplus.aiunit.vision.pwd
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.b((Boolean) obj);
                }
            });
        }
    }

    public class h implements DialogInterface.OnClickListener {
        public h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class i implements DialogInterface.OnClickListener {
        public i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            u1.c().a("/watch_face_oplus/main/edit/EditWatchPanelActivity").navigation(OutfitsWatchFaceMatchActivity.this, 2);
            dialogInterface.dismiss();
        }
    }

    private void Ga() {
        this.q = (LottieAnimationView) findViewById(R$id.lav_anim);
        this.r = (TextView) findViewById(R$id.tv_generate_title);
    }

    private void Ha() {
        this.s = findViewById(R$id.v_page_pick_content);
        this.o = (PickImageView) findViewById(R$id.ziv_photo);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.iv_back);
        COUIButton cOUIButton2 = (COUIButton) findViewById(R$id.iv_submit);
        this.o.setOnPickPictureListener(this);
        cOUIButton.setOnClickListener(this);
        cOUIButton2.setOnClickListener(this);
    }

    private void Ja() {
        this.t = (WatchFaceView) findViewById(R$id.wfv_watch);
        this.v = (TextView) findViewById(R$id.tv_select_tips);
        this.y = (RecyclerView) findViewById(R$id.crv_photo);
        this.u = findViewById(R$id.v_control_select);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.cb_repeat_select);
        this.x = cOUIButton;
        cOUIButton.setOnClickListener(this);
        ProgressView progressView = (ProgressView) findViewById(R$id.cb_select_finish);
        this.w = progressView;
        progressView.setState(0);
        this.w.a(this.mContext.getString(R$string.watch_face_online_add_new_face), 0.0f);
        this.w.setOnClickListener(new a());
        OutfitsWatchFaceGridViewAdapter outfitsWatchFaceGridViewAdapter = new OutfitsWatchFaceGridViewAdapter(this);
        this.z = outfitsWatchFaceGridViewAdapter;
        this.y.setAdapter(outfitsWatchFaceGridViewAdapter);
        this.z.setOnItemClickListener(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.y.setLayoutManager(linearLayoutManager);
    }

    private boolean Ka() {
        return ulp.g().l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Na() {
        this.m.setVisibility(8);
        this.m.setAlpha(1.0f);
        this.n.setVisibility(8);
        this.l.setVisibility(0);
        this.o.setPickVisible(true);
        this.s.setAlpha(1.0f);
        ImageView imageView = this.p;
        if (imageView != null) {
            ((RelativeLayout) this.l).removeView(imageView);
            this.p = null;
            Ea(this.A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa, reason: merged with bridge method [inline-methods] */
    public void Ma(ValueAnimator valueAnimator, int i2, float f2, float f3, float f4, float f5, float f6) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i3 = (int) (i2 * 2 * fFloatValue);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i3);
        float f7 = 1.0f - f2;
        if (f7 == 0.0f) {
            return;
        }
        float f8 = (1.0f - fFloatValue) / f7;
        layoutParams.leftMargin = (int) (f3 - (f5 * f8));
        layoutParams.topMargin = (int) (f4 - (f6 * f8));
        this.p.setRotation(f8 * 90.0f);
        this.p.setLayoutParams(layoutParams);
    }

    private void Pa(View view, int i2, int i3) {
        view.setVisibility(i2 == i3 ? 0 : 8);
    }

    private void Qa() throws Resources.NotFoundException {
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
        final float f2 = dimensionPixelSize / radius;
        final float f3 = centerX - fE;
        final float f4 = centerY - dimensionPixelSize2;
        af0.e(f2, new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.lwd
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.Ma(radius, f2, centerX, centerY, f3, f4, valueAnimator);
            }
        }, new b());
        af0.a(this.s, 0.0f);
        ((qwd) this.j).p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ra() {
        ((RelativeLayout) this.l).removeView(this.p);
        this.m.setVisibility(0);
        this.r.setVisibility(0);
        this.l.setVisibility(8);
        af0.f(this.q);
    }

    private void Sa() throws Resources.NotFoundException {
        af0.j(this.t, 1.1f, new c());
        this.r.setVisibility(8);
        af0.g(this.m, 0.0f);
        af0.a(this.v, 1.0f);
        af0.h(this.mContext, this.y);
        af0.l(this.u, getResources().getDimensionPixelSize(R$dimen.watch_face_margin_68), 0.0f, new d());
    }

    @Override // com.heytap.health.watch0.watchface.business.outfits.view.zoomview.PickImageView.a
    public void C(Bitmap bitmap, int i2, int i3, int i4) {
        this.B = i2;
        this.C = i3;
        this.D = i4;
        OutfitsAnimImageBean outfitsAnimImageBean = new OutfitsAnimImageBean(bitmap, i2, i3, i4);
        this.A = outfitsAnimImageBean;
        Ea(outfitsAnimImageBean);
        ((qwd) this.j).u(bitmap);
    }

    public final void Ea(OutfitsAnimImageBean outfitsAnimImageBean) {
        int radius = outfitsAnimImageBean.getRadius();
        int i2 = radius * 2;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams.leftMargin = outfitsAnimImageBean.getCenterX() - radius;
        layoutParams.topMargin = (outfitsAnimImageBean.getCenterY() - radius) + getResources().getDimensionPixelSize(R$dimen.watch_face_outfits_pick_photo_margin_top);
        ImageView imageView = this.p;
        if (imageView == null) {
            ImageView imageView2 = new ImageView(this);
            this.p = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.p.setImageResource(R$drawable.watch_face_outfits_selected_side);
        } else {
            ((RelativeLayout) this.l).removeView(imageView);
        }
        this.p.setLayoutParams(layoutParams);
        ((RelativeLayout) this.l).addView(this.p);
    }

    public void Fa() throws Resources.NotFoundException {
        af0.j(this.t, 0.0f, new e());
        af0.i(this.mContext, this.y);
        af0.a(this.v, 0.0f);
        af0.l(this.u, 0.0f, getResources().getDimensionPixelSize(R$dimen.watch_face_margin_68), new f());
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ia, reason: merged with bridge method [inline-methods] */
    public qwd ra() {
        return new zwd(this);
    }

    public final /* synthetic */ void La(int i2, boolean z) {
        hnp.a("OutfitsWatchFaceMatchActivity", "[setFileTransProgress] --> progress=" + i2);
        ProgressView progressView = this.w;
        if (progressView == null || this.mContext == null) {
            return;
        }
        if (z) {
            progressView.setState(1);
            this.w.a(this.mContext.getString(R$string.watch_face_online_dial_syncing), i2);
        } else {
            progressView.setState(0);
            this.w.a(this.mContext.getString(R$string.watch_face_outfits_pick_generate_watch_face), i2);
        }
    }

    @Override // com.oplus.aiunit.vision.swd
    public void T(List<OutfitsStyleBean> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        r(list.get(0).getBitmap());
        this.z.t(list);
        this.z.z(0);
        this.y.scrollToPosition(0);
    }

    @Override // com.oplus.aiunit.vision.swd
    public void Z(Proto.DeviceInfo deviceInfo) {
        hnp.a("OutfitsWatchFaceMatchActivity", "[updateDeviceInfoUI] deviceInfo " + deviceInfo);
        this.t.setWatchFaceInfo(deviceInfo);
        this.z.y(deviceInfo);
    }

    @Override // com.heytap.health.watch0.watchface.business.outfits.business.match.OutfitsWatchFaceGridViewAdapter.a
    public void a(int i2) {
        if (Ka()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
        } else {
            this.z.z(i2);
            ((qwd) this.j).t(i2);
        }
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.swd
    public void j0() {
        new AlertDismissDialog.Builder(this).setTitle(getResources().getString(R$string.watch_face_watch_face_count_touch_max)).setMessage(String.format(Locale.getDefault(), getString(R$string.watch_face_watch_face_count_touch_max_tips), Integer.valueOf(rnp.j().d().c().getMaxCount()))).setPositiveButton(getString(R$string.watch_face_remove_form_my), new i()).setNegativeButton(getString(R$string.watch_face_cancel), new h()).create().show();
    }

    @Override // com.oplus.aiunit.vision.swd
    public void n0(final boolean z, final int i2) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nwd
            @Override // java.lang.Runnable
            public final void run() {
                this.i.La(i2, z);
            }
        });
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_op_activity_outfits_match, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 292 && i3 == -1) {
            Qa();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!((qwd) this.j).s()) {
            ((qwd) this.j).r();
            return;
        }
        io.reactivex.rxjava3.disposables.a aVar = this.E;
        if (aVar != null && !aVar.isDisposed()) {
            this.E.dispose();
        }
        ((qwd) this.j).v();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        qh6.e(view);
        int id = view.getId();
        if (id == R$id.iv_back) {
            ((qwd) this.j).r();
            return;
        }
        if (id == R$id.iv_submit) {
            if (Ka()) {
                iin.e(getString(R$string.watch_face_album_operate_no_allow));
                return;
            } else {
                Qa();
                return;
            }
        }
        if (id == R$id.cb_repeat_select) {
            if (Ka()) {
                iin.e(getString(R$string.watch_face_album_operate_no_allow));
            } else {
                Fa();
            }
        }
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((qwd) this.j).q();
    }

    @Override // com.oplus.aiunit.vision.swd
    public void q(Bitmap bitmap) {
        this.o.setImageBitmap(bitmap);
    }

    @Override // com.oplus.aiunit.vision.swd
    public void r(Bitmap bitmap) {
        this.t.setWatchFaceImage(bitmap);
    }

    @Override // com.oplus.aiunit.vision.swd
    public void s0() {
        this.v.setText(R$string.watch_face_outfits_ai_watch_face_start_off);
        af0.d(this.y, 0.0f, null);
        af0.d(this.y, 0.0f, null);
        af0.d(this.u, 0.0f, new g());
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        changeStatusBarStyle(0);
        fitStatusBar(false, this.mFullScreen);
        this.k = findViewById(R$id.v_root);
        this.l = findViewById(R$id.v_page_pick);
        this.m = findViewById(R$id.v_page_generate);
        this.n = findViewById(R$id.v_page_select);
        Ha();
        Ga();
        Ja();
    }

    @Override // com.oplus.aiunit.vision.swd
    public void w(int i2) throws Resources.NotFoundException {
        hnp.a("OutfitsWatchFaceMatchActivity", " [changePage] pageType " + i2);
        this.k.setBackgroundResource(i2 == 0 ? R$color.watch_face_base_black : R$color.watch_face_outfits_generate_background_color);
        if (i2 != 2) {
            Pa(this.l, 0, i2);
            Pa(this.m, 1, i2);
            Pa(this.n, 2, i2);
        } else {
            af0.k(this.q);
            Pa(this.l, 0, i2);
            this.m.setVisibility(0);
            this.n.setVisibility(0);
            this.t.setVisibility(4);
            Sa();
        }
    }
}
