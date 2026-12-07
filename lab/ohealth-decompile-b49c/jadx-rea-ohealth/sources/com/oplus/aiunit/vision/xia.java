package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class xia {
    public static final JsonReader.a a = JsonReader.a.a("x", "y");

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static PointF a(JsonReader jsonReader, float f) throws IOException {
        jsonReader.v();
        float fY = (float) jsonReader.Y();
        float fY2 = (float) jsonReader.Y();
        while (jsonReader.n0() != JsonReader.Token.END_ARRAY) {
            jsonReader.r0();
        }
        jsonReader.C();
        return new PointF(fY * f, fY2 * f);
    }

    public static PointF b(JsonReader jsonReader, float f) throws IOException {
        float fY = (float) jsonReader.Y();
        float fY2 = (float) jsonReader.Y();
        while (jsonReader.T()) {
            jsonReader.r0();
        }
        return new PointF(fY * f, fY2 * f);
    }

    public static PointF c(JsonReader jsonReader, float f) throws IOException {
        jsonReader.B();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                fG = g(jsonReader);
            } else if (iP0 != 1) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                fG2 = g(jsonReader);
            }
        }
        jsonReader.S();
        return new PointF(fG * f, fG2 * f);
    }

    @ColorInt
    public static int d(JsonReader jsonReader) throws IOException {
        jsonReader.v();
        int iY = (int) (jsonReader.Y() * 255.0d);
        int iY2 = (int) (jsonReader.Y() * 255.0d);
        int iY3 = (int) (jsonReader.Y() * 255.0d);
        while (jsonReader.T()) {
            jsonReader.r0();
        }
        jsonReader.C();
        return Color.argb(255, iY, iY2, iY3);
    }

    public static PointF e(JsonReader jsonReader, float f) throws IOException {
        int i = a.a[jsonReader.n0().ordinal()];
        if (i == 1) {
            return b(jsonReader, f);
        }
        if (i == 2) {
            return a(jsonReader, f);
        }
        if (i == 3) {
            return c(jsonReader, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.n0());
    }

    public static List<PointF> f(JsonReader jsonReader, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.v();
        while (jsonReader.n0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.v();
            arrayList.add(e(jsonReader, f));
            jsonReader.C();
        }
        jsonReader.C();
        return arrayList;
    }

    public static float g(JsonReader jsonReader) throws IOException {
        JsonReader.Token tokenN0 = jsonReader.n0();
        int i = a.a[tokenN0.ordinal()];
        if (i == 1) {
            return (float) jsonReader.Y();
        }
        if (i != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + tokenN0);
        }
        jsonReader.v();
        float fY = (float) jsonReader.Y();
        while (jsonReader.T()) {
            jsonReader.r0();
        }
        jsonReader.C();
        return fY;
    }
}
