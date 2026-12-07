package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class yng {
    public final List<b> a;
    public final Map<String, nd1> b;

    public static class a {
        public static final yng a = new yng();
    }

    public interface b {
        void c(String str, String str2, boolean z);
    }

    public static yng c() {
        return a.a;
    }

    public void a(b bVar) {
        if (bVar == null || this.a.contains(bVar)) {
            return;
        }
        this.a.add(bVar);
    }

    public void b(String str) {
        f2b.c("RedDotManager", "addOTARedDot");
        if (d(str).d("settingsOTARedDot", true)) {
            i(str, "settingsOTARedDot", true);
        }
    }

    public final nd1 d(String str) {
        if (!this.b.containsKey(str)) {
            this.b.put(str, new qwg(str, "settingsOTARedDot"));
        }
        return this.b.get(str);
    }

    public boolean e(String str) {
        return d(str).a("settingsOTARedDot");
    }

    public void f(b bVar) {
        this.a.remove(bVar);
    }

    public void g(String str) {
        f2b.c("RedDotManager", "removeOtaRedDot");
        if (d(str).d("settingsOTARedDot", false)) {
            i(str, "settingsOTARedDot", false);
        }
    }

    public void h(String str) {
        d(str).b();
        this.b.remove(str);
    }

    public void i(String str, String str2, boolean z) {
        Iterator<b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().c(str, str2, z);
        }
    }

    public yng() {
        this.a = new ArrayList();
        this.b = new HashMap();
    }
}
