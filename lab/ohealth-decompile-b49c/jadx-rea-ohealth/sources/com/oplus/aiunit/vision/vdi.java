package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.Postcard;
import com.heytap.health.watch.watchface.business.mine.sharecode.image.DeviceFrameType;
import com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageRenderState;
import com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageTemplate;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/vdi;", "", "<init>", "()V", "Lcom/alibaba/android/arouter/facade/Postcard;", "postcard", "Lcom/oplus/aiunit/vision/udi;", "model", "", "c", "(Lcom/alibaba/android/arouter/facade/Postcard;Lcom/oplus/aiunit/vision/udi;)V", "Landroid/content/Intent;", "intent", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Intent;)Lcom/oplus/aiunit/vision/udi;", "", "bytes", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "b", "([B)Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareImageModelCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareImageModelCodec.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageModelCodec\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n99#1,8:111\n99#1,8:119\n99#1,8:127\n1#2:135\n*S KotlinDebug\n*F\n+ 1 ShareImageModelCodec.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageModelCodec\n*L\n48#1:111,8\n49#1:119,8\n53#1:127,8\n*E\n"})
/* loaded from: classes2.dex */
public final class vdi {

    @NotNull
    public static final vdi a = new vdi();

    @Nullable
    public final ShareImageModel a(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("watch_face_share_render_state");
        if (stringExtra == null || StringsKt.isBlank(stringExtra)) {
            hnp.b("ShareImageModelCodec", "from: missing renderState");
            return null;
        }
        ShareImageRenderState shareImageRenderStateValueOf = ShareImageRenderState.INVALID;
        if (stringExtra != null && !StringsKt.isBlank(stringExtra)) {
            try {
                shareImageRenderStateValueOf = ShareImageRenderState.valueOf(stringExtra);
            } catch (Exception e) {
                hnp.b("ShareImageModelCodec", "parseEnum failed: " + stringExtra + Consistents.SPLIT_DOS + e.getMessage());
            }
        }
        ShareImageRenderState shareImageRenderState = shareImageRenderStateValueOf;
        String stringExtra2 = intent.getStringExtra("watch_face_share_template");
        ShareImageTemplate shareImageTemplateValueOf = ShareImageTemplate.DEFAULT;
        if (stringExtra2 != null && !StringsKt.isBlank(stringExtra2)) {
            try {
                shareImageTemplateValueOf = ShareImageTemplate.valueOf(stringExtra2);
            } catch (Exception e2) {
                hnp.b("ShareImageModelCodec", "parseEnum failed: " + stringExtra2 + Consistents.SPLIT_DOS + e2.getMessage());
            }
        }
        ShareImageTemplate shareImageTemplate = shareImageTemplateValueOf;
        String stringExtra3 = intent.getStringExtra("watch_face_share_frame_type");
        DeviceFrameType deviceFrameTypeValueOf = DeviceFrameType.GENERIC;
        if (stringExtra3 != null && !StringsKt.isBlank(stringExtra3)) {
            try {
                deviceFrameTypeValueOf = DeviceFrameType.valueOf(stringExtra3);
            } catch (Exception e3) {
                hnp.b("ShareImageModelCodec", "parseEnum failed: " + stringExtra3 + Consistents.SPLIT_DOS + e3.getMessage());
            }
        }
        DeviceFrameType deviceFrameType = deviceFrameTypeValueOf;
        String stringExtra4 = intent.getStringExtra("watch_face_share_expire_time");
        Long longOrNull = stringExtra4 != null ? StringsKt.toLongOrNull(stringExtra4) : null;
        int intExtra = intent.getIntExtra("watch_face_share_preview_placeholder", 0);
        if (intExtra == 0) {
            hnp.b("ShareImageModelCodec", "from: missing placeholder");
            return null;
        }
        String stringExtra5 = intent.getStringExtra("watch_face_share_preview_url");
        String str = (stringExtra5 == null || StringsKt.isBlank(stringExtra5)) ? null : stringExtra5;
        String stringExtra6 = intent.getStringExtra("watch_face_share_code");
        String str2 = (stringExtra6 == null || StringsKt.isBlank(stringExtra6)) ? null : stringExtra6;
        Long l = (longOrNull == null || longOrNull.longValue() <= 0) ? null : longOrNull;
        String stringExtra7 = intent.getStringExtra("watch_face_share_device_display_name");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        String str3 = stringExtra7;
        Proto.DeviceInfo deviceInfoB = b(intent.getByteArrayExtra("bundle_device_info"));
        int intExtra2 = intent.getIntExtra("watch_face_share_wf_type", 0);
        String stringExtra8 = intent.getStringExtra("watch_face_share_wf_name");
        String str4 = (stringExtra8 == null || StringsKt.isBlank(stringExtra8)) ? null : stringExtra8;
        String stringExtra9 = intent.getStringExtra("watch_face_share_creator_name");
        String str5 = (stringExtra9 == null || StringsKt.isBlank(stringExtra9)) ? null : stringExtra9;
        String stringExtra10 = intent.getStringExtra("watch_face_share_template_id");
        String str6 = (stringExtra10 == null || StringsKt.isBlank(stringExtra10)) ? null : stringExtra10;
        String stringExtra11 = intent.getStringExtra("watch_face_share_preview_bitmap_path");
        String str7 = (stringExtra11 == null || StringsKt.isBlank(stringExtra11)) ? null : stringExtra11;
        String stringExtra12 = intent.getStringExtra("watch_face_share_blur_bitmap_path");
        return new ShareImageModel(shareImageTemplate, str, intExtra, str2, l, deviceFrameType, str3, deviceInfoB, shareImageRenderState, intExtra2, str4, str5, str7, (stringExtra12 == null || StringsKt.isBlank(stringExtra12)) ? null : stringExtra12, str6);
    }

