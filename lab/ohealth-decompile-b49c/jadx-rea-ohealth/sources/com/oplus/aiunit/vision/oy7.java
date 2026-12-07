package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class oy7 {
    public float[] a;
    public int b;
    public boolean c;

    public oy7() {
        this(true, 16);
    }

    public void a(float f) {
        float[] fArrD = this.a;
        int i = this.b;
        if (i == fArrD.length) {
            fArrD = d(Math.max(8, (int) (i * 1.75f)));
        }
        int i2 = this.b;
        this.b = i2 + 1;
        fArrD[i2] = f;
    }

    public void b() {
        this.b = 0;
    }

    public float c(int i) {
        if (i < this.b) {
            return this.a[i];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.b);
    }

    public float[] d(int i) {
        float[] fArr = new float[i];
        System.arraycopy(this.a, 0, fArr, 0, Math.min(this.b, i));
        this.a = fArr;
        return fArr;
    }

    public boolean equals(Object obj) {
        int i;
        if (obj == this) {
            return true;
        }
        if (!this.c || !(obj instanceof oy7)) {
            return false;
        }
        oy7 oy7Var = (oy7) obj;
        if (!oy7Var.c || (i = this.b) != oy7Var.b) {
            return false;
        }
        float[] fArr = this.a;
        float[] fArr2 = oy7Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (fArr[i2] != fArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (!this.c) {
            return super.hashCode();
        }
        float[] fArr = this.a;
        int i = this.b;
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = (iB * 31) + g3d.b(fArr[i2]);
        }
        return iB;
    }

    public String toString() {
        if (this.b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        float[] fArr = this.a;
        StringBuilder sb = new StringBuilder(32);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append(fArr[0]);
        for (int i = 1; i < this.b; i++) {
            sb.append(Consistents.SPLIT_DOS);
            sb.append(fArr[i]);
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    public oy7(int i) {
        this(true, i);
    }

    public oy7(boolean z, int i) {
        this.c = z;
        this.a = new float[i];
    }
}
