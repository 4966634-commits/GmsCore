package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.SurfaceHolder;
import com.google.android.gms.internal.wear_companion.zzfjm;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class af4 implements Camera.PreviewCallback {
    public static volatile af4 o;
    public Camera a;
    public boolean b;
    public boolean c;
    public int f;
    public int j;
    public int k;
    public byte[] l;
    public int d = -1;
    public int e = -1;
    public int g = 0;
    public int h = 90;
    public int i = 0;
    public SensorManager m = null;
    public SensorEventListener n = new a();

    public class a implements SensorEventListener {
        public a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (1 != sensorEvent.sensor.getType()) {
                return;
            }
            float[] fArr = sensorEvent.values;
            int iB = bd0.b(fArr[0], fArr[1]);
            if (af4.this.g != iB) {
                af4.this.g = iB;
                hnp.a("CustomCameraManager", "[onSensorChanged] mAngle " + af4.this.g);
            }
        }
    }

    public interface b {
        void a();

        void onSuccess();
    }

    public interface c {
        void a(Bitmap bitmap);
    }

    public af4() {
        this.f = -1;
        i();
        this.f = this.e;
    }

    public static /* synthetic */ void b(String str, b bVar, boolean z, Camera camera) {
        if (!z) {
            if (bVar != null) {
                bVar.a();
            }
        } else {
            Camera.Parameters parameters = camera.getParameters();
            parameters.setFocusMode(str);
            camera.setParameters(parameters);
            if (bVar != null) {
                bVar.onSuccess();
            }
        }
    }

    public static Rect e(int i, int i2, float f, float f2, float f3) {
        int i3 = (int) (((f / i) * 2000.0f) - 1000.0f);
        int i4 = (int) (((f2 / i2) * 2000.0f) - 1000.0f);
        int iIntValue = Float.valueOf(f3 * 300.0f).intValue() / 2;
        RectF rectF = new RectF(f(i3 - iIntValue, -1000, 1000), f(i4 - iIntValue, -1000, 1000), r3 + r5, r1 + r5);
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    public static int f(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    public static synchronized af4 k() {
        try {
            if (o == null) {
                synchronized (af4.class) {
                    try {
                        if (o == null) {
                            o = new af4();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return o;
    }

    public static void v() {
        if (o != null) {
            o = null;
        }
    }

    public void A(Context context) {
        if (this.m == null) {
            this.m = (SensorManager) context.getSystemService("sensor");
        }
        this.m.unregisterListener(this.n);
    }

    public void g() throws IOException {
        Camera camera = this.a;
        if (camera == null) {
            hnp.g("CustomCameraManager", "[destroyCamera]  mCamera = null and return ");
            return;
        }
        try {
            camera.setPreviewCallback(null);
            this.a.stopPreview();
            this.a.setPreviewDisplay(null);
            this.b = false;
            this.a.release();
            this.a = null;
        } catch (Exception e) {
            hnp.g("CustomCameraManager", "[destroyCamera]  Exception  " + e.getMessage());
        }
    }

    public final void h() {
        Camera camera = this.a;
        if (camera != null) {
            try {
                camera.enableShutterSound(false);
            } catch (Exception e) {
                hnp.g("CustomCameraManager", "[enableShutterSound]  Exception  " + e.getMessage());
            }
        }
    }

    public final void i() {
        hnp.a("CustomCameraManager", "[findAvailableCameras]");
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i = 0; i < numberOfCameras; i++) {
            Camera.getCameraInfo(i, cameraInfo);
            int i2 = cameraInfo.facing;
            if (i2 == 0) {
                this.e = i2;
            } else if (i2 == 1) {
                this.d = i2;
            }
        }
    }

    public final Bitmap j(byte[] bArr, int i) {
        float f;
        int i2;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        Matrix matrix = new Matrix();
        int i3 = this.f;
        if (i3 == this.e) {
            matrix.setRotate(i);
        } else if (i3 == this.d) {
            matrix.setRotate(360 - i);
            matrix.postScale(-1.0f, 1.0f);
        }
        int width = bitmapDecodeByteArray.getWidth();
        int height = bitmapDecodeByteArray.getHeight();
        if (height > width) {
            f = this.k / width;
            i2 = this.j;
        } else {
            f = this.j / width;
            i2 = this.k;
        }
        matrix.postScale(f, i2 / height);
        return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height, matrix, true);
    }

    public Bitmap l() {
        Camera camera;
        if (this.l != null && (camera = this.a) != null) {
            try {
                Camera.Size previewSize = camera.getParameters().getPreviewSize();
                if (previewSize == null) {
                    hnp.g("CustomCameraManager", "[getPreviewBitmap]  previewSize = null and return");
                    return null;
                }
                Bitmap bitmapM = m(previewSize);
                Matrix matrix = new Matrix();
                int i = this.f;
                if (i == this.e) {
                    matrix.setRotate(-90.0f);
                } else if (i == this.d) {
                    matrix.setRotate(90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                }
                int i2 = previewSize.width;
                int i3 = previewSize.height;
                if (i2 > i3) {
                    i2 = i3;
                }
                float f = this.k / i2;
                matrix.postScale(f, f);
                return Bitmap.createBitmap(bitmapM, 0, 0, previewSize.width, previewSize.height, matrix, true);
            } catch (Exception e) {
                hnp.b("CustomCameraManager", "[getPreviewBitmap] --> error=" + e.getMessage());
            }
        }
        return null;
    }

    public final Bitmap m(Camera.Size size) {
        new BitmapFactory.Options().inJustDecodeBounds = true;
        YuvImage yuvImage = new YuvImage(this.l, 17, size.width, size.height, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, size.width, size.height), 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
    }

    public void n(int i, int i2, float f, float f2, final b bVar) {
        hnp.a("CustomCameraManager", "[handleFocus] screenWidth " + i + " screenHeight " + i2);
        Camera camera = this.a;
        if (camera == null) {
            hnp.g("CustomCameraManager", "[handleFocus]  mCamera = null and return");
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            Rect rectE = e(i, i2, f, f2, 1.0f);
            this.a.cancelAutoFocus();
            if (parameters.getMaxNumFocusAreas() <= 0) {
                if (bVar != null) {
                    bVar.a();
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Camera.Area(rectE, 800));
            parameters.setFocusAreas(arrayList);
            final String focusMode = parameters.getFocusMode();
            parameters.setFocusMode("auto");
            this.a.setParameters(parameters);
            this.a.autoFocus(new Camera.AutoFocusCallback() { // from class: com.oplus.aiunit.vision.xe4
                @Override // android.hardware.Camera.AutoFocusCallback
                public final void onAutoFocus(boolean z, Camera camera2) {
                    af4.b(focusMode, bVar, z, camera2);
                }
            });
        } catch (Exception e) {
            hnp.g("CustomCameraManager", "[handleFocus]  Exception " + e.getMessage());
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public synchronized boolean o() {
        return this.f == this.d;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.l = bArr;
    }

    public void p(boolean z) {
        this.b = z;
    }

    public synchronized boolean q() {
        return this.c;
    }

    public final /* synthetic */ void r(int i, c cVar, byte[] bArr, Camera camera) {
        Bitmap bitmapJ = j(bArr, i);
        if (cVar != null) {
            cVar.a(bitmapJ);
        }
    }

    public final synchronized void s(int i) {
        hnp.a("CustomCameraManager", "[openCamera] id " + i);
        try {
            this.a = Camera.open(i);
        } catch (Exception e) {
            hnp.a("CustomCameraManager", "[openCamera] open Exception  " + e.getMessage());
        }
        h();
    }

    public void t(SurfaceHolder surfaceHolder, int i, int i2) throws IOException {
        hnp.a("CustomCameraManager", "[openCamera] ... previewHeight " + i + " previewWidth " + i2);
        if (this.a == null) {
            s(this.f);
        }
        this.j = i;
        this.k = i2;
        y(surfaceHolder, i / i2);
    }

    public synchronized void takePicture(final c cVar) {
        if (this.a == null) {
            hnp.g("CustomCameraManager", "[takePicture]  mCamera = null and return");
            return;
        }
        final int iA = bd0.a(this.g, this.h);
        try {
            this.a.takePicture(null, null, new Camera.PictureCallback() { // from class: com.oplus.aiunit.vision.ze4
                @Override // android.hardware.Camera.PictureCallback
                public final void onPictureTaken(byte[] bArr, Camera camera) {
                    this.a.r(iA, cVar, bArr, camera);
                }
            });
        } catch (Exception e) {
            hnp.g("CustomCameraManager", "[takePicture]  Exception " + e.getMessage());
        }
    }

    public void u(Context context) {
        if (this.m == null) {
            this.m = (SensorManager) context.getSystemService("sensor");
        }
        SensorManager sensorManager = this.m;
        sensorManager.registerListener(this.n, sensorManager.getDefaultSensor(1), 3);
    }

    public void w(Context context) {
        this.h = ms2.c(context, this.f);
    }

    public void x(float f) {
        int i;
        hnp.a("CustomCameraManager", "[setZoom] zoom " + f);
        Camera camera = this.a;
        if (camera == null) {
            hnp.g("CustomCameraManager", "[setZoom]  mCamera = null and return");
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters.isZoomSupported() && (i = (int) (f / 25.0f)) < parameters.getMaxZoom()) {
                int i2 = this.i + i;
                this.i = i2;
                if (i2 < 0) {
                    this.i = 0;
                } else if (i2 > parameters.getMaxZoom()) {
                    this.i = parameters.getMaxZoom();
                }
                parameters.setZoom(this.i);
                this.a.setParameters(parameters);
            }
        } catch (Exception e) {
            hnp.b("CustomCameraManager", "[setZoom] --> error=" + e.getMessage());
        }
    }

    public void y(SurfaceHolder surfaceHolder, float f) throws IOException {
        Camera camera;
        hnp.a("CustomCameraManager", "[startPreview] screenProp " + f);
        if (this.b) {
            hnp.g("CustomCameraManager", "[stopPreview]  mIsPreviewing is true and return");
            return;
        }
        if (surfaceHolder == null || (camera = this.a) == null) {
            hnp.g("CustomCameraManager", "[stopPreview]  (holder == null) || (mCamera == null) and return");
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
            if (supportedPreviewSizes == null) {
                hnp.g("CustomCameraManager", " supportedPreviewSizes = null,and return ");
                return;
            }
            Camera.Size sizeD = ms2.d(supportedPreviewSizes, zzfjm.zzF, f);
            List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
            if (supportedPictureSizes == null) {
                hnp.g("CustomCameraManager", " supportedPictureSizes = null,and return ");
                return;
            }
            Camera.Size sizeD2 = ms2.d(supportedPictureSizes, zzfjm.zzF, f);
            if (sizeD2 == null) {
                hnp.g("CustomCameraManager", " pictureSize = null,and return ");
                return;
            }
            hnp.a("CustomCameraManager", " previewSize.width = " + sizeD.width + " previewSize height = " + sizeD.height);
            parameters.setPreviewSize(sizeD.width, sizeD.height);
            hnp.a("CustomCameraManager", " pictureSize.width = " + sizeD2.width + " pictureSize height = " + sizeD2.height);
            parameters.setPictureSize(sizeD2.width, sizeD2.height);
            if (ms2.e(parameters.getSupportedFocusModes(), "auto")) {
                parameters.setFocusMode("auto");
            }
            if (ms2.f(parameters.getSupportedPictureFormats(), 256)) {
                parameters.setPictureFormat(256);
                parameters.setJpegQuality(100);
            }
            this.a.setParameters(parameters);
            this.a.setPreviewDisplay(surfaceHolder);
            this.a.setDisplayOrientation(this.h);
            this.a.setPreviewCallback(this);
            this.a.startPreview();
            this.b = true;
        } catch (Exception e) {
            hnp.g("CustomCameraManager", "[startPreview]  Exception  " + e.getMessage());
        }
    }

    public synchronized void z(SurfaceHolder surfaceHolder, float f) {
        try {
            hnp.a("CustomCameraManager", "[switchCamera] screenProp " + f);
            this.c = true;
            int i = this.f;
            int i2 = this.e;
            if (i == i2) {
                this.f = this.d;
            } else {
                this.f = i2;
            }
            g();
            s(this.f);
            h();
            y(surfaceHolder, f);
            this.c = false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
