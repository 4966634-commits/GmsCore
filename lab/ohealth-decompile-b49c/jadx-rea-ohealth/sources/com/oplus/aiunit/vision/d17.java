package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class d17 extends a17 {

    public static class a {
        public static final d17 a = new d17();
    }

    public static a17 c() {
        return a.a;
    }

    @Override // com.oplus.aiunit.vision.a17
    public boolean a(j17 j17Var) {
        try {
            NearMeStatistics.onBaseEvent(y64.a(), (int) j17Var.b, new CustomEvent("01_0000", "01_0000_01", b(j17Var)));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final Map<String, String> b(mrn mrnVar) throws IllegalAccessException, SecurityException {
        if (mrnVar == null) {
            return null;
        }
        Class<?> superclass = mrnVar.getClass();
        HashMap map = new HashMap();
        do {
            for (Field field : superclass.getDeclaredFields()) {
                wpn wpnVar = (wpn) field.getAnnotation(wpn.class);
                if (wpnVar != null) {
                    String strValue = wpnVar.value();
                    if (TextUtils.isEmpty(strValue)) {
                        strValue = field.getName();
                    }
                    field.setAccessible(true);
                    map.put(strValue, String.valueOf(field.get(mrnVar)));
                }
            }
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                break;
            }
        } while (superclass != Object.class);
        return map;
    }
}
