package com.heytap.mspsdk.core.crash;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.mspsdk.util.f;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public class d {
    public static Map<String, List<e>> a;
    public static AppCrashReceiver b = new AppCrashReceiver();

    public static class a {
        public static final d a = new d();
    }

    public static /* synthetic */ void a(d dVar, Context context) {
        dVar.getClass();
        int iIntValue = ((Integer) new f(context, Constants.SP_COMMON_FILE, 0).b("key_version_code", 0)).intValue();
        if (iIntValue > 0) {
            com.heytap.mspsdk.core.b bVarG = com.heytap.mspsdk.core.b.g(context);
            int i = bVarG.i();
            String strJ = bVarG.j();
            if (i > iIntValue) {
                dVar.h(context, i, strJ);
            }
        }
    }

    public static /* synthetic */ void b(Context context) {
        try {
            new f(context, Constants.SP_COMMON_FILE, 0).d("key_version_code").d("key_version_name").d("key_crash_count").d("key_launch_count").d("key_process_name").a();
        } catch (Exception e) {
            MspLog.e("AppCrashManager", e);
        }
    }

    public static /* synthetic */ void c(Context context, String str, int i, int i2, int i3, String str2) {
        try {
            f fVar = new f(context, Constants.SP_COMMON_FILE, 0);
            fVar.c("key_process_name", str);
            fVar.c("key_crash_count", Integer.valueOf(i));
            fVar.c("key_launch_count", Integer.valueOf(i2));
            fVar.c("key_version_code", Integer.valueOf(i3));
            fVar.c("key_version_name", str2);
            fVar.a();
        } catch (Exception e) {
            MspLog.e("AppCrashManager", e);
        }
    }

    public static d f() {
        return a.a;
    }

    public static String l(Context context, String str) {
        return str.contains("com.heytap.htms") ? str.replace("com.heytap.htms", com.heytap.mspsdk.core.b.g(context).h()) : str;
    }

    public static void m(Map<String, List<e>> map) {
        a = map;
    }

    public synchronized void d(Context context, String str, e eVar) {
        try {
            MspLog.d("AppCrashManager", "addMspProcessCrashListener:" + str);
            if (a == null) {
                m(new ConcurrentHashMap());
            }
            List<e> copyOnWriteArrayList = a.containsKey(str) ? a.get(str) : null;
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            }
            if (copyOnWriteArrayList.size() > 10) {
                return;
            }
            copyOnWriteArrayList.add(eVar);
            a.put(str, copyOnWriteArrayList);
            e(context);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e(final Context context) {
        com.heytap.mspsdk.executor.e.d().execute(new Runnable() { // from class: com.heytap.mspsdk.core.crash.b
            @Override // java.lang.Runnable
            public final void run() {
                d.a(this.i, context);
            }
        });
    }

    public synchronized void g(Context context, String str, int i, int i2, int i3, String str2) {
        i(context, str, i, i2, i3, str2);
        if (a.containsKey(str)) {
            List<e> list = a.get(str);
            if (list != null && list.size() > 0) {
                Iterator<e> it = list.iterator();
                while (it.hasNext()) {
                    int i4 = i2;
                    String str3 = str;
                    it.next().b(i4, i, str3, i3, str2);
                    i2 = i4;
                    str = str3;
                }
            }
        }
    }

    public synchronized void h(Context context, int i, String str) {
        k(context);
        for (String str2 : a.keySet()) {
            List<e> list = a.get(str2);
            if (list != null && list.size() > 0) {
                Iterator<e> it = list.iterator();
                while (it.hasNext()) {
                    it.next().a(str2, i, str);
                }
            }
        }
    }

    public final synchronized void i(final Context context, final String str, final int i, final int i2, final int i3, final String str2) {
        com.heytap.mspsdk.executor.e.d().execute(new Runnable() { // from class: com.heytap.mspsdk.core.crash.a
            @Override // java.lang.Runnable
            public final void run() {
                d.c(context, str, i, i2, i3, str2);
            }
        });
    }

    public void j(Context context) {
        MspLog.d("AppCrashManager", "registerCrashReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.htms.sub_process_crash");
        if (Build.VERSION.SDK_INT >= 33) {
            context.getApplicationContext().registerReceiver(b, intentFilter, 4);
        } else {
            context.getApplicationContext().registerReceiver(b, intentFilter);
        }
    }

    public final synchronized void k(final Context context) {
        com.heytap.mspsdk.executor.e.d().execute(new Runnable() { // from class: com.heytap.mspsdk.core.crash.c
            @Override // java.lang.Runnable
            public final void run() {
                d.b(context);
            }
        });
    }
}
