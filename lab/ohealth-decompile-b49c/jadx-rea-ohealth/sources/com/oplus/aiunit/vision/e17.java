package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class e17 extends z07 {

    public static class a {
        public static final e17 a = new e17();
    }

    public static z07 d() {
        return a.a;
    }

    @Override // com.oplus.aiunit.vision.z07
    public boolean a(i17 i17Var) {
        try {
            NearMeStatistics.onBaseEvent(x64.a(), (int) i17Var.moduleId, new CustomEvent("01_0000", "01_0000_01", c(i17Var)));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final Map<String, String> c(lrn lrnVar) throws IllegalAccessException, SecurityException {
        if (lrnVar == null) {
            return null;
        }
        Class<?> superclass = lrnVar.getClass();
        HashMap map = new HashMap();
        do {
            for (Field field : superclass.getDeclaredFields()) {
                vpn vpnVar = (vpn) field.getAnnotation(vpn.class);
                if (vpnVar != null) {
                    String strValue = vpnVar.value();
                    if (TextUtils.isEmpty(strValue)) {
                        strValue = field.getName();
                    }
                    field.setAccessible(true);
                    map.put(strValue, String.valueOf(field.get(lrnVar)));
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
