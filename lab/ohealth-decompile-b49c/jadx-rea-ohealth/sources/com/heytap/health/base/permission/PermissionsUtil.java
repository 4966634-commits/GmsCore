package com.heytap.health.base.permission;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.uv;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class PermissionsUtil {
    public static List<PermissionCallbacks> a = new ArrayList();

    public interface PermissionCallbacks extends ActivityCompat.OnRequestPermissionsResultCallback {
        void l5(int i, @NonNull List<String> list);

        void n9(int i, @NonNull List<String> list);
    }

    public static void a(PermissionCallbacks permissionCallbacks) {
        if (a.contains(permissionCallbacks)) {
            return;
        }
        a.add(permissionCallbacks);
    }

    public static boolean b(@NonNull Context context, @NonNull @Size(min = 1) String... strArr) {
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(@NonNull Object obj) {
        if (!obj.getClass().getSimpleName().endsWith("_")) {
            return false;
        }
        try {
            return Class.forName("org.androidannotations.api.view.HasViews").isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static void d(boolean z, int i, @NonNull List<String> list) {
        f2b.c("EasyPermissions", "notifyPermissionCallback() called with: isGranted = [" + z + "], requestCode = [" + i + "], perms = [" + list + "] permissionCallbacksList=" + a);
        for (PermissionCallbacks permissionCallbacks : new ArrayList(a)) {
            if (z) {
                permissionCallbacks.n9(i, list);
            } else {
                permissionCallbacks.l5(i, list);
            }
        }
    }

    public static void e(int i, @NonNull String[] strArr, @NonNull int[] iArr, @NonNull Object... objArr) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            if (iArr[i2] == 0) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        for (Object obj : objArr) {
            if (!arrayList.isEmpty() && (obj instanceof PermissionCallbacks)) {
                ((PermissionCallbacks) obj).n9(i, arrayList);
            }
            if (!arrayList2.isEmpty() && (obj instanceof PermissionCallbacks)) {
                ((PermissionCallbacks) obj).l5(i, arrayList2);
            }
            if (!arrayList.isEmpty() && arrayList2.isEmpty()) {
                g(obj, i);
            }
        }
        if (!arrayList.isEmpty()) {
            d(true, i, arrayList);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        d(false, i, arrayList2);
    }

    public static void f(PermissionCallbacks permissionCallbacks) {
        if (a.contains(permissionCallbacks)) {
            a.remove(permissionCallbacks);
        }
    }

    public static void g(@NonNull Object obj, int i) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> superclass = obj.getClass();
        if (c(obj)) {
            superclass = superclass.getSuperclass();
        }
        while (superclass != null) {
            for (Method method : superclass.getDeclaredMethods()) {
                uv uvVar = (uv) method.getAnnotation(uv.class);
                if (uvVar != null && uvVar.value() == i) {
                    if (method.getParameterTypes().length > 0) {
                        throw new RuntimeException("Cannot execute method " + method.getName() + " because it is non-void method and/or has input parameters.");
                    }
                    try {
                        if (!method.isAccessible()) {
                            method.setAccessible(true);
                        }
                        method.invoke(obj, null);
                    } catch (IllegalAccessException e) {
                        f2b.h("EasyPermissions", "runDefaultMethod:IllegalAccessException", e);
                    } catch (InvocationTargetException e2) {
                        f2b.h("EasyPermissions", "runDefaultMethod:InvocationTargetException", e2);
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
    }
}
