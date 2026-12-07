package com.oplus.aiunit.vision;

/* loaded from: classes8.dex */
public class s4e {

    public interface a {
        String a(int i);
    }

    public static void a(String str, String str2, int i, int i2, a aVar) {
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (i3 < i) {
            sb.append(aVar.a(i3));
            i3++;
            if (i3 % i2 == 0) {
                f2b.o(str, str2 + " pageIndex=" + i3 + " data=" + sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            f2b.o(str, str2 + " pageIndex=" + i3 + " data=" + sb.toString());
        }
    }
}
