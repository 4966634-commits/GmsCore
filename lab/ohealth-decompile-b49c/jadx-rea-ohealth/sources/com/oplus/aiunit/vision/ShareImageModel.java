package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.watchface.business.mine.sharecode.image.DeviceFrameType;
import com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageRenderState;
import com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageTemplate;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ¸\u0001\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u001a2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010)\u001a\u0004\b*\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b4\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b8\u0010:R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b2\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b>\u0010,\u001a\u0004\b?\u0010\"R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b@\u0010 R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b0\u0010 R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b<\u0010)\u001a\u0004\b>\u0010 R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b.\u0010 R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\bA\u0010 ¨\u0006B"}, d2 = {"Lcom/oplus/aiunit/vision/udi;", "", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageTemplate;", "template", "", "previewUrl", "", "previewPlaceholderRes", "shareCode", "", "expireTimeMillis", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/DeviceFrameType;", "deviceFrameType", "deviceDisplayName", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageRenderState;", "renderState", "wfType", "wfName", "creatorName", "previewBitmapPath", "blurBitmapPath", "templateId", "<init>", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageTemplate;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/DeviceFrameType;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageRenderState;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "b", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageTemplate;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/DeviceFrameType;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageRenderState;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/udi;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageTemplate;", "o", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageTemplate;", "Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "c", "I", "k", "d", "n", "e", "Ljava/lang/Long;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/Long;", "f", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/DeviceFrameType;", "g", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/DeviceFrameType;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageRenderState;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageRenderState;", "j", "r", "q", TtmlNode.TAG_P, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.udi, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ShareImageModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareImageTemplate template;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String previewUrl;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int previewPlaceholderRes;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String shareCode;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long expireTimeMillis;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final DeviceFrameType deviceFrameType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceDisplayName;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Proto.DeviceInfo deviceInfo;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareImageRenderState renderState;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int wfType;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final String wfName;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final String creatorName;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final String previewBitmapPath;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    public final String blurBitmapPath;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @Nullable
    public final String templateId;

    public ShareImageModel(@NotNull ShareImageTemplate template, @Nullable String str, int i, @Nullable String str2, @Nullable Long l, @NotNull DeviceFrameType deviceFrameType, @NotNull String deviceDisplayName, @Nullable Proto.DeviceInfo deviceInfo, @NotNull ShareImageRenderState renderState, int i2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(deviceFrameType, "deviceFrameType");
        Intrinsics.checkNotNullParameter(deviceDisplayName, "deviceDisplayName");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        this.template = template;
        this.previewUrl = str;
        this.previewPlaceholderRes = i;
        this.shareCode = str2;
        this.expireTimeMillis = l;
        this.deviceFrameType = deviceFrameType;
        this.deviceDisplayName = deviceDisplayName;
        this.deviceInfo = deviceInfo;
        this.renderState = renderState;
        this.wfType = i2;
        this.wfName = str3;
        this.creatorName = str4;
        this.previewBitmapPath = str5;
        this.blurBitmapPath = str6;
        this.templateId = str7;
    }

    public final boolean a() {
        ShareImageRenderState shareImageRenderState = this.renderState;
        return shareImageRenderState == ShareImageRenderState.READY || shareImageRenderState == ShareImageRenderState.PREVIEW_FAILED;
    }

    @NotNull
    public final ShareImageModel b(@NotNull ShareImageTemplate template, @Nullable String previewUrl, int previewPlaceholderRes, @Nullable String shareCode, @Nullable Long expireTimeMillis, @NotNull DeviceFrameType deviceFrameType, @NotNull String deviceDisplayName, @Nullable Proto.DeviceInfo deviceInfo, @NotNull ShareImageRenderState renderState, int wfType, @Nullable String wfName, @Nullable String creatorName, @Nullable String previewBitmapPath, @Nullable String blurBitmapPath, @Nullable String templateId) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(deviceFrameType, "deviceFrameType");
        Intrinsics.checkNotNullParameter(deviceDisplayName, "deviceDisplayName");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        return new ShareImageModel(template, previewUrl, previewPlaceholderRes, shareCode, expireTimeMillis, deviceFrameType, deviceDisplayName, deviceInfo, renderState, wfType, wfName, creatorName, previewBitmapPath, blurBitmapPath, templateId);
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getBlurBitmapPath() {
        return this.blurBitmapPath;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getCreatorName() {
        return this.creatorName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareImageModel)) {
            return false;
        }
        ShareImageModel shareImageModel = (ShareImageModel) other;
        return this.template == shareImageModel.template && Intrinsics.areEqual(this.previewUrl, shareImageModel.previewUrl) && this.previewPlaceholderRes == shareImageModel.previewPlaceholderRes && Intrinsics.areEqual(this.shareCode, shareImageModel.shareCode) && Intrinsics.areEqual(this.expireTimeMillis, shareImageModel.expireTimeMillis) && this.deviceFrameType == shareImageModel.deviceFrameType && Intrinsics.areEqual(this.deviceDisplayName, shareImageModel.deviceDisplayName) && Intrinsics.areEqual(this.deviceInfo, shareImageModel.deviceInfo) && this.renderState == shareImageModel.renderState && this.wfType == shareImageModel.wfType && Intrinsics.areEqual(this.wfName, shareImageModel.wfName) && Intrinsics.areEqual(this.creatorName, shareImageModel.creatorName) && Intrinsics.areEqual(this.previewBitmapPath, shareImageModel.previewBitmapPath) && Intrinsics.areEqual(this.blurBitmapPath, shareImageModel.blurBitmapPath) && Intrinsics.areEqual(this.templateId, shareImageModel.templateId);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getDeviceDisplayName() {
        return this.deviceDisplayName;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final DeviceFrameType getDeviceFrameType() {
        return this.deviceFrameType;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final Proto.DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public int hashCode() {
        int iHashCode = this.template.hashCode() * 31;
        String str = this.previewUrl;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.previewPlaceholderRes)) * 31;
        String str2 = this.shareCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.expireTimeMillis;
        int iHashCode4 = (((((iHashCode3 + (l == null ? 0 : l.hashCode())) * 31) + this.deviceFrameType.hashCode()) * 31) + this.deviceDisplayName.hashCode()) * 31;
        Proto.DeviceInfo deviceInfo = this.deviceInfo;
        int iHashCode5 = (((((iHashCode4 + (deviceInfo == null ? 0 : deviceInfo.hashCode())) * 31) + this.renderState.hashCode()) * 31) + Integer.hashCode(this.wfType)) * 31;
        String str3 = this.wfName;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.creatorName;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.previewBitmapPath;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.blurBitmapPath;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.templateId;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final Long getExpireTimeMillis() {
        return this.expireTimeMillis;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final String getPreviewBitmapPath() {
        return this.previewBitmapPath;
    }

    /* renamed from: k, reason: from getter */
    public final int getPreviewPlaceholderRes() {
        return this.previewPlaceholderRes;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final String getPreviewUrl() {
        return this.previewUrl;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final ShareImageRenderState getRenderState() {
        return this.renderState;
    }

    @Nullable
    /* renamed from: n, reason: from getter */
    public final String getShareCode() {
        return this.shareCode;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final ShareImageTemplate getTemplate() {
        return this.template;
    }

    @Nullable
    /* renamed from: p, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* renamed from: q, reason: from getter */
    public final String getWfName() {
        return this.wfName;
    }

    /* renamed from: r, reason: from getter */
    public final int getWfType() {
        return this.wfType;
    }

    @NotNull
    public String toString() {
        return "ShareImageModel(template=" + this.template + ", previewUrl=" + this.previewUrl + ", previewPlaceholderRes=" + this.previewPlaceholderRes + ", shareCode=" + this.shareCode + ", expireTimeMillis=" + this.expireTimeMillis + ", deviceFrameType=" + this.deviceFrameType + ", deviceDisplayName=" + this.deviceDisplayName + ", deviceInfo=" + this.deviceInfo + ", renderState=" + this.renderState + ", wfType=" + this.wfType + ", wfName=" + this.wfName + ", creatorName=" + this.creatorName + ", previewBitmapPath=" + this.previewBitmapPath + ", blurBitmapPath=" + this.blurBitmapPath + ", templateId=" + this.templateId + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ShareImageModel(com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageTemplate r19, java.lang.String r20, int r21, java.lang.String r22, java.lang.Long r23, com.heytap.health.watch.watchface.business.mine.sharecode.image.DeviceFrameType r24, java.lang.String r25, com.heytap.health.watch.watchface.proto.Proto.DeviceInfo r26, com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageRenderState r27, int r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, int r34, kotlin.jvm.internal.DefaultConstructorMarker r35) {
        /*
            r18 = this;
            r0 = r34
            r1 = r0 & 1
            if (r1 == 0) goto La
            com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageTemplate r1 = com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageTemplate.DEFAULT
            r3 = r1
            goto Lc
        La:
            r3 = r19
        Lc:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L13
            r1 = 0
            r12 = r1
            goto L15
        L13:
            r12 = r28
        L15:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            r2 = 0
            if (r1 == 0) goto L1c
            r13 = r2
            goto L1e
        L1c:
            r13 = r29
        L1e:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L24
            r14 = r2
            goto L26
        L24:
            r14 = r30
        L26:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L2c
            r15 = r2
            goto L2e
        L2c:
            r15 = r31
        L2e:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L35
            r16 = r2
            goto L37
        L35:
            r16 = r32
        L37:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L50
            r17 = r2
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r2 = r18
            goto L64
        L50:
            r17 = r33
            r2 = r18
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
        L64:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ShareImageModel.<init>(com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageTemplate, java.lang.String, int, java.lang.String, java.lang.Long, com.heytap.health.watch.watchface.business.mine.sharecode.image.DeviceFrameType, java.lang.String, com.heytap.health.watch.watchface.proto.Proto$DeviceInfo, com.heytap.health.watch.watchface.business.mine.sharecode.image.ShareImageRenderState, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
