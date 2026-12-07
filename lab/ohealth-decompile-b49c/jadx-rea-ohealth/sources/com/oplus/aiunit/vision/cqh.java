package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class cqh {
    public static int h = -1;
    public static int i = 1;
    public static int j = 2;
    public static int k = 3;
    public String a;
    public PointF b;
    public int c;
    public float d;
    public boolean e;
    public PointF[] f;
    public int g = h;

    public String a() {
        return this.a;
    }

    public boolean b() {
        return this.g == j;
    }

    public boolean c() {
        return this.g == k;
    }

    public boolean d() {
        return this.g == i;
    }

    public cqh e(String str) {
        this.a = str;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ScanResult{text='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", qrPointF=");
        sb.append(this.b);
        sb.append(", qrLeng=");
        sb.append(this.c);
        sb.append(", qrRotate=");
        sb.append(this.d);
        sb.append(", isRotate=");
        sb.append(this.e);
        sb.append(", mPointFS=");
        sb.append(Arrays.toString(this.f));
        sb.append(", from=");
        sb.append(d() ? "yuv" : b() ? "rgb" : c() ? "timeout" : "none");
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
