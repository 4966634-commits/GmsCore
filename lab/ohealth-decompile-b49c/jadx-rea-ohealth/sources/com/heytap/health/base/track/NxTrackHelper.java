package com.heytap.health.base.track;

import android.app.Activity;
import android.content.ContentProvider;
import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.base.track.NxTrackHelper;
import com.heytap.health.dataShare.StravaActivity;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.ls;
import com.oplus.aiunit.vision.qqc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/* loaded from: classes8.dex */
public class NxTrackHelper {
    public static final String a;
    public static ArrayList<String> b = new ArrayList<>();
    public static Context c = jf8.a();
    public static final Map<String, Long> d = new HashMap();
    public static Map<String, String> e = new HashMap();
    public static String f = "";
    public static final ExecutorService g = iw8.a("NxTrack");
    public static boolean h = true;

    public static class ShowPageProvider extends ContentProvider {
        @Override // android.content.ContentProvider
        @Nullable
        public Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
            f2b.c("NxTrackHelper", str + " ShowPageProvider --> " + str2);
            Bundle bundle2 = new Bundle();
            if (Objects.equals(str, "onActivityStopped")) {
                if (Objects.equals(str2, NxTrackHelper.h())) {
                    NxTrackHelper.v("home_other");
                }
                synchronized (NxTrackHelper.class) {
                    bundle2.putStringArrayList("NxTrackHelper", NxTrackHelper.b);
                }
                return bundle2;
            }
            synchronized (NxTrackHelper.class) {
                try {
                    if (!Objects.equals(str, "onActivityResumed")) {
                        return null;
                    }
                    NxTrackHelper.f = str2;
                    NxTrackHelper.s(Objects.toString(str2, ""), null, false);
                    bundle2.putStringArrayList("NxTrackHelper", NxTrackHelper.b);
                    return bundle2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.content.ContentProvider
        public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
            return 0;
        }

        @Override // android.content.ContentProvider
        @Nullable
        public String getType(@NonNull Uri uri) {
            return null;
        }

        @Override // android.content.ContentProvider
        @Nullable
        public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
            return null;
        }

        @Override // android.content.ContentProvider
        public boolean onCreate() {
            return false;
        }

        @Override // android.content.ContentProvider
        @Nullable
        public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
            return null;
        }