    public final Proto.DeviceInfo b(byte[] bytes) {
        if (bytes != null && bytes.length != 0) {
            try {
                return Proto.DeviceInfo.parseFrom(bytes);
            } catch (Exception e) {
                hnp.b("ShareImageModelCodec", "parseDeviceInfo failed: " + e.getMessage());
            }
        }
        return null;
    }

    public final void c(@NotNull Postcard postcard, @NotNull ShareImageModel model) {
        byte[] byteArray;
        Intrinsics.checkNotNullParameter(postcard, "postcard");
        Intrinsics.checkNotNullParameter(model, "model");
        postcard.withString("watch_face_share_template", model.getTemplate().name());
        String previewUrl = model.getPreviewUrl();
        if (previewUrl == null) {
            previewUrl = "";
        }
        postcard.withString("watch_face_share_preview_url", previewUrl);
        postcard.withInt("watch_face_share_preview_placeholder", model.getPreviewPlaceholderRes());
        String shareCode = model.getShareCode();
        if (shareCode == null) {
            shareCode = "";
        }
        postcard.withString("watch_face_share_code", shareCode);
        Long expireTimeMillis = model.getExpireTimeMillis();
        String string = expireTimeMillis != null ? expireTimeMillis.toString() : null;
        if (string == null) {
            string = "";
        }
        postcard.withString("watch_face_share_expire_time", string);
        postcard.withString("watch_face_share_frame_type", model.getDeviceFrameType().name());
        postcard.withString("watch_face_share_device_display_name", model.getDeviceDisplayName());
        Proto.DeviceInfo deviceInfo = model.getDeviceInfo();
        if (deviceInfo != null && (byteArray = deviceInfo.toByteArray()) != null) {
            postcard.withByteArray("bundle_device_info", byteArray);
        }
        postcard.withString("watch_face_share_render_state", model.getRenderState().name());
        postcard.withInt("watch_face_share_wf_type", model.getWfType());
        String wfName = model.getWfName();
        if (wfName == null) {
            wfName = "";
        }
        postcard.withString("watch_face_share_wf_name", wfName);
        String creatorName = model.getCreatorName();
        if (creatorName == null) {
            creatorName = "";
        }
        postcard.withString("watch_face_share_creator_name", creatorName);
        String previewBitmapPath = model.getPreviewBitmapPath();
        if (previewBitmapPath == null) {
            previewBitmapPath = "";
        }
        postcard.withString("watch_face_share_preview_bitmap_path", previewBitmapPath);
        String blurBitmapPath = model.getBlurBitmapPath();
        if (blurBitmapPath == null) {
            blurBitmapPath = "";
        }
        postcard.withString("watch_face_share_blur_bitmap_path", blurBitmapPath);
        String templateId = model.getTemplateId();
        postcard.withString("watch_face_share_template_id", templateId != null ? templateId : "");
    }
}
