package com.heytap.health.watch0.watchface.business.outfits.business.camera;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.outfits.business.match.OutfitsWatchFaceMatchActivity;
import com.heytap.health.watch0.watchface.business.outfits.view.CameraSurfaceView;
import com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.MainShutterButton;
import com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.RotateImageView;
import com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.ShutterButton;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.aud;
import com.oplus.aiunit.vision.bf4;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.is2;
import com.oplus.aiunit.vision.jn1;
import com.oplus.aiunit.vision.jtd;
import com.oplus.aiunit.vision.mr2;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.tud;
import com.oplus.aiunit.vision.ytd;
import com.oplus.aiunit.vision.zde;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceCustomCameraActivity extends BaseWatchFaceActivity<aud, ytd> implements SurfaceHolder.Callback, View.OnTouchListener, aud {
    public is2 A;
    public boolean B;
    public AlertDialog C;
    public CameraSurfaceView k;
    public ImageView l;
    public MainShutterButton m;
    public RotateImageView n;
    public RotateImageView o;
    public View p;
    public ImageView q;
    public View r;
    public View s;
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

        @Override // com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public boolean a() {
            return false;
        }

        @Override // com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void b(ShutterButton shutterButton) {
        }

        @Override // com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void c(ShutterButton shutterButton) {
        }

        @Override // com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void d(ShutterButton shutterButton) {
        }

        @Override // com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void e(ShutterButton shutterButton) {
        }

        @Override // com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void f(ShutterButton shutterButton, boolean z) {
            if (!z || System.currentTimeMillis() - OutfitsWatchFaceCustomCameraActivity.this.w <= 800 || ((ytd) OutfitsWatchFaceCustomCameraActivity.this.j).w()) {
                return;
            }
            OutfitsWatchFaceCustomCameraActivity.this.w = System.currentTimeMillis();
            OutfitsWatchFaceCustomCameraActivity.this.Za();
        }

        @Override // com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.ShutterButton.b
        public void g(ShutterButton shutterButton) {
        }
    }

    public class b implements zde.f {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            OutfitsWatchFaceCustomCameraActivity.this.x();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            OutfitsWatchFaceCustomCameraActivity.this.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wtd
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
    }

    public class c implements jtd.b {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.jtd.b
        public void a() {
            OutfitsWatchFaceCustomCameraActivity.this.x();
        }

        @Override // com.oplus.aiunit.vision.jtd.b
        public void request() {
            OutfitsWatchFaceCustomCameraActivity.this.Ta();
        }
    }

    public class d extends is2 {
        public d(Context context) {
            super(context);
        }

        @Override // com.oplus.aiunit.vision.is2
        public void b(int i) {
            if (OutfitsWatchFaceCustomCameraActivity.this.n == null || OutfitsWatchFaceCustomCameraActivity.this.o == null) {
                return;
            }
            OutfitsWatchFaceCustomCameraActivity.this.n.a(i, true);
            OutfitsWatchFaceCustomCameraActivity.this.o.a(i, true);
        }
    }

    public class e implements bf4.b {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.bf4.b
        public void a() {
            OutfitsWatchFaceCustomCameraActivity.this.Ka();
        }

        @Override // com.oplus.aiunit.vision.bf4.b
        public void onSuccess() {
            OutfitsWatchFaceCustomCameraActivity.this.Ka();
        }
    }

    private void Ha() {
        is2 is2Var = this.A;
        if (is2Var != null) {
            is2Var.disable();
        }
    }

    private void Ia(Context context) {
        if (this.A == null) {
            this.A = new d(context);
        }
        this.A.enable();
    }

    private void Ja(MotionEvent motionEvent) {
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
            ((ytd) this.j).C(fSqrt - f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ka() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.std
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Na();
            }
        });
    }

    private void La() {
        hnp.a("OutfitsWatchFaceCustomCameraActivity", "[initCameraView] Thread:" + Thread.currentThread().getName());
        this.r.setVisibility(zde.j(6, "android.permission.CAMERA") ? 8 : 0);
        SurfaceHolder holder = this.k.getHolder();
        holder.addCallback(this);
        holder.setType(3);
        this.k.setOnTouchListener(this);
        this.m.setOnShutterButtonListener(new a());
        this.o.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ktd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Oa(view);
            }
        });
        this.n.setOnTouchListener(new mr2.b());
        this.n.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mtd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Pa(view);
            }
        });
        this.r.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.otd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Qa(view);
            }
        });
        this.s.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qtd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ra(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Na() {
        this.l.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pa(View view) {
        Ya();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Qa(View view) {
        ((ytd) this.j).B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ra(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sa(Bitmap bitmap) throws Throwable {
        String strT = ((ytd) this.j).t();
        String strU = ((ytd) this.j).u();
        int iS = ((ytd) this.j).s();
        jn1.r(bitmap, strT);
        Wa(strT, strU, iS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ta() {
        new zde.d(this, 6).o(new String[]{"android.permission.CAMERA"}).n(new b()).t();
    }

    private void Ua() {
        if (!zde.j(6, "android.permission.CAMERA")) {
            hnp.a("OutfitsWatchFaceCustomCameraActivity", "[reviewPermissions] --> camera permission still deny");
            return;
        }
        hnp.a("OutfitsWatchFaceCustomCameraActivity", "[reviewPermissions] --> granted");
        this.r.setVisibility(8);
        ((ytd) this.j).r();
    }

    private void Va(float f, float f2) {
        hnp.a("OutfitsWatchFaceCustomCameraActivity", "[setFocusViewWidthAnimation] x " + f + " y " + f2);
        Xa(f, f2);
        ((ytd) this.j).v(this.x, this.y, f, f2, new e());
    }

    private void Wa(String str, String str2, int i) {
        Intent intent = new Intent(this, (Class<?>) OutfitsWatchFaceMatchActivity.class);
        intent.putExtra("bundle_path_photo", str);
        intent.putExtra("bundle_watch_mac", str2);
        intent.putExtra("bundle_skip_from", i);
        startActivityForResult(intent, 1);
    }

    private void Ya() {
        ((ytd) this.j).D(this.k.getHolder(), 1.3333334f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Za() {
        ((ytd) this.j).takePicture(new bf4.c() { // from class: com.oplus.aiunit.vision.utd
            @Override // com.oplus.aiunit.vision.bf4.c
            public final void a(Bitmap bitmap) throws Throwable {
                this.a.Sa(bitmap);
            }
        });
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ma, reason: merged with bridge method [inline-methods] */
    public ytd ra() {
        return new tud();
    }

    public final /* synthetic */ void Oa(View view) {
        if (((ytd) this.j).w()) {
            return;
        }
        finish();
    }

    public void Xa(float f, float f2) {
        int width = this.l.getWidth() / 2;
        int height = this.l.getHeight() / 2;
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
        this.l.setVisibility(0);
        this.l.clearAnimation();
        this.l.setX(f - f3);
        this.l.setY(f2 - height);
        mr2.a(this.l);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.hp9
    public void h() {
        AlertDialog alertDialog = this.C;
        if (alertDialog != null) {
            alertDialog.dismiss();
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

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.hp9
    public void l() {
        AlertDialog alertDialogB = af2.a.b(this, R$string.watch_face_outfits_camera_connectting);
        this.C = alertDialogB;
        alertDialogB.setCancelable(true);
        this.C.setCanceledOnTouchOutside(false);
        this.C.show();
    }

    @Override // com.oplus.aiunit.vision.aud
    public void m(Bitmap bitmap) {
        mr2.e(this.p, this.q, bitmap);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_op_fragment_outfis_custom_camera, null);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ((ytd) this.j).q();
        ((ytd) this.j).A();
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Ha();
        ((ytd) this.j).x();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Ia(this);
        ((ytd) this.j).y();
        if (this.B) {
            Ua();
            this.B = false;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.t = false;
        } else if (action == 1) {
            if (motionEvent.getPointerCount() == 1 && !this.t) {
                Va(motionEvent.getX(), motionEvent.getY());
            }
            this.u = true;
        } else if (action == 2) {
            int pointerCount = motionEvent.getPointerCount();
            hnp.a("OutfitsWatchFaceCustomCameraActivity", "ACTION_MOVE pointerCount " + pointerCount);
            if (pointerCount == 1) {
                this.u = true;
            } else if (pointerCount == 2) {
                Ja(motionEvent);
            }
        }
        return true;
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        changeStatusBarStyle(0);
        fitStatusBar(false, this.mFullScreen);
        this.k = (CameraSurfaceView) findViewById(R$id.sv_camera_view);
        this.l = (ImageView) findViewById(R$id.iv_focus);
        this.o = (RotateImageView) findViewById(R$id.iv_camera_exit);
        this.m = (MainShutterButton) findViewById(R$id.msb_camera_take_photo);
        this.n = (RotateImageView) findViewById(R$id.iv_camera_switch);
        this.p = findViewById(R$id.v_anim_layout);
        this.q = (ImageView) findViewById(R$id.iv_preview_photo);
        this.r = findViewById(R$id.v_camera_permission_guide);
        this.s = findViewById(R$id.iv_guide_close);
        this.x = oth.e(this);
        this.y = oth.d(this);
        La();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        hnp.a("OutfitsWatchFaceCustomCameraActivity", "[surfaceChanged] Thread:" + Thread.currentThread().getName());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        hnp.a("OutfitsWatchFaceCustomCameraActivity", "[surfaceCreated] Thread:" + Thread.currentThread().getName());
        this.z = (int) (((float) this.x) * 1.3333334f);
        hnp.a("OutfitsWatchFaceCustomCameraActivity", "[surfaceCreated] Height = " + this.z + " Width = " + this.x + " PREVIEW_SCALE = 1.3333334");
        ((ytd) this.j).p(new c());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        hnp.a("OutfitsWatchFaceCustomCameraActivity", "[surfaceDestroyed] Thread:" + Thread.currentThread().getName());
        ((ytd) this.j).q();
    }

    @Override // com.oplus.aiunit.vision.aud
    public void x() {
        this.o.setVisibility(0);
        this.n.setVisibility(0);
        this.r.setVisibility(8);
        ((ytd) this.j).z(this.k.getHolder(), this.z, this.x);
    }
}
