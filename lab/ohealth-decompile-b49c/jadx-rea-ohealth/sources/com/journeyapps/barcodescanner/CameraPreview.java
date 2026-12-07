package com.journeyapps.barcodescanner;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.google.zxing.client.android.R$id;
import com.google.zxing.client.android.R$styleable;
import com.journeyapps.barcodescanner.CameraPreview;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.oplus.aiunit.vision.a6h;
import com.oplus.aiunit.vision.cv7;
import com.oplus.aiunit.vision.es2;
import com.oplus.aiunit.vision.jb6;
import com.oplus.aiunit.vision.k9o;
import com.oplus.aiunit.vision.mxe;
import com.oplus.aiunit.vision.q13;
import com.oplus.aiunit.vision.ss2;
import com.oplus.aiunit.vision.x5h;
import com.oplus.aiunit.vision.zpi;
import com.oplus.aiunit.vision.zt7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class CameraPreview extends ViewGroup {
    public static final String I = "CameraPreview";
    public zpi A;
    public double B;
    public mxe C;
    public boolean D;
    public final SurfaceHolder.Callback E;
    public final Handler.Callback F;
    public x5h G;
    public final f H;
    public es2 i;
    public WindowManager j;
    public Handler k;
    public boolean l;
    public SurfaceView m;
    public TextureView n;
    public boolean o;
    public a6h p;
    public int q;
    public List<f> r;
    public jb6 s;
    public CameraSettings t;
    public zpi u;
    public zpi v;
    public Rect w;
    public zpi x;
    public Rect y;
    public Rect z;

    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            CameraPreview.this.x = new zpi(i, i2);
            CameraPreview.this.C();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public class b implements SurfaceHolder.Callback {
        public b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (surfaceHolder == null) {
                Log.e(CameraPreview.I, "*** WARNING *** surfaceChanged() gave us a null surface!");
                return;
            }
            CameraPreview.this.x = new zpi(i2, i3);
            CameraPreview.this.C();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            CameraPreview.this.x = null;
        }
    }

    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == R$id.zxing_prewiew_size_ready) {
                CameraPreview.this.w((zpi) message.obj);
                return true;
            }
            if (i != R$id.zxing_camera_error) {
                if (i != R$id.zxing_camera_closed) {
                    return false;
                }
                CameraPreview.this.H.b();
                return false;
            }
            Exception exc = (Exception) message.obj;
            if (!CameraPreview.this.r()) {
                return false;
            }
            CameraPreview.this.u();
            CameraPreview.this.H.c(exc);
            return false;
        }
    }

    public class d implements x5h {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.x5h
        public void onRotationChanged(int i) {
            CameraPreview.this.k.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.ns2
                @Override // java.lang.Runnable
                public final void run() {
                    CameraPreview.this.z();
                }
            }, 250L);
        }
    }

    public class e implements f {
        public e() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void a() {
            Iterator it = CameraPreview.this.r.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a();
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void b() {
            Iterator it = CameraPreview.this.r.iterator();
            while (it.hasNext()) {
                ((f) it.next()).b();
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void c(Exception exc) {
            Iterator it = CameraPreview.this.r.iterator();
            while (it.hasNext()) {
                ((f) it.next()).c(exc);
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void d() {
            Iterator it = CameraPreview.this.r.iterator();
            while (it.hasNext()) {
                ((f) it.next()).d();
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void e() {
            Iterator it = CameraPreview.this.r.iterator();
            while (it.hasNext()) {
                ((f) it.next()).e();
            }
        }
    }

    public interface f {
        void a();

        void b();

        void c(Exception exc);

        void d();

        void e();
    }

    public CameraPreview(Context context) {
        super(context);
        this.l = false;
        this.o = false;
        this.q = -1;
        this.r = new ArrayList();
        this.t = new CameraSettings();
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = 0.1d;
        this.C = null;
        this.D = false;
        this.E = new b();
        this.F = new c();
        this.G = new d();
        this.H = new e();
        p(context, null, 0, 0);
    }

    private int getDisplayRotation() {
        return this.j.getDefaultDisplay().getRotation();
    }

    public final void A() {
        if (this.l) {
            TextureView textureView = new TextureView(getContext());
            this.n = textureView;
            textureView.setSurfaceTextureListener(D());
            addView(this.n);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.m = surfaceView;
        surfaceView.getHolder().addCallback(this.E);
        addView(this.m);
    }

    public final void B(ss2 ss2Var) {
        if (this.o || this.i == null) {
            return;
        }
        Log.i(I, "Starting preview");
        this.i.w(ss2Var);
        this.i.y();
        this.o = true;
        x();
        this.H.e();
    }

    public final void C() {
        Rect rect;
        zpi zpiVar = this.x;
        if (zpiVar == null || this.v == null || (rect = this.w) == null) {
            return;
        }
        if (this.m != null && zpiVar.equals(new zpi(rect.width(), this.w.height()))) {
            B(new ss2(this.m.getHolder()));
            return;
        }
        TextureView textureView = this.n;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.v != null) {
            this.n.setTransform(l(new zpi(this.n.getWidth(), this.n.getHeight()), this.v));
        }
        B(new ss2(this.n.getSurfaceTexture()));
    }

    @TargetApi(14)
    public final TextureView.SurfaceTextureListener D() {
        return new a();
    }

    public es2 getCameraInstance() {
        return this.i;
    }

    public CameraSettings getCameraSettings() {
        return this.t;
    }

    public Rect getFramingRect() {
        return this.y;
    }

    public zpi getFramingRectSize() {
        return this.A;
    }

    public double getMarginFraction() {
        return this.B;
    }

    public Rect getPreviewFramingRect() {
        return this.z;
    }

    public mxe getPreviewScalingStrategy() {
        mxe mxeVar = this.C;
        return mxeVar != null ? mxeVar : this.n != null ? new q13() : new zt7();
    }

    public zpi getPreviewSize() {
        return this.v;
    }

    public void i(f fVar) {
        this.r.add(fVar);
    }

    public final void j() {
        zpi zpiVar;
        jb6 jb6Var;
        zpi zpiVar2 = this.u;
        if (zpiVar2 == null || (zpiVar = this.v) == null || (jb6Var = this.s) == null) {
            this.z = null;
            this.y = null;
            this.w = null;
            throw new IllegalStateException("containerSize or previewSize is not set yet");
        }
        int i = zpiVar.i;
        int i2 = zpiVar.j;
        int i3 = zpiVar2.i;
        int i4 = zpiVar2.j;
        Rect rectD = jb6Var.d(zpiVar);
        if (rectD.width() <= 0 || rectD.height() <= 0) {
            return;
        }
        this.w = rectD;
        this.y = k(new Rect(0, 0, i3, i4), this.w);
        Rect rect = new Rect(this.y);
        Rect rect2 = this.w;
        rect.offset(-rect2.left, -rect2.top);
        Rect rect3 = new Rect((rect.left * i) / this.w.width(), (rect.top * i2) / this.w.height(), (rect.right * i) / this.w.width(), (rect.bottom * i2) / this.w.height());
        this.z = rect3;
        if (rect3.width() > 0 && this.z.height() > 0) {
            this.H.a();
            return;
        }
        this.z = null;
        this.y = null;
        Log.w(I, "Preview frame is too small");
    }

    public Rect k(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.A != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.A.i) / 2), Math.max(0, (rect3.height() - this.A.j) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(rect3.width() * this.B, rect3.height() * this.B);
        rect3.inset(iMin, iMin);
        if (rect3.height() > rect3.width()) {
            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
        }
        return rect3;
    }

    public Matrix l(zpi zpiVar, zpi zpiVar2) {
        float f2;
        float f3 = zpiVar.i / zpiVar.j;
        float f4 = zpiVar2.i / zpiVar2.j;
        float f5 = 1.0f;
        if (f3 < f4) {
            float f6 = f4 / f3;
            f2 = 1.0f;
            f5 = f6;
        } else {
            f2 = f3 / f4;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f5, f2);
        int i = zpiVar.i;
        int i2 = zpiVar.j;
        matrix.postTranslate((i - (i * f5)) / 2.0f, (i2 - (i2 * f2)) / 2.0f);
        return matrix;
    }

    public final void m(zpi zpiVar) {
        this.u = zpiVar;
        es2 es2Var = this.i;
        if (es2Var == null || es2Var.n() != null) {
            return;
        }
        jb6 jb6Var = new jb6(getDisplayRotation(), zpiVar);
        this.s = jb6Var;
        jb6Var.e(getPreviewScalingStrategy());
        this.i.u(this.s);
        this.i.m();
        boolean z = this.D;
        if (z) {
            this.i.x(z);
        }
    }

    public es2 n() {
        es2 es2Var = new es2(getContext());
        es2Var.t(this.t);
        return es2Var;
    }

    public final void o() {
        if (this.i != null) {
            Log.w(I, "initCamera called twice");
            return;
        }
        es2 es2VarN = n();
        this.i = es2VarN;
        es2VarN.v(this.k);
        this.i.r();
        this.q = getDisplayRotation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        A();
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m(new zpi(i3 - i, i4 - i2));
        SurfaceView surfaceView = this.m;
        if (surfaceView == null) {
            TextureView textureView = this.n;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.w;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.D);
        return bundle;
    }

    public final void p(Context context, AttributeSet attributeSet, int i, int i2) {
        if (getBackground() == null) {
            setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        q(attributeSet);
        this.j = (WindowManager) context.getSystemService("window");
        this.k = new Handler(this.F);
        this.p = new a6h();
    }

    public void q(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.zxing_camera_preview);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.zxing_camera_preview_zxing_framing_rect_width, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.zxing_camera_preview_zxing_framing_rect_height, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.A = new zpi(dimension, dimension2);
        }
        this.l = typedArrayObtainStyledAttributes.getBoolean(R$styleable.zxing_camera_preview_zxing_use_texture_view, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.zxing_camera_preview_zxing_preview_scaling_strategy, -1);
        if (integer == 1) {
            this.C = new q13();
        } else if (integer == 2) {
            this.C = new zt7();
        } else if (integer == 3) {
            this.C = new cv7();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean r() {
        return this.i != null;
    }

    public boolean s() {
        es2 es2Var = this.i;
        return es2Var == null || es2Var.p();
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.t = cameraSettings;
    }

    public void setFramingRectSize(zpi zpiVar) {
        this.A = zpiVar;
    }

    public void setMarginFraction(double d2) {
        if (d2 >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.B = d2;
    }

    public void setPreviewScalingStrategy(mxe mxeVar) {
        this.C = mxeVar;
    }

    public void setTorch(boolean z) {
        this.D = z;
        es2 es2Var = this.i;
        if (es2Var != null) {
            es2Var.x(z);
        }
    }

    public void setUseTextureView(boolean z) {
        this.l = z;
    }

    public boolean t() {
        return this.o;
    }

    public void u() {
        TextureView textureView;
        SurfaceView surfaceView;
        k9o.a();
        Log.d(I, "pause()");
        this.q = -1;
        es2 es2Var = this.i;
        if (es2Var != null) {
            es2Var.l();
            this.i = null;
            this.o = false;
        } else {
            this.k.sendEmptyMessage(R$id.zxing_camera_closed);
        }
        if (this.x == null && (surfaceView = this.m) != null) {
            surfaceView.getHolder().removeCallback(this.E);
        }
        if (this.x == null && (textureView = this.n) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.u = null;
        this.v = null;
        this.z = null;
        this.p.f();
        this.H.d();
    }

    public void v() throws InterruptedException {
        es2 cameraInstance = getCameraInstance();
        u();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.p() && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public final void w(zpi zpiVar) {
        this.v = zpiVar;
        if (this.u != null) {
            j();
            requestLayout();
            C();
        }
    }

    public void x() {
    }

    public void y() {
        k9o.a();
        Log.d(I, "resume()");
        o();
        if (this.x != null) {
            C();
        } else {
            SurfaceView surfaceView = this.m;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.E);
            } else {
                TextureView textureView = this.n;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        D().onSurfaceTextureAvailable(this.n.getSurfaceTexture(), this.n.getWidth(), this.n.getHeight());
                    } else {
                        this.n.setSurfaceTextureListener(D());
                    }
                }
            }
        }
        requestLayout();
        this.p.e(getContext(), this.G);
    }

    public final void z() {
        if (!r() || getDisplayRotation() == this.q) {
            return;
        }
        u();
        y();
    }

    public CameraPreview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = false;
        this.o = false;
        this.q = -1;
        this.r = new ArrayList();
        this.t = new CameraSettings();
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = 0.1d;
        this.C = null;
        this.D = false;
        this.E = new b();
        this.F = new c();
        this.G = new d();
        this.H = new e();
        p(context, attributeSet, 0, 0);
    }

    public CameraPreview(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = false;
        this.o = false;
        this.q = -1;
        this.r = new ArrayList();
        this.t = new CameraSettings();
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = 0.1d;
        this.C = null;
        this.D = false;
        this.E = new b();
        this.F = new c();
        this.G = new d();
        this.H = new e();
        p(context, attributeSet, i, 0);
    }
}
