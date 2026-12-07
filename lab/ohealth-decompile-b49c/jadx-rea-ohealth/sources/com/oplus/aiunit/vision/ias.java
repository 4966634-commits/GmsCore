package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class ias {
    public static String a(String str, String[] strArr, String[] strArr2) {
        ise.l(strArr);
        ise.l(strArr2);
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i = 0; i < iMin; i++) {
            String str2 = strArr[i];
            if ((str == null && str2 == null) ? true : str == null ? false : str.equals(str2)) {
                return strArr2[i];
            }
        }
        return null;
    }
}
