package com.journeyapps.barcodescanner.camera;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.oplus.aiunit.vision.auj;
import com.oplus.aiunit.vision.cw0;
import com.oplus.aiunit.vision.jb6;
import com.oplus.aiunit.vision.q90;
import com.oplus.aiunit.vision.ss2;
import com.oplus.aiunit.vision.swe;
import com.oplus.aiunit.vision.vld;
import com.oplus.aiunit.vision.zpi;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.DebugKt;

/* loaded from: classes7.dex */
public final class b {
    public static final String n = "b";
    public Camera a;
    public Camera.CameraInfo b;
    public cw0 c;
    public q90 d;
    public boolean e;
    public String f;
    public jb6 h;
    public zpi i;
    public zpi j;
    public Context l;
    public CameraSettings g = new CameraSettings();
    public int k = -1;
    public final a m = new a();

    public final class a implements Camera.PreviewCallback {
        public swe a;
        public zpi b;

        public a() {
        }

        public void a(swe sweVar) {
            this.a = sweVar;
        }

        public void b(zpi zpiVar) {
            this.b = zpiVar;
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            zpi zpiVar = this.b;
            swe sweVar = this.a;
            if (zpiVar == null || sweVar == null) {
                Log.d(b.n, "Got preview callback, but no handler or resolution available");
                if (sweVar != null) {
                    sweVar.b(new Exception("No resolution available"));
                    return;
                }
                return;
            }
            try {
                if (bArr == null) {
                    throw new NullPointerException("No preview data received");
                }
                auj aujVar = new auj(bArr, zpiVar.i, zpiVar.j, camera.getParameters().getPreviewFormat(), b.this.f());
                if (b.this.b.facing == 1) {
                    aujVar.e(true);
                }
                sweVar.a(aujVar);
            } catch (RuntimeException e) {
                Log.e(b.n, "Camera preview failed", e);
                sweVar.b(e);
            }
        }
    }

    public b(Context context) {
        this.l = context;
    }

