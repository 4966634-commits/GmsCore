package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.SurfaceHolder;
import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.vision.af4;
import com.oplus.aiunit.vision.gtd;
import java.io.File;
import java.io.IOException;

/* loaded from: classes2.dex */
public class uud extends ztd {
    public af4 k;
    public HandlerThread l = new HandlerThread("cameraHandlerThread");
    public Handler m = null;
    public File n;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public void K() {
        bud budVar = (bud) this.i.get();
        if (budVar != null) {
            budVar.x();
        }
    }

    public final void J() throws IOException {
        String str = hto.n;
        File file = new File(str);
        if (!file.exists()) {
            f2b.g("OutfitsWatchFaceCustomCameraPresenter", "[initFileDirAndClear] --> mkdirs=" + file.mkdirs());
        }
        lp7.i(str);
        File file2 = new File(file, "temp_photo.jpg");
        this.n = file2;
        if (file2.exists()) {
            f2b.c("OutfitsWatchFaceCustomCameraPresenter", this.n.getAbsolutePath() + " delete result = " + this.n.delete());
        }
    }

    public final /* synthetic */ void L() throws IOException {
        this.k.g();
    }

    public final /* synthetic */ void M(SurfaceHolder surfaceHolder, int i, int i2) throws IOException {
        this.k.t(surfaceHolder, i, i2);
    }

    public final /* synthetic */ void N(float f) {
        this.k.x(f);
    }

    public final /* synthetic */ void O(SurfaceHolder surfaceHolder, float f) {
        this.k.z(surfaceHolder, f);
    }

    public final /* synthetic */ void P(add addVar) throws Throwable {
        Bitmap bitmapL = this.k.l();
        Context contextI = i();
        if (bitmapL == null || contextI == null) {
            return;
        }
        try {
            addVar.onNext(ay1.a(contextI, bitmapL, 25.0f));
        } catch (Exception e) {
            f2b.c("OutfitsWatchFaceCustomCameraPresenter", "[switchCamera] Exception " + e.getMessage());
        }
    }

    public final /* synthetic */ void Q(Bitmap bitmap) throws Throwable {
        bud budVarJ = j();
        if (budVarJ != null) {
            budVarJ.m(bitmap);
        }
    }

    public final /* synthetic */ void R(final af4.c cVar, final Bitmap bitmap) {
        if (cVar != null) {
            this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.lud
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.a(bitmap);
                }
            });
        }
    }

    public final void S() {
        dxg.f(this.k.o() ? "660417" : "660416");
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) throws IOException {
        this.l.start();
        this.m = new Handler(this.l.getLooper());
        this.k = af4.k();
        J();
    }

    @Override // com.oplus.aiunit.vision.ztd
    public void q(gtd.c cVar) {
        if (i() != null) {
            gtd.b().c((AppCompatActivity) i(), new gtd.b() { // from class: com.oplus.aiunit.vision.jud
                @Override // com.oplus.aiunit.vision.gtd.b
                public final void onSuccess() {
                    this.a.K();
                }
            }, cVar);
        }
    }

    @Override // com.oplus.aiunit.vision.ztd
    public void r() {
        this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.dud
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.i.L();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ztd
    public String s() {
        return this.n.getAbsolutePath();
    }

    @Override // com.oplus.aiunit.vision.ztd
    public void t(int i, int i2, float f, float f2, af4.b bVar) {
        this.k.n(i, i2, f, f2, bVar);
    }

    @Override // com.oplus.aiunit.vision.ztd
    public void takePicture(final af4.c cVar) {
        this.k.takePicture(new af4.c() { // from class: com.oplus.aiunit.vision.hud
            @Override // com.oplus.aiunit.vision.af4.c
            public final void a(Bitmap bitmap) {
                this.a.R(cVar, bitmap);
            }
        });
        S();
    }

    @Override // com.oplus.aiunit.vision.ztd
    public void u() {
        Context contextI = i();
        if (contextI != null) {
            this.k.p(false);
            this.k.A(contextI);
        }
    }

    @Override // com.oplus.aiunit.vision.ztd
    public void v() {
        Context contextI = i();
        if (contextI != null) {
            this.k.u(contextI);
            this.k.w(contextI);
        }
    }

    @Override // com.oplus.aiunit.vision.ztd
    public void w(final SurfaceHolder surfaceHolder, final int i, final int i2) {
        this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.sud
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.i.M(surfaceHolder, i, i2);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ztd
    public void x() {
        HandlerThread handlerThread = this.l;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        af4.v();
    }

    @Override // com.oplus.aiunit.vision.ztd
    public void y(final float f) {
        this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.fud
            @Override // java.lang.Runnable
            public final void run() {
                this.i.N(f);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ztd
    public void z(final SurfaceHolder surfaceHolder, final float f) {
        this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.nud
            @Override // java.lang.Runnable
            public final void run() {
                this.i.O(surfaceHolder, f);
            }
        });
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.pud
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.P(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.rud
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Q((Bitmap) obj);
            }
        });
    }
}
