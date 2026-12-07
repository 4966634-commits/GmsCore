package com.oplus.nearx.track.internal.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.autofill.HintConstants;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.oplus.aiunit.vision.StdId;
import com.oplus.aiunit.vision.iz3;
import com.oplus.aiunit.vision.krg;
import com.oplus.aiunit.vision.nim;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000e\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u000fJ\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010\u0005\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010#\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0017\u0010'\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u000fR\u0017\u0010*\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010\u000fR\u0017\u0010,\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b+\u0010\u000fR\u0017\u0010/\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b.\u0010\u0015R\u0017\u00101\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010-\u001a\u0004\b0\u0010\u0015R\u0017\u00103\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b2\u0010\u000fR\u0017\u00105\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b!\u0010\u000fR\u0017\u00107\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b6\u0010\u000fR\u0017\u00109\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b8\u0010\u000fR\u0016\u0010<\u001a\u0004\u0018\u00010:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010;R\u0017\u0010>\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b=\u0010\u0015R\u0017\u0010@\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b?\u0010\u000fR\u0017\u0010B\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bA\u0010%\u001a\u0004\b$\u0010\u000fR\u0019\u0010D\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\bC\u0010\u000fR\u001b\u0010E\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001c\u001a\u0004\b(\u0010\u000fR\u001b\u0010F\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u001c\u001a\u0004\b4\u0010\u000fR\u0013\u0010G\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\bA\u0010\u000f¨\u0006H"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/PhoneMsgUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "k", "(Landroid/content/Context;)Ljava/lang/String;", "v", "simOperator", "", "o", "(Ljava/lang/String;)I", "q", "()Ljava/lang/String;", "w", "n", "(Landroid/content/Context;)I", "f", "b", "()I", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "", "z", "()Z", "Lkotlin/Lazy;", "g", "()Landroid/content/Context;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "c", "Ljava/util/regex/Pattern;", "MTK_PATTERN", "d", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "model", "e", "getBoard", "board", "getHardware", "hardware", "I", "r", "platForm", "getAndroidSDKVersion", "androidSDKVersion", "u", "romVersion", "j", "androidVersion", "t", "regionMark", CmcdData.STREAMING_FORMAT_SS, "regionCode", "Landroid/content/pm/PackageInfo;", "Landroid/content/pm/PackageInfo;", "packageInfo", "x", "versionCode", "y", "versionName", TtmlNode.TAG_P, "appName", "getLocalId", "localId", "appUuid", "multiDeviceSn", "osVersion", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
@SuppressLint({"DefaultLocale"})
/* loaded from: classes12.dex */
public final class PhoneMsgUtil {
    public static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PhoneMsgUtil.class), "context", "getContext()Landroid/content/Context;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PhoneMsgUtil.class), "appUuid", "getAppUuid()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PhoneMsgUtil.class), "multiDeviceSn", "getMultiDeviceSn()Ljava/lang/String;"))};

    /* renamed from: b, reason: from kotlin metadata */
    public static final Lazy context;

    /* renamed from: c, reason: from kotlin metadata */
    public static final Pattern MTK_PATTERN;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final String model;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final String board;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final String hardware;

    /* renamed from: g, reason: from kotlin metadata */
    public static final int platForm;

    /* renamed from: h, reason: from kotlin metadata */
    public static final int androidSDKVersion;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final String romVersion;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final String androidVersion;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final String regionMark;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final String regionCode;

    /* renamed from: m, reason: from kotlin metadata */
    public static final PackageInfo packageInfo;

    /* renamed from: n, reason: from kotlin metadata */
    public static final int versionCode;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final String versionName;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final String appName;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public static final String localId;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final Lazy appUuid;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Lazy multiDeviceSn;
    public static final PhoneMsgUtil t;

    static {
        String upperCase;
        String upperCase2;
        PackageInfo packageInfo2;
        ApplicationInfo applicationInfo;
        String str;
        int i = 1;
        PhoneMsgUtil phoneMsgUtil = new PhoneMsgUtil();
        t = phoneMsgUtil;
        context = LazyKt.lazy(new Function0<Context>() { // from class: com.oplus.nearx.track.internal.utils.PhoneMsgUtil$context$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Context invoke() {
                return pf8.m.c();
            }
        });
        Pattern patternCompile = Pattern.compile("^[MT]{2}[a-zA-Z0-9]{0,10}$");
        MTK_PATTERN = patternCompile;
        String str2 = Build.MODEL;
        Intrinsics.checkExpressionValueIsNotNull(str2, "Build.MODEL");
        String upperCase3 = "0";
        if (str2.length() > 0) {
            Intrinsics.checkExpressionValueIsNotNull(str2, "Build.MODEL");
            if (str2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            upperCase = str2.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
        } else {
            Logger.r(upn.b(), "PhoneMsgUtil", "No MODEL.", null, null, 12, null);
            upperCase = "0";
        }
        model = upperCase;
        String str3 = Build.BOARD;
        Intrinsics.checkExpressionValueIsNotNull(str3, "Build.BOARD");
        String str4 = "";
        if (str3.length() > 0) {
            Intrinsics.checkExpressionValueIsNotNull(str3, "Build.BOARD");
            if (str3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            upperCase2 = str3.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase2, "(this as java.lang.String).toUpperCase()");
        } else {
            Logger.r(upn.b(), "PhoneMsgUtil", "No BOARD.", null, null, 12, null);
            upperCase2 = "";
        }
        board = upperCase2;
        String str5 = Build.HARDWARE;
        Intrinsics.checkExpressionValueIsNotNull(str5, "Build.HARDWARE");
        if (str5.length() > 0) {
            Intrinsics.checkExpressionValueIsNotNull(str5, "Build.HARDWARE");
            if (str5 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            upperCase3 = str5.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase3, "(this as java.lang.String).toUpperCase()");
        } else {
            Logger.r(upn.b(), "PhoneMsgUtil", "No HARDWARE INFO.", null, null, 12, null);
        }
        hardware = upperCase3;
        if (Intrinsics.areEqual("QCOM", upperCase3)) {
            i = 2;
        } else if (!patternCompile.matcher(upperCase3).find()) {
            i = 0;
        }
        platForm = i;
        androidSDKVersion = Build.VERSION.SDK_INT;
        romVersion = nim.b.c(HeaderInfoHelper.RO_BUILD_ID, "");
        String str6 = Build.VERSION.RELEASE;
        Intrinsics.checkExpressionValueIsNotNull(str6, "Build.VERSION.RELEASE");
        androidVersion = str6;
        krg krgVar = krg.b;
        regionMark = krgVar.b();
        regionCode = krgVar.a();
        CharSequence charSequenceLoadLabel = null;
        try {
            packageInfo2 = phoneMsgUtil.g().getPackageManager().getPackageInfo(phoneMsgUtil.g().getPackageName(), 0);
        } catch (Exception e) {
            Logger.d(upn.b(), "PhoneMsgUtil", upn.c(e), null, null, 12, null);
            packageInfo2 = null;
        }
        packageInfo = packageInfo2;
        versionCode = packageInfo2 != null ? (int) packageInfo2.getLongVersionCode() : 0;
        if (packageInfo2 != null && (str = packageInfo2.versionName) != null) {
            str4 = str;
        }
        versionName = str4;
        if (packageInfo2 != null && (applicationInfo = packageInfo2.applicationInfo) != null) {
            charSequenceLoadLabel = applicationInfo.loadLabel(phoneMsgUtil.g().getPackageManager());
        }
        appName = String.valueOf(charSequenceLoadLabel);
        localId = pf8.m.a().a();
        appUuid = LazyKt.lazy(new Function0<String>() { // from class: com.oplus.nearx.track.internal.utils.PhoneMsgUtil$appUuid$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String string = SharePreferenceHelper.h().getString("app_uuid", null);
                if (string != null) {
                    return string;
                }
                KProperty[] kPropertyArr = PhoneMsgUtil.a;
                String string2 = UUID.randomUUID().toString();
                SharePreferenceHelper.h().c("app_uuid", string2);
                Intrinsics.checkExpressionValueIsNotNull(string2, "run {\n            UUID.r…)\n            }\n        }");
                return string2;
            }
        });
        multiDeviceSn = LazyKt.lazy(new Function0<String>() { // from class: com.oplus.nearx.track.internal.utils.PhoneMsgUtil$multiDeviceSn$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                try {
                    Object systemService = PhoneMsgUtil.t.g().getSystemService("user");
                    if (!(systemService instanceof UserManager)) {
                        systemService = null;
                    }
                    UserManager userManager = (UserManager) systemService;
                    if (userManager != null) {
                        String strValueOf = String.valueOf(userManager.getSerialNumberForUser(Process.myUserHandle()));
                        if (strValueOf != null) {
                            return strValueOf;
                        }
                    }
                    return "";
                } catch (Exception e2) {
                    Logger.d(upn.b(), "PhoneMsgUtil", upn.c(e2), null, null, 12, null);
                    return "";
                }
            }
        });
    }

    public final int b() {
        String str = localId;
        return (str == null || str.length() == 0 || !Intrinsics.areEqual(str, f())) ? 1 : 0;
    }

    @NotNull
    public final String c() {
        return androidVersion;
    }

    @NotNull
    public final String d() {
        return appName;
    }

    @NotNull
    public final String e() {
        Lazy lazy = appUuid;
        KProperty kProperty = a[1];
        return (String) lazy.getValue();
    }

    @NotNull
    public final String f() {
        return pf8.m.a().getClientId();
    }

    public final Context g() {
        Lazy lazy = context;
        KProperty kProperty = a[0];
        return (Context) lazy.getValue();
    }

    @Nullable
    public final String h() {
        StdId stdIdB;
        String duid;
        pf8 pf8Var = pf8.m;
        return (pf8Var.a().b() == null || (stdIdB = pf8Var.a().b()) == null || (duid = stdIdB.getDuid()) == null) ? "" : duid;
    }

    @NotNull
    public final String i() {
        return model;
    }

    @NotNull
    public final String j() {
        Lazy lazy = multiDeviceSn;
        KProperty kProperty = a[2];
        return (String) lazy.getValue();
    }

    public final String k(Context context2) {
        TelephonyManager telephonyManager;
        try {
            if (context2.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0 && (telephonyManager = (TelephonyManager) context2.getSystemService(HintConstants.AUTOFILL_HINT_PHONE)) != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (networkOperatorName != null) {
                    return networkOperatorName;
                }
            }
            return "";
        } catch (Exception e) {
            Logger.d(upn.b(), "PhoneMsgUtil", upn.c(e), null, null, 12, null);
            return "";
        }
    }

    @Nullable
    public final String l() {
        StdId stdIdB;
        String ouid;
        pf8 pf8Var = pf8.m;
        return (pf8Var.a().b() == null || (stdIdB = pf8Var.a().b()) == null || (ouid = stdIdB.getOuid()) == null) ? "" : ouid;
    }

    @NotNull
    public final String m() {
        try {
            if (g().getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", g().getPackageName()) == 0) {
                Object systemService = g().getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
                if (!(systemService instanceof TelephonyManager)) {
                    systemService = null;
                }
                TelephonyManager telephonyManager = (TelephonyManager) systemService;
                if (telephonyManager != null) {
                    String networkOperator = telephonyManager.getNetworkOperator();
                    if (networkOperator != null) {
                        return networkOperator;
                    }
                }
            }
            return "";
        } catch (Throwable th) {
            Logger.d(upn.b(), "PhoneMsgUtil", "operation obtain error=[" + upn.c(th) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            return "";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n(@NotNull Context context2) {
        int i;
        Intrinsics.checkParameterIsNotNull(context2, "context");
        String strK = k(context2);
        Logger.b(upn.b(), "PhoneMsgUtil", "getOperatorId operator=" + strK, null, null, 12, null);
        if (strK == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = strK.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        switch (lowerCase.hashCode()) {
            case -1361311723:
                if (!lowerCase.equals("chn-ct")) {
                    i = 99;
                    break;
                } else {
                    i = 2;
                    break;
                }
            case -42227884:
                if (lowerCase.equals("china net")) {
                }
                break;
            case 3057226:
                if (lowerCase.equals("cmcc")) {
                    i = 0;
                    break;
                }
                break;
            case 278980793:
                if (lowerCase.equals("chinamobile")) {
                }
                break;
            case 394699659:
                if (lowerCase.equals("china mobile")) {
                }
                break;
            case 507293352:
                if (lowerCase.equals("chinaunicom")) {
                    i = 1;
                    break;
                }
                break;
            case 618558396:
                if (lowerCase.equals("中国电信")) {
                }
                break;
            case 618596989:
                if (lowerCase.equals("中国移动")) {
                }
                break;
            case 618663094:
                if (lowerCase.equals("中国联通")) {
                }
                break;
            case 623012218:
                if (lowerCase.equals("china unicom")) {
                }
                break;
            case 1661280486:
                if (lowerCase.equals("chinanet")) {
                }
                break;
        }
        return i == 99 ? o(v(context2)) : i;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final int o(String simOperator) {
        Logger.b(upn.b(), "PhoneMsgUtil", "getOperatorIdBySim operator=" + simOperator, null, null, 12, null);
        int iHashCode = simOperator.hashCode();
        if (iHashCode == 49679502) {
            return simOperator.equals("46011") ? 2 : 99;
        }
        switch (iHashCode) {
            case 49679470:
                return simOperator.equals("46000") ? 0 : 99;
            case 49679471:
                return simOperator.equals("46001") ? 1 : 99;
            case 49679472:
                return simOperator.equals("46002") ? 0 : 99;
            case 49679473:
                return simOperator.equals("46003") ? 2 : 99;
            case 49679474:
                return simOperator.equals("46004") ? 0 : 99;
            case 49679475:
                return simOperator.equals("46005") ? 2 : 99;
            case 49679476:
                return simOperator.equals("46006") ? 1 : 99;
            case 49679477:
                return simOperator.equals("46007") ? 0 : 99;
            case 49679478:
                return simOperator.equals("46008") ? 0 : 99;
            case 49679479:
                return simOperator.equals("46009") ? 1 : 99;
            default:
                return 99;
        }
    }

    @Nullable
    public final String p() {
        nim nimVar = nim.b;
        iz3 iz3Var = iz3.p;
        String strB = nimVar.b(iz3Var.l());
        if (strB == null || StringsKt.isBlank(strB)) {
            strB = nimVar.b(iz3Var.k());
        }
        if (strB == null) {
            return null;
        }
        if (!TextUtils.isEmpty(strB) && !StringsKt.equals("0", strB, true)) {
            return strB;
        }
        String str = Build.VERSION.RELEASE;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.VERSION.RELEASE");
        if (str.length() <= 0) {
            Logger.r(upn.b(), "PhoneMsgUtil", "No OS VERSION.", null, null, 12, null);
            return "0";
        }
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.VERSION.RELEASE");
        if (str == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase = str.toUpperCase();
        Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
        return upperCase;
    }

    @NotNull
    public final String q() {
        int iB = BrandUtils.e.b();
        if (iB == 1) {
            return iz3.p.a();
        }
        if (iB == 2) {
            return iz3.p.c();
        }
        if (iB == 3) {
            return iz3.p.b();
        }
        String str = Build.BRAND;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.BRAND");
        return str;
    }

    public final int r() {
        return platForm;
    }

    @NotNull
    public final String s() {
        return regionCode;
    }

    @NotNull
    public final String t() {
        return regionMark;
    }

    @NotNull
    public final String u() {
        return romVersion;
    }

    public final String v(Context context2) {
        TelephonyManager telephonyManager;
        try {
            if (context2.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0 && (telephonyManager = (TelephonyManager) context2.getSystemService(HintConstants.AUTOFILL_HINT_PHONE)) != null) {
                String simOperator = telephonyManager.getSimOperator();
                if (simOperator != null) {
                    return simOperator;
                }
            }
            return "";
        } catch (Exception e) {
            Logger.d(upn.b(), "PhoneMsgUtil", upn.c(e), null, null, 12, null);
            return "";
        }
    }

    @NotNull
    public final String w() {
        int iB = BrandUtils.e.b();
        return iB != 1 ? iB != 2 ? iB != 3 ? Vo2MaxRecord.MeasurementMethod.OTHER : "op" : "rm" : "o";
    }

    public final int x() {
        return versionCode;
    }

    @NotNull
    public final String y() {
        return versionName;
    }

    public final boolean z() {
        try {
            Result.Companion companion = Result.INSTANCE;
            Class<?> cls = Class.forName("com.oplus.os.OplusBuild");
            Object obj = cls.getField("OplusOS_11_3").get(null);
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            int iIntValue = ((Integer) obj).intValue();
            Object objInvoke = cls.getMethod("getOplusOSVERSION", null).invoke(null, null);
            if (objInvoke == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            if (((Integer) objInvoke).intValue() >= iIntValue) {
                return true;
            }
            Result.m4889constructorimpl(Unit.INSTANCE);
            return false;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }
}
