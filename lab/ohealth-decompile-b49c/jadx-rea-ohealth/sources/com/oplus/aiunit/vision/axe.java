package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageReaderProxyProvider;
import androidx.camera.core.Preview;
import androidx.camera.core.ZoomState;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.health.zxing.analyzer.QRCodeAnalyzer;
import com.heytap.health.zxing.proxy.HeytapAndroidImageReaderProxy;
import com.heytap.sporthealth.blib.Consistents;
import java.io.IOException;

/* loaded from: classes2.dex */
public class axe extends a6 {
    public final PreviewView b;
    public final Size c;
    public ProcessCameraProvider d;
    public Preview e;
    public Context f;
    public ImageAnalysis g;
    public CameraSelector h;
    public dwa<ProcessCameraProvider> i;
    public Camera j;
    public long k;
    public boolean l;
    public float m;
    public float n;
    public boolean o;
    public MediatorLiveData<Boolean> p;
    public MutableLiveData<Boolean> q;
    public QRCodeAnalyzer r;

    public class a extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public a() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (axe.this.j == null || axe.this.j.getCameraInfo().getZoomState().getValue() == null) {
                return true;
            }
            axe.this.E(axe.this.j.getCameraInfo().getZoomState().getValue().getZoomRatio() * scaleFactor);
            return true;
        }
    }

    public axe(Handler handler, Context context) {
        super(handler);
        this.p = new MediatorLiveData<>();
        this.q = new MutableLiveData<>();
        this.f = context;
        PreviewView previewView = new PreviewView(context);
        this.b = previewView;
        previewView.setImplementationMode(PreviewView.ImplementationMode.COMPATIBLE);
        DisplayMetrics displayMetrics = this.f.getResources().getDisplayMetrics();
        this.c = new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
        final ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(this.f, new a());
        C(true);
        previewView.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.twe
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.i.w(scaleGestureDetector, view, motionEvent);
            }
        });
        this.r = new QRCodeAnalyzer(new b5f() { // from class: com.oplus.aiunit.vision.uwe
            @Override // com.oplus.aiunit.vision.b5f
            public final boolean P0(cqh cqhVar) {
                return this.i.x(cqhVar);
            }
        });
    }

    public static /* synthetic */ ImageReaderProxy j(int i, int i2, int i3, int i4, long j) {
        return new HeytapAndroidImageReaderProxy(i, i2, i3, i4);
    }

    public final /* synthetic */ void A() {
        try {
            this.d = this.i.get();
            Preview previewBuild = new Preview.Builder().setTargetResolution(this.c).build();
            this.e = previewBuild;
            previewBuild.setSurfaceProvider(this.b.getSurfaceProvider());
            ImageAnalysis imageAnalysisBuild = new ImageAnalysis.Builder().setTargetResolution(this.c).setImageReaderProxyProvider(new ImageReaderProxyProvider() { // from class: com.oplus.aiunit.vision.ywe
                @Override // androidx.camera.core.ImageReaderProxyProvider
                public final ImageReaderProxy newInstance(int i, int i2, int i3, int i4, long j) {
                    return axe.j(i, i2, i3, i4, j);
                }
            }).setBackpressureStrategy(0).build();
            this.g = imageAnalysisBuild;
            imageAnalysisBuild.setAnalyzer(iw8.e("PreviewCam"), this.r);
            this.h = CameraSelector.DEFAULT_BACK_CAMERA;
            this.d.unbindAll();
            this.j = this.d.bindToLifecycle((AppCompatActivity) this.f, this.h, this.e, this.g);
            this.q.postValue(Boolean.TRUE);
            this.p.addSource(this.j.getCameraInfo().getTorchState(), new Observer() { // from class: com.oplus.aiunit.vision.zwe
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.z((Integer) obj);
                }
            });
        } catch (Exception e) {
            fs2.b("PreviewCamera", "start camerax error!!! " + e.getMessage());
            this.q.postValue(Boolean.FALSE);
        }
    }

    public final /* synthetic */ void B() {
        ProcessCameraProvider processCameraProvider = this.d;
        if (processCameraProvider != null) {
            processCameraProvider.unbindAll();
        }
    }

    public a6 C(boolean z) {
        this.o = z;
        return this;
    }

    public void D(float f, float f2) {
        if (this.j != null) {
            fs2.a("PreviewCamera", "startAutoOrTapFocus:" + f + Consistents.CONTACT_DOS + f2);
            this.j.getCameraControl().startFocusAndMetering(new FocusMeteringAction.Builder(this.b.getMeteringPointFactory().createPoint(f, f2)).disableAutoCancel().build());
        }
    }

    public void E(float f) {
        ZoomState value;
        Camera camera = this.j;
        if (camera == null || (value = camera.getCameraInfo().getZoomState().getValue()) == null) {
            return;
        }
        this.j.getCameraControl().setZoomRatio(Math.max(Math.min(f, value.getMaxZoomRatio()), value.getMinZoomRatio()));
    }

    @Override // com.oplus.aiunit.vision.rp9
    public View a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.rp9
    @SuppressLint({"RestrictedApi", "UnsafeOptInUsageError"})
    public void b() {
        Preview preview;
        f2b.c("PreviewCamera", "startCamera");
        if (!com.heytap.health.base.permission.b.a(this.f, "android.permission.CAMERA")) {
            this.q.postValue(Boolean.FALSE);
            return;
        }
        ProcessCameraProvider processCameraProvider = this.d;
        if (processCameraProvider != null && (preview = this.e) != null && processCameraProvider.isBound(preview)) {
            fs2.a("PreviewCamera", "startCamera: filter!!!");
            this.q.postValue(Boolean.TRUE);
            return;
        }
        try {
            dwa<ProcessCameraProvider> processCameraProvider2 = ProcessCameraProvider.getInstance(this.f);
            this.i = processCameraProvider2;
            processCameraProvider2.addListener(new Runnable() { // from class: com.oplus.aiunit.vision.wwe
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.A();
                }
            }, ContextCompat.getMainExecutor(this.f));
        } catch (Exception e) {
            fs2.b("PreviewCamera", "getInstance camerax error!!! " + e.getMessage());
            this.q.postValue(Boolean.FALSE);
        }
    }

    @Override // com.oplus.aiunit.vision.sp9
    public LiveData<Boolean> d() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.rp9
    public void e() {
        f2b.c("PreviewCamera", "stopCamera");
        this.i.addListener(new Runnable() { // from class: com.oplus.aiunit.vision.vwe
            @Override // java.lang.Runnable
            public final void run() {
                this.i.B();
            }
        }, ContextCompat.getMainExecutor(this.f));
    }

    @Override // com.oplus.aiunit.vision.sp9
    public void enableTorch(boolean z) {
        if (this.j == null || !u()) {
            return;
        }
        this.j.getCameraControl().enableTorch(z);
    }

    @Override // com.oplus.aiunit.vision.a6
    public void f() {
        f2b.c("PreviewCamera", "destroy: ");
        Camera camera = this.j;
        if (camera != null) {
            this.p.removeSource(camera.getCameraInfo().getTorchState());
        }
        QRCodeAnalyzer qRCodeAnalyzer = this.r;
        if (qRCodeAnalyzer != null) {
            qRCodeAnalyzer.j();
        }
    }

    @Override // com.oplus.aiunit.vision.a6
    public void g(final Intent intent) {
        iw8.e("PreviewCam").submit(new Runnable() { // from class: com.oplus.aiunit.vision.xwe
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.i.y(intent);
            }
        });
    }

    public final int q(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 <= i2 && i4 <= i) {
            return 1;
        }
        while (i3 / i5 >= i2 && i4 / i5 >= i) {
            i5 *= 2;
        }
        return i5;
    }

    @Override // com.oplus.aiunit.vision.rp9
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public MutableLiveData<Boolean> c() {
        return this.q;
    }

    public MutableLiveData<Boolean> s() {
        return this.r.k();
    }

    public final void t(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.l = true;
                this.m = motionEvent.getX();
                this.n = motionEvent.getY();
                this.k = System.currentTimeMillis();
                return;
            }
            if (action != 1) {
                if (action != 2) {
                    return;
                }
                this.l = nib.a(this.m, this.n, motionEvent.getX(), motionEvent.getY()) < 20.0f;
            } else {
                if (!this.l || this.k + 150 <= System.currentTimeMillis()) {
                    return;
                }
                D(motionEvent.getX(), motionEvent.getY());
            }
        }
    }

    public boolean u() {
        Camera camera = this.j;
        if (camera != null) {
            return camera.getCameraInfo().hasFlashUnit();
        }
        return false;
    }

    public boolean v() {
        return this.o;
    }

    public final /* synthetic */ boolean w(ScaleGestureDetector scaleGestureDetector, View view, MotionEvent motionEvent) {
        t(motionEvent);
        if (v()) {
            return scaleGestureDetector.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final /* synthetic */ boolean x(cqh cqhVar) {
        h(1, cqhVar);
        return true;
    }

    public final /* synthetic */ void y(Intent intent) throws IOException {
        Uri data = intent.getData();
        Bitmap bitmapDecodeFileDescriptor = null;
        if (data != null) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f.getContentResolver().openFileDescriptor(data, "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                        options.inSampleSize = q(options, 1920, zzfjm.zzF);
                        options.inJustDecodeBounds = false;
                        fs2.c("PreviewCamera", "parsePhoto: " + options.outWidth + "  " + options.outHeight + "  " + options.inSampleSize);
                        bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    } finally {
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
            } catch (Exception e) {
                fs2.b("PreviewCamera", "getContentResolver error!!" + e.getMessage());
            }
        }
        this.r.m(bitmapDecodeFileDescriptor);
    }

    public final /* synthetic */ void z(Integer num) {
        this.p.postValue(Boolean.valueOf(1 == num.intValue()));
    }
}
