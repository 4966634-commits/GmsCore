package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.wearable.oaf.proto.OafRecorder$DeviceEventStore;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class j07 implements m07 {
    public static String e = "#0107";
    public static j07 f;
    public final Map<String, ct5> a = new HashMap();
    public boolean b = false;
    public long c = 0;
    public Context d;

    public j07(Context context) {
        this.d = context;
    }

    public static synchronized j07 g(Context context) {
        try {
            if (f == null) {
                f = new j07(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    @Override // com.oplus.aiunit.vision.m07
    public void a(long j, int i, int i2, String str, long j2, String str2) {
    }

    @Override // com.oplus.aiunit.vision.m07
    public void b(int i, long j, String str, int i2, String str2, long j2, boolean z, String str3) {
    }

    public ct5 c(String str, boolean z) {
        ct5 ct5VarH = h(str);
        ct5VarH.c(z);
        return ct5VarH;
    }

    public ct5 d(String str, String str2) {
        return null;
    }

    public ct5 e(String str, boolean z) {
        return null;
    }

    public ct5 f(String str, String str2) {
        return null;
    }

    public final ct5 h(String str) {
        ct5 ct5Var = this.a.get(str);
        if (ct5Var != null) {
            return ct5Var;
        }
        ct5 ct5Var2 = new ct5(str, this, OafRecorder$DeviceEventStore.newBuilder());
        this.a.put(str, ct5Var2);
        return ct5Var2;
    }

    public boolean i(String str, String str2, int i) {
        return h(str).d(str2, i);
    }

    public boolean j(String str, int i, int i2, String str2) {
        return h(str).e(i, i2, str2);
    }
}
