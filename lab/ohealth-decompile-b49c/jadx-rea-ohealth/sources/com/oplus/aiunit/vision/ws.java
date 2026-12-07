package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityOptionsCompat;
import com.alibaba.android.arouter.facade.Postcard;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.watchface.WatchFaceApi;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public class ws extends erh {
    public static final AtomicBoolean c = new AtomicBoolean(false);

    public static /* synthetic */ void f(Uri uri, int i) {
        Activity activityP = p(uri);
        if (activityP != null) {
            c.set(false);
            if (bm.a().isLogin()) {
                return;
            }
            bm.a().k(activityP);
            return;
        }
        if (i > 1) {
            g(uri, i - 1);
        } else {
            c.set(false);
            f2b.v("ActivitySchemeIntercept", "bindLoginWhenHostReady no available activity");
        }
    }

    public static void g(final Uri uri, final int i) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.vs
            @Override // java.lang.Runnable
            public final void run() {
                ws.f(uri, i);
            }
        }, 500L);
    }

    public static String h(String str) {
        return TextUtils.isEmpty(str) ? "" : str.contains("#") ? str.substring(str.replace(" ", "").indexOf(zzfjs.zzaO) + 1, str.indexOf("#")) : str.substring(str.replace(" ", "").indexOf(zzfjs.zzaO) + 1, str.length());
    }

    public static boolean i(String str, Uri uri, Intent intent) {
        f2b.c("ActivitySchemeIntercept", "handleBusinessLogin path " + str + "uri" + uri + " intent " + intent);
        Activity activityL = bt.j().l();
        if ("423".equals(str) || "440".equals(str)) {
            return k(str, uri, activityL);
        }
        if (activityL == null) {
            f2b.v("ActivitySchemeIntercept", "handleBusinessLogin topActivity == null");
            return false;
        }
        str.getClass();
        if (!str.equals("432")) {
            return false;
        }
        f2b.o("ActivitySchemeIntercept", "handleBusinessLogin SCHEME_CODE_WATCH_FACE_TEMPLATE_EDIT");
        String queryParameter = uri.getQueryParameter("extra_package_name");
        if (TextUtils.isEmpty(queryParameter)) {
            f2b.v("ActivitySchemeIntercept", "handleBusinessLogin template edit packageName empty");
            return true;
        }
        String queryParameter2 = uri.getQueryParameter("currentMac");
        if (!(activityL instanceof AppCompatActivity)) {
            f2b.v("ActivitySchemeIntercept", "handleBusinessLogin template edit topActivity not AppCompatActivity");
            return true;
        }
        WatchFaceApi watchFaceApi = (WatchFaceApi) u1.c().a("/watch_face/getCurrentPreview").navigation();
        if (watchFaceApi == null) {
            f2b.v("ActivitySchemeIntercept", "handleBusinessLogin WatchFaceApi null");
            return true;
        }
        watchFaceApi.l3((AppCompatActivity) activityL, queryParameter2, queryParameter);
        return true;
    }

    public static boolean k(String str, Uri uri, @Nullable Activity activity) {
        if (bm.a().isLogin()) {
            return false;
        }
        Activity activityP = p(uri);
        if (activityP != null) {
            f2b.o("ActivitySchemeIntercept", "handleBusinessLogin watch face page need login, path=" + str);
            bm.a().k(activityP);
            return true;
        }
        if (c.compareAndSet(false, true)) {
            f2b.o("ActivitySchemeIntercept", "handleBusinessLogin watch face page need login, wait host, path=" + str);
            g(uri, 4);
        }
        return true;
    }

    public static boolean l(@Nullable Activity activity) {
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    public static boolean m(@Nullable Activity activity, @Nullable Uri uri) {
        return l(activity) && !o(activity, uri);
    }

    public static boolean o(@Nullable Activity activity, @Nullable Uri uri) {
        if (activity != null && uri != null) {
            Intent intent = activity.getIntent();
            Uri data = intent == null ? null : intent.getData();
            if (data != null && TextUtils.equals(uri.getScheme(), data.getScheme()) && TextUtils.equals(h(uri.getPath()), h(data.getPath()))) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static Activity p(@Nullable Uri uri) {
        Activity activityK = bt.j().k();
        if (m(activityK, uri)) {
            return activityK;
        }
        Activity activityN = bt.j().n();
        if (m(activityN, uri)) {
            return activityN;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.iw9
    public boolean b(String str) {
        return zzfjs.zzaA.equalsIgnoreCase(str);
    }

    @Override // com.oplus.aiunit.vision.erh
    public void d(Uri uri, String str, Intent intent) {
        j(bt.j().l(), uri, str, -1, null, null, intent);
    }

    @Override // com.oplus.aiunit.vision.erh
    public boolean e(Uri uri) {
        return (uri == null || uri.getScheme() == null || !uri.getScheme().startsWith("healthap")) ? false : true;
    }

    public final void j(Activity activity, Uri uri, String str, int i, @Nullable ActivityOptionsCompat activityOptionsCompat, @Nullable String str2, Intent intent) {
        String strH = h(uri.getPath());
        if (i(strH, uri, intent)) {
            return;
        }
        String strA = esh.a(strH);
        f2b.c("ActivitySchemeIntercept", "handlerChild routePath = " + strA);
        if (!n(strA)) {
            f2b.g("ActivitySchemeIntercept", "route path is inValid routePath");
            return;
        }
        Bundle bundleB = ish.b(uri);
        f2b.c("ActivitySchemeIntercept", "handlerChild() option = " + activityOptionsCompat + ", bundle " + bundleB);
        if ("1008".equals(strH)) {
            MenstrualService menstrualService = (MenstrualService) u1.c().g(MenstrualService.class);
            if (menstrualService != null) {
                menstrualService.w(bundleB);
                return;
            }
            f2b.v("ActivitySchemeIntercept", "handlerChild menstrualService null, fallback to route");
        }
        Postcard postcardWith = u1.c().a(strA).with(bundleB);
        if (activityOptionsCompat == null) {
            activityOptionsCompat = ActivityOptionsCompat.makeBasic();
        }
        postcardWith.withOptionsCompat(android.support.v4.app.ActivityOptionsCompat.fromBundle(activityOptionsCompat.toBundle()));
        if (str2 != null && !str2.isEmpty()) {
            postcardWith.withString("CUS_TRANSITION_NAME", str2);
        }
        postcardWith.getOptionsBundle().putInt("android.activity.launchDisplayId", 0);
        if (i == -1) {
            postcardWith.navigation(activity);
        } else {
            postcardWith.navigation(activity, i);
        }
    }

    public boolean n(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("/")) {
            f2b.g("ActivitySchemeIntercept", "Extract the path failed, the path must be start with '/' and contain more than 2 '/'!");
            return false;
        }
        try {
            if (!t8n.b(str.substring(1, str.indexOf("/", 1)))) {
                return true;
            }
            f2b.g("ActivitySchemeIntercept", "Extract the default group failed! There's nothing between 2 '/'!");
            return false;
        } catch (Exception e) {
            f2b.c("ActivitySchemeIntercept", "Failed to extract path! " + e.getMessage());
            f2b.g("ActivitySchemeIntercept", "Failed to extract path!");
            return false;
        }
    }
}
