package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0084\u0001\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010.R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b#\u00102\u001a\u0004\b,\u00103R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b8\u0010&\u001a\u0004\b8\u0010\u001aR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b4\u0010;R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b9\u0010\u001a¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/tmh;", "Lcom/oplus/aiunit/vision/fxg;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "imageItem", "", "rootDir", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "Lcom/oplus/aiunit/vision/ten;", "candidateTimeStyles", "", "isNewImage", "Lcom/oplus/aiunit/vision/bp5;", "detectResult", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "timeSide", "matchedTimeStyleId", "Landroid/graphics/RectF;", "matchedTimeRect", "mattingKey", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/util/List;ZLcom/oplus/aiunit/vision/bp5;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;Ljava/lang/String;Landroid/graphics/RectF;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/util/List;ZLcom/oplus/aiunit/vision/bp5;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;Ljava/lang/String;Landroid/graphics/RectF;Ljava/lang/String;)Lcom/oplus/aiunit/vision/tmh;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "f", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "Ljava/lang/String;", "j", "c", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "e", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "d", "Ljava/util/List;", "()Ljava/util/List;", "Z", CmcdData.STREAM_TYPE_LIVE, "()Z", "Lcom/oplus/aiunit/vision/bp5;", "()Lcom/oplus/aiunit/vision/bp5;", "g", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "k", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.tmh, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SLReq implements fxg {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem imageItem;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String rootDir;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Proto.DeviceInfo deviceInfo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TimeStyleChoice> candidateTimeStyles;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isNewImage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final DetectResult detectResult;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final TimeSide timeSide;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String matchedTimeStyleId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final RectF matchedTimeRect;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String mattingKey;

    public SLReq(@NotNull TemplateImageItem imageItem, @NotNull String rootDir, @NotNull Proto.DeviceInfo deviceInfo, @NotNull List<TimeStyleChoice> candidateTimeStyles, boolean z, @Nullable DetectResult detectResult, @Nullable TimeSide timeSide, @Nullable String str, @Nullable RectF rectF, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(imageItem, "imageItem");
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(candidateTimeStyles, "candidateTimeStyles");
        this.imageItem = imageItem;
        this.rootDir = rootDir;
        this.deviceInfo = deviceInfo;
        this.candidateTimeStyles = candidateTimeStyles;
        this.isNewImage = z;
        this.detectResult = detectResult;
        this.timeSide = timeSide;
        this.matchedTimeStyleId = str;
        this.matchedTimeRect = rectF;
        this.mattingKey = str2;
    }

    public static /* synthetic */ SLReq b(SLReq sLReq, TemplateImageItem templateImageItem, String str, Proto.DeviceInfo deviceInfo, List list, boolean z, DetectResult detectResult, TimeSide timeSide, String str2, RectF rectF, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            templateImageItem = sLReq.imageItem;
        }
        if ((i & 2) != 0) {
            str = sLReq.rootDir;
        }
        if ((i & 4) != 0) {
            deviceInfo = sLReq.deviceInfo;
        }
        if ((i & 8) != 0) {
            list = sLReq.candidateTimeStyles;
        }
        if ((i & 16) != 0) {
            z = sLReq.isNewImage;
        }
        if ((i & 32) != 0) {
            detectResult = sLReq.detectResult;
        }
        if ((i & 64) != 0) {
            timeSide = sLReq.timeSide;
        }
        if ((i & 128) != 0) {
            str2 = sLReq.matchedTimeStyleId;
        }
        if ((i & 256) != 0) {
            rectF = sLReq.matchedTimeRect;
        }
        if ((i & 512) != 0) {
            str3 = sLReq.mattingKey;
        }
        RectF rectF2 = rectF;
        String str4 = str3;
        TimeSide timeSide2 = timeSide;
        String str5 = str2;
        boolean z2 = z;
        DetectResult detectResult2 = detectResult;
        return sLReq.a(templateImageItem, str, deviceInfo, list, z2, detectResult2, timeSide2, str5, rectF2, str4);
    }

    @NotNull
    public final SLReq a(@NotNull TemplateImageItem imageItem, @NotNull String rootDir, @NotNull Proto.DeviceInfo deviceInfo, @NotNull List<TimeStyleChoice> candidateTimeStyles, boolean isNewImage, @Nullable DetectResult detectResult, @Nullable TimeSide timeSide, @Nullable String matchedTimeStyleId, @Nullable RectF matchedTimeRect, @Nullable String mattingKey) {
        Intrinsics.checkNotNullParameter(imageItem, "imageItem");
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(candidateTimeStyles, "candidateTimeStyles");
        return new SLReq(imageItem, rootDir, deviceInfo, candidateTimeStyles, isNewImage, detectResult, timeSide, matchedTimeStyleId, matchedTimeRect, mattingKey);
    }

    @NotNull
    public final List<TimeStyleChoice> c() {
        return this.candidateTimeStyles;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final DetectResult getDetectResult() {
        return this.detectResult;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Proto.DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SLReq)) {
            return false;
        }
        SLReq sLReq = (SLReq) other;
        return Intrinsics.areEqual(this.imageItem, sLReq.imageItem) && Intrinsics.areEqual(this.rootDir, sLReq.rootDir) && Intrinsics.areEqual(this.deviceInfo, sLReq.deviceInfo) && Intrinsics.areEqual(this.candidateTimeStyles, sLReq.candidateTimeStyles) && this.isNewImage == sLReq.isNewImage && Intrinsics.areEqual(this.detectResult, sLReq.detectResult) && this.timeSide == sLReq.timeSide && Intrinsics.areEqual(this.matchedTimeStyleId, sLReq.matchedTimeStyleId) && Intrinsics.areEqual(this.matchedTimeRect, sLReq.matchedTimeRect) && Intrinsics.areEqual(this.mattingKey, sLReq.mattingKey);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TemplateImageItem getImageItem() {
        return this.imageItem;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final RectF getMatchedTimeRect() {
        return this.matchedTimeRect;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final String getMatchedTimeStyleId() {
        return this.matchedTimeStyleId;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.imageItem.hashCode() * 31) + this.rootDir.hashCode()) * 31) + this.deviceInfo.hashCode()) * 31) + this.candidateTimeStyles.hashCode()) * 31) + Boolean.hashCode(this.isNewImage)) * 31;
        DetectResult detectResult = this.detectResult;
        int iHashCode2 = (iHashCode + (detectResult == null ? 0 : detectResult.hashCode())) * 31;
        TimeSide timeSide = this.timeSide;
        int iHashCode3 = (iHashCode2 + (timeSide == null ? 0 : timeSide.hashCode())) * 31;
        String str = this.matchedTimeStyleId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        RectF rectF = this.matchedTimeRect;
        int iHashCode5 = (iHashCode4 + (rectF == null ? 0 : rectF.hashCode())) * 31;
        String str2 = this.mattingKey;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final String getMattingKey() {
        return this.mattingKey;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getRootDir() {
        return this.rootDir;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final TimeSide getTimeSide() {
        return this.timeSide;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getIsNewImage() {
        return this.isNewImage;
    }

    @NotNull
    public String toString() {
        return "SLReq(imageItem=" + this.imageItem + ", rootDir=" + this.rootDir + ", deviceInfo=" + this.deviceInfo + ", candidateTimeStyles=" + this.candidateTimeStyles + ", isNewImage=" + this.isNewImage + ", detectResult=" + this.detectResult + ", timeSide=" + this.timeSide + ", matchedTimeStyleId=" + this.matchedTimeStyleId + ", matchedTimeRect=" + this.matchedTimeRect + ", mattingKey=" + this.mattingKey + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ SLReq(com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem r14, java.lang.String r15, com.heytap.health.watch.watchface.proto.Proto.DeviceInfo r16, java.util.List r17, boolean r18, com.oplus.aiunit.vision.DetectResult r19, com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide r20, java.lang.String r21, android.graphics.RectF r22, java.lang.String r23, int r24, kotlin.jvm.internal.DefaultConstructorMarker r25) {
        /*
            r13 = this;
            r0 = r24
            r1 = r0 & 16
            if (r1 == 0) goto L9
            r1 = 0
            r7 = r1
            goto Lb
        L9:
            r7 = r18
        Lb:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L12
            r8 = r2
            goto L14
        L12:
            r8 = r19
        L14:
            r1 = r0 & 64
            if (r1 == 0) goto L1a
            r9 = r2
            goto L1c
        L1a:
            r9 = r20
        L1c:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L22
            r10 = r2
            goto L24
        L22:
            r10 = r21
        L24:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L2a
            r11 = r2
            goto L2c
        L2a:
            r11 = r22
        L2c:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L39
            r12 = r2
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r2 = r13
            goto L42
        L39:
            r12 = r23
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
        L42:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.SLReq.<init>(com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem, java.lang.String, com.heytap.health.watch.watchface.proto.Proto$DeviceInfo, java.util.List, boolean, com.oplus.aiunit.vision.bp5, com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide, java.lang.String, android.graphics.RectF, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
