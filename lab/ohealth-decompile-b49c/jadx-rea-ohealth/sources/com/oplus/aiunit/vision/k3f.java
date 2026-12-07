package com.oplus.aiunit.vision;

import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes8.dex */
public class k3f {
    public String a;
    public Map<String, l3f> b;
    public Map<String, Method> c;

    public Method a(String str) throws NoSuchMethodException, SecurityException {
        Method method = this.c.get(str);
        if (method != null) {
            return method;
        }
        l3f l3fVar = this.b.get(str);
        try {
            Method declaredMethod = Class.forName(this.a).getDeclaredMethod(l3fVar.a(), b(l3fVar.b()));
            this.c.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Class<?>[] b(String[] strArr) throws ClassNotFoundException {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        int length = strArr.length;
        Class<?>[] clsArr = new Class[length];
        for (int i = 0; i < length; i++) {
            clsArr[i] = Class.forName(strArr[i]);
        }
        return clsArr;
    }
}
