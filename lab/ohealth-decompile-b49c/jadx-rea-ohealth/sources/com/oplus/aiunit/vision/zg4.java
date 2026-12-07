package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeNameBean;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class zg4 {
    public static List<CustomizeNameBean> a = new LinkedList();
    public static Map<Integer, String> b = new HashMap();

    public static void a() {
        a.clear();
        b.clear();
    }

    public static int b(String str) {
        f2b.c("CustomizeDao", "deleteBySsid: " + str);
        Iterator<CustomizeNameBean> it = a.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().getSsid().equals(str)) {
                a.remove(i);
                return 1;
            }
            i++;
        }
        return i;
    }

    public static Map<Integer, String> c() {
        return b;
    }

    public static void d(Map<Integer, String> map) {
        b.clear();
        b.putAll(map);
    }

    public static void e(CustomizeNameBean customizeNameBean) {
        f2b.c("CustomizeDao", "insert: " + customizeNameBean);
        a.add(customizeNameBean);
    }

    public static void f(List<CustomizeNameBean> list) {
        if (ml0.n()) {
            f2b.c("CustomizeDao", "insert: start");
            Iterator<CustomizeNameBean> it = list.iterator();
            while (it.hasNext()) {
                f2b.c("CustomizeDao", "insert: " + it.next());
            }
            f2b.c("CustomizeDao", "insert: end");
        }
        a.clear();
        a.addAll(list);
    }

    public static List<CustomizeNameBean> g(@NotNull String str, @NotNull String str2) {
        f2b.c("CustomizeDao", "queryAllByMacAndName: mac:" + str + "  name:" + str2);
        LinkedList linkedList = new LinkedList();
        for (CustomizeNameBean customizeNameBean : a) {
            String mac = customizeNameBean.getMac();
            Object name = customizeNameBean.getName();
            String strA = sok.a(customizeNameBean.getStyle());
            if (str.equals(mac) && (str2.equals(name) || (!bfk.b(customizeNameBean.getStyle()) && !TextUtils.isEmpty(strA) && str2.equals(strA)))) {
                linkedList.add(customizeNameBean);
            }
        }
        return linkedList;
    }

    public static boolean h() {
        return b.isEmpty();
    }

    public static int i(CustomizeNameBean customizeNameBean) {
        f2b.c("CustomizeDao", "updateCustomize: " + customizeNameBean);
        Iterator<CustomizeNameBean> it = a.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (customizeNameBean.getSsid().equals(it.next().getSsid())) {
                a.set(i, customizeNameBean);
                return 1;
            }
            i++;
        }
        return i;
    }
}
