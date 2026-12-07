package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.AsyncUpdates;
import java.io.File;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes9.dex */
public class vma {
    public static boolean a = false;
    public static boolean b = false;
    public static boolean c = true;
    public static boolean d = true;
    public static AsyncUpdates e = AsyncUpdates.AUTOMATIC;
    public static n5b f;
    public static m5b g;
    public static volatile irc h;
    public static volatile arc i;
    public static ThreadLocal<w5b> j;

    public static /* synthetic */ File a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static void b(String str) {
        if (b) {
            f().a(str);
        }
    }

    public static float c(String str) {
        if (b) {
            return f().b(str);
        }
        return 0.0f;
    }

    public static AsyncUpdates d() {
        return e;
    }

    public static boolean e() {
        return d;
    }

    public static w5b f() {
        w5b w5bVar = j.get();
        if (w5bVar != null) {
            return w5bVar;
        }
        w5b w5bVar2 = new w5b();
        j.set(w5bVar2);
        return w5bVar2;
    }

    public static boolean g() {
        return b;
    }

    @Nullable
    public static arc h(@NonNull Context context) {
        arc arcVar;
        if (!c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        arc arcVar2 = i;
        if (arcVar2 != null) {
            return arcVar2;
        }
        synchronized (arc.class) {
            try {
                arcVar = i;
                if (arcVar == null) {
                    m5b m5bVar = g;
                    if (m5bVar == null) {
                        m5bVar = new m5b() { // from class: com.oplus.aiunit.vision.hma
                            @Override // com.oplus.aiunit.vision.m5b
                            public final File a() {
                                return vma.a(applicationContext);
                            }
                        };
                    }
                    arcVar = new arc(m5bVar);
                    i = arcVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arcVar;
    }

    @NonNull
    public static irc i(@NonNull Context context) {
        irc ircVar;
        irc ircVar2 = h;
        if (ircVar2 != null) {
            return ircVar2;
        }
        synchronized (irc.class) {
            try {
                ircVar = h;
                if (ircVar == null) {
                    arc arcVarH = h(context);
                    n5b rd5Var = f;
                    if (rd5Var == null) {
                        rd5Var = new rd5();
                    }
                    ircVar = new irc(arcVarH, rd5Var);
                    h = ircVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ircVar;
    }
}
