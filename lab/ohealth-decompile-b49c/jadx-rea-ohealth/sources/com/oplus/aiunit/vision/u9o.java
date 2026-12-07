package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010!R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010!R\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010!R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010!R\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010!R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010!R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010!¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/u9o;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "pkgName", "key", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "g", "(Landroid/content/Context;Ljava/lang/String;)Z", "", "d", "(Landroid/content/Context;Ljava/lang/String;)I", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Landroid/content/Intent;", "b", "(Landroid/content/Context;)Ljava/lang/String;", "f", "(Landroid/content/Context;)Z", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", CmcdData.STREAMING_FORMAT_HLS, "intent", "appendAIUnitIntent", "(Landroid/content/Intent;)Landroid/content/Intent;", "appendOcrServiceIntent", "ACTION_OCR_SERVICE_AIUNIT", "Ljava/lang/String;", "ACTION_OCR_SERVICE_COLOROS", "ACTION_OCR_SERVICE_OPLUS", "AIUNIT_PACKAGE_NAME", "OCRSERVICE_PACKAGE_NAME", "OCRSERVICE_SUPPORT_DET", "OCRSERVICE_SUPPORT_META_KEY", "OCRSERVICE_SUPPORT_OCR", "OCR_SERVICE_CLASS_NAME", "TAG", "aiunit.sdk.ocr_sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class u9o {

    @NotNull
    public static final u9o a = new u9o();

    @JvmStatic
    @Nullable
    public static final Intent a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        boolean z = d(context, "com.coloros.ocrservice") != -1;
        boolean zG = g(context, "com.oplus.aiunit");
        if (Build.VERSION.SDK_INT >= 34) {
            if (zG) {
                intent.setAction("oplus.intent.action.AIUNIT_OCR_SERVICE");
                intent.setComponent(new ComponentName("com.oplus.aiunit", "com.coloros.ocrservice.service.OcrService"));
                return intent;
            }
            if (!z) {
                return null;
            }
            intent.setAction(i() ? "oplus.intent.action.OCR_SERVICE" : "coloros.intent.action.OCR_SERVICE");
            intent.setComponent(new ComponentName("com.coloros.ocrservice", "com.coloros.ocrservice.service.OcrService"));
            return intent;
        }
        if (z) {
            intent.setAction(i() ? "oplus.intent.action.OCR_SERVICE" : "coloros.intent.action.OCR_SERVICE");
            intent.setComponent(new ComponentName("com.coloros.ocrservice", "com.coloros.ocrservice.service.OcrService"));
            return intent;
        }
        if (!zG) {
            return null;
        }
        intent.setAction("oplus.intent.action.AIUNIT_OCR_SERVICE");
        intent.setComponent(new ComponentName("com.oplus.aiunit", "com.coloros.ocrservice.service.OcrService"));
        return intent;
    }

    @JvmStatic
    @Nullable
    public static final String b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (d(context, "com.coloros.ocrservice") != -1) {
            return "com.coloros.ocrservice";
        }
        if (g(context, "com.oplus.aiunit")) {
            return "com.oplus.aiunit";
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String c(@NotNull Context context, @NotNull String pkgName, @NotNull String key) throws PackageManager.NameNotFoundException {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(pkgName, 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null && (obj = bundle.get(key)) != null) {
                String string = obj.toString();
                if (string != null) {
                    return string;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return "";
    }

    @JvmStatic
    public static final int d(@NotNull Context context, @NotNull String pkgName) {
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
    public static final boolean e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strB = b(context);
        if (strB == null) {
            return false;
        }
        return Boolean.parseBoolean(c(context, strB, "supportDetObject"));
    }

    @JvmStatic
    public static final boolean f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strB = b(context);
        if (strB == null) {
            return false;
        }
        return Boolean.parseBoolean(c(context, strB, "supportOplusOcr"));
    }

    @JvmStatic
    public static final boolean g(@NotNull Context context, @NotNull String pkgName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return Boolean.parseBoolean(c(context, pkgName, "supportAIUnitAndOcrService"));
    }

    @JvmStatic
    public static final boolean h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return d(context, "com.coloros.ocrservice") != -1 && Boolean.parseBoolean(c(context, "com.coloros.ocrservice", "supportOplusOcr"));
    }

    @JvmStatic
    public static final boolean i() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.oplus.os.OplusBuild");
            Object obj = cls.getField("OplusOS_11_3").get(null);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object objInvoke = cls.getMethod("getOplusOSVERSION", null).invoke(null, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) objInvoke).intValue() >= iIntValue;
        } catch (Exception e) {
            d2b.b("Utils", "Get OsVersion Exception : " + e);
            return false;
        }
    }
}
