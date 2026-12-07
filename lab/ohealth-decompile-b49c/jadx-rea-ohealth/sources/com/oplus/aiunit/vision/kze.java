package com.oplus.aiunit.vision;

import android.app.Service;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public class kze {
    public static final kze b = new kze();
    public List<Service> a = Collections.synchronizedList(new ArrayList());

    public static kze b() {
        return b;
    }

    public boolean a(Service service) {
        return this.a.add(service);
    }

    public boolean c(Service service) {
        return this.a.remove(service);
    }
}
