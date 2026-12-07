package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.browser.executors.AppExecutor;
import com.heytap.health.browser.executors.DeviceExecutor;
import com.heytap.health.browser.executors.SystemExecutor;
import com.heytap.health.core.webservice.Browser;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class c22 {
    public static void a(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppExecutor.class);
        arrayList.add(DeviceExecutor.class);
        arrayList.add(SystemExecutor.class);
        Browser.init(context.getApplicationContext(), oi.b.d(), arrayList);
    }
}
