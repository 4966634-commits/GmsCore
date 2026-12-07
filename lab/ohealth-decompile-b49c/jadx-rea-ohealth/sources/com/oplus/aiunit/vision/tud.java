package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.SurfaceHolder;
import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.vision.bf4;
import com.oplus.aiunit.vision.jtd;
import com.oplus.aiunit.vision.zde;
import java.io.File;
import java.io.IOException;

/* loaded from: classes2.dex */
public class tud extends ytd {
    public bf4 c;
    public HandlerThread d = new HandlerThread("cameraHandlerThread");
    public Handler e = null;
    public File f;
    public int g;
    public String h;

    public class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            tud.this.r();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void A() {
        HandlerThread handlerThread = this.d;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        bf4.u();
        dtd.e();
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void B() {
        Context contextH = h();
        if (contextH != null) {
            new zde.d((AppCompatActivity) contextH, 6).o(new String[]{"android.permission.CAMERA"}).n(new a()).t();
        }
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void C(final float f) {
        this.e.post(new Runnable() { // from class: com.oplus.aiunit.vision.cud
            @Override // java.lang.Runnable
            public final void run() {
                this.i.P(f);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void D(final SurfaceHolder surfaceHolder, final float f) {
        this.e.post(new Runnable() { // from class: com.oplus.aiunit.vision.mud
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Q(surfaceHolder, f);
            }
        });
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.oud
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.R(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.qud
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.S((Bitmap) obj);
            }
        });
    }

    public final void M() throws IOException {
        String str = vfl.f;
        File file = new File(str);
        if (!file.exists()) {
            hnp.b("OutfitsWatchFaceCustomCameraPresenter", "[initFileDirAndClear] --> mkdirs=" + file.mkdirs());
        }
        jp7.f(str);
        File file2 = new File(file, "temp_photo.jpg");
        this.f = file2;
        if (file2.exists()) {
            hnp.a("OutfitsWatchFaceCustomCameraPresenter", this.f.getAbsolutePath() + " delete result = " + this.f.delete());
        }
    }

    public final /* synthetic */ void N() throws IOException {
        this.c.g();
    }

    public final /* synthetic */ void O(SurfaceHolder surfaceHolder, int i, int i2) throws IOException {
        this.c.s(surfaceHolder, i, i2);
    }

    public final /* synthetic */ void P(float f) {
        this.c.w(f);
    }

    public final /* synthetic */ void Q(SurfaceHolder surfaceHolder, float f) {
        this.c.y(surfaceHolder, f);
    }

    public final /* synthetic */ void R(add addVar) throws Throwable {
        Bitmap bitmapL = this.c.l();
        Context contextH = h();
        if (bitmapL == null || contextH == null) {
            return;
        }
        try {
            addVar.onNext(zx1.a(contextH, bitmapL, 25.0f));
        } catch (Exception e) {
            hnp.a("OutfitsWatchFaceCustomCameraPresenter", "[switchCamera] Exception " + e.getMessage());
        }
    }

    public final /* synthetic */ void S(Bitmap bitmap) throws Throwable {
        aud audVarI = i();
        if (audVarI != null) {
            audVarI.m(bitmap);
        }
    }

    public final /* synthetic */ void T(final bf4.c cVar, final Bitmap bitmap) {
        if (cVar != null) {
            this.e.post(new Runnable() { // from class: com.oplus.aiunit.vision.kud
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.a(bitmap);
                }
            });
        }
    }

    public final void U(String str) {
        if (dtd.d(str)) {
            dtd.a();
        }
        gvo.c(str);
        this.h = str;
        aud audVar = (aud) this.a.get();
        if (audVar != null) {
            audVar.x();
        }
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
        this.g = intent.getIntExtra("bundle_skip_from", 0);
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) throws IOException {
        this.d.start();
        this.e = new Handler(this.d.getLooper());
        this.c = bf4.k();
        M();
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void p(jtd.b bVar) {
        if (h() != null) {
            jtd.b().c((AppCompatActivity) h(), bVar);
        }
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void q() {
        this.e.post(new Runnable() { // from class: com.oplus.aiunit.vision.gud
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.i.N();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void r() {
        U(gvo.a());
    }

    @Override // com.oplus.aiunit.vision.ytd
    public int s() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.ytd
    public String t() {
        return this.f.getAbsolutePath();
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void takePicture(final bf4.c cVar) {
        this.c.takePicture(new bf4.c() { // from class: com.oplus.aiunit.vision.eud
            @Override // com.oplus.aiunit.vision.bf4.c
            public final void a(Bitmap bitmap) {
                this.a.T(cVar, bitmap);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ytd
    public String u() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void v(int i, int i2, float f, float f2, bf4.b bVar) {
        this.c.n(i, i2, f, f2, bVar);
    }

    @Override // com.oplus.aiunit.vision.ytd
    public boolean w() {
        return this.c.p();
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void x() {
        Context contextH = h();
        if (contextH != null) {
            this.c.o(false);
            this.c.z(contextH);
        }
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void y() {
        Context contextH = h();
        if (contextH != null) {
            this.c.t(contextH);
            this.c.v(contextH);
        }
    }

    @Override // com.oplus.aiunit.vision.ytd
    public void z(final SurfaceHolder surfaceHolder, final int i, final int i2) {
        this.e.post(new Runnable() { // from class: com.oplus.aiunit.vision.iud
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.i.O(surfaceHolder, i, i2);
            }
        });
    }
}
