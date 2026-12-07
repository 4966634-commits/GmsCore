package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class gda {
    public int[] a;
    public int b;
    public boolean c;

    public gda() {
        this(true, 16);
    }

    public void a(int i) {
        int[] iArrH = this.a;
        int i2 = this.b;
        if (i2 == iArrH.length) {
            iArrH = h(Math.max(8, (int) (i2 * 1.75f)));
        }
        int i3 = this.b;
        this.b = i3 + 1;
        iArrH[i3] = i;
    }

    public void b(int... iArr) {
        c(iArr, 0, iArr.length);
    }

    public void c(int[] iArr, int i, int i2) {
        int[] iArrH = this.a;
        int i3 = this.b + i2;
        if (i3 > iArrH.length) {
            iArrH = h(Math.max(Math.max(8, i3), (int) (this.b * 1.75f)));
        }
        System.arraycopy(iArr, i, iArrH, this.b, i2);
        this.b += i2;
    }

    public void d() {
        this.b = 0;
    }

    public int[] e(int i) {
        if (i >= 0) {
            int i2 = this.b + i;
            if (i2 > this.a.length) {
                h(Math.max(Math.max(8, i2), (int) (this.b * 1.75f)));
            }
            return this.a;
        }
        throw new IllegalArgumentException("additionalCapacity must be >= 0: " + i);
    }

    public boolean equals(Object obj) {
        int i;
        if (obj == this) {
            return true;
        }
        if (!this.c || !(obj instanceof gda)) {
            return false;
        }
        gda gdaVar = (gda) obj;
        if (!gdaVar.c || (i = this.b) != gdaVar.b) {
            return false;
        }
        int[] iArr = this.a;
        int[] iArr2 = gdaVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public int f(int i) {
        if (i < this.b) {
            return this.a[i];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.b);
    }

    public int g(int i) {
        int i2 = this.b;
        if (i >= i2) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.b);
        }
        int[] iArr = this.a;
        int i3 = iArr[i];
        int i4 = i2 - 1;
        this.b = i4;
        if (this.c) {
            System.arraycopy(iArr, i + 1, iArr, i, i4 - i);
            return i3;
        }
        iArr[i] = iArr[i4];
        return i3;
    }

    public int[] h(int i) {
        int[] iArr = new int[i];
        System.arraycopy(this.a, 0, iArr, 0, Math.min(this.b, i));
        this.a = iArr;
        return iArr;
    }

    public int hashCode() {
        if (!this.c) {
            return super.hashCode();
        }
        int[] iArr = this.a;
        int i = this.b;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        return i2;
    }

    public String toString() {
        if (this.b == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        int[] iArr = this.a;
        StringBuilder sb = new StringBuilder(32);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append(iArr[0]);
        for (int i = 1; i < this.b; i++) {
            sb.append(Consistents.SPLIT_DOS);
            sb.append(iArr[i]);
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    public gda(int i) {
        this(true, i);
    }

    public gda(boolean z, int i) {
        this.c = z;
        this.a = new int[i];
    }
}
