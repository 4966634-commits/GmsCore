package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.Comparator;

/* loaded from: classes2.dex */
public class xmc implements Comparator<wmc> {
    public int i;

    public xmc() {
        this.i = 0;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(wmc wmcVar, wmc wmcVar2) {
        char cB;
        char cB2;
        int i = this.i;
        if (i == 0) {
            cB2 = b(wmcVar.o());
            cB = b(wmcVar2.o());
        } else if (i == 1) {
            cB2 = b(wmcVar.d());
            cB = b(wmcVar2.d());
        } else if (i == 2) {
            cB2 = b(wmcVar.b());
            cB = b(wmcVar2.b());
        } else if (i == 3) {
            cB2 = b(wmcVar.g());
            cB = b(wmcVar2.g());
        } else {
            cB = '#';
            cB2 = '#';
        }
        if (cB2 == '#') {
            return cB == '#' ? 0 : 1;
        }
        if (cB == '#') {
            return -1;
        }
        if (cB2 == cB) {
            return 0;
        }
        return cB2 < cB ? -1 : 1;
    }

    public final char b(String str) {
        if (TextUtils.isEmpty(str)) {
            return '#';
        }
        char cCharAt = str.charAt(0);
        if (Character.isUpperCase(cCharAt) || Character.isLowerCase(cCharAt)) {
            return Character.toUpperCase(cCharAt);
        }
        return '#';
    }

    public xmc(int i) {
        this.i = i;
    }
}
