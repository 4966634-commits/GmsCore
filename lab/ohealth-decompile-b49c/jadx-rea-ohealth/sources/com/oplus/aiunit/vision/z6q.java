package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Environment;
import androidx.annotation.ColorInt;
import com.customer.feedback.sdk.log.CustomerLogCallback;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import java.io.File;
import java.lang.ref.SoftReference;
import java.nio.charset.StandardCharsets;

/* loaded from: classes12.dex */
public class z6q {
    public static boolean A;
    public static boolean B;
    public static String C;
    public static boolean D;
    public static e E;
    public static Context f;
    public static String g;
    public static String h;
    public static String i;
    public static int j;
    public static volatile z6q k;
    public static String l;
    public static boolean m;
    public static boolean n;
    public static boolean o;
    public static int p;
    public static String q;
    public static String r;
    public static String s;
    public static Context t;
    public static CustomerLogCallback u;
    public static float[] v;
    public static boolean w;
    public static boolean x;
    public static int y;
    public static int z;
    public String a;
    public SoftReference<d> b;
    public SoftReference<c> c;
    public int d = 1;
    public int e = 2;

    public class a implements Runnable {
        public final /* synthetic */ Context i;

        public a(Context context) {
            this.i = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = z6q.f;
            LogUtil.d("FeedbackHelper", "set LogPath");
            File file = new File(this.i.getFilesDir(), Environment.DIRECTORY_DOCUMENTS);
            if (!file.exists()) {
                file.mkdirs();
            }
            ol0.d.g(this.i, z6q.g + z6q.this.a);
            ol0.d.g(this.i, "/Oplus/Feedback/FbLog/" + z6q.this.a);
            h7q.a(file.getPath() + "/Oplus/Feedback/FbLog/" + z6q.this.a);
        }
    }

    public interface b<T> {
        void onResult(boolean z, String str, T t);
    }

    public interface c {
        void a(boolean z);
    }

    public interface d {
        void returnNetworkStatus(boolean z);
    }

    public interface e {
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(File.separator);
        byte[] bArr = ol0.d.e;
        sb.append(new String(new byte[]{bArr[0], bArr[1], bArr[2], bArr[3], bArr[4], bArr[5]}, StandardCharsets.UTF_8));
        sb.append("/Feedback/FbLog/");
        g = sb.toString();
        h = "";
        i = "";
        j = 2;
        l = "";
        m = true;
        n = true;
        o = false;
        p = 0;
        q = "";
        r = "";
        s = "";
        v = new float[]{0.0f, 0.0f, 0.0f};
        w = false;
        x = true;
        y = -1;
        z = -1;
        A = false;
        B = false;
        C = "";
        D = false;
    }

    public z6q(Context context) {
        this.a = "";
        Context contextA = a(context);
        f = contextA;
        this.a = HeaderInfoHelper.getAppCode(contextA);
        h(f);
    }

    public static Context a(Context context) {
        return context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }

    public static String b() {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 33; i2++) {
            sb.append((char) ("osswt=((dofs)hwwh)dhj(dofs(o2(q5(".charAt(i2) ^ 7));
        }
        return sb.toString();
    }

    public static void c(Context context, boolean z2, String str) {
        String str2 = c7q.a;
        d(context, false, z2, str, "/feedback?homeNull=true", 100, false);
    }

    public static void d(Context context, boolean z2, boolean z3, String str, String str2, int i2, boolean z4) {
        if (str == null) {
            str = HeaderInfoHelper.getAppCode(context.getApplicationContext());
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getApplicationContext().getPackageName(), "com.customer.feedback.sdk.activity.FeedbackActivity"));
        intent.setAction("com.customer.feedback.START");
        if (z2) {
            intent.putExtra("bright", i2);
            intent.putExtra("isOpen", z4);
        } else {
            intent.putExtra("AppCode", str);
            intent.putExtra("redirect_to_feedback", z3);
            intent.putExtra("target_page", str2);
            intent.putExtra("intent_app_version", HeaderInfoHelper.getAppVersion(context.getApplicationContext()));
        }
        if (context instanceof Activity) {
            intent.setFlags(536870912);
            LogUtil.d("FeedbackHelper", " setFlag ,context instanceof activity");
        } else {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    @ColorInt
    public static int e() {
        float[] fArr = v;
        return Color.argb(1.0f, fArr[0], fArr[1], fArr[2]);
    }

    public static z6q f(Context context) {
        if (k == null) {
            synchronized (z6q.class) {
                try {
                    if (k == null) {
                        k = new z6q(context);
                    }
                } finally {
                }
            }
        }
        return k;
    }

    public static int g() {
        if (!ol0.d.o() || z == -1) {
            LogUtil.d("FeedbackHelper", "in LightMode, use themeColor: " + y);
            return y;
        }
        LogUtil.d("FeedbackHelper", "in NightMode, use DarkThemeColor: " + z);
        return z;
    }

    public void h(Context context) {
        k8q.a.execute(new a(context));
    }
}
