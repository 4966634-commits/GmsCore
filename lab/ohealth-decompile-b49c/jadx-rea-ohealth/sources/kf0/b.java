package kf0;

import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes6.dex */
public class b extends a {

    /* renamed from: r0, reason: collision with root package name */
    public int f152r0;
    public int s0;
    public char[][] t0;
    public String[] u0;

    public b() {
        this.a = true;
    }

    public static final boolean M(char[] cArr, int i, int i2, char[] cArr2, int i3, int i4) {
        if (i2 != i4) {
            return false;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            if (cArr[i + i5] != cArr2[i3 + i5]) {
                return false;
            }
        }
        return true;
    }

    @Override // kf0.a
    public void H() {
        L();
    }

    public void L() {
        if (this.t0 == null) {
            this.s0 = 10;
            this.t0 = new char[13][];
            this.u0 = new String[13];
            this.f152r0 = 0;
        }
    }

    public final void N() {
        int length = (this.t0.length * 2) + 1;
        int i = (length * 77) / 100;
        this.s0 = i;
        if (i >= length) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("internal error: threshold must be less than capacity: ");
            stringBuffer.append(length);
            throw new RuntimeException(stringBuffer.toString());
        }
        char[][] cArr = new char[length][];
        String[] strArr = new String[length];
        int i2 = 0;
        while (true) {
            char[][] cArr2 = this.t0;
            if (i2 >= cArr2.length) {
                this.t0 = cArr;
                this.u0 = strArr;
                return;
            }
            char[] cArr3 = cArr2[i2];
            cArr2[i2] = null;
            String[] strArr2 = this.u0;
            String str = strArr2[i2];
            strArr2[i2] = null;
            if (cArr3 != null) {
                int iF = a.f(cArr3, 0, cArr3.length);
                while (true) {
                    int i3 = iF % length;
                    char[] cArr4 = cArr[i3];
                    if (cArr4 == null) {
                        cArr[i3] = cArr3;
                        strArr[i3] = str;
                        break;
                    } else {
                        if (M(cArr4, 0, cArr4.length, cArr3, 0, cArr3.length)) {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("internal cache error: duplicated keys: ");
                            stringBuffer2.append(new String(cArr4));
                            stringBuffer2.append(" and ");
                            stringBuffer2.append(new String(cArr3));
                            throw new RuntimeException(stringBuffer2.toString());
                        }
                        iF = i3 + 1;
                    }
                }
            }
            i2++;
        }
    }

    public void finalize() {
    }

    @Override // kf0.a, org.xmlpull.v1.XmlPullParser
    public boolean getFeature(String str) {
        return "http://xmlpull.org/v1/doc/features.html#names-interned".equals(str) ? this.a : super.getFeature(str);
    }

    @Override // kf0.a
    public String o(char[] cArr, int i, int i2) {
        return this.a ? p(cArr, i, i2) : super.o(cArr, i, i2);
    }

    @Override // kf0.a
    public String p(char[] cArr, int i, int i2) {
        char[] cArr2;
        char[] cArr3;
        int i3;
        int i4;
        if (this.f152r0 >= this.s0) {
            N();
        }
        int iF = a.f(cArr, i, i2) % this.t0.length;
        while (true) {
            cArr2 = this.t0[iF];
            if (cArr2 == null) {
                cArr3 = cArr;
                i3 = i;
                i4 = i2;
                break;
            }
            cArr3 = cArr;
            i3 = i;
            i4 = i2;
            if (M(cArr2, 0, cArr2.length, cArr3, i3, i4)) {
                break;
            }
            iF = (iF + 1) % this.t0.length;
            cArr = cArr3;
            i = i3;
            i2 = i4;
        }
        if (cArr2 != null) {
            return this.u0[iF];
        }
        char[] cArr4 = new char[i4];
        System.arraycopy(cArr3, i3, cArr4, 0, i4);
        String strIntern = new String(cArr4).intern();
        this.t0[iF] = cArr4;
        this.u0[iF] = strIntern;
        this.f152r0++;
        return strIntern;
    }

    @Override // kf0.a, org.xmlpull.v1.XmlPullParser
    public void setFeature(String str, boolean z) throws XmlPullParserException {
        if (!"http://xmlpull.org/v1/doc/features.html#names-interned".equals(str)) {
            super.setFeature(str, z);
            return;
        }
        if (this.h != 0) {
            throw new XmlPullParserException("interning names feature can only be changed before parsing", this, null);
        }
        this.a = z;
        if (z || this.t0 == null) {
            return;
        }
        H();
    }
}
