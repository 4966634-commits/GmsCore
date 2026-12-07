package com.heytap.nearx.cloudconfig.device;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.b2b;
import com.oplus.aiunit.vision.qim;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000 \u001b2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/nearx/cloudconfig/device/DeviceInfo;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", ExifInterface.LONGITUDE_EAST, "()Ljava/lang/String;", "D", "", "H", "()Z", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "G", "()I", "versionCode", "b", "Ljava/lang/String;", "OBRAND_ROM_VERSION", "c", UserInfo.SEX_FEMALE, "romVersion", "d", "Landroid/content/Context;", "Z", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class DeviceInfo {
    public static final int D = 0;
    public static final int I = 0;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy versionCode;

    /* renamed from: b, reason: from kotlin metadata */
    public final String OBRAND_ROM_VERSION;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy romVersion;

    /* renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: Z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final byte[] e = {67, 111, 108, 111, 114, 79, 83};
    public static final String f = "unknown";
    public static final String g = "0";
    public static final int h = 15;
    public static final String i = ".mcs";
    public static final String j = ".ini";
    public static final String k = "mcs_msg.ini";
    public static final String l = "clientId";
    public static final String m = DeviceInfo.class.getSimpleName();
    public static final String n = "cm";
    public static final String o = "cu";

    @NotNull
    public static final String p = "ct";

    @NotNull
    public static final String q = CmcdConfiguration.KEY_OBJECT_TYPE;

    @NotNull
    public static final String r = "bgp";

    @NotNull
    public static final String s = "wifi";
    public static final String t = "none";

    @NotNull
    public static final String u = "unknown";

    @NotNull
    public static final String v = "wifi";

    @NotNull
    public static final String w = "mobile";
    public static String x = "none";
    public static String y = "none";
    public static final int z = -1;
    public static final int A = ErrorInfo.ENV_ERROR_NO_HOST;
    public static final int B = ErrorInfo.ENV_ERROR_NO_HOST;
    public static final int C = -1;
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 3;
    public static final int H = 4;
    public static final int J = 1;
    public static final int K = 2;
    public static final int L = 3;
    public static final int M = 4;
    public static final int N = 5;
    public static final int O = 6;
    public static final int P = 7;
    public static final int Q = 8;
    public static final int R = 9;
    public static final int S = 10;
    public static final int T = 11;
    public static final int U = 12;
    public static final int V = 13;
    public static final int W = 14;
    public static final int X = 15;
    public static final int Y = 20;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b.\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u000eR\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013R\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u0013R\u0014\u0010\u001f\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u0013R\u0014\u0010 \u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u0013R\u0014\u0010!\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\u0013R\u0014\u0010\"\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010\u0013R\u0014\u0010#\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010\u0013R\u0014\u0010$\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010\u0013R\u0014\u0010%\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010\u0013R\u0014\u0010&\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010\u0013R\u0014\u0010'\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010\u0013R\u0014\u0010(\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010\u0013R\u0014\u0010)\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010\u0013R\u0014\u0010*\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010\u0013R\u0014\u0010+\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010\u0013R\u0014\u0010,\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010\u0013R\u0014\u0010-\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010\u0013R\u0014\u0010.\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010\u0013R\u0014\u0010/\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010\u0013R\u0014\u00100\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010\u0013R\u0014\u00101\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u0010\u0013R\u0014\u00102\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u0010\u0013R\u001c\u00104\u001a\n 3*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u000eR\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010\u000eR\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u000e¨\u00067"}, d2 = {"Lcom/heytap/nearx/cloudconfig/device/DeviceInfo$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)Ljava/lang/String;", "", "networkType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "CARRIER_CHINA_MOBILE", "Ljava/lang/String;", "CARRIER_CHINA_UNION", "CARRIER_NONE", "EXTRAS_KEY_CLIENT_ID", "EXTRAS_KEY_CLIENT_ID_LEN", "I", "EXTRAS_KEY_UNKNOWN", "EXTRAS_KEY_ZERO", "MCS_CONTROL_PULL_MSG_INFO_FILE_NAME", "MCS_FILE_SUFFIX_NAME", "MCS_HIDDEN_SD_CARD_FOLDER", "NETWORK_CLASS_2_G", "NETWORK_CLASS_3_G", "NETWORK_CLASS_4_G", "NETWORK_CLASS_5_G", "NETWORK_CLASS_UNAVAILABLE", "NETWORK_CLASS_UNKNOWN", "NETWORK_CLASS_WIFI", "NETWORK_TYPE_1xRTT", "NETWORK_TYPE_CDMA", "NETWORK_TYPE_EDGE", "NETWORK_TYPE_EHRPD", "NETWORK_TYPE_EVDO_0", "NETWORK_TYPE_EVDO_A", "NETWORK_TYPE_EVDO_B", "NETWORK_TYPE_GPRS", "NETWORK_TYPE_HSDPA", "NETWORK_TYPE_HSPA", "NETWORK_TYPE_HSPAP", "NETWORK_TYPE_HSUPA", "NETWORK_TYPE_IDEN", "NETWORK_TYPE_LTE", "NETWORK_TYPE_NR", "NETWORK_TYPE_UMTS", "NETWORK_TYPE_UNAVAILABLE", "NETWORK_TYPE_UNKNOWN", "NETWORK_TYPE_WIFI", "kotlin.jvm.PlatformType", "TAG", "sCarrierStatus", "sLastCarrierStatus", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.nearx.cloudconfig.device.DeviceInfo$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final int a(int networkType) {
            return networkType == DeviceInfo.z ? DeviceInfo.C : networkType == DeviceInfo.A ? DeviceInfo.B : (networkType == DeviceInfo.J || networkType == DeviceInfo.K || networkType == DeviceInfo.M || networkType == DeviceInfo.P || networkType == DeviceInfo.T) ? DeviceInfo.E : (networkType == DeviceInfo.L || networkType == DeviceInfo.N || networkType == DeviceInfo.O || networkType == DeviceInfo.Q || networkType == DeviceInfo.R || networkType == DeviceInfo.S || networkType == DeviceInfo.U || networkType == DeviceInfo.W || networkType == DeviceInfo.X) ? DeviceInfo.F : networkType == DeviceInfo.V ? DeviceInfo.G : networkType == DeviceInfo.Y ? DeviceInfo.H : DeviceInfo.D;
        }

        @SuppressLint({"MissingPermission"})
        @NotNull
        public final String b(@NotNull Context context) {
            Object systemService;
            Intrinsics.checkParameterIsNotNull(context, "context");
            int subtype = DeviceInfo.I;
            try {
                systemService = context.getSystemService("connectivity");
            } catch (Throwable th) {
                b2b b2bVar = b2b.b;
                String TAG = DeviceInfo.m;
                Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                String message = th.getMessage();
                if (message == null) {
                    message = "getNetworkTypeError";
                }
                b2bVar.h(TAG, message, th, new Object[0]);
            }
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type == 1) {
                    subtype = DeviceInfo.A;
                } else if (type == 0) {
                    subtype = activeNetworkInfo.getSubtype();
                }
            } else {
                subtype = DeviceInfo.z;
            }
            int iA = a(subtype);
            return iA == DeviceInfo.B ? "WIFI" : iA == DeviceInfo.E ? "2G" : iA == DeviceInfo.F ? "3G" : iA == DeviceInfo.G ? EventRuleEntity.ACCEPT_NET_4G : iA == DeviceInfo.H ? EventRuleEntity.ACCEPT_NET_5G : "UNKNOWN";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DeviceInfo(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.context = context;
        this.versionCode = LazyKt.lazy(new Function0<Integer>() { // from class: com.heytap.nearx.cloudconfig.device.DeviceInfo$versionCode$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                try {
                    return this.this$0.context.getPackageManager().getPackageInfo(this.this$0.context.getPackageName(), 0).versionCode;
                } catch (Throwable th) {
                    b2b b2bVar = b2b.b;
                    String TAG = DeviceInfo.m;
                    Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                    String message = th.getMessage();
                    if (message == null) {
                        message = "getVersionCodeError";
                    }
                    b2bVar.h(TAG, message, th, new Object[0]);
                    return 0;
                }
            }
        });
        this.OBRAND_ROM_VERSION = HeaderInfoHelper.RO_BUILD_ID;
        this.romVersion = LazyKt.lazy(new Function0<String>() { // from class: com.heytap.nearx.cloudconfig.device.DeviceInfo$romVersion$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return qim.b.b(this.this$0.OBRAND_ROM_VERSION, "");
            }
        });
    }

    @NotNull
    public final String D() {
        try {
            CharSequence applicationLabel = this.context.getPackageManager().getApplicationLabel(this.context.getApplicationInfo());
            if (applicationLabel != null) {
                return (String) applicationLabel;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th) {
            b2b b2bVar = b2b.b;
            String TAG = m;
            Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
            String message = th.getMessage();
            if (message == null) {
                message = "getPackageNameError";
            }
            b2bVar.h(TAG, message, th, new Object[0]);
            return "0";
        }
    }

    @NotNull
    public final String E() {
        String str = "0";
        try {
            Context context = this.context;
            if (context == null) {
                b2b b2bVar = b2b.b;
                String TAG = m;
                Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                b2b.e(b2bVar, TAG, "context = null 没有成功获取基本信息 !!!", null, new Object[0], 4, null);
                return "0";
            }
            String packageName = context.getPackageName();
            Intrinsics.checkExpressionValueIsNotNull(packageName, "context.packageName");
            try {
                b2b b2bVar2 = b2b.b;
                String TAG2 = m;
                Intrinsics.checkExpressionValueIsNotNull(TAG2, "TAG");
                b2b.i(b2bVar2, TAG2, "------ packageName : " + packageName, null, new Object[0], 4, null);
                return packageName;
            } catch (Throwable th) {
                th = th;
                str = packageName;
                b2b b2bVar3 = b2b.b;
                String TAG3 = m;
                Intrinsics.checkExpressionValueIsNotNull(TAG3, "TAG");
                String message = th.getMessage();
                if (message == null) {
                    message = "getPackageNameError";
                }
                b2bVar3.h(TAG3, message, th, new Object[0]);
                return str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @NotNull
    public final String F() {
        return (String) this.romVersion.getValue();
    }

    public final int G() {
        return ((Number) this.versionCode.getValue()).intValue();
    }

    @SuppressLint({"MissingPermission"})
    public final boolean H() {
        Object systemService;
        try {
            systemService = this.context.getSystemService("connectivity");
        } catch (Exception e2) {
            b2b b2bVar = b2b.b;
            String TAG = m;
            Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
            String message = e2.getMessage();
            if (message == null) {
                message = "isConnectNetError";
            }
            b2bVar.h(TAG, message, e2, new Object[0]);
        }
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.isAvailable() || activeNetworkInfo.isConnected();
        }
        return false;
    }
}
