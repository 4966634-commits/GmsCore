package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class yam {
    public final List<ok7> a;

    public yam(List<ok7> list) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    public List<ok7> a() {
        return this.a;
    }

    public boolean b() {
        Iterator<ok7> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().b == 3) {
                return false;
            }
        }
        return true;
    }

    public boolean c() {
        Iterator<ok7> it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = it.next().b;
            if (i2 == 3) {
                return false;
            }
            if (i2 == 1) {
                i++;
            }
        }
        return i > 0;
    }
}
