package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class jda {
    public int a;
    public int[] b;
    public boolean c;
    public final float d;
    public int e;
    public int f;
    public int g;

    public jda() {
        this(51, 0.8f);
    }

    public boolean a(int i) {
        if (i == 0) {
            if (this.c) {
                return false;
            }
            this.c = true;
            this.a++;
            return true;
        }
        int iD = d(i);
        if (iD >= 0) {
            return false;
        }
        int i2 = -(iD + 1);
        int[] iArr = this.b;
        iArr[i2] = i;
        int i3 = this.a + 1;
        this.a = i3;
        if (i3 >= this.e) {
            g(iArr.length << 1);
        }
        return true;
    }

    public final void b(int i) {
        int[] iArr = this.b;
        int iE = e(i);
        while (iArr[iE] != 0) {
            iE = (iE + 1) & this.g;
        }
        iArr[iE] = i;
    }

    public boolean c(int i) {
        return i == 0 ? this.c : d(i) >= 0;
    }

    public final int d(int i) {
        int[] iArr = this.b;
        int iE = e(i);
        while (true) {
            int i2 = iArr[iE];
            if (i2 == 0) {
                return -(iE + 1);
            }
            if (i2 == i) {
                return iE;
            }
            iE = (iE + 1) & this.g;
        }
    }

    public int e(int i) {
        return (int) ((i * (-7046029254386353131L)) >>> this.f);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof jda)) {
            return false;
        }
        jda jdaVar = (jda) obj;
        if (jdaVar.a != this.a || jdaVar.c != this.c) {
            return false;
        }
        for (int i : this.b) {
            if (i != 0 && !jdaVar.c(i)) {
                return false;
            }
        }
        return true;
    }

    public boolean f(int i) {
        if (i == 0) {
            if (!this.c) {
                return false;
            }
            this.c = false;
            this.a--;
            return true;
        }
        int iD = d(i);
        if (iD < 0) {
            return false;
        }
        int[] iArr = this.b;
        int i2 = this.g;
        int i3 = iD + 1;
        while (true) {
            int i4 = i3 & i2;
            int i5 = iArr[i4];
            if (i5 == 0) {
                iArr[iD] = 0;
                this.a--;
                return true;
            }
            int iE = e(i5);
            if (((i4 - iE) & i2) > ((iD - iE) & i2)) {
                iArr[iD] = i5;
                iD = i4;
            }
            i3 = i4 + 1;
        }
    }

    public final void g(int i) {
        int length = this.b.length;
        this.e = (int) (i * this.d);
        int i2 = i - 1;
        this.g = i2;
        this.f = Long.numberOfLeadingZeros(i2);
        int[] iArr = this.b;
        this.b = new int[i];
        if (this.a > 0) {
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = iArr[i3];
                if (i4 != 0) {
                    b(i4);
                }
            }
        }
    }

    public int hashCode() {
        int i = this.a;
        for (int i2 : this.b) {
            if (i2 != 0) {
                i += i2;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:16:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        int i;
        if (this.a == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(32);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        int[] iArr = this.b;
        int length = iArr.length;
        if (this.c) {
            sb.append("0");
            i = length - 1;
            if (length <= 0) {
                sb.append(AbstractJsonLexerKt.END_LIST);
                return sb.toString();
            }
            int i2 = iArr[i];
            if (i2 != 0) {
                sb.append(Consistents.SPLIT_DOS);
                sb.append(i2);
            }
            length = i;
            i = length - 1;
            if (length <= 0) {
            }
        } else {
            while (true) {
                i = length - 1;
                if (length > 0) {
                    int i3 = iArr[i];
                    if (i3 != 0) {
                        sb.append(i3);
                        break;
                    }
                    length = i;
                } else {
                    break;
                }
            }
            length = i;
            i = length - 1;
            if (length <= 0) {
            }
        }
    }

    public jda(int i, float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f);
        }
        this.d = f;
        int iH = com.badlogic.gdx.utils.j.h(i, f);
        this.e = (int) (iH * f);
        int i2 = iH - 1;
        this.g = i2;
        this.f = Long.numberOfLeadingZeros(i2);
        this.b = new int[iH];
    }
}
