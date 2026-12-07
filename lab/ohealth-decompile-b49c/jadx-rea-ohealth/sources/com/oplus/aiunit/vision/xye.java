package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.MutableLiveData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: classes8.dex */
public class xye {
    public static iv9 a;
    public static int b;
    public static WeakReference<Object> c;

    public static class a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            u1.c().a("/settings/PrivacyDataSettingActivity").navigation();
        }

        public a() {
        }
    }

    public static /* synthetic */ Object b(Class cls, Object obj, final Method method, Object[] objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (c.get() == null) {
            f2b.g("PrivacySyncManager", "object is null");
            return null;
        }
        f2b.o("PrivacySyncManager", "method:" + method + ",service:" + cls.getName() + ",realObject:" + c.get().getClass().getName());
        if (!f()) {
            f2b.o("PrivacySyncManager", "do next");
            method.invoke(c.get(), null);
            return null;
        }
        g(new iv9() { // from class: com.oplus.aiunit.vision.wye
            @Override // com.oplus.aiunit.vision.iv9
            public final void a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                xye.c(method);
            }
        });
        if (b != 1) {
            i();
        }
        return null;
    }

    public static /* synthetic */ void c(Method method) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            f2b.o("PrivacySyncManager", "after sync, do next");
            method.invoke(c.get(), null);
        } catch (IllegalAccessException | InvocationTargetException e) {
            f2b.g("PrivacySyncManager", "method invoke exception, message:" + e.getMessage());
        }
    }

    public static <T> T d(Class<T> cls, Object obj) {
        return (T) e(cls, obj, 0);
    }

    public static <T> T e(final Class<T> cls, Object obj, int i) {
        b = i;
        c = new WeakReference<>(obj);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.oplus.aiunit.vision.vye
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj2, Method method, Object[] objArr) {
                return xye.b(cls, obj2, method, objArr);
            }
        });
    }

    public static boolean f() {
        return hnh.m("privacy_sync_data_state").u("privacy_data_sync_state", "0").equals("0");
    }

    public static void g(iv9 iv9Var) {
        a = iv9Var;
    }

    public static void h(String str) {
        hnh.m("privacy_sync_data_state").B("privacy_data_sync_state", str);
    }

    public static void i() {
        f2b.o("PrivacySyncManager", "show privacy dialog");
        WeakReference weakReference = new WeakReference(bt.j().l());
        if (weakReference.get() == null) {
            f2b.o("PrivacySyncManager", "the activity dialog attached is null");
        } else {
            new COUIAlertDialogBuilder((Context) weakReference.get()).setTitle(com.heytap.health.base.R$string.lib_base_open_health_cloud_sync_i).setMessage(com.heytap.health.base.R$string.lib_base_open_health_data_sync_tip_i).setPositiveButton(com.heytap.health.base.R$string.lib_base_open, new a()).setNegativeButton(com.heytap.health.base.R$string.lib_base_not_yet, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.uye
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).create().show();
        }
    }

    public static void j(int i, MutableLiveData<Integer> mutableLiveData) {
        f2b.o("PrivacySyncManager", "sync data to cloud");
        if (nl0.f()) {
            iv9 iv9Var = a;
            if (iv9Var != null) {
                iv9Var.a();
                a = null;
            }
            if (mutableLiveData != null) {
                mutableLiveData.postValue(0);
                return;
            }
            return;
        }
        hnh.m("privacy_sync_data_state").B("privacy_data_sync_state", String.valueOf(i));
        iv9 iv9Var2 = a;
        if (iv9Var2 != null) {
            iv9Var2.a();
            a = null;
        }
        if (mutableLiveData != null) {
            mutableLiveData.postValue(1);
        }
    }
}
