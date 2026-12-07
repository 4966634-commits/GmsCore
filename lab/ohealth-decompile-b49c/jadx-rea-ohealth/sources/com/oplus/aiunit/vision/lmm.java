package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import com.heytap.health.base.task.ThreadUtils;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class lmm {
    public static final boolean a = f2b.r("TaskUtils", 3);
    public static final boolean b;
    public static final HashSet<String> c;
    public static final HashSet<String> d;

    static {
        b = (ml0.l() || ml0.r()) ? false : true;
        HashSet<String> hashSet = new HashSet<>();
        c = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        d = hashSet2;
        hashSet.add("dalvik.");
        hashSet.add("java.");
        hashSet.add("android.");
        hashSet.add(gfh.class.getPackage().getName());
        hashSet.add(mqh.class.getPackage().getName());
        hashSet.add(sk3.class.getPackage().getName());
        hashSet.add(f28.class.getPackage().getName());
        hashSet.add(yib.class.getPackage().getName());
        hashSet.add(jwc.class.getPackage().getName());
        hashSet.add(ocd.class.getPackage().getName());
        hashSet.add(fqh.class.getPackage().getName());
        hashSet.add(lki.class.getPackage().getName());
        hashSet.add(pz8.class.getPackage().getName());
        hashSet2.add(nz8.class.getName());
        hashSet2.add(lmm.class.getName());
        hashSet2.add(Coroutine.class.getName());
        hashSet2.add(hw8.class.getName());
        hashSet2.add(l09.class.getName());
        hashSet2.add(oz8.class.getName());
        hashSet2.add(o09.class.getName());
        hashSet2.add(iw8.class.getName());
        hashSet2.add(pz8.class.getName());
        hashSet2.add(k09.class.getName());
        hashSet2.add(fw8.class.getName());
        hashSet2.add(ThreadUtils.class.getName());
    }

    public static void a(String str, String str2, Throwable th) {
        if (a) {
            f2b.d(str, str2, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0058 A[LOOP:0: B:7:0x0016->B:24:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d A[EDGE_INSN: B:31:0x005d->B:26:0x005d BREAK  A[LOOP:0: B:7:0x0016->B:24:0x0058], SYNTHETIC] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b() {
        String className;
        boolean z;
        boolean z2;
        long jCurrentTimeMillis = a ? System.currentTimeMillis() : 0L;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int length = stackTrace.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                className = "undefined";
                break;
            }
            className = stackTrace[i].getClassName();
            Iterator<String> it = c.iterator();
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                if (className.startsWith(it.next())) {
                    z2 = true;
                    break;
                }
            }
            if (!z2) {
                Iterator<String> it2 = d.iterator();
                while (it2.hasNext()) {
                    if (className.equals(it2.next())) {
                        break;
                    }
                }
                z = z2;
                if (z) {
                    break;
                }
                i++;
            } else {
                z = z2;
                if (z) {
                }
            }
        }
        if (a) {
            a("TaskUtils", "getCaller() cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
        }
        return className;
    }

    public static String c(@Size(max = 2) String str, @Nullable @Size(max = 12) String str2) {
        int length = 14 - str.length();
        if (TextUtils.isEmpty(str2)) {
            str2 = b();
        } else if (ml0.l() && str2.length() > length) {
            String str3 = "Current caller's [" + str2 + "]length too long, should be less than:" + length;
            a("TaskUtils", str3, new IllegalArgumentException(str3));
        }
        a("TaskUtils", "getThreadName() called with: caller = [" + str2 + "]", null);
        String str4 = str + "#" + d(str2, length);
        a("TaskUtils", "getThreadName() called with: threadName = [" + str4 + "]", null);
        return str4;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(String str, int i) {
        int length = str.length();
        if (!str.endsWith("Activity")) {
            if (str.endsWith("Service")) {
                length -= 4;
            } else if (str.endsWith("Provider") || str.endsWith("Receiver")) {
                length -= 5;
            }
        }
        return str.substring(Math.max(0, length - i), length);
    }
}
