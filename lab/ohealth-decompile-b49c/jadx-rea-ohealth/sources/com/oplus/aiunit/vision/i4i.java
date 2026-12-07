package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes12.dex */
public class i4i {
    public static final List<gx9> a = new CopyOnWriteArrayList();
    public static final Map<String, String> b = new ConcurrentHashMap();
    public static final List<String> c = new CopyOnWriteArrayList();
    public static final List<String> d = Arrays.asList("android.view.IWindowManager");

    public static String a(String str, int i) {
        Map<String, String> map = b;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        for (gx9 gx9Var : a) {
            if (TextUtils.equals(gx9Var.getServiceName(), str)) {
                return gx9Var.a(i);
            }
        }
        sim simVar = new sim(str);
        a.add(simVar);
        return simVar.a(i);
    }

    public static void b() {
        Iterator<String> it = d.iterator();
        while (it.hasNext()) {
            a.add(new sim(it.next()));
        }
        Map<String, String> map = b;
        map.put("android.view.IWindowSession", "IWindowSession");
        map.put("android.view.IWindowManager", "IWindowSession");
        c.add("android.view.IWindowSession");
        map.put("android.content.pm.IPackageInstaller", "PackageInstaller.Session");
        map.put("android.content.pm.IPackageInstallerSession", "PackageInstaller.Session");
    }

    public static boolean c(String str) {
        return c.contains(str);
    }
}
