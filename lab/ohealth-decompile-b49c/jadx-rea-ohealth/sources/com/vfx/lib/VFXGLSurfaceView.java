package com.vfx.lib;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes12.dex */
public class VFXGLSurfaceView extends GLSurfaceView {
    public static final String l = "VFXGLSurfaceView";
    public static VFXGLSurfaceView m;
    public VFXRenderer i;
    public boolean j;
    public boolean k;

    public class a implements Runnable {
        public final /* synthetic */ int i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;

        public a(int i, float f, float f2) {
            this.i = i;
            this.j = f;
            this.k = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            VFXGLSurfaceView.this.i.handleActionPointerDown(this.i, this.j, this.k);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ int i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;

        public b(int i, float f, float f2) {
            this.i = i;
            this.j = f;
            this.k = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            VFXGLSurfaceView.this.i.handleActionDown(this.i, this.j, this.k);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ int[] i;
        public final /* synthetic */ float[] j;
        public final /* synthetic */ float[] k;

        public c(int[] iArr, float[] fArr, float[] fArr2) {
            this.i = iArr;
            this.j = fArr;
            this.k = fArr2;
        }

        @Override // java.lang.Runnable
        public void run() {
            VFXGLSurfaceView.this.i.handleActionMove(this.i, this.j, this.k);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ int[] i;
        public final /* synthetic */ float[] j;
        public final /* synthetic */ float[] k;

        public d(int[] iArr, float[] fArr, float[] fArr2) {
            this.i = iArr;
            this.j = fArr;
            this.k = fArr2;
        }

        @Override // java.lang.Runnable
        public void run() {
            VFXGLSurfaceView.this.i.handleActionMove(this.i, this.j, this.k);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ int i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;

        public e(int i, float f, float f2) {
            this.i = i;
            this.j = f;
            this.k = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            VFXGLSurfaceView.this.i.handleActionUp(this.i, this.j, this.k);
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ int i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;

        public f(int i, float f, float f2) {
            this.i = i;
            this.j = f;
            this.k = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            VFXGLSurfaceView.this.i.handleActionUp(this.i, this.j, this.k);
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ int[] i;
        public final /* synthetic */ float[] j;
        public final /* synthetic */ float[] k;

        public g(int[] iArr, float[] fArr, float[] fArr2) {
            this.i = iArr;
            this.j = fArr;
            this.k = fArr2;
        }

        @Override // java.lang.Runnable
        public void run() {
            VFXGLSurfaceView.this.i.handleActionCancel(this.i, this.j, this.k);
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ int[] i;
        public final /* synthetic */ float[] j;
        public final /* synthetic */ float[] k;

        public h(int[] iArr, float[] fArr, float[] fArr2) {
            this.i = iArr;
            this.j = fArr;
            this.k = fArr2;
        }

        @Override // java.lang.Runnable
        public void run() {
            VFXGLSurfaceView.this.i.handleActionCancel(this.i, this.j, this.k);
        }
    }

    public VFXGLSurfaceView(Context context) {
        super(context);
        this.j = false;
        this.k = false;
        b();
    }

    public static VFXGLSurfaceView getInstance() {
        return m;
    }

    public void b() {
        setEGLContextClientVersion(3);
        setFocusableInTouchMode(false);
        m = this;
        setClickable(false);
    }

    public VFXRenderer getVFXRenderer() {
        return this.i;
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        Log.v(l, "java VFXGLSurfaceView onPause");
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        Log.v(l, "java VFXGLSurfaceView onResume");
        super.onResume();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        if (isInEditMode()) {
            return;
        }
        this.i.setScreenWidthAndHeight(i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int[] iArr = new int[pointerCount];
        float[] fArr = new float[pointerCount];
        float[] fArr2 = new float[pointerCount];
        if (this.j) {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(((Activity) getContext()).getCurrentFocus().getWindowToken(), 0);
            requestFocus();
            this.j = false;
        }
        for (int i = 0; i < pointerCount; i++) {
            iArr[i] = motionEvent.getPointerId(i);
            fArr[i] = motionEvent.getX(i);
            fArr2[i] = motionEvent.getY(i);
        }
        if (motionEvent.getAction() != 2) {
            Log.d(l, "VFX--------------------onTouchEvent--------------------pMotionEvent.getAction(): " + (motionEvent.getAction() & 255));
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            queueEvent(new b(motionEvent.getPointerId(0), fArr[0], fArr2[0]));
        } else if (action == 1) {
            queueEvent(new f(motionEvent.getPointerId(0), fArr[0], fArr2[0]));
        } else if (action != 2) {
            if (action != 3) {
                if (action == 5) {
                    int action2 = motionEvent.getAction() >> 8;
                    queueEvent(new a(motionEvent.getPointerId(action2), motionEvent.getX(action2), motionEvent.getY(action2)));
                } else if (action == 6) {
                    int action3 = motionEvent.getAction() >> 8;
                    if (this.k || action3 == 0) {
                        queueEvent(new e(motionEvent.getPointerId(action3), motionEvent.getX(action3), motionEvent.getY(action3)));
                    }
                }
            } else if (this.k) {
                queueEvent(new h(iArr, fArr, fArr2));
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= pointerCount) {
                        break;
                    }
                    if (iArr[i2] == 0) {
                        queueEvent(new g(new int[]{0}, new float[]{fArr[i2]}, new float[]{fArr2[i2]}));
                        break;
                    }
                    i2++;
                }
            }
        } else if (this.k) {
            queueEvent(new d(iArr, fArr, fArr2));
        } else {
            int i3 = 0;
            while (true) {
                if (i3 >= pointerCount) {
                    break;
                }
                if (iArr[i3] == 0) {
                    queueEvent(new c(new int[]{0}, new float[]{fArr[i3]}, new float[]{fArr2[i3]}));
                    break;
                }
                i3++;
            }
        }
        return true;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void setAlpha(float f2) {
        super.setAlpha(f2);
    }

    public void setMultipleTouchEnabled(boolean z) {
        this.k = z;
    }

    public void setSoftKeyboardShown(boolean z) {
        this.j = z;
    }

    public void setVFXRenderer(VFXRenderer vFXRenderer) {
        this.i = vFXRenderer;
        setRenderer(vFXRenderer);
    }

    public VFXGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = false;
        this.k = false;
        b();
    }
}
