package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q17 {
    public long a;
    public rr9 b;
    public String c;

    public q17(long j, rr9 rr9Var) {
        this.a = j;
        this.b = rr9Var;
    }

    public final JSONObject a(mrn mrnVar) throws JSONException, IllegalAccessException, SecurityException {
        if (mrnVar == null) {
            return null;
        }
        Class<?> superclass = mrnVar.getClass();
        JSONObject jSONObject = new JSONObject();
        do {
            for (Field field : superclass.getDeclaredFields()) {
                wpn wpnVar = (wpn) field.getAnnotation(wpn.class);
                if (wpnVar != null) {
                    String strValue = wpnVar.value();
                    if (TextUtils.isEmpty(strValue)) {
                        strValue = field.getName();
                    }
                    field.setAccessible(true);
                    jSONObject.put(strValue, String.valueOf(field.get(mrnVar)));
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

    public j17 c() {
        j17 j17Var = new j17();
        j17Var.b = this.a;
        try {
            j17Var.kvProperties = a(this.b.a()).toString();
        } catch (Exception unused) {
        }
        j17Var.moduleVersion = this.b.b();
        String str = this.c;
        j17Var.exception = str;
        j17Var.md5 = s6b.d(str);
        j17Var.eventTime = System.currentTimeMillis();
        return j17Var;
    }
}
