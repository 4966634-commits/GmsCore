package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.OneTimeSport;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class did {
    public final HashMap<String, OneTimeSport> a;

    public static class a {
        public static final did a = new did();
    }

    public static did d() {
        return a.a;
    }

    public void a(OneTimeSport oneTimeSport) {
        this.a.put(e(oneTimeSport.getSsoid(), oneTimeSport.getStartTimestamp()), oneTimeSport);
    }

    public void b(String str, long j) {
        this.a.remove(e(str, j));
    }

    public OneTimeSport c(String str, long j) {
        return this.a.get(e(str, j));
    }

    public final String e(String str, long j) {
        return str + "_" + j;
    }

    public did() {
        this.a = new HashMap<>();
    }
}
