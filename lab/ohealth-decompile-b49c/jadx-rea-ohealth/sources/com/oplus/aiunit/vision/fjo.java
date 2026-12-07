package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import com.heytap.wearable.support.watchface.engine.gl.GLWatchFaceRenderer;
import com.heytap.wearable.support.watchface.gl.RenderObject;
import com.heytap.wearable.support.watchface.gl.material.ShaderProgram;
import com.heytap.wearable.support.watchface.gl.material.ShaderProgram3D;
import com.heytap.wearable.support.watchface.gl.material.ShaderProgramPlane2D;
import com.heytap.wearable.support.watchface.gl.material.Texture;
import com.heytap.wearable.support.watchface.gl.shape.Plane;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes7.dex */
public class fjo extends GLWatchFaceRenderer implements SurfaceTexture.OnFrameAvailableListener {
    public Plane[] A;
    public RenderObject B;
    public Bitmap C;
    public Canvas D;
    public Texture[] E;
    public Plane[] F;
    public ShaderProgramPlane2D G;
    public RenderObject H;
    public a I;
    public String L;
    public String M;
    public boolean Q;
    public float[] v;
    public SurfaceTexture w;
    public boolean x;
    public ShaderProgram y;
    public a9n[] z;

    public interface a {
        void a();

        void b();

        void c(Canvas canvas);
    }

    public fjo(Context context, com.heytap.wearable.support.watchface.engine.gl.a aVar, a aVar2, String str, String str2) {
        super(context, aVar);
        this.v = new float[16];
        this.x = false;
        this.y = new ShaderProgram3D();
        this.z = new a9n[]{new a9n()};
        this.A = new Plane[]{new Plane(2.0f, 2.0f)};
        this.B = new RenderObject();
        this.E = new Texture[]{new Texture()};
        this.F = new Plane[]{new Plane(2.0f, 2.0f)};
        this.G = new ShaderProgramPlane2D();
        this.H = new RenderObject();
        this.Q = true;
        this.L = str;
        this.M = str2;
        this.I = aVar2;
    }

    @Override // com.heytap.wearable.support.watchface.engine.gl.GLWatchFaceRenderer
    public void b() {
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        p();
        o();
    }

    @Override // com.heytap.wearable.support.watchface.engine.gl.GLWatchFaceRenderer
    public void c() {
        this.A[0].create();
        this.B.setMesh(this.A);
        d(this.y, this.L, this.M);
        this.B.setShaderProgram(this.y);
        this.B.setTexture(this.z);
        SurfaceTexture surfaceTextureA = this.z[0].a();
        this.w = surfaceTextureA;
        surfaceTextureA.setOnFrameAvailableListener(this);
        this.C = Bitmap.createBitmap(this.r, this.s, Bitmap.Config.ARGB_8888);
        this.D = new Canvas(this.C);
        m();
        this.F[0].create();
        d(this.G, "shader/vertexCanvas.shader", "shader/fragCanvas.shader");
        e(this.E[0], this.C);
        this.H.setMesh(this.F);
        this.H.setShaderProgram(this.G);
        this.H.setTexture(this.E);
        this.I.b();
    }

    public final void m() {
        this.C.eraseColor(0);
    }

    public void n(Canvas canvas) {
        this.I.c(canvas);
    }

    public final void o() {
        GLES20.glEnable(2884);
        this.H.draw();
    }

    @Override // com.heytap.wearable.support.watchface.engine.gl.GLWatchFaceRenderer, com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView.n
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            try {
                if (this.t) {
                    r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.onDrawFrame(gl10);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            this.x = true;
            this.I.a();
        }
    }

    public final void p() {
        GLES20.glClear(16384);
        this.B.draw();
    }

    public SurfaceTexture q() {
        return this.w;
    }

    public void r() {
        if (this.x) {
            this.w.updateTexImage();
            this.w.getTransformMatrix(this.v);
            this.y.useProgram();
            this.y.updateWorldMatrix(this.v);
            this.x = false;
        }
        if (this.Q) {
            m();
            n(this.D);
            l(this.E[0], this.C);
            this.Q = false;
        }
    }
}
