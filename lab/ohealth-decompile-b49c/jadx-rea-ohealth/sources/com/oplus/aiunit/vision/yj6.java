package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class yj6 {
    public final Map<String, List<vj6>> a;
    public final List<String> b;

    public static class a {
        public static final yj6 a = new yj6();
    }

    public static void c(String str, String str2, String str3, a04<? super Float> a04Var, a04<? super Throwable> a04Var2) {
        ti6.d().c(str, str2, str3, true).D0(mqh.d()).h0(oc0.b()).b(a04Var, a04Var2);
    }

    public static yj6 e() {
        return a.a;
    }

    public synchronized void d(String str, String str2, String str3, vj6 vj6Var) throws Throwable {
        yj6 yj6Var;
        Throwable th;
        try {
            try {
                String strF = f(str, str2, str3);
                List<vj6> arrayList = this.a.get(strF);
                if (arrayList == null) {
                    try {
                        arrayList = new ArrayList<>(2);
                        arrayList.add(vj6Var);
                        this.a.put(strF, arrayList);
                    } catch (Throwable th2) {
                        th = th2;
                        yj6Var = this;
                        throw th;
                    }
                } else {
                    arrayList.add(vj6Var);
                }
                k(str, str2, str3, strF, arrayList);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            yj6Var = this;
            th = th;
            throw th;
        }
    }

    public final String f(String str, String str2, String str3) {
        return str + "_" + str3;
    }

    public final /* synthetic */ void g(List list, String str, Float f) throws Throwable {
        j(list, f.floatValue());
        if (f.floatValue() == 100.0f) {
            this.b.remove(str);
        }
    }

    public final /* synthetic */ void h(List list, String str, Throwable th) throws Throwable {
        i(list);
        this.b.remove(str);
    }

    public final void i(List<vj6> list) {
        Iterator<vj6> it = list.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public final void j(List<vj6> list, float f) {
        Iterator<vj6> it = list.iterator();
        while (it.hasNext()) {
            it.next().b(f);
        }
    }

    public final void k(String str, String str2, String str3, final String str4, final List<vj6> list) {
        if (this.b.contains(str4)) {
            return;
        }
        hnp.a("DownloadResManager", "[startDownload] url " + str + ",downloadPath " + str2 + ",fileName " + str3);
        this.b.add(str4);
        c(str, str2, str3, new a04() { // from class: com.oplus.aiunit.vision.wj6
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.g(list, str4, (Float) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.xj6
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.h(list, str4, (Throwable) obj);
            }
        });
    }

    public yj6() {
        this.a = new HashMap();
        this.b = new ArrayList(2);
    }
}