        @Override // android.content.ContentProvider
        public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
            return 0;
        }
    }

    public class a implements ls {
        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull final Activity activity) {
            f2b.c("NxTrackHelper", NxTrackHelper.a + " onActivityResumed--> " + activity);
            synchronized (NxTrackHelper.class) {
                NxTrackHelper.f = NxTrackHelper.j(activity);
            }
            if (NxTrackHelper.m(activity)) {
                return;
            }
            NxTrackHelper.g.execute(new Runnable() { // from class: com.oplus.aiunit.vision.o3d
                @Override // java.lang.Runnable
                public final void run() {
                    NxTrackHelper.r(activity);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
            if (NxTrackHelper.m(activity)) {
                return;
            }
            f2b.c("NxTrackHelper", NxTrackHelper.a + " onActivityStarted--> " + activity);
            synchronized (NxTrackHelper.class) {
                NxTrackHelper.d.put(NxTrackHelper.j(activity), Long.valueOf(System.currentTimeMillis()));
            }
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull final Activity activity) {
            f2b.c("NxTrackHelper", NxTrackHelper.a + " onActivityStopped--> " + activity);
            NxTrackHelper.g.execute(new Runnable() { // from class: com.oplus.aiunit.vision.n3d
                @Override // java.lang.Runnable
                public final void run() {
                    NxTrackHelper.g(activity);
                }
            });
        }
    }

    public interface b {
        String a();
    }

    public interface c {
        Map<String, Object> a();
    }

    static {
        b.add("home_other");
        b.add("home_other");
        b.add("home_other");
        a = c0f.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized void g(@NonNull Activity activity) {
        try {
            String strJ = j(activity);
            if (n()) {
                f2b.c("NxTrackHelper", "onActivityStopped--> <check home> " + f);
                if (Objects.equals(strJ, f)) {
                    f2b.g("NxTrackHelper", "onActivityStopped--> <home> " + activity);
                    v("home_other");
                } else if (l(activity)) {
                    e.put(strJ, p());
                    f2b.g("NxTrackHelper", "onActivityStopped--> <ignore> <keeplast> " + activity);
                    return;
                }
            } else if (Objects.equals(strJ, f)) {
                f2b.g("NxTrackHelper", a + " activityStop--> <other process> <home>");
                q("onActivityStopped", f);
            }
            Long lRemove = d.remove(strJ);
            if (lRemove == null) {
                f2b.g("NxTrackHelper", "onActivityStopped--> <not found> " + activity);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
            qqc.b bVarA = qqc.i().a("pageid", strJ).a("referer", o());
            if (activity instanceof c) {
                i((c) activity, bVarA);
            }
            bVarA.c("duration", Long.valueOf(jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized String h() {
        if (b.size() != 3) {
            return StravaActivity.ERROR;
        }
        return b.get(2);
    }

    public static void i(@NonNull c cVar, qqc.b bVar) {
        Map<String, Object> mapA = cVar.a();
        if (mapA == null) {
            return;
        }
        for (String str : mapA.keySet()) {
            bVar.a(str, mapA.get(str));
        }
    }

    public static String j(@NonNull Object obj) {
        if (obj instanceof b) {
            return ((b) obj).a();
        }
        String name = obj.getClass().getName();
        int iIndexOf = name.indexOf(".", 11);
        return iIndexOf > 0 ? name.substring(iIndexOf + 1) : name;
    }

    public static Uri k() {
        return Uri.parse("content://" + c.getPackageName() + ".ShowPageProvider");
    }

    public static boolean l(Activity activity) {
        return false;
    }

    public static boolean m(Activity activity) {
        return false;
    }

    public static boolean n() {
        return Objects.equals(a, c.getPackageName());
    }

    public static synchronized String o() {
        if (b.isEmpty()) {
            return "home_other";
        }
        if (b.size() != 3) {
            return "home_other";
        }
        return b.get(0);
    }

    public static synchronized String p() {
        if (b.isEmpty()) {
            return "home_other";
        }
        if (b.size() != 3) {
            return "home_other";
        }
        return b.get(1);
    }

    public static void q(String str, String str2) throws Throwable {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        f2b.o("NxTrackHelper", str + " notifyMainProcessShowPage --> " + str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        ContentProviderClient contentProviderClient = null;
        try {
            try {
                contentProviderClientAcquireUnstableContentProviderClient = c.getContentResolver().acquireUnstableContentProviderClient(k());
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                f2b.g("NxTrackHelper", a + " notifyMainProcessShowPage--> contentProviderClient = null");
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                    return;
                }
                return;
            }
            Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, str2, null);
            if (bundleCall != null) {
                synchronized (NxTrackHelper.class) {
                    b = bundleCall.getStringArrayList("NxTrackHelper");
                }
                f2b.c("NxTrackHelper", a + " notifyMainProcessShowPage--> showPages = " + b);
            } else {
                f2b.g("NxTrackHelper", a + " notifyMainProcessShowPage--> result = null");
            }
            contentProviderClientAcquireUnstableContentProviderClient.close();
        } catch (Exception e3) {
            e = e3;
            contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
            f2b.g("NxTrackHelper", a + " notifyMainProcessShowPage--> " + e.getMessage());
            if (contentProviderClient != null) {
                contentProviderClient.close();
            }
        } catch (Throwable th2) {
            th = th2;
            contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
            if (contentProviderClient != null) {
                contentProviderClient.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized void r(@NonNull Activity activity) {
        try {
            n();
            String strJ = j(activity);
            if (n()) {
                if (activity instanceof c) {
                    s(strJ, ((c) activity).a(), false);
                } else {
                    s(strJ, null, false);
                }
                if (!strJ.endsWith("LaunchActivity")) {
                    u(null);
                }
            } else {
                q("onActivityResumed", strJ);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void s(String str, Map<String, Object> map, boolean z) {
        v(str);
        if (z) {
            f2b.o("NxTrackHelper", "igonreReportKeepPage > " + str);
            return;
        }
        qqc.b bVarA = qqc.h().a("moduleid", -1);
        if (map != null) {
            for (String str2 : map.keySet()) {
                bVarA.a(str2, map.get(str2));
            }
        }
        bVarA.c("pageid", str);
    }

    public static synchronized void t() {
        k48.k().o(new a());
    }

    public static void u(Map<String, Object> map) {
        if (h && n()) {
            if (map == null) {
                map = new HashMap<>();
            }
            qqc.l(1000, map);
            h = false;
        }
    }

    public static synchronized boolean v(@NonNull String str) {
        try {
            if (Objects.equals(str, h())) {
                return false;
            }
            b.remove(0);
            b.add(str);
            f2b.c("NxTrackHelper", a + " showPage--> " + b);
            if (b.size() == 3) {
                String str2 = b.get(2);
                if (str2 != null && !str2.endsWith("LaunchActivity")) {
                    u(null);
                }
                String str3 = b.get(1);
                if ("home_other".equals(str2) && str3 != null && !str3.equals("home_other")) {
                    h = true;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
