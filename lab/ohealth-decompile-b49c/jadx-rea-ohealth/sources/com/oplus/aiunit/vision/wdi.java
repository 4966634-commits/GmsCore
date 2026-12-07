package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watch.watchface.business.mine.sharecode.image.DeviceFrameType;
import com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageRenderState;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012JU\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/wdi;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;", "item", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "shareCode", "", "expireTimeMillis", "previewUrlOverride", "templateId", "Lcom/oplus/aiunit/vision/udi;", "b", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/udi;", "previewPath", "wfName", "d", "(Landroid/content/Context;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/udi;", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "dto", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/watchface/network/bean/ShareCodeDto;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;)Lcom/oplus/aiunit/vision/udi;", "e", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Ljava/lang/String;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageRenderState;", "f", "(Ljava/lang/String;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageRenderState;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareImageModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareImageModelFactory.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageModelFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
/* loaded from: classes2.dex */
public final class wdi {

    @NotNull
    public static final wdi a = new wdi();

    public static /* synthetic */ ShareImageModel c(wdi wdiVar, Context context, WatchFaceHomeCard.Item item, Proto.DeviceInfo deviceInfo, String str, Long l, String str2, String str3, int i, Object obj) {
        if ((i & 32) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        return wdiVar.b(context, item, deviceInfo, str, l, str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ShareImageModel a(@NotNull Context context, @NotNull ShareCodeDto dto, @Nullable Proto.DeviceInfo deviceInfo, @Nullable String previewUrlOverride) {
        Proto.DeviceInfo deviceInfo2;
        String strE;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dto, "dto");
        ShareImageRenderState shareImageRenderState = (dto.getStatus() == 0 && !zbi.b(dto.getExpireTimeMillis()) && zai.a(dto.getShareCode())) ? ShareImageRenderState.READY : ShareImageRenderState.INVALID;
        ShareImageRenderState shareImageRenderState2 = shareImageRenderState;
        Integer wfType = dto.getWfType();
        int iIntValue = wfType != null ? wfType.intValue() : 0;
        String deviceName = dto.getDeviceName();
        if (deviceName == null || (strE = StringsKt.trim((CharSequence) deviceName).toString()) == null) {
            deviceInfo2 = deviceInfo;
            strE = e(context, deviceInfo2);
        } else {
            if (strE.length() <= 0) {
                strE = null;
            }
            if (strE != null) {
                deviceInfo2 = deviceInfo;
            }
        }
        String str = strE;
        String thumbnailUrl = previewUrlOverride == null ? dto.getThumbnailUrl() : previewUrlOverride;
        int i = com.heytap.health.watch.watchface.R$drawable.watch_face_default_bg;
        String shareCode = dto.getShareCode();
        String string3 = shareCode != null ? StringsKt.trim((CharSequence) shareCode).toString() : null;
        Long expireTimeMillis = dto.getExpireTimeMillis();
        DeviceFrameType deviceFrameTypeA = nv5.a(deviceInfo2);
        String dialName = dto.getDialName();
        String str2 = (dialName == null || (string2 = StringsKt.trim((CharSequence) dialName).toString()) == null || string2.length() <= 0) ? null : string2;
        String userName = dto.getUserName();
        String str3 = (userName == null || (string = StringsKt.trim((CharSequence) userName).toString()) == null || string.length() <= 0) ? null : string;
        String templateId = dto.getTemplateId();
        return new ShareImageModel(null, thumbnailUrl, i, string3, expireTimeMillis, deviceFrameTypeA, str, deviceInfo2, shareImageRenderState2, iIntValue, str2, str3, null, null, (templateId == null || StringsKt.isBlank(templateId)) ? null : templateId, 12289, null);
    }

    @NotNull
    public final ShareImageModel b(@NotNull Context context, @NotNull WatchFaceHomeCard.Item item, @Nullable Proto.DeviceInfo deviceInfo, @Nullable String shareCode, @Nullable Long expireTimeMillis, @Nullable String previewUrlOverride, @Nullable String templateId) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        ShareImageRenderState shareImageRenderStateF = f(shareCode);
        String strE = e(context, deviceInfo);
        String thumbnailPic = previewUrlOverride == null ? item.getThumbnailPic() : previewUrlOverride;
        int i = com.heytap.health.watch.watchface.R$drawable.watch_face_default_bg;
        String string3 = shareCode != null ? StringsKt.trim((CharSequence) shareCode).toString() : null;
        DeviceFrameType deviceFrameTypeA = nv5.a(deviceInfo);
        String appName = item.getAppName();
        String str = (appName == null || (string2 = StringsKt.trim((CharSequence) appName).toString()) == null || string2.length() <= 0) ? null : string2;
        String devName = item.getDevName();
        return new ShareImageModel(null, thumbnailPic, i, string3, expireTimeMillis, deviceFrameTypeA, strE, deviceInfo, shareImageRenderStateF, 0, str, (devName == null || (string = StringsKt.trim((CharSequence) devName).toString()) == null || string.length() <= 0) ? null : string, null, null, (templateId == null || StringsKt.isBlank(templateId)) ? null : templateId, 12289, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ShareImageModel d(@NotNull Context context, @Nullable String previewPath, @Nullable Proto.DeviceInfo deviceInfo, @Nullable String shareCode, @Nullable Long expireTimeMillis, @Nullable String wfName, @Nullable String templateId) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        ShareImageRenderState shareImageRenderStateF = f(shareCode);
        if (previewPath == null) {
            str = null;
        } else {
            String str2 = !StringsKt.isBlank(previewPath) ? previewPath : null;
            if (str2 != null) {
                if (!StringsKt.startsWith(str2, "http", true)) {
                    str2 = "file://" + str2;
                }
                str = str2;
            }
        }
        String strE = e(context, deviceInfo);
        if (wfName == null || (string = StringsKt.trim((CharSequence) wfName).toString()) == null) {
            string = context.getString(com.heytap.health.watch.watchface.R$string.watch_face_template_wf_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
            }
        }
        return new ShareImageModel(null, str, com.heytap.health.watch.watchface.R$drawable.watch_face_default_bg, shareCode != null ? StringsKt.trim((CharSequence) shareCode).toString() : null, expireTimeMillis, nv5.a(deviceInfo), strE, deviceInfo, shareImageRenderStateF, 10, string, eci.a.a(), null, null, (templateId == null || StringsKt.isBlank(templateId)) ? null : templateId, 12289, null);
    }

    @NotNull
    public final String e(@NotNull Context context, @Nullable Proto.DeviceInfo deviceInfo) {
        String string;
        String string2;
        String string3;
        String name;
        Intrinsics.checkNotNullParameter(context, "context");
        if (deviceInfo == null) {
            String string4 = context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_device_unknown);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        String deviceMac = deviceInfo.getDeviceMac();
        String str = null;
        if (deviceMac == null || (string = StringsKt.trim((CharSequence) deviceMac).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (string != null) {
            UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(string);
            if (boundDeviceInfoByMac == null || (name = boundDeviceInfoByMac.getName()) == null || (string3 = StringsKt.trim((CharSequence) name).toString()) == null || string3.length() <= 0) {
                string3 = null;
            }
            if (string3 != null) {
                return string3;
            }
        }
        String model = deviceInfo.getModel();
        if (model != null && (string2 = StringsKt.trim((CharSequence) model).toString()) != null && string2.length() > 0) {
            str = string2;
        }
        if (str != null) {
            return str;
        }
        String string5 = context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_device_unknown);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string5;
    }

    public final ShareImageRenderState f(String shareCode) {
        return zai.a(shareCode) ? ShareImageRenderState.READY : ShareImageRenderState.INVALID;
    }
}
