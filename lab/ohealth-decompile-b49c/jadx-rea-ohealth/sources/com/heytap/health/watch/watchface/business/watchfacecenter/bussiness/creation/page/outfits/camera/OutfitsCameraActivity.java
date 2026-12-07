package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.camera;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.outfits.view.CameraSurfaceView;
import com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.MainShutterButton;
import com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.RotateImageView;
import com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.edit.OutfitEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.match.OutfitsWatchFaceMatch2Activity;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.af4;
import com.oplus.aiunit.vision.atd;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.gtd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.hs2;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nr2;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.psd;
import com.oplus.aiunit.vision.qsd;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.xlo;
import com.oplus.aiunit.vision.zde;
import com.oplus.aiunit.vision.zrd;
import com.support.dialog.R$style;

/* loaded from: classes2.dex */
public class OutfitsCameraActivity extends BaseWatchFaceActivity<qsd, psd> implements SurfaceHolder.Callback, View.OnTouchListener, qsd {
    public int A;
    public hs2 B;
    public boolean C;
    public AlertDialog D;
    public CameraSurfaceView l;
    public ImageView m;
    public MainShutterButton n;
    public RotateImageView o;
    public RotateImageView p;
    public View q;
    public ImageView r;
    public View s;
    public View t;
    public float w;
    public int y;
    public int z;
    public boolean u = false;
    public boolean v = true;
    public long x = 0;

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
            if (!z || System.currentTimeMillis() - OutfitsCameraActivity.this.x <= 800 || ((psd) OutfitsCameraActivity.this.k).w()) {
                return;
            }
            OutfitsCameraActivity.this.x = System.currentTimeMillis();
            OutfitsCameraActivity.this.hb();
            u1o.b(1, 2);
        }

        @Override // com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void f(ShutterButton shutterButton) {
        }

        @Override // com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void g(ShutterButton shutterButton) {
        }
    }

    public class b implements gtd.c {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.gtd.c
        public void a() {
            OutfitsCameraActivity.this.x();
        }

        @Override // com.oplus.aiunit.vision.gtd.c
        public void request() {
            OutfitsCameraActivity.this.bb();
        }
    }

    public class c implements zde.f {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            if (OutfitsCameraActivity.this.k != null) {
                ((psd) OutfitsCameraActivity.this.k).O();
            }
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class d extends hs2 {
        public d(Context context) {
            super(context);
        }

        @Override // com.oplus.aiunit.vision.hs2
        public void b(int i) {
            if (OutfitsCameraActivity.this.o == null || OutfitsCameraActivity.this.p == null) {
                return;
            }
            OutfitsCameraActivity.this.o.a(i, true);
            OutfitsCameraActivity.this.p.a(i, true);
        }
    }

    public class e implements af4.b {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.af4.b
        public void a() {
            OutfitsCameraActivity.this.Ra();
        }

        @Override // com.oplus.aiunit.vision.af4.b
        public void onSuccess() {
            OutfitsCameraActivity.this.Ra();
        }
    }

    private void Na() {
        hs2 hs2Var = this.B;
        if (hs2Var != null) {
            hs2Var.disable();
        }
    }

    private void Oa(Context context) {
        if (this.B == null) {
            this.B = new d(context);
        }
        this.B.enable();
    }

    private void Qa(MotionEvent motionEvent) {
        this.u = true;
        float x = motionEvent.getX(0);
        float y = motionEvent.getY(0);
        float fSqrt = (float) Math.sqrt(Math.pow(x - motionEvent.getX(1), 2.0d) + Math.pow(y - motionEvent.getY(1), 2.0d));
        if (this.v) {
            this.w = fSqrt;
            this.v = false;
        }
        float f = this.w;
        if (((int) ((fSqrt - f) / (this.y / 16))) != 0) {
            this.v = true;
            ((psd) this.k).C(fSqrt - f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ra() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nsd
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ua();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bb() {
        new zde.d(this, 6).o(new String[]{"android.permission.CAMERA"}).n(new c()).t();
    }

    private void cb() {
        if (!zde.j(6, "android.permission.CAMERA")) {
            hnp.a("OutfitsWatchFaceCustomCamera2Activity", "[reviewPermissions] --> camera permission still deny");
            return;
        }
        hnp.a("OutfitsWatchFaceCustomCamera2Activity", "[reviewPermissions] --> granted");
        this.s.setVisibility(8);
        ((psd) this.k).O();
    }

    private void db(float f, float f2) {
        hnp.a("OutfitsWatchFaceCustomCamera2Activity", "[setFocusViewWidthAnimation] x " + f + " y " + f2);
        fb(f, f2);
        ((psd) this.k).v(this.y, this.z, f, f2, new e());
    }

    private void gb() {
        ((psd) this.k).D(this.l.getHolder(), 1.3333334f);
        u1o.b(1, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hb() {
        ((psd) this.k).takePicture(new af4.c() { // from class: com.oplus.aiunit.vision.osd
            @Override // com.oplus.aiunit.vision.af4.c
            public final void a(Bitmap bitmap) throws Throwable {
                this.a.ab(bitmap);
            }
        });
    }

    public final void Pa() {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId)) {
            hnp.g("OutfitsWatchFaceCustomCamera2Activity", "[goHistory] currentConnectId == null");
            return;
        }
        u51 u51VarK = onp.l().k(currentConnectId);
        if (u51VarK == null) {
            hnp.g("OutfitsWatchFaceCustomCamera2Activity", "[goHistory] dataManager == null");
        } else {
            OutfitEditActivity.Ab(this.j, false, currentConnectId, u51VarK.h().toByteArray());
        }
    }

    public final void Sa() {
        hnp.a("OutfitsWatchFaceCustomCamera2Activity", "[initCameraView] Thread:" + Thread.currentThread().getName());
        this.s.setVisibility(zde.j(6, "android.permission.CAMERA") ? 8 : 0);
        SurfaceHolder holder = this.l.getHolder();
        holder.addCallback(this);
        holder.setType(3);
        this.l.setOnTouchListener(this);
        this.n.setOnShutterButtonListener(new a());
        this.p.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jsd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Va(view);
            }
        });
        this.o.setOnTouchListener(new nr2.b());
        this.o.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ksd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Wa(view);
            }
        });
        this.s.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lsd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Xa(view);
            }
        });
        this.t.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.msd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ya(view);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ta, reason: merged with bridge method [inline-methods] */
    public psd sa() {
        return new atd();
    }

    public final /* synthetic */ void Ua() {
        this.m.setVisibility(4);
    }

    public final /* synthetic */ void Va(View view) {
        if (((psd) this.k).w()) {
            return;
        }
        Pa();
        u1o.b(1, 1);
    }

    public final /* synthetic */ void Wa(View view) {
        gb();
    }

    public final /* synthetic */ void Xa(View view) {
        bb();
    }

    public final /* synthetic */ void Ya(View view) {
        finish();
    }

    public final /* synthetic */ void Za(FrameLayout frameLayout, NearUIConfig.Status status) {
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

    public final /* synthetic */ void ab(Bitmap bitmap) throws Throwable {
        String strT = ((psd) this.k).t();
        String strU = ((psd) this.k).u();
        int iS = ((psd) this.k).s();
        in1.I(bitmap, strT);
        eb(strT, strU, iS);
    }

    public final void eb(String str, String str2, int i) {
        Intent intent = new Intent(this, (Class<?>) OutfitsWatchFaceMatch2Activity.class);
        intent.putExtra("bundle_path_photo", str);
        intent.putExtra("bundle_watch_mac", str2);
        intent.putExtra("bundle_skip_from", i);
        startActivityForResult(intent, 1);
    }

    public void fb(float f, float f2) {
        int width = this.m.getWidth() / 2;
        int height = this.m.getHeight() / 2;
        int i = this.y - width;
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
        int i2 = this.A;
        if (f2 > i2 - width) {
            f2 = i2 - width;
        }
        this.m.setVisibility(0);
        this.m.clearAnimation();
        this.m.setX(f - f3);
        this.m.setY(f2 - height);
        nr2.a(this.m);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void h() {
        AlertDialog alertDialog = this.D;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void l() {
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).setCancelable(true).setTitle(R$string.watch_face_outfits_camera_connectting).create();
        this.D = alertDialogCreate;
        ed0.a(alertDialogCreate);
    }

    @Override // com.oplus.aiunit.vision.qsd
    public void m(Bitmap bitmap) {
        nr2.e(this.q, this.r, bitmap);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_fragment_outfis2_custom_camera, null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ((psd) this.k).r();
        ((psd) this.k).B();
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Na();
        ((psd) this.k).x();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Oa(this);
        ((psd) this.k).y();
        if (this.C) {
            cb();
            this.C = false;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.u = false;
        } else if (action == 1) {
            if (motionEvent.getPointerCount() == 1 && !this.u) {
                db(motionEvent.getX(), motionEvent.getY());
            }
            this.v = true;
        } else if (action == 2) {
            int pointerCount = motionEvent.getPointerCount();
            hnp.a("OutfitsWatchFaceCustomCamera2Activity", "ACTION_MOVE pointerCount " + pointerCount);
            if (pointerCount == 1) {
                this.v = true;
            } else if (pointerCount == 2) {
                Qa(motionEvent);
            }
        }
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ra(Bundle bundle) {
        super.ra(bundle);
        zrd.p().i(null);
    }

    @Override // com.oplus.aiunit.vision.u31
    /* renamed from: setOrientationByScreen */
    public void P3(BaseActivity baseActivity, NearUIConfig.Status status) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        hnp.a("OutfitsWatchFaceCustomCamera2Activity", "[surfaceChanged] Thread:" + Thread.currentThread().getName());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        hnp.a("OutfitsWatchFaceCustomCamera2Activity", "[surfaceCreated] Thread:" + Thread.currentThread().getName());
        this.A = (int) (((float) this.y) * 1.3333334f);
        hnp.a("OutfitsWatchFaceCustomCamera2Activity", "[surfaceCreated] Height = " + this.A + " Width = " + this.y + " PREVIEW_SCALE = 1.3333334");
        ((psd) this.k).q(new b());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        hnp.a("OutfitsWatchFaceCustomCamera2Activity", "[surfaceDestroyed] Thread:" + Thread.currentThread().getName());
        ((psd) this.k).r();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        changeStatusBarStyle(0);
        fitStatusBar(false, isFullScreen());
        setRequestedOrientation(1);
        final FrameLayout frameLayout = (FrameLayout) findViewById(R$id.v_preview);
        this.l = (CameraSurfaceView) findViewById(R$id.sv_camera_view);
        this.m = (ImageView) findViewById(R$id.iv_focus);
        this.p = (RotateImageView) findViewById(R$id.iv_history);
        this.n = (MainShutterButton) findViewById(R$id.msb_camera_take_photo);
        this.o = (RotateImageView) findViewById(R$id.iv_camera_switch);
        this.q = findViewById(R$id.v_anim_layout);
        this.r = (ImageView) findViewById(R$id.iv_preview_photo);
        this.s = findViewById(R$id.v_camera_permission_guide);
        this.t = findViewById(R$id.iv_guide_close);
        this.y = oth.e(this);
        this.z = oth.d(this);
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.isd
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Za(frameLayout, (NearUIConfig.Status) obj);
            }
        });
        Sa();
    }

    @Override // com.oplus.aiunit.vision.qsd
    public void x() {
        this.p.setVisibility(0);
        this.o.setVisibility(0);
        this.s.setVisibility(8);
        ((psd) this.k).z(this.l.getHolder(), this.A, this.y);
    }
}
