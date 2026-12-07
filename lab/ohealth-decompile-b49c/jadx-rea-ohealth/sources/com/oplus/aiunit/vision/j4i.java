package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class j4i {
    public static List<Object> a = new CopyOnWriteArrayList();
    public static Map<String, String> b = new ConcurrentHashMap();
    public static List<String> c = new ArrayList(Arrays.asList("android.app.IActivityManager", "android.content.pm.IPackageManager", "android.view.IWindowManager"));

    public static void a() {
        Iterator<String> it = c.iterator();
        while (it.hasNext()) {
            a.add(new tim(it.next()));
        }
        b.put("android.view.IWindowSession", "IWindowSession");
        b.put("android.view.IWindowManager", "IWindowSession");
        b.put("android.content.pm.IPackageInstaller", "PackageInstaller.Session");
        b.put("android.content.pm.IPackageInstallerSession", "PackageInstaller.Session");
    }
}
