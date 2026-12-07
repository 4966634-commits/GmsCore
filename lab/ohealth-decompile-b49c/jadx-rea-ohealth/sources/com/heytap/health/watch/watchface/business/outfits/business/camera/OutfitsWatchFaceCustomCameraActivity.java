package com.heytap.health.watch.watchface.business.outfits.business.camera;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.outfits.business.match.OutfitsWatchFaceMatchActivity;
import com.heytap.health.watch.watchface.business.outfits.view.CameraSurfaceView;
import com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.MainShutterButton;
import com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.RotateImageView;
import com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.af4;
import com.oplus.aiunit.vision.bud;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gtd;
import com.oplus.aiunit.vision.hs2;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.nr2;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.uud;
import com.oplus.aiunit.vision.xlo;
import com.oplus.aiunit.vision.zde;
import com.oplus.aiunit.vision.ztd;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceCustomCameraActivity extends BaseWatchFaceActivity<bud, ztd> implements SurfaceHolder.Callback, View.OnTouchListener, bud {
    public hs2 A;
    public CameraSurfaceView l;
    public ImageView m;
    public MainShutterButton n;
    public RotateImageView o;
    public RotateImageView p;
    public View q;
    public ImageView r;
    public TextView s;
    public float v;
    public int x;
    public int y;
    public int z;
    public boolean t = false;
    public boolean u = true;
    public long w = 0;

    public class a implements ShutterButton.b {
        public a() {
        }

        @Override // com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public boolean a() {
            return false;
        }

        @Override // com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void b(ShutterButton shutterButton) {
        }

        @Override // com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void c(ShutterButton shutterButton) {
        }

        @Override // com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void d(ShutterButton shutterButton) {
        }

        @Override // com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void e(ShutterButton shutterButton, boolean z) {
            if (!z || System.currentTimeMillis() - OutfitsWatchFaceCustomCameraActivity.this.w <= 800) {
                return;
            }
            OutfitsWatchFaceCustomCameraActivity.this.w = System.currentTimeMillis();
            OutfitsWatchFaceCustomCameraActivity.this.db();
        }

        @Override // com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void f(ShutterButton shutterButton) {
        }

        @Override // com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void g(ShutterButton shutterButton) {
        }
    }

    public class b implements zde.f {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            OutfitsWatchFaceCustomCameraActivity.this.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.xtd
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.d();
                }
            });
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            OutfitsWatchFaceCustomCameraActivity.this.finish();
        }

        public final /* synthetic */ void d() {
            ((ztd) OutfitsWatchFaceCustomCameraActivity.this.k).w(OutfitsWatchFaceCustomCameraActivity.this.l.getHolder(), OutfitsWatchFaceCustomCameraActivity.this.z, OutfitsWatchFaceCustomCameraActivity.this.x);
        }
    }

    public class c implements gtd.c {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.gtd.c
        public void a() {
            OutfitsWatchFaceCustomCameraActivity.this.x();
        }

        @Override // com.oplus.aiunit.vision.gtd.c
        public void request() {
            OutfitsWatchFaceCustomCameraActivity.this.Ya();
        }
    }

    public class d extends hs2 {
        public d(Context context) {
            super(context);
        }

        @Override // com.oplus.aiunit.vision.hs2
        public void b(int i) {
            if (OutfitsWatchFaceCustomCameraActivity.this.o == null || OutfitsWatchFaceCustomCameraActivity.this.p == null) {
                return;
            }
            OutfitsWatchFaceCustomCameraActivity.this.o.a(i, true);
            OutfitsWatchFaceCustomCameraActivity.this.p.a(i, true);
        }
    }

    public class e implements af4.b {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.af4.b
        public void a() {
            OutfitsWatchFaceCustomCameraActivity.this.Qa();
        }

        @Override // com.oplus.aiunit.vision.af4.b
        public void onSuccess() {
            OutfitsWatchFaceCustomCameraActivity.this.Qa();
        }
    }

    private void Na() {
        hs2 hs2Var = this.A;
        if (hs2Var != null) {
            hs2Var.disable();
        }
    }

    public final void Oa(Context context) {
        if (this.A == null) {
            this.A = new d(context);
        }
        this.A.enable();
    }

    public final void Pa(MotionEvent motionEvent) {
        this.t = true;
        float x = motionEvent.getX(0);
        float y = motionEvent.getY(0);
        float fSqrt = (float) Math.sqrt(Math.pow(x - motionEvent.getX(1), 2.0d) + Math.pow(y - motionEvent.getY(1), 2.0d));
        if (this.u) {
            this.v = fSqrt;
            this.u = false;
        }
        float f = this.v;
        if (((int) ((fSqrt - f) / (this.x / 16))) != 0) {
            this.u = true;
            ((ztd) this.k).y(fSqrt - f);
        }
    }

    public final void Qa() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ttd
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Sa();
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ra, reason: merged with bridge method [inline-methods] */
    public ztd sa() {
        return new uud();
    }

    public final /* synthetic */ void Sa() {
        this.m.setVisibility(4);
    }

    public final /* synthetic */ void Ta() {
        this.s.setGravity(this.s.getLineCount() != 1 ? 3 : 1);
    }

    public final /* synthetic */ void Ua(FrameLayout frameLayout, NearUIConfig.Status status) {
        View viewFindViewById = findViewById(R$id.btn_take_picture);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) frameLayout.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams();
        if (status == NearUIConfig.Status.FOLD) {
            layoutParams.bottomToBottom = viewFindViewById.getId();
            layoutParams.dimensionRatio = "W,4:3";
            ((ViewGroup.MarginLayoutParams) layoutParams).width = oth.e(this);
            ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
            layoutParams2.topToBottom = frameLayout.getId();
            xlo.a.a(frameLayout, DensityUtil.dp2px(this, 0.0f));
        } else {
            layoutParams.bottomToBottom = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
            layoutParams.dimensionRatio = "H,4:3";
            layoutParams2.topToBottom = -1;
            xlo.a.a(frameLayout, DensityUtil.dp2px(this, 16.0f));
        }
        frameLayout.requestLayout();
    }

    public final /* synthetic */ void Va(View view) {
        ((ztd) this.k).r();
        finish();
    }

    public final /* synthetic */ void Wa(View view) {
        cb();
    }

    public final /* synthetic */ void Xa(Bitmap bitmap) throws Throwable {
        String strS = ((ztd) this.k).s();
        in1.I(bitmap, strS);
        ab(strS);
    }

    public final void Ya() {
        new zde.d(this, 6).o(new String[]{"android.permission.CAMERA"}).n(new b()).t();
    }

    public final void Za(float f, float f2) {
        f2b.c("OutfitsWatchFaceCustomCameraActivity", "[setFocusViewWidthAnimation] x " + f + " y " + f2);
        bb(f, f2);
        ((ztd) this.k).t(this.x, this.y, f, f2, new e());
    }

    public final void ab(String str) {
        Intent intent = new Intent(this, (Class<?>) OutfitsWatchFaceMatchActivity.class);
        intent.putExtra("bundle_path_photo", str);
        startActivityForResult(intent, 1);
    }

    public void bb(float f, float f2) {
        int width = this.m.getWidth() / 2;
        int height = this.m.getHeight() / 2;
        int i = this.x - width;
        float f3 = width;
        if (f < f3) {
            f = f3;
        }
        float f4 = i;
        if (f > f4) {
            f = f4;
        }
        if (f2 < f3) {
            f2 = f3;
        }
        int i2 = this.z;
        if (f2 > i2 - width) {
            f2 = i2 - width;
        }
        this.m.setVisibility(0);
        this.m.clearAnimation();
        this.m.setX(f - f3);
        this.m.setY(f2 - height);
        nr2.a(this.m);
    }

    public final void cb() {
        ((ztd) this.k).z(this.l.getHolder(), 1.3333334f);
    }

    public final void db() {
        ((ztd) this.k).takePicture(new af4.c() { // from class: com.oplus.aiunit.vision.vtd
            @Override // com.oplus.aiunit.vision.af4.c
            public final void a(Bitmap bitmap) throws Throwable {
                this.a.Xa(bitmap);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.bud
    public void m(Bitmap bitmap) {
        nr2.e(this.q, this.r, bitmap);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_fragment_outfis_custom_camera, null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ztd) this.k).x();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Na();
        ((ztd) this.k).u();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Oa(this);
        ((ztd) this.k).v();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.t = false;
        } else if (action == 1) {
            if (motionEvent.getPointerCount() == 1 && !this.t) {
                Za(motionEvent.getX(), motionEvent.getY());
            }
            this.u = true;
        } else if (action == 2) {
            int pointerCount = motionEvent.getPointerCount();
            f2b.c("OutfitsWatchFaceCustomCameraActivity", "ACTION_MOVE pointerCount " + pointerCount);
            if (pointerCount == 1) {
                this.u = true;
            } else if (pointerCount == 2) {
                Pa(motionEvent);
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.u31
    /* renamed from: setOrientationByScreen */
    public void P3(BaseActivity baseActivity, NearUIConfig.Status status) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.z = (int) (this.x * 1.3333334f);
        f2b.c("OutfitsWatchFaceCustomCameraActivity", "[surfaceCreated] Height = " + this.z + " Width = " + this.x + " PREVIEW_SCALE = 1.3333334");
        ((ztd) this.k).q(new c());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ((ztd) this.k).r();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        changeStatusBarStyle(0);
        fitStatusBar(false, this.mFullScreen);
        setRequestedOrientation(1);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        if (cOUIToolbar != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUIToolbar.getLayoutParams();
            marginLayoutParams.topMargin += oth.g();
            this.mToolbar.setLayoutParams(marginLayoutParams);
            this.mToolbar.setTitle("");
            initToolbar(this.mToolbar, true);
        }
        final FrameLayout frameLayout = (FrameLayout) findViewById(R$id.v_preview);
        CameraSurfaceView cameraSurfaceView = new CameraSurfaceView(this);
        this.l = cameraSurfaceView;
        frameLayout.addView(cameraSurfaceView, 0);
        ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        this.l.setLayoutParams(layoutParams);
        this.m = (ImageView) findViewById(R$id.iv_focus);
        this.s = (TextView) findViewById(R$id.tv_tips);
        this.p = (RotateImageView) findViewById(R$id.iv_camera_exit);
        this.n = (MainShutterButton) findViewById(R$id.msb_camera_take_photo);
        this.o = (RotateImageView) findViewById(R$id.iv_camera_switch);
        this.q = findViewById(R$id.v_anim_layout);
        this.r = (ImageView) findViewById(R$id.iv_preview_photo);
        this.s.setText(R$string.watch_face_outfits_camera_take_photo_tips);
        this.s.post(new Runnable() { // from class: com.oplus.aiunit.vision.ltd
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ta();
            }
        });
        this.l.getHolder().addCallback(this);
        this.l.setOnTouchListener(this);
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ntd
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ua(frameLayout, (NearUIConfig.Status) obj);
            }
        });
        this.n.setOnShutterButtonListener(new a());
        this.p.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ptd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Va(view);
            }
        });
        this.o.setOnTouchListener(new nr2.b());
        this.o.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rtd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Wa(view);
            }
        });
        this.x = oth.e(this);
        this.y = oth.d(this);
    }

    @Override // com.oplus.aiunit.vision.bud
    public void x() {
        this.p.setVisibility(0);
        this.o.setVisibility(0);
        ((ztd) this.k).w(this.l.getHolder(), this.z, this.x);
    }
}
