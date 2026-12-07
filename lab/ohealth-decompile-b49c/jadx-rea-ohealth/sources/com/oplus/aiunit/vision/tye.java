package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes10.dex */
public class tye implements Interceptor {
    public static final String[] a = {"v1/c2s/health/syncAppUsageDetail", "v1/c2s/health/queryAppUsageDetailList", "v1/c2s/health/syncAppUsageStat", "v1/c2s/health/pullAppUsageStatPageList", "v1/c2s/shared/queryFriendCardiogramData", "v1/c2s/shared/queryLastSummaryVersion", "v1/c2s/shared/syncFriendSummaryList", "v1/c2s/data/version/queryLatestDataVersion", "v2/c2s/sport/goal/queryUserGoal", "v2/c2s/sport/goal/reportGoal", "v2/c2s/file/deleteUserFiles", "v2/c2s/file/queryUserFiles", "v2/c2s/file/uploadUserFile"};
    public static final String[] b = {"v3/c2s/health/cardiovascular", "v1/c2s/health/atrialFibril", "v1/c2s/health/bloodPressure", "v3/c2s/health/breathRate", "v3/c2s/health/cardiogram", "v2/c2s/health/cardiogram", "v2/c2s/training/data", "v2/c2s/new/training/data", "v2/c2s/health/audition", "v3/c2s/health/heartRate", "v2/c2s/health/heartRate", "v3/c2s/sport/data", "v4/c2s/sport/data", "v2/c2s/health/snore", "v2/c2s/health/heartRateVar", "v3/c2s/health/snore", "v2/c2s/sport/stamina", "v3/c2s/health/SensorOSA", "v3/c2s/health/sleep", "v2/c2s/health/sleep", "v3/c2s/health/bloodOxygen", "v2/c2s/health/bloodOxygen", "v3/c2s/sport/steps", "v2/c2s/sport/steps", "v2/c2s/health/stress", "v1/c2s/health/tumble", "v1/c2s/physique/evaluation", "v1/c2s/health/weight", "v4/c2s/health/physiological", "v4/c2s/health/wrist/temperature", "v4/c2s/health/glucose", "v1/c2s/sport/steps", "v1/c2s/health/heartRate", "v1/c2s/health/sleep", "v1/c2s/health/bloodOxygen", "v1/c2s/health/stress", "v1/c2s/health/glucose", "v1/c2s/health/wrist/temperature", "v4/c2s/health/physical", "v1/c2s/health/physical", "v5/c2s/health/metricData"};
    public static final String[] c = {"v1/c2s/shared/queryFriendCardiogramData", "v1/c2s/shared/queryLastSummaryVersion", "v1/c2s/shared/syncFriendSummaryList", "v2/c2s/file/deleteUserFiles", "v2/c2s/file/queryUserFiles", "v2/c2s/file/uploadUserFile"};
    public static final String[] d = {"v1/c2s/health/atrialFibril", "v1/c2s/health/bloodPressure", "v2/c2s/training/data", "v2/c2s/new/training/data", "v2/c2s/health/audition", "v2/c2s/sport/stamina", "v1/c2s/physique/evaluation", "v1/c2s/health/weight", "v4/c2s/health/glucose", "v1/c2s/health/glucose"};

    public final boolean a(String str) {
        f2b.c("PrivacySyncCloudInterceptor", "request url: " + str);
        String strTrim = str.trim();
        if (TextUtils.isEmpty(strTrim)) {
            return false;
        }
        String strB = oi.b.b();
        for (String str2 : c) {
            if (TextUtils.equals(strB + str2, strTrim)) {
                return true;
            }
        }
        for (String str3 : d) {
            if (strTrim.startsWith(strB + str3)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(String str) {
        f2b.c("PrivacySyncCloudInterceptor", "isInWhiteUrlList url: " + str);
        String strTrim = str.trim();
        if (TextUtils.isEmpty(strTrim)) {
            return false;
        }
        String strB = oi.b.b();
        for (String str2 : a) {
            if (TextUtils.equals(strB + str2, strTrim)) {
                return true;
            }
        }
        for (String str3 : b) {
            if (strTrim.startsWith(strB + str3)) {
                return true;
            }
        }
        return false;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (!xye.f() || zoh.INSTANCE.b(jf8.a())) {
            if (!a(String.valueOf(request.url().url()))) {
                return chain.proceed(chain.request());
            }
            f2b.o("PrivacySyncCloudInterceptor", "url intercept");
            return new Response.Builder().code(99999).request(chain.request()).protocol(Protocol.HTTP_2).body(ResponseBody.create(request.body().getContentType(), "99999")).message("404").build();
        }
        List<String> listA = sye.a();
        f2b.o("PrivacySyncCloudInterceptor", "sync state is close size=" + listA.size());
        String strValueOf = String.valueOf(request.url().url());
        if (TextUtils.isEmpty(strValueOf)) {
            return chain.proceed(chain.request());
        }
        Iterator<String> it = listA.iterator();
        while (it.hasNext()) {
            if (strValueOf.endsWith(it.next()) || b(strValueOf)) {
                f2b.o("PrivacySyncCloudInterceptor", "url intercept");
                return new Response.Builder().code(10000).request(chain.request()).message("404").protocol(Protocol.HTTP_2).body(ResponseBody.create(request.body().getContentType(), "99999")).build();
            }
        }
        return chain.proceed(chain.request());
    }
}
