package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class lla {
    public static SparseArrayCompat<WeakReference<Interpolator>> b;
    public static final Interpolator a = new LinearInterpolator();
    public static JsonReader.a c = JsonReader.a.a("t", CmcdData.STREAMING_FORMAT_SS, "e", "o", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, TypedValues.TransitionType.S_TO, "ti");
    public static JsonReader.a d = JsonReader.a.a("x", "y");

    @Nullable
    public static WeakReference<Interpolator> a(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (lla.class) {
            weakReference = g().get(i);
        }
        return weakReference;
    }

    public static Interpolator b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorCreate;
        pointF.x = fac.b(pointF.x, -1.0f, 1.0f);
        pointF.y = fac.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = fac.b(pointF2.x, -1.0f, 1.0f);
        float fB = fac.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        int i = t9o.i(pointF.x, pointF.y, pointF2.x, fB);
        WeakReference<Interpolator> weakReferenceA = vma.e() ? null : a(i);
        Interpolator interpolator = weakReferenceA != null ? weakReferenceA.get() : null;
        if (weakReferenceA != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorCreate = PathInterpolatorCompat.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            interpolatorCreate = "The Path cannot loop back on itself.".equals(e.getMessage()) ? PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!vma.e()) {
            try {
                h(i, new WeakReference(interpolatorCreate));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorCreate;
    }

    public static <T> hla<T> c(JsonReader jsonReader, x3b x3bVar, float f, dbo<T> dboVar, boolean z, boolean z2) throws IOException {
        return (z && z2) ? e(x3bVar, jsonReader, f, dboVar) : z ? d(x3bVar, jsonReader, f, dboVar) : f(jsonReader, f, dboVar);
    }

    public static <T> hla<T> d(x3b x3bVar, JsonReader jsonReader, float f, dbo<T> dboVar) throws IOException {
        Interpolator interpolatorB;
        T t;
        jsonReader.B();
        PointF pointFE = null;
        T tA = null;
        T tA2 = null;
        PointF pointFE2 = null;
        PointF pointFE3 = null;
        float fY = 0.0f;
        boolean z = false;
        PointF pointFE4 = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(c)) {
                case 0:
                    fY = (float) jsonReader.Y();
                    break;
                case 1:
                    tA2 = dboVar.a(jsonReader, f);
                    break;
                case 2:
                    tA = dboVar.a(jsonReader, f);
                    break;
                case 3:
                    pointFE = xia.e(jsonReader, 1.0f);
                    break;
                case 4:
                    pointFE4 = xia.e(jsonReader, 1.0f);
                    break;
                case 5:
                    if (jsonReader.f0() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 6:
                    pointFE2 = xia.e(jsonReader, f);
                    break;
                case 7:
                    pointFE3 = xia.e(jsonReader, f);
                    break;
                default:
                    jsonReader.r0();
                    break;
            }
        }
        jsonReader.S();
        if (z) {
            interpolatorB = a;
            t = tA2;
        } else {
            interpolatorB = (pointFE == null || pointFE4 == null) ? a : b(pointFE, pointFE4);
            t = tA;
        }
        hla<T> hlaVar = new hla<>(x3bVar, tA2, t, interpolatorB, fY, null);
        hlaVar.o = pointFE2;
        hlaVar.p = pointFE3;
        return hlaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> hla<T> e(x3b x3bVar, JsonReader jsonReader, float f, dbo<T> dboVar) throws IOException {
        Interpolator interpolatorB;
        Interpolator interpolatorB2;
        Interpolator interpolatorB3;
        T t;
        Interpolator interpolator;
        PointF pointF;
        PointF pointF2;
        hla<T> hlaVar;
        PointF pointF3;
        boolean z;
        float f2;
        jsonReader.B();
        boolean z2 = false;
        PointF pointFE = null;
        PointF pointFE2 = null;
        PointF pointF4 = null;
        T tA = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        PointF pointFE3 = null;
        PointF pointFE4 = null;
        float fY = 0.0f;
        T tA2 = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(c)) {
                case 0:
                    fY = (float) jsonReader.Y();
                    break;
                case 1:
                    tA = dboVar.a(jsonReader, f);
                    break;
                case 2:
                    tA2 = dboVar.a(jsonReader, f);
                    break;
                case 3:
                    boolean z3 = z2;
                    if (jsonReader.n0() == JsonReader.Token.BEGIN_OBJECT) {
                        jsonReader.B();
                        float fY2 = 0.0f;
                        float fY3 = 0.0f;
                        float fY4 = 0.0f;
                        float fY5 = 0.0f;
                        while (jsonReader.T()) {
                            int iP0 = jsonReader.p0(d);
                            if (iP0 == 0) {
                                pointF3 = pointF6;
                                JsonReader.Token tokenN0 = jsonReader.n0();
                                JsonReader.Token token = JsonReader.Token.NUMBER;
                                if (tokenN0 == token) {
                                    fY4 = (float) jsonReader.Y();
                                    fY2 = fY4;
                                } else {
                                    jsonReader.v();
                                    fY2 = (float) jsonReader.Y();
                                    fY4 = jsonReader.n0() == token ? (float) jsonReader.Y() : fY2;
                                    jsonReader.C();
                                }
                            } else if (iP0 != 1) {
                                jsonReader.r0();
                            } else {
                                JsonReader.Token tokenN02 = jsonReader.n0();
                                JsonReader.Token token2 = JsonReader.Token.NUMBER;
                                if (tokenN02 == token2) {
                                    pointF3 = pointF6;
                                    fY5 = (float) jsonReader.Y();
                                    fY3 = fY5;
                                } else {
                                    pointF3 = pointF6;
                                    jsonReader.v();
                                    fY3 = (float) jsonReader.Y();
                                    fY5 = jsonReader.n0() == token2 ? (float) jsonReader.Y() : fY3;
                                    jsonReader.C();
                                }
                            }
                            pointF6 = pointF3;
                        }
                        pointF4 = new PointF(fY2, fY3);
                        pointF5 = new PointF(fY4, fY5);
                        jsonReader.S();
                    } else {
                        pointFE = xia.e(jsonReader, f);
                    }
                    z2 = z3;
                    break;
                case 4:
                    if (jsonReader.n0() != JsonReader.Token.BEGIN_OBJECT) {
                        pointFE2 = xia.e(jsonReader, f);
                        break;
                    } else {
                        jsonReader.B();
                        float f3 = 0.0f;
                        float f4 = 0.0f;
                        float fY6 = 0.0f;
                        float fY7 = 0.0f;
                        while (jsonReader.T()) {
                            int iP02 = jsonReader.p0(d);
                            if (iP02 != 0) {
                                z = z2;
                                if (iP02 != 1) {
                                    jsonReader.r0();
                                } else {
                                    JsonReader.Token tokenN03 = jsonReader.n0();
                                    JsonReader.Token token3 = JsonReader.Token.NUMBER;
                                    if (tokenN03 == token3) {
                                        fY7 = (float) jsonReader.Y();
                                        f4 = fY7;
                                    } else {
                                        jsonReader.v();
                                        PointF pointF8 = pointFE3;
                                        float fY8 = (float) jsonReader.Y();
                                        fY7 = jsonReader.n0() == token3 ? (float) jsonReader.Y() : fY8;
                                        jsonReader.C();
                                        pointFE3 = pointF8;
                                        f4 = fY8;
                                    }
                                }
                            } else {
                                z = z2;
                                PointF pointF9 = pointFE3;
                                JsonReader.Token tokenN04 = jsonReader.n0();
                                JsonReader.Token token4 = JsonReader.Token.NUMBER;
                                if (tokenN04 == token4) {
                                    pointFE3 = pointF9;
                                    fY6 = (float) jsonReader.Y();
                                    f3 = fY6;
                                } else {
                                    pointFE3 = pointF9;
                                    jsonReader.v();
                                    float fY9 = (float) jsonReader.Y();
                                    if (jsonReader.n0() == token4) {
                                        f2 = fY9;
                                        fY6 = (float) jsonReader.Y();
                                    } else {
                                        f2 = fY9;
                                        fY6 = f2;
                                    }
                                    jsonReader.C();
                                    f3 = f2;
                                }
                            }
                            z2 = z;
                        }
                        PointF pointF10 = new PointF(f3, f4);
                        PointF pointF11 = new PointF(fY6, fY7);
                        jsonReader.S();
                        pointF7 = pointF11;
                        pointF6 = pointF10;
                        break;
                    }
                case 5:
                    if (jsonReader.f0() != 1) {
                        z2 = false;
                        break;
                    } else {
                        z2 = true;
                        break;
                    }
                case 6:
                    pointFE3 = xia.e(jsonReader, f);
                    break;
                case 7:
                    pointFE4 = xia.e(jsonReader, f);
                    break;
                default:
                    jsonReader.r0();
                    break;
            }
        }
        boolean z4 = z2;
        PointF pointF12 = pointF6;
        jsonReader.S();
        if (z4) {
            interpolator = a;
            t = tA;
        } else {
            if (pointFE != null && pointFE2 != null) {
                interpolatorB = b(pointFE, pointFE2);
            } else {
                if (pointF4 != null && pointF5 != null && pointF12 != null && pointF7 != null) {
                    interpolatorB2 = b(pointF4, pointF12);
                    interpolatorB3 = b(pointF5, pointF7);
                    t = tA2;
                    interpolator = null;
                    if (interpolatorB2 != null || interpolatorB3 == null) {
                        pointF = pointFE3;
                        pointF2 = pointFE4;
                        hlaVar = new hla<>(x3bVar, tA, t, interpolator, fY, null);
                    } else {
                        pointF2 = pointFE4;
                        pointF = pointFE3;
                        hlaVar = new hla<>(x3bVar, tA, t, interpolatorB2, interpolatorB3, fY, null);
                    }
                    hlaVar.o = pointF;
                    hlaVar.p = pointF2;
                    return hlaVar;
                }
                interpolatorB = a;
            }
            interpolator = interpolatorB;
            t = tA2;
        }
        interpolatorB2 = null;
        interpolatorB3 = null;
        if (interpolatorB2 != null) {
            pointF = pointFE3;
            pointF2 = pointFE4;
            hlaVar = new hla<>(x3bVar, tA, t, interpolator, fY, null);
        }
        hlaVar.o = pointF;
        hlaVar.p = pointF2;
        return hlaVar;
    }

    public static <T> hla<T> f(JsonReader jsonReader, float f, dbo<T> dboVar) throws IOException {
        return new hla<>(dboVar.a(jsonReader, f));
    }

    public static SparseArrayCompat<WeakReference<Interpolator>> g() {
        if (b == null) {
            b = new SparseArrayCompat<>();
        }
        return b;
    }

    public static void h(int i, WeakReference<Interpolator> weakReference) {
        synchronized (lla.class) {
            b.put(i, weakReference);
        }
    }
}
