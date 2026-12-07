package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class p17 {
    public long a;
    public qr9 b;
    public String c;

    public p17(long j, qr9 qr9Var) {
        this.a = j;
        this.b = qr9Var;
    }

    public final JSONObject a(lrn lrnVar) throws JSONException, IllegalAccessException, SecurityException {
        if (lrnVar == null) {
            return null;
        }
        Class<?> superclass = lrnVar.getClass();
        JSONObject jSONObject = new JSONObject();
        do {
            for (Field field : superclass.getDeclaredFields()) {
                vpn vpnVar = (vpn) field.getAnnotation(vpn.class);
                if (vpnVar != null) {
                    String strValue = vpnVar.value();
                    if (TextUtils.isEmpty(strValue)) {
                        strValue = field.getName();
                    }
                    field.setAccessible(true);
                    jSONObject.put(strValue, String.valueOf(field.get(lrnVar)));
                }
            }
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                break;
            }
        } while (superclass != Object.class);
        return jSONObject;
    }

    public boolean b(Thread thread, Throwable th) {
        this.c = Log.getStackTraceString(th);
        return this.b.c(thread, th);
    }

    public qr9 c() {
        return this.b;
    }

    public i17 d() {
        i17 i17Var = new i17();
        i17Var.moduleId = this.a;
        try {
            i17Var.kvProperties = a(this.b.a()).toString();
        } catch (Exception unused) {
        }
        i17Var.moduleVersion = this.b.b();
        String str = this.c;
        i17Var.exception = str;
        i17Var.md5 = t6b.d(str);
        i17Var.eventTime = System.currentTimeMillis();
        return i17Var;
    }
}
