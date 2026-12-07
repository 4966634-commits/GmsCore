package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Input;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class zb5 extends d8 implements yb0 {
    public final boolean A;
    public SensorManager C;
    public final Handler H;
    public final Application I;
    public final Context L;
    public final uc0 M;
    public final xb0 Q;
    public boolean X;
    public final ja0 h0;
    public final Input.Orientation i0;
    public e k0;
    public SensorEventListener l0;
    public SensorEventListener m0;
    public SensorEventListener n0;
    public SensorEventListener o0;
    public final cc0 q0;
    public gre<d> n = new a(16, 1000);
    public gre<g> o = new b(16, 1000);
    public ArrayList<View.OnKeyListener> p = new ArrayList<>();
    public ArrayList<d> q = new ArrayList<>();
    public ArrayList<g> r = new ArrayList<>();
    public int[] s = new int[20];
    public int[] t = new int[20];
    public int[] u = new int[20];
    public int[] v = new int[20];
    public boolean[] w = new boolean[20];
    public int[] x = new int[20];
    public int[] y = new int[20];
    public float[] z = new float[20];
    public final boolean[] B = new boolean[20];
    public boolean D = false;
    public final float[] E = new float[3];
    public boolean F = false;
    public final float[] G = new float[3];
    public boolean R = false;
    public boolean W = false;
    public final float[] Y = new float[3];
    public final float[] Z = new float[3];
    public float d0 = 0.0f;
    public float e0 = 0.0f;
    public float f0 = 0.0f;
    public boolean g0 = false;
    public long j0 = 0;
    public final ArrayList<View.OnGenericMotionListener> p0 = new ArrayList<>();

    /* renamed from: r0, reason: collision with root package name */
    public boolean f134r0 = true;
    public boolean s0 = false;
    public RelativeLayout t0 = null;
    public boolean u0 = false;
    public final float[] v0 = new float[9];
    public final float[] w0 = new float[3];

    public class a extends gre<d> {
        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // com.oplus.aiunit.vision.gre
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public d d() {
            return new d();
        }
    }

    public class b extends gre<g> {
        public b(int i, int i2) {
            super(i, i2);
        }

        @Override // com.oplus.aiunit.vision.gre
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public g d() {
            return new g();
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Input.OnscreenKeyboardType.values().length];
            a = iArr;
            try {
                iArr[Input.OnscreenKeyboardType.NumberPad.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Input.OnscreenKeyboardType.PhonePad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Input.OnscreenKeyboardType.Email.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Input.OnscreenKeyboardType.Password.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Input.OnscreenKeyboardType.URI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class d {
        public long a;
        public int b;
        public int c;
        public char d;
    }

    public class f implements SensorEventListener {
        public f() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                zb5 zb5Var = zb5.this;
                if (zb5Var.i0 == Input.Orientation.Portrait) {
                    float[] fArr = sensorEvent.values;
                    float[] fArr2 = zb5Var.E;
                    System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                } else {
                    float[] fArr3 = zb5Var.E;
                    float[] fArr4 = sensorEvent.values;
                    fArr3[0] = fArr4[1];
                    fArr3[1] = -fArr4[0];
                    fArr3[2] = fArr4[2];
                }
            }
            if (sensorEvent.sensor.getType() == 2) {
                float[] fArr5 = sensorEvent.values;
                float[] fArr6 = zb5.this.Y;
                System.arraycopy(fArr5, 0, fArr6, 0, fArr6.length);
            }
            if (sensorEvent.sensor.getType() == 4) {
                zb5 zb5Var2 = zb5.this;
                if (zb5Var2.i0 == Input.Orientation.Portrait) {
                    float[] fArr7 = sensorEvent.values;
                    float[] fArr8 = zb5Var2.G;
                    System.arraycopy(fArr7, 0, fArr8, 0, fArr8.length);
                } else {
                    float[] fArr9 = zb5Var2.G;
                    float[] fArr10 = sensorEvent.values;
                    fArr9[0] = fArr10[1];
                    fArr9[1] = -fArr10[0];
                    fArr9[2] = fArr10[2];
                }
            }
            if (sensorEvent.sensor.getType() == 11) {
                zb5 zb5Var3 = zb5.this;
                if (zb5Var3.i0 == Input.Orientation.Portrait) {
                    float[] fArr11 = sensorEvent.values;
                    float[] fArr12 = zb5Var3.Z;
                    System.arraycopy(fArr11, 0, fArr12, 0, fArr12.length);
                } else {
                    float[] fArr13 = zb5Var3.Z;
                    float[] fArr14 = sensorEvent.values;
                    fArr13[0] = fArr14[1];
                    fArr13[1] = -fArr14[0];
                    fArr13[2] = fArr14[2];
                }
            }
        }
    }

    public static class g {
        public long a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
    }

    public zb5(Application application, Context context, Object obj, ja0 ja0Var) {
        int i = 0;
        a aVar = null;
        if (obj instanceof View) {
            View view = (View) obj;
            view.setOnKeyListener(this);
            view.setOnTouchListener(this);
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            view.setOnGenericMotionListener(this);
        }
        this.h0 = ja0Var;
        this.q0 = new cc0();
        while (true) {
            int[] iArr = this.y;
            if (i >= iArr.length) {
                break;
            }
            iArr[i] = -1;
            i++;
        }
        this.H = new Handler();
        this.I = application;
        this.L = context;
        uc0 uc0Var = new uc0();
        this.M = uc0Var;
        this.A = uc0Var.c(context);
        this.Q = new xb0(context);
        if (Build.VERSION.SDK_INT >= 33 && (context instanceof Activity)) {
            this.k0 = new e(this, aVar);
        }
        int iJ = j();
        Graphics.b bVarI = application.X().i();
        if (((iJ == 0 || iJ == 180) && bVarI.a >= bVarI.b) || ((iJ == 90 || iJ == 270) && bVarI.a <= bVarI.b)) {
            this.i0 = Input.Orientation.Landscape;
        } else {
            this.i0 = Input.Orientation.Portrait;
        }
        f(255, true);
    }

    public static /* synthetic */ s7a g(zb5 zb5Var) {
        zb5Var.getClass();
        return null;
    }

    public static int h(Input.OnscreenKeyboardType onscreenKeyboardType, boolean z) {
        int i = c.a[onscreenKeyboardType.ordinal()];
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 33;
        }
        if (i == 4) {
            return 129;
        }
        if (i != 5) {
            return z ? 524433 : 1;
        }
        return 17;
    }

    @Override // com.oplus.aiunit.vision.yb0
    public void A0(boolean z) {
        this.X = z;
    }

    @Override // com.oplus.aiunit.vision.yb0
    public void B6() {
        l();
    }

    @Override // com.oplus.aiunit.vision.yb0
    public void E7() {
        synchronized (this) {
            try {
                if (this.g0) {
                    this.g0 = false;
                    Arrays.fill(this.B, false);
                }
                if (this.m) {
                    this.m = false;
                    Arrays.fill(this.j, false);
                }
                int size = this.r.size();
                for (int i = 0; i < size; i++) {
                    g gVar = this.r.get(i);
                    if (gVar.b == 0) {
                        this.g0 = true;
                    }
                    this.o.b(gVar);
                }
                int size2 = this.q.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    this.n.b(this.q.get(i2));
                }
                if (this.r.isEmpty()) {
                    int i3 = 0;
                    while (true) {
                        int[] iArr = this.u;
                        if (i3 >= iArr.length) {
                            break;
                        }
                        iArr[0] = 0;
                        this.v[0] = 0;
                        i3++;
                    }
                }
                this.q.clear();
                this.r.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yb0
    public void U2() {
        p();
    }

    @Override // com.badlogic.gdx.Input
    public boolean a() {
        synchronized (this) {
            try {
                if (this.A) {
                    for (int i = 0; i < 20; i++) {
                        if (this.w[i]) {
                            return true;
                        }
                    }
                }
                return this.w[0];
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yb0
    public void addGenericMotionListener(View.OnGenericMotionListener onGenericMotionListener) {
        this.p0.add(onGenericMotionListener);
    }

    @Override // com.oplus.aiunit.vision.yb0
    public void addKeyListener(View.OnKeyListener onKeyListener) {
        this.p.add(onKeyListener);
    }

    @Override // com.badlogic.gdx.Input
    public void b(int i, int i2, boolean z) {
        this.Q.b(i, i2, z);
    }

    @Override // com.badlogic.gdx.Input
    public float c() {
        return this.E[0];
    }

    @Override // com.badlogic.gdx.Input
    public float d() {
        return this.E[1];
    }

    @Override // com.oplus.aiunit.vision.d8
    public void f(int i, boolean z) {
        e eVar;
        super.f(i, z);
        if (i != 4 || (eVar = this.k0) == null) {
            return;
        }
        if (z) {
            eVar.c();
        } else {
            eVar.d();
        }
    }

    public int i() {
        int length = this.y.length;
        for (int i = 0; i < length; i++) {
            if (this.y[i] == -1) {
                return i;
            }
        }
        this.z = m(this.z);
        this.y = n(this.y);
        this.s = n(this.s);
        this.t = n(this.t);
        this.u = n(this.u);
        this.v = n(this.v);
        this.w = o(this.w);
        this.x = n(this.x);
        return length;
    }

    public int j() {
        Context context = this.L;
        int rotation = context instanceof Activity ? ((Activity) context).getWindowManager().getDefaultDisplay().getRotation() : ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    public int k(int i) {
        int length = this.y.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.y[i2] == i) {
                return i2;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < length; i3++) {
            sb.append(i3);
            sb.append(":");
            sb.append(this.y[i3]);
            sb.append(" ");
        }
        ec8.a.c("AndroidInput", "Pointer ID lookup failed: " + i + Consistents.SPLIT_DOS + sb.toString());
        return -1;
    }

    public void l() {
        if (this.h0.i) {
            SensorManager sensorManager = (SensorManager) this.L.getSystemService("sensor");
            this.C = sensorManager;
            if (sensorManager.getSensorList(1).isEmpty()) {
                this.D = false;
            } else {
                Sensor sensor = this.C.getSensorList(1).get(0);
                f fVar = new f();
                this.l0 = fVar;
                this.D = this.C.registerListener(fVar, sensor, this.h0.m);
            }
        } else {
            this.D = false;
        }
        if (this.h0.j) {
            SensorManager sensorManager2 = (SensorManager) this.L.getSystemService("sensor");
            this.C = sensorManager2;
            if (sensorManager2.getSensorList(4).isEmpty()) {
                this.F = false;
            } else {
                Sensor sensor2 = this.C.getSensorList(4).get(0);
                f fVar2 = new f();
                this.m0 = fVar2;
                this.F = this.C.registerListener(fVar2, sensor2, this.h0.m);
            }
        } else {
            this.F = false;
        }
        this.W = false;
        if (this.h0.l) {
            if (this.C == null) {
                this.C = (SensorManager) this.L.getSystemService("sensor");
            }
            List<Sensor> sensorList = this.C.getSensorList(11);
            if (!sensorList.isEmpty()) {
                this.o0 = new f();
                Iterator<Sensor> it = sensorList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Sensor next = it.next();
                    if (next.getVendor().equals("Google Inc.") && next.getVersion() == 3) {
                        this.W = this.C.registerListener(this.o0, next, this.h0.m);
                        break;
                    }
                }
                if (!this.W) {
                    this.W = this.C.registerListener(this.o0, sensorList.get(0), this.h0.m);
                }
            }
        }
        if (!this.h0.k || this.W) {
            this.R = false;
        } else {
            if (this.C == null) {
                this.C = (SensorManager) this.L.getSystemService("sensor");
            }
            Sensor defaultSensor = this.C.getDefaultSensor(2);
            if (defaultSensor != null) {
                boolean z = this.D;
                this.R = z;
                if (z) {
                    f fVar3 = new f();
                    this.n0 = fVar3;
                    this.R = this.C.registerListener(fVar3, defaultSensor, this.h0.m);
                }
            } else {
                this.R = false;
            }
        }
        ec8.a.c("AndroidInput", "sensor listener setup");
    }

    public final float[] m(float[] fArr) {
        float[] fArr2 = new float[fArr.length + 2];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        return fArr2;
    }

    public final int[] n(int[] iArr) {
        int[] iArr2 = new int[iArr.length + 2];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public final boolean[] o(boolean[] zArr) {
        boolean[] zArr2 = new boolean[zArr.length + 2];
        System.arraycopy(zArr, 0, zArr2, 0, zArr.length);
        return zArr2;
    }

    @Override // android.view.View.OnGenericMotionListener
    public boolean onGenericMotion(View view, MotionEvent motionEvent) {
        if (this.q0.a(motionEvent, this)) {
            return true;
        }
        int size = this.p0.size();
        for (int i = 0; i < size; i++) {
            if (this.p0.get(i).onGenericMotion(view, motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.p.get(i2).onKey(view, i, keyEvent)) {
                return true;
            }
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() > 0) {
            return e(i);
        }
        synchronized (this) {
            try {
                if (keyEvent.getKeyCode() == 0 && keyEvent.getAction() == 2) {
                    String characters = keyEvent.getCharacters();
                    for (int i3 = 0; i3 < characters.length(); i3++) {
                        d dVarE = this.n.e();
                        dVarE.a = System.nanoTime();
                        dVarE.c = 0;
                        dVarE.d = characters.charAt(i3);
                        dVarE.b = 2;
                        this.q.add(dVarE);
                    }
                    return false;
                }
                char unicodeChar = (char) keyEvent.getUnicodeChar();
                if (i == 67) {
                    unicodeChar = '\b';
                }
                if (keyEvent.getKeyCode() >= 0 && keyEvent.getKeyCode() <= 255) {
                    int action = keyEvent.getAction();
                    if (action == 0) {
                        d dVarE2 = this.n.e();
                        dVarE2.a = System.nanoTime();
                        dVarE2.d = (char) 0;
                        dVarE2.c = keyEvent.getKeyCode();
                        dVarE2.b = 0;
                        if (i == 4 && keyEvent.isAltPressed()) {
                            dVarE2.c = 255;
                            i = 255;
                        }
                        this.q.add(dVarE2);
                        boolean[] zArr = this.i;
                        int i4 = dVarE2.c;
                        if (!zArr[i4]) {
                            this.l++;
                            zArr[i4] = true;
                        }
                    } else if (action == 1) {
                        long jNanoTime = System.nanoTime();
                        d dVarE3 = this.n.e();
                        dVarE3.a = jNanoTime;
                        dVarE3.d = (char) 0;
                        dVarE3.c = keyEvent.getKeyCode();
                        dVarE3.b = 1;
                        if (i == 4 && keyEvent.isAltPressed()) {
                            dVarE3.c = 255;
                            i = 255;
                        }
                        this.q.add(dVarE3);
                        d dVarE4 = this.n.e();
                        dVarE4.a = jNanoTime;
                        dVarE4.d = unicodeChar;
                        dVarE4.c = 0;
                        dVarE4.b = 2;
                        this.q.add(dVarE4);
                        if (i == 255) {
                            boolean[] zArr2 = this.i;
                            if (zArr2[255]) {
                                this.l--;
                                zArr2[255] = false;
                            }
                        } else if (this.i[keyEvent.getKeyCode()]) {
                            this.l--;
                            this.i[keyEvent.getKeyCode()] = false;
                        }
                    }
                    this.I.X().b();
                    return e(i);
                }
                return false;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yb0
    public void onPause() {
        p();
    }

    @Override // com.oplus.aiunit.vision.yb0
    public void onResume() {
        l();
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) throws Throwable {
        if (this.f134r0 && view != null) {
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            this.f134r0 = false;
        }
        this.M.a(motionEvent, this);
        return true;
    }

    public void p() {
        SensorManager sensorManager = this.C;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.l0;
            if (sensorEventListener != null) {
                sensorManager.unregisterListener(sensorEventListener);
                this.l0 = null;
            }
            SensorEventListener sensorEventListener2 = this.m0;
            if (sensorEventListener2 != null) {
                this.C.unregisterListener(sensorEventListener2);
                this.m0 = null;
            }
            SensorEventListener sensorEventListener3 = this.o0;
            if (sensorEventListener3 != null) {
                this.C.unregisterListener(sensorEventListener3);
                this.o0 = null;
            }
            SensorEventListener sensorEventListener4 = this.n0;
            if (sensorEventListener4 != null) {
                this.C.unregisterListener(sensorEventListener4);
                this.n0 = null;
            }
            this.C = null;
        }
        ec8.a.c("AndroidInput", "sensor listener tear down");
    }

    @TargetApi(33)
    public class e {
        public final OnBackInvokedDispatcher a;
        public final OnBackInvokedCallback b;

        public class a implements OnBackInvokedCallback {
            public a() {
            }

            public void onBackInvoked() {
                zb5.g(zb5.this);
            }
        }

        public e() {
            this.a = ((Activity) zb5.this.L).getOnBackInvokedDispatcher();
            this.b = new a();
        }

        public final void c() {
            this.a.registerOnBackInvokedCallback(0, this.b);
        }

        public final void d() {
            this.a.unregisterOnBackInvokedCallback(this.b);
        }

        public /* synthetic */ e(zb5 zb5Var, a aVar) {
            this();
        }
    }
}
