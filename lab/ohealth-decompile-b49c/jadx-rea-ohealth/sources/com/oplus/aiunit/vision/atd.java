package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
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
public class atd extends psd {
    public af4 k;
    public final HandlerThread l = new HandlerThread("cameraHandlerThread");
    public Handler m = null;
    public File n;
    public int o;
    public String p;

    private void N() throws IOException {
        String str = ufl.f;
        File file = new File(str);
        if (!file.exists()) {
            hnp.b("OutfitsWatchFaceCustomCamera2Presenter", "[initFileDirAndClear] --> mkdirs=" + file.mkdirs());
        }
        lp7.i(str);
        File file2 = new File(file, "temp_photo.jpg");
        this.n = file2;
        if (file2.exists()) {
            hnp.a("OutfitsWatchFaceCustomCamera2Presenter", this.n.getAbsolutePath() + " delete result = " + this.n.delete());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() throws IOException {
        this.k.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(SurfaceHolder surfaceHolder, int i, int i2) throws IOException {
        this.k.t(surfaceHolder, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(float f) {
        this.k.x(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(SurfaceHolder surfaceHolder, float f) {
        this.k.z(surfaceHolder, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(add addVar) throws Throwable {
        Bitmap bitmapL = this.k.l();
        Context contextI = i();
        if (bitmapL == null || contextI == null) {
            return;
        }
        try {
            addVar.onNext(ay1.a(contextI, bitmapL, 25.0f));
        } catch (Exception e) {
            hnp.a("OutfitsWatchFaceCustomCamera2Presenter", "[switchCamera] Exception " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(Bitmap bitmap) throws Throwable {
        qsd qsdVarJ = j();
        if (qsdVarJ != null) {
            qsdVarJ.m(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(final af4.c cVar, final Bitmap bitmap) {
        if (cVar != null) {
            this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.wsd
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.a(bitmap);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.psd
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void O() {
        qsd qsdVar = (qsd) this.i.get();
        if (qsdVar != null) {
            qsdVar.x();
        }
    }

    @Override // com.oplus.aiunit.vision.psd
    public void B() {
        HandlerThread handlerThread = this.l;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        af4.v();
    }

    @Override // com.oplus.aiunit.vision.psd
    public void C(final float f) {
        this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.rsd
            @Override // java.lang.Runnable
            public final void run() {
                this.i.R(f);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.psd
    @SuppressLint({"CheckResult"})
    public void D(final SurfaceHolder surfaceHolder, final float f) {
        this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.xsd
            @Override // java.lang.Runnable
            public final void run() {
                this.i.S(surfaceHolder, f);
            }
        });
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ysd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.T(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.zsd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.U((Bitmap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        this.o = intent.getIntExtra("bundle_skip_from", 4);
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) throws IOException {
        this.l.start();
        this.m = new Handler(this.l.getLooper());
        this.p = onp.l().g().i();
        this.k = af4.k();
        N();
    }

    @Override // com.oplus.aiunit.vision.psd
    public void q(gtd.c cVar) {
        if (i() != null) {
            gtd.b().c((AppCompatActivity) i(), new gtd.b() { // from class: com.oplus.aiunit.vision.usd
                @Override // com.oplus.aiunit.vision.gtd.b
                public final void onSuccess() {
                    this.a.O();
                }
            }, cVar);
        }
    }

    @Override // com.oplus.aiunit.vision.psd
    public void r() {
        this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.tsd
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.i.P();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.psd
    public int s() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.psd
    public String t() {
        return this.n.getAbsolutePath();
    }

    @Override // com.oplus.aiunit.vision.psd
    public void takePicture(final af4.c cVar) {
        this.k.takePicture(new af4.c() { // from class: com.oplus.aiunit.vision.vsd
            @Override // com.oplus.aiunit.vision.af4.c
            public final void a(Bitmap bitmap) {
                this.a.V(cVar, bitmap);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.psd
    public String u() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.psd
    public void v(int i, int i2, float f, float f2, af4.b bVar) {
        this.k.n(i, i2, f, f2, bVar);
    }

    @Override // com.oplus.aiunit.vision.psd
    public boolean w() {
        return this.k.q();
    }

    @Override // com.oplus.aiunit.vision.psd
    public void x() {
        Context contextI = i();
        if (contextI != null) {
            this.k.p(false);
            this.k.A(contextI);
        }
    }

    @Override // com.oplus.aiunit.vision.psd
    public void y() {
        Context contextI = i();
        if (contextI != null) {
            this.k.u(contextI);
            this.k.w(contextI);
        }
    }

    @Override // com.oplus.aiunit.vision.psd
    public void z(final SurfaceHolder surfaceHolder, final int i, final int i2) {
        this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.ssd
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.i.Q(surfaceHolder, i, i2);
            }
        });
    }
}
