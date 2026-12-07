package com.heytap.wearable.support.watchface.engine.gl;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.heytap.wearable.support.watchface.common.log.SdkDebugLog;
import com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView;
import com.heytap.wearable.support.watchface.gl.RenderObject;
import com.heytap.wearable.support.watchface.gl.material.ShaderProgram;
import com.heytap.wearable.support.watchface.gl.material.ShaderProgramPlane2D;
import com.heytap.wearable.support.watchface.gl.material.Texture;
import com.heytap.wearable.support.watchface.gl.shape.Plane;
import com.oplus.aiunit.vision.qt9;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes7.dex */
public class GLWatchFaceRenderer implements CustomGLSurfaceView.n {
    public State i;
    public Context q;
    public boolean j = false;
    public Lock k = new ReentrantLock();
    public ShaderProgram l = new ShaderProgramPlane2D();
    public Texture[] m = {new Texture()};
    public Plane[] n = {new Plane(2.0f, 2.0f)};
    public RenderObject o = new RenderObject();
    public int p = 0;
    public int r = 368;
    public int s = 448;
    public boolean t = false;
    public boolean u = false;

    public enum State {
        PrepareState,
        ReadyState,
        ChangeState
    }

    public GLWatchFaceRenderer(Context context, a aVar) {
        this.i = State.PrepareState;
        SdkDebugLog.d("WatchFaceRenderer3D", "WatchFaceRenderer3D()");
        this.q = context;
        this.i = State.ReadyState;
    }

    public final void a() {
        for (int iGlGetError = GLES20.glGetError(); iGlGetError != 0; iGlGetError = GLES20.glGetError()) {
            SdkDebugLog.d("WatchFaceRenderer3D", "checkGLError" + iGlGetError);
        }
    }

    public void b() {
        throw null;
    }

    public void c() {
        throw null;
    }

    public boolean d(ShaderProgram shaderProgram, String str, String str2) {
        return shaderProgram.create(g(str), g(str2)).booleanValue();
    }

    public void e(Texture texture, Bitmap bitmap) {
        if (texture != null) {
            texture.updateData(bitmap);
        }
    }

    public boolean f(boolean z) {
        return true;
    }

    public String g(String str) throws IOException {
        String str2 = "";
        InputStream inputStreamOpen = null;
        if (str != null) {
            try {
                inputStreamOpen = this.q.getAssets().open(str);
                byte[] bArr = new byte[inputStreamOpen.available()];
                if (inputStreamOpen.read(bArr) != -1) {
                    str2 = new String(bArr, "UTF-8");
                }
            } catch (Exception e) {
                SdkDebugLog.e("WatchFaceRenderer3D", "[loadShader]:IOException:" + e.getMessage());
                return "";
            } finally {
                qt9.a(inputStreamOpen, "WatchFaceRenderer3D");
            }
        }
        return str2;
    }

    public void h() {
    }

    public void i() {
    }

    public void j() {
        this.i = State.ReadyState;
    }

    public final void k() {
        try {
            throw null;
        } catch (Exception unused) {
            new StringBuilder().append("[updatePreTexture]:IOException:fileResID_");
            throw null;
        }
    }

    public void l(Texture texture, Bitmap bitmap) {
        if (texture != null) {
            texture.updateSubData(bitmap);
        }
    }

    @Override // com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView.n
    public void onDrawFrame(GL10 gl10) {
        GLES20.glEnable(2884);
        GLES20.glDisable(2929);
        State state = State.ReadyState;
        State state2 = this.i;
        if (state == state2) {
            if (!this.t) {
                SdkDebugLog.d("WatchFaceRenderer3D", "onDrawFrame:ChangeState:initResource");
                c();
                this.t = true;
            }
            b();
        } else if (State.PrepareState == state2) {
            GLES20.glClear(16384);
            RenderObject renderObject = this.o;
            if (renderObject != null) {
                renderObject.draw();
            }
            int i = this.p;
            if (i < 4) {
                if (i == 3) {
                    c();
                    this.t = true;
                    i();
                }
            } else if (f(false)) {
                j();
            }
            this.p++;
        } else if (State.ChangeState == state2) {
            SdkDebugLog.d("WatchFaceRenderer3D", "onDrawFrame:ChangeState");
            GLES20.glClear(16384);
            if (!this.t) {
                SdkDebugLog.d("WatchFaceRenderer3D", "onDrawFrame:ChangeState:initResource");
                c();
                this.t = true;
            }
            if (this.u) {
                RenderObject renderObject2 = this.o;
                if (renderObject2 != null) {
                    renderObject2.draw();
                }
                if (f(true) && this.p > 1) {
                    i();
                    j();
                }
            } else {
                this.p = 0;
                k();
                h();
                this.u = true;
                RenderObject renderObject3 = this.o;
                if (renderObject3 != null) {
                    renderObject3.draw();
                }
            }
            this.p++;
        }
        a();
    }

    @Override // com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView.n
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.r = i;
        this.s = i2;
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // com.heytap.wearable.support.watchface.engine.gl.CustomGLSurfaceView.n
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 0.0f);
        a();
    }
}
