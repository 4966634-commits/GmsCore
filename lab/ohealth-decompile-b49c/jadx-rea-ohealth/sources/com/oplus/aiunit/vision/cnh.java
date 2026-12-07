package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class cnh {
    public static final Map<String, cnh> b = new HashMap();
    public SharedPreferences a;

    public class a implements Runnable {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        public a(String str, String str2) {
            this.i = str;
            this.j = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.i.contains("dto")) {
                cnh.this.o(this.i, this.j, true);
            } else {
                cnh.this.o(this.i, this.j, false);
            }
        }
    }

    public cnh(String str, int i) {
        this.a = ll0.c().getSharedPreferences(str, i);
    }

    public static cnh a() {
        return b("share_data", 4);
    }

    public static cnh b(String str, int i) {
        cnh cnhVar;
        if (i(str)) {
            str = "SPUtil";
        }
        Map<String, cnh> map = b;
        cnh cnhVar2 = map.get(str);
        if (cnhVar2 != null) {
            return cnhVar2;
        }
        synchronized (cnh.class) {
            try {
                cnhVar = map.get(str);
                if (cnhVar == null) {
                    cnhVar = new cnh(str, i);
                    map.put(str, cnhVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cnhVar;
    }

    public static boolean i(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public int c(@NonNull String str) {
        return d(str, -1);
    }

    public int d(@NonNull String str, int i) {
        if ("maxTimePerDay".equalsIgnoreCase(str) && !TextUtils.isEmpty(ll0.b)) {
            str = str + "_" + ll0.b;
        }
        return this.a.getInt(str, i);
    }

    public long e(@NonNull String str) {
        if (("lastCheckTime".equalsIgnoreCase(str) || "hasCheckTimes".equalsIgnoreCase(str)) && !TextUtils.isEmpty(ll0.b)) {
            str = str + "_" + ll0.b;
        }
        return f(str, -1L);
    }

    public long f(@NonNull String str, long j) {
        return this.a.getLong(str, j);
    }

    public String g(@NonNull String str) {
        return h(str, "");
    }

    public String h(@NonNull String str, String str2) {
        return this.a.getString(str, str2);
    }

    public void j(@NonNull String str, int i) {
        k(str, i, false);
    }

    public void k(@NonNull String str, int i, boolean z) {
        if (z) {
            this.a.edit().putInt(str, i).commit();
        } else {
            this.a.edit().putInt(str, i).apply();
        }
    }

    public void l(@NonNull String str, long j) {
        if (("hasCheckTimes".equalsIgnoreCase(str) || "lastCheckTime".equalsIgnoreCase(str)) && !TextUtils.isEmpty(ll0.b)) {
            str = str + "_" + ll0.b;
        }
        m(str, j, false);
    }

    public void m(@NonNull String str, long j, boolean z) {
        if (z) {
            this.a.edit().putLong(str, j).commit();
        } else {
            this.a.edit().putLong(str, j).apply();
        }
    }

    public void n(@NonNull String str, String str2) {
        zbn.a(new a(str, str2));
    }

    public void o(@NonNull String str, String str2, boolean z) {
        if (z) {
            this.a.edit().putString(str, str2).commit();
        } else {
            this.a.edit().putString(str, str2).apply();
        }
    }
}
