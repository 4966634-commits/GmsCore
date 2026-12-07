package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.health.connect.client.records.CervicalMucusRecord;
import com.tencent.mmkv.MMKV;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* loaded from: classes8.dex */
public class hnh {
    public static final Map<String, hnh> d = new HashMap();
    public static final Map<String, Object> e = new HashMap();
    public static com.heytap.health.base.sp.a f;
    public final MMKV a;
    public final String b = "migrate_to_mmkv_key";
    public String c;

    public hnh(String str, int i) {
        this.c = str;
        F("<init>");
        this.a = jac.a(str, i);
    }

    public static void G() {
        if (f == null) {
            com.heytap.health.base.sp.a aVar = new com.heytap.health.base.sp.a();
            f = aVar;
            MMKV.v(aVar);
        }
    }

    public static /* synthetic */ Object a(String str) {
        return new Object();
    }

    @Deprecated
    public static hnh l() {
        return n("health_share_preference", 0);
    }

    public static hnh m(String str) {
        return n(str, 0);
    }

    public static hnh n(String str, int i) {
        Object objComputeIfAbsent;
        if (x(str)) {
            str = "spUtils";
        }
        Map<String, hnh> map = d;
        hnh hnhVar = map.get(str);
        if (hnhVar != null) {
            return hnhVar;
        }
        Map<String, Object> map2 = e;
        synchronized (map2) {
            objComputeIfAbsent = map2.computeIfAbsent(str, new Function() { // from class: com.oplus.aiunit.vision.fnh
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return hnh.a((String) obj);
                }
            });
        }
        synchronized (objComputeIfAbsent) {
            try {
                hnh hnhVar2 = map.get(str);
                if (hnhVar2 != null) {
                    return hnhVar2;
                }
                f2b.o("SPUtils", "getInstance spName is " + f2b.t(str));
                hnh hnhVar3 = new hnh(str, i);
                map.put(str, hnhVar3);
                return hnhVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void w(Context context) {
        jac.c(context);
        G();
    }

    public static boolean x(String str) {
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

    public void A(@NonNull String str, long j) {
        F(str);
        this.a.putLong(str, j);
    }

    public void B(@NonNull String str, String str2) {
        F(str);
        if (!zmh.a().contains(str)) {
            this.a.putString(str, str2);
            return;
        }
        try {
            this.a.putString(str + "_encode", u1q.c(str2));
        } catch (IOException e2) {
            f2b.g("SPUtils", e2.getMessage());
        }
    }

    public void C(@NonNull String str, Set<String> set) {
        F(str);
        this.a.putStringSet(str, set);
    }

    public void D(@NonNull String str, boolean z) {
        F(str);
        this.a.putBoolean(str, z);
    }

    public void E(@NonNull String str, byte[] bArr) {
        F(str);
        if (!zmh.a().contains(str)) {
            this.a.u(str, bArr);
            return;
        }
        try {
            this.a.u(str + "_encode", u1q.d(bArr));
        } catch (IOException e2) {
            f2b.g("SPUtils", e2.getMessage());
        }
    }

    public final void F(String str) {
        if (i1f.c()) {
            return;
        }
        euj.d(this.c);
        euj.c(str);
    }

    public void H(@NonNull String str) {
        F("remove");
        this.a.remove(str);
    }

    @Deprecated
    public void b() {
        F("apply");
        this.a.apply();
    }

    public void c() {
        F(CervicalMucusRecord.Appearance.CLEAR);
        this.a.clearAll();
    }

    public void d(boolean z) {
        F(CervicalMucusRecord.Appearance.CLEAR);
        this.a.clearAll();
    }

    public boolean e(@NonNull String str) {
        F("contains");
        return this.a.d(str);
    }

    public String[] f() {
        F("getAllKeys");
        return this.a.a();
    }

    public boolean g(@NonNull String str) {
        F(str);
        return h(str, false);
    }

    public boolean h(@NonNull String str, boolean z) {
        F(str);
        return this.a.getBoolean(str, z);
    }

    public byte[] i(@NonNull String str, @Nullable byte[] bArr) {
        F(str);
        if (!zmh.a().contains(str)) {
            return this.a.m(str, bArr);
        }
        byte[] bArrM = this.a.m(str + "_encode", bArr);
        if (Arrays.equals(bArrM, bArr)) {
            return bArr;
        }
        try {
            return u1q.g(bArrM);
        } catch (IOException e2) {
            f2b.g("SPUtils", e2.getMessage());
            return bArrM;
        }
    }

    public float j(@NonNull String str) {
        F(str);
        return k(str, -1.0f);
    }

    public float k(@NonNull String str, float f2) {
        F(str);
        return this.a.getFloat(str, f2);
    }

    public int o(@NonNull String str) {
        F(str);
        return p(str, -1);
    }

    public int p(@NonNull String str, int i) {
        F(str);
        return this.a.getInt(str, i);
    }

    public long q(@NonNull String str) {
        F(str);
        return r(str, -1L);
    }

    public long r(@NonNull String str, long j) {
        F(str);
        return this.a.getLong(str, j);
    }

    public String s() {
        return "migrate_to_mmkv_key";
    }

    public String t(@NonNull String str) {
        F(str);
        return u(str, "");
    }

    public String u(@NonNull String str, @NonNull String str2) {
        F(str);
        if (!zmh.a().contains(str)) {
            return this.a.getString(str, str2);
        }
        String string = this.a.getString(str + "_encode", str2);
        if (TextUtils.equals(string, str2)) {
            return str2;
        }
        try {
            return u1q.f(string);
        } catch (IOException e2) {
            f2b.g("SPUtils", e2.getMessage());
            return string;
        }
    }

    public Set<String> v(@NonNull String str, Set<String> set) {
        F(str);
        return this.a.getStringSet(str, set);
    }

    public void y(@NonNull String str, float f2) {
        F(str);
        this.a.putFloat(str, f2);
    }

    public void z(@NonNull String str, int i) {
        F(str);
        this.a.putInt(str, i);
    }
}
