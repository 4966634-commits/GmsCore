package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.health.connect.client.records.CervicalMucusRecord;
import com.heytap.health.watchpair.manager.OobeHelper;
import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes2.dex */
public class hjd {
    public Stack<Activity> a;

    public static class a {
        public static final hjd a = new hjd();
    }

    public static hjd c() {
        return a.a;
    }

    public void a(Activity activity) {
        if (activity == null || this.a.search(activity) > -1) {
            return;
        }
        f2b.o("OobeActivityLifecycleManager", "add new act " + activity.getClass().getSimpleName());
        this.a.push(activity);
    }

    public void b() {
        OobeHelper.a.g();
        f2b.o("OobeActivityLifecycleManager", CervicalMucusRecord.Appearance.CLEAR);
        for (int i = 0; i < this.a.size(); i++) {
            Activity activity = this.a.get(i);
            if (activity != null) {
                activity.finish();
            }
        }
        this.a.clear();
    }

    public void d(Activity activity) {
        f2b.o("OobeActivityLifecycleManager", "remove act " + activity.getClass().getSimpleName());
        Iterator<Activity> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(activity.getClass())) {
                it.remove();
            }
        }
    }

    public hjd() {
        this.a = new Stack<>();
    }
}
