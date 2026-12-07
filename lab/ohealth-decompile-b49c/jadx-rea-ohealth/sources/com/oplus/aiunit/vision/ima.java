package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.os.TraceCompat;
import java.io.File;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes7.dex */
public class ima {
    public static boolean a = false;
    public static boolean b = true;
    public static String[] c;
    public static long[] d;
    public static int e;
    public static int f;
    public static ru6 g;
    public static qu6 h;
    public static volatile jrc i;
    public static volatile zqc j;

    public class a implements qu6 {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // com.oplus.aiunit.vision.qu6
        @NonNull
        public File a() {
            return new File(this.a.getCacheDir(), "anim_network_cache");
        }
    }

    public static void a(String str) {
        if (a) {
            int i2 = e;
            if (i2 == 20) {
                f++;
                return;
            }
            c[i2] = str;
            d[i2] = System.nanoTime();
            TraceCompat.beginSection(str);
            e++;
        }
    }

    public static float b(String str) {
        int i2 = f;
        if (i2 > 0) {
            f = i2 - 1;
            return 0.0f;
        }
        if (!a) {
            return 0.0f;
        }
        int i3 = e - 1;
        e = i3;
        if (i3 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(c[i3])) {
            TraceCompat.endSection();
            return (System.nanoTime() - d[e]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + c[e] + ".");
    }

    @Nullable
    public static zqc c(@NonNull Context context) {
        zqc zqcVar;
        if (!b) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        zqc zqcVar2 = j;
        if (zqcVar2 != null) {
            return zqcVar2;
        }
        synchronized (zqc.class) {
            try {
                zqcVar = j;
                if (zqcVar == null) {
                    qu6 aVar = h;
                    if (aVar == null) {
                        aVar = new a(applicationContext);
                    }
                    zqcVar = new zqc(aVar);
                    j = zqcVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zqcVar;
    }

    @NonNull
    public static jrc d(@NonNull Context context) {
        jrc jrcVar;
        Log.d("LOG_Effective", "networkFetcher : context:" + context + ",callers:" + fao.g());
        jrc jrcVar2 = i;
        if (jrcVar2 != null) {
            return jrcVar2;
        }
        synchronized (jrc.class) {
            try {
                jrcVar = i;
                if (jrcVar == null) {
                    zqc zqcVarC = c(context);
                    ru6 bd5Var = g;
                    if (bd5Var == null) {
                        bd5Var = new bd5();
                    }
                    jrcVar = new jrc(zqcVarC, bd5Var);
                    i = jrcVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jrcVar;
    }
}
