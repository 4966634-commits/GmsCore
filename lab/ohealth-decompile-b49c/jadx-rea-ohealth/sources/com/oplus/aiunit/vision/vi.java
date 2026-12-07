package com.oplus.aiunit.vision;

import java.lang.reflect.Method;

/* loaded from: classes4.dex */
public class vi {
    public static Object a(Object obj, String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName(obj.getClass().getName()).getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, objArr);
        } catch (Exception e) {
            vb.a("AcIntercept.Reflect", "invokeMethod exception " + e.getMessage() + ",obj:" + obj + "methodName:" + str + "paramTypes:" + clsArr + ", params:" + objArr);
            return null;
        }
    }

    public static Object b(String str, String str2, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName(str).getDeclaredMethod(str2, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Exception e) {
            vb.a("AcIntercept.Reflect", "invokeStaticMethod1 exception " + e.getMessage() + ",clzName:" + str + "methodName:" + str2 + "paramTypes:" + clsArr + ", params:" + objArr);
            return null;
        }
    }
}