    public static List<zpi> i(Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                new zpi(previewSize.width, previewSize.height);
                arrayList.add(new zpi(previewSize.width, previewSize.height));
                return arrayList;
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new zpi(size.width, size.height));
            }
        }
        return arrayList;
    }

    public final int c() {
        int iC = this.h.c();
        int i = 0;
        if (iC != 0) {
            if (iC == 1) {
                i = 90;
            } else if (iC == 2) {
                i = 180;
            } else if (iC == 3) {
                i = 270;
            }
        }
        Camera.CameraInfo cameraInfo = this.b;
        int i2 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE)) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE : ((cameraInfo.orientation - i) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        Log.i(n, "Camera Display Orientation: " + i2);
        return i2;
    }

    public void d() {
        Camera camera = this.a;
        if (camera != null) {
            camera.release();
            this.a = null;
        }
    }

    public void e() {
        if (this.a == null) {
            throw new RuntimeException("Camera not open");
        }
        r();
    }

    public int f() {
        return this.k;
    }

    public final Camera.Parameters g() {
        Camera.Parameters parameters = this.a.getParameters();
        String str = this.f;
        if (str == null) {
            this.f = parameters.flatten();
            return parameters;
        }
        parameters.unflatten(str);
        return parameters;
    }

    public zpi h() {
        if (this.j == null) {
            return null;
        }
        return j() ? this.j.c() : this.j;
    }

    public boolean j() {
        int i = this.k;
        if (i != -1) {
            return i % 180 != 0;
        }
        throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
    }

    public boolean k() {
        String flashMode;
        Camera.Parameters parameters = this.a.getParameters();
        return (parameters == null || (flashMode = parameters.getFlashMode()) == null || (!DebugKt.DEBUG_PROPERTY_VALUE_ON.equals(flashMode) && !"torch".equals(flashMode))) ? false : true;
    }

    public void l() {
        Camera cameraB = vld.b(this.g.b());
        this.a = cameraB;
        if (cameraB == null) {
            throw new RuntimeException("Failed to open camera");
        }
        int iA = vld.a(this.g.b());
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.b = cameraInfo;
        Camera.getCameraInfo(iA, cameraInfo);
    }

    public void m(swe sweVar) {
        Camera camera = this.a;
        if (camera == null || !this.e) {
            return;
        }
        this.m.a(sweVar);
        camera.setOneShotPreviewCallback(this.m);
    }

    public final void n(int i) {
        this.a.setDisplayOrientation(i);
    }

    public void o(CameraSettings cameraSettings) {
        this.g = cameraSettings;
    }

    public final void p(boolean z) {
        Camera.Parameters parametersG = g();
        if (parametersG == null) {
            Log.w(n, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        String str = n;
        Log.i(str, "Initial camera parameters: " + parametersG.flatten());
        if (z) {
            Log.w(str, "In camera config safe mode -- most settings will not be honored");
        }
        com.journeyapps.barcodescanner.camera.a.g(parametersG, this.g.a(), z);
        if (!z) {
            com.journeyapps.barcodescanner.camera.a.k(parametersG, false);
            if (this.g.h()) {
                com.journeyapps.barcodescanner.camera.a.i(parametersG);
            }
            if (this.g.e()) {
                com.journeyapps.barcodescanner.camera.a.c(parametersG);
            }
            if (this.g.g()) {
                com.journeyapps.barcodescanner.camera.a.l(parametersG);
                com.journeyapps.barcodescanner.camera.a.h(parametersG);
                com.journeyapps.barcodescanner.camera.a.j(parametersG);
            }
        }
        List<zpi> listI = i(parametersG);
        if (listI.size() == 0) {
            this.i = null;
        } else {
            zpi zpiVarA = this.h.a(listI, j());
            this.i = zpiVarA;
            parametersG.setPreviewSize(zpiVarA.i, zpiVarA.j);
        }
        if (Build.DEVICE.equals("glass-1")) {
            com.journeyapps.barcodescanner.camera.a.e(parametersG);
        }
        Log.i(str, "Final camera parameters: " + parametersG.flatten());
        this.a.setParameters(parametersG);
    }

    public void q(jb6 jb6Var) {
        this.h = jb6Var;
    }

    public final void r() {
        try {
            int iC = c();
            this.k = iC;
            n(iC);
        } catch (Exception unused) {
            Log.w(n, "Failed to set rotation.");
        }
        try {
            p(false);
        } catch (Exception unused2) {
            try {
                p(true);
            } catch (Exception unused3) {
                Log.w(n, "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.a.getParameters().getPreviewSize();
        if (previewSize == null) {
            this.j = this.i;
        } else {
            this.j = new zpi(previewSize.width, previewSize.height);
        }
        this.m.b(this.j);
    }

    public void s(ss2 ss2Var) throws IOException {
        ss2Var.a(this.a);
    }

    public void t(boolean z) {
        if (this.a != null) {
            try {
                if (z != k()) {
                    cw0 cw0Var = this.c;
                    if (cw0Var != null) {
                        cw0Var.j();
                    }
                    Camera.Parameters parameters = this.a.getParameters();
                    com.journeyapps.barcodescanner.camera.a.k(parameters, z);
                    if (this.g.f()) {
                        com.journeyapps.barcodescanner.camera.a.d(parameters, z);
                    }
                    this.a.setParameters(parameters);
                    cw0 cw0Var2 = this.c;
                    if (cw0Var2 != null) {
                        cw0Var2.i();
                    }
                }
            } catch (RuntimeException e) {
                Log.e(n, "Failed to set torch", e);
            }
        }
    }

    public void u() {
        Camera camera = this.a;
        if (camera == null || this.e) {
            return;
        }
        camera.startPreview();
        this.e = true;
        this.c = new cw0(this.a, this.g);
        q90 q90Var = new q90(this.l, this, this.g);
        this.d = q90Var;
        q90Var.c();
    }

    public void v() {
        cw0 cw0Var = this.c;
        if (cw0Var != null) {
            cw0Var.j();
            this.c = null;
        }
        q90 q90Var = this.d;
        if (q90Var != null) {
            q90Var.d();
            this.d = null;
        }
        Camera camera = this.a;
        if (camera == null || !this.e) {
            return;
        }
        camera.stopPreview();
        this.m.a(null);
        this.e = false;
    }
}
