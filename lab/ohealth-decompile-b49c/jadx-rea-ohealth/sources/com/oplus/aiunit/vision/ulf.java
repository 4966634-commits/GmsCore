package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;

/* loaded from: classes9.dex */
public class ulf {

    public interface a {
        void a(Context context, String[] strArr, String str, File file, vlf vlfVar);
    }

    public interface b {
        void a(String str);

        String b(String str);

        String[] c();

        void d(String str);

        String e(String str);
    }

    public interface c {
    }

    public static void a(Context context, String str) {
        b(context, str, null, null);
    }

    public static void b(Context context, String str, String str2, c cVar) {
        new vlf().f(context, str, str2, cVar);
    }
}
