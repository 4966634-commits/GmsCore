package com.oplus.aiunit.vision;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class b5h {
    public final List<a5h> a = new ArrayList();
    public final int b;

    public b5h(int i) {
        this.b = i;
    }

    public List<CrashlyticsReport.e.d.AbstractC0244e> a() {
        List<a5h> listB = b();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listB.size(); i++) {
            arrayList.add(listB.get(i).h());
        }
        return arrayList;
    }

    public synchronized List<a5h> b() {
        return Collections.unmodifiableList(new ArrayList(this.a));
    }

    public synchronized boolean c(List<a5h> list) {
        this.a.clear();
        if (list.size() <= this.b) {
            return this.a.addAll(list);
        }
        m2b.f().k("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.b);
        return this.a.addAll(list.subList(0, this.b));
    }
}
