package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010$R,\u0010*\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020#0'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010)¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/s1;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "key", "d", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "pkgName", "e", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Ljava/lang/String;)Z", "", "g", "(Landroid/content/Context;Ljava/lang/String;)I", "f", "(Landroid/content/Context;)I", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;)Z", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "(Landroid/content/Context;)Ljava/lang/String;", "I", "appVersion", "Ljava/lang/Boolean;", "metaDownloadEnable", "Ljava/lang/String;", "metaDownloadGroup", "Ljava/lang/Integer;", "coreSdkVersion", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "packageMetaData", "Ljava/util/concurrent/ConcurrentMap;", "Lkotlin/Pair;", "", "Ljava/util/concurrent/ConcurrentMap;", "cacheMetaDataMap", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUtil.kt\ncom/oplus/aiunit/core/utils/AIUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1#2:215\n*E\n"})
/* loaded from: classes7.dex */
public final class s1 {

    /* renamed from: b, reason: from kotlin metadata */
    public static int appVersion;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static Boolean metaDownloadEnable;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static String metaDownloadGroup;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public static Integer coreSdkVersion;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public static Bundle packageMetaData;

    @NotNull
    public static final s1 a = new s1();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentMap<String, Pair<Long, Bundle>> cacheMetaDataMap = new ConcurrentHashMap();

    @JvmStatic
    public static final int a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num = coreSdkVersion;
        if (num != null) {
            return num.intValue();
        }
        Integer intOrNull = StringsKt.toIntOrNull(d(context, "protocol_version_codes"));
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        coreSdkVersion = Integer.valueOf(iIntValue);
        return iIntValue;
    }

    @JvmStatic
    public static final boolean b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = metaDownloadEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(d(context, "aiunit_download_enable"));
        boolean zBooleanValue = booleanStrictOrNull != null ? booleanStrictOrNull.booleanValue() : false;
        metaDownloadEnable = Boolean.valueOf(zBooleanValue);
        return zBooleanValue;
    }

    @JvmStatic
    @NotNull
    public static final String c(@NotNull Context context) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = metaDownloadGroup;
        if (str != null) {
            return str;
        }
        String strD = d(context, "aiunit_download_group");
        metaDownloadGroup = strD;
        return strD;
    }

    @JvmStatic
    @NotNull
    public static final String d(@NotNull Context context, @NotNull String key) throws PackageManager.NameNotFoundException {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = packageMetaData;
        if (bundle != null) {
            obj = bundle.get(key);
        } else {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle2 = applicationInfo.metaData;
            if (bundle2 == null) {
                return "";
            }
            packageMetaData = bundle2;
            obj = bundle2.get(key);
        }
        return String.valueOf(obj);
    }

    @JvmStatic
    @NotNull
    public static final String e(@NotNull Context context, @NotNull String pkgName, @NotNull String key) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentMap<String, Pair<Long, Bundle>> concurrentMap = cacheMetaDataMap;
        Pair<Long, Bundle> pair = concurrentMap.get(pkgName);
        if (pair != null) {
            if (jCurrentTimeMillis - pair.getFirst().longValue() >= 300000) {
                pair = null;
            }
            if (pair != null) {
                return String.valueOf(pair.getSecond().get(key));
            }
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(pkgName, 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                concurrentMap.put(pkgName, new Pair<>(Long.valueOf(jCurrentTimeMillis), bundle));
                return String.valueOf(bundle.get(key));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return "";
    }

    @JvmStatic
    public static final int f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = appVersion;
        if (i > 0) {
            return i;
        }
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        int iG = g(context, packageName);
        appVersion = iG;
        return iG;
    }

    @JvmStatic
    public static final int g(@NotNull Context context, @NotNull String pkgName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            return packageManager.getPackageInfo(pkgName, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    @JvmStatic
    @SuppressLint({"MissingPermission"})
    public static final boolean h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            o1.c("AIUtil", "isInternetValidated check err. " + th);
            return false;
        }
    }

    @JvmStatic
    public static final boolean i(@NotNull Context context, @NotNull String pkgName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return Boolean.parseBoolean(e(context, pkgName, "supportAIUnitAndOcrService"));
    }
}
