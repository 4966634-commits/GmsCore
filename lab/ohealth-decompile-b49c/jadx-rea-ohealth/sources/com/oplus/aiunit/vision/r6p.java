package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.Size;

/* loaded from: classes12.dex */
public class r6p {
    public static boolean a = true;
    public static String b = "WLog";
    public static final b c;
    public static b d;

    public class a implements b {
        @Override // com.oplus.aiunit.vision.r6p.b
        public void println(int i, String str, String str2) {
            Log.println(i, str, str2);
        }

        @Override // com.oplus.aiunit.vision.r6p.b
        public void println(int i, String str, String str2, Throwable th) {
            Log.println(i, str, str2 + Log.getStackTraceString(th));
        }
    }

    public interface b {
        void println(int i, String str, String str2);

        void println(int i, String str, String str2, Throwable th);
    }

    static {
        a aVar = new a();
        c = aVar;
        d = aVar;
    }

    public static void a(String str, String str2) {
        b bVar = d;
        if (bVar != null) {
            bVar.println(3, b, str + " " + str2);
        }
    }

    public static void b(String str, String str2) {
        b bVar = d;
        if (bVar != null) {
            bVar.println(6, b, str + " " + str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        b bVar = d;
        if (bVar != null) {
            bVar.println(6, b, str + " " + str2, th);
        }
    }

    public static void d(String str, String str2) {
        b bVar = d;
        if (bVar != null) {
            bVar.println(4, b, str + " " + str2);
        }
    }

    public static void e(boolean z) {
        f("B", z);
    }

    public static void f(String str, boolean z) {
        h(str, new dfd(z));
    }

    public static boolean g() {
        return a;
    }

    public static void h(String str, b bVar) {
        b = "WLog" + str;
        d = bVar;
    }

    public static void i(@Size(max = 11) String str, String str2, byte[] bArr) throws IllegalArgumentException {
        if (!a) {
            return;
        }
        String strSubstring = b + "." + str;
        int i = 0;
        if (strSubstring.length() > 23) {
            Log.e(b, "TAG over length " + strSubstring);
            strSubstring = strSubstring.substring(0, 23);
        }
        if (!Log.isLoggable(strSubstring, 3)) {
            return;
        }
        if (bArr == null) {
            Log.d(strSubstring, str2 + " null");
            return;
        }
        String strA = im8.a(bArr);
        int length = strA.length();
        while (true) {
            int iMin = Math.min(length - i, 2000) + i;
            Log.d(strSubstring, str2 + " " + strA.substring(i, iMin));
            if (iMin >= length) {
                return;
            } else {
                i = iMin;
            }
        }
    }

    public static void j(String str, String str2) {
        b bVar = d;
        if (bVar != null) {
            bVar.println(2, b, str + " " + str2);
        }
    }

    public static void k(String str, String str2) {
        b bVar = d;
        if (bVar != null) {
            bVar.println(5, b, str + " " + str2);
        }
    }

    public static void l(String str, String str2, Throwable th) {
        b bVar = d;
        if (bVar != null) {
            bVar.println(5, b, str + " " + str2, th);
        }
    }
}
