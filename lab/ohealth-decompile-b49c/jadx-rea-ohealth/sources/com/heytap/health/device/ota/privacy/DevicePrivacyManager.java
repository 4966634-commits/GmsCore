package com.heytap.health.device.ota.privacy;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.device.ota.bean.OTASpBean;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import oi.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0015R0\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001cj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/health/device/ota/privacy/DevicePrivacyManager;", "", "<init>", "()V", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "deviceInfo", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", "", "language", "f", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/heytap/health/device/ota/bean/OTAVersion;Ljava/lang/String;)Ljava/lang/String;", IDeviceEvent.FLAG_MAC, "otaVersionFull", "", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function1;", "", "onResult", "d", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/heytap/health/device/ota/bean/OTAVersion;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "deviceMac", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/lang/String;", "c", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "b", "Ljava/util/HashMap;", "mContentMap", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DevicePrivacyManager {

    @NotNull
    public static final DevicePrivacyManager a = new DevicePrivacyManager();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<String, String> mContentMap = new HashMap<>();

    @JvmStatic
    public static final void d(@NotNull DMProto$ConnectDeviceInfo deviceInfo, @NotNull OTAVersion otaVersion, @NotNull String language, @NotNull Function1<? super Boolean, Unit> onResult) {
        String strH;
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(otaVersion, "otaVersion");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        String str = otaVersion.otaVersion;
        if (str == null || (strH = a.h(str)) == null) {
            strH = "";
        }
        if (strH.length() <= 0 || !OTASpBean.newItem(deviceInfo.getDeviceBtMac()).isPrivacyAgreedForVersion(strH)) {
            a.c(deviceInfo, otaVersion, language, onResult);
        } else {
            f2b.o("DevPrivacy", "checkNeedPrivacyPrompt already agreed");
            onResult.invoke(Boolean.FALSE);
        }
    }

    @JvmStatic
    @NotNull
    public static final String f(@NotNull DMProto$ConnectDeviceInfo deviceInfo, @NotNull OTAVersion otaVersion, @NotNull String language) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(otaVersion, "otaVersion");
        Intrinsics.checkNotNullParameter(language, "language");
        StringBuilder sb = new StringBuilder(b.C0645b.d());
        sb.append("&deviceType=");
        sb.append(String.valueOf(deviceInfo.getDeviceType()));
        sb.append("&model=");
        sb.append(deviceInfo.getDeviceModel());
        sb.append("&firmwareVersion=");
        DevicePrivacyManager devicePrivacyManager = a;
        String otaVersion2 = otaVersion.otaVersion;
        Intrinsics.checkNotNullExpressionValue(otaVersion2, "otaVersion");
        sb.append(devicePrivacyManager.h(otaVersion2));
        sb.append("&systemVersion=");
        String osVersion = deviceInfo.getOsVersion();
        if (osVersion == null) {
            osVersion = "";
        }
        sb.append(osVersion);
        sb.append("&langCode=");
        sb.append(language);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final void g(@NotNull String mac, @Nullable String otaVersionFull) {
        String strH;
        Intrinsics.checkNotNullParameter(mac, "mac");
        if (otaVersionFull == null || (strH = a.h(otaVersionFull)) == null) {
            strH = "";
        }
        if (strH.length() != 0) {
            OTASpBean.newItem(mac).markPrivacyAgreed(strH);
            return;
        }
        f2b.v("DevPrivacy", "markPrivacyAgreed skip, invalid version: " + otaVersionFull);
    }

    public final void c(DMProto$ConnectDeviceInfo deviceInfo, OTAVersion otaVersion, String language, Function1<? super Boolean, Unit> onResult) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("DevPrivacy")), null, null, new DevicePrivacyManager$checkDevicePrivacyStatus$1(deviceInfo, language, otaVersion, onResult, null), 3, null);
    }

    @NotNull
    public final String e(@NotNull String deviceMac, @NotNull String otaVersion) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(otaVersion, "otaVersion");
        String str = mContentMap.get(deviceMac + "-" + otaVersion);
        return str == null ? "" : str;
    }

    public final String h(String str) {
        if (StringsKt.isBlank(str)) {
            return "";
        }
        Matcher matcher = Pattern.compile(".*(\\w)\\.(\\d+)_.*").matcher(str);
        if (!matcher.find()) {
            return "";
        }
        String strReplaceAll = matcher.replaceAll("$1$2");
        Intrinsics.checkNotNull(strReplaceAll);
        return strReplaceAll;
    }
}
