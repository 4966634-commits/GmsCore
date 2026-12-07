package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010JZ\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\"\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010(\u001a\u0004\b)\u0010\u0014R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b*\u0010\u0014¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/ap5;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "isNewImage", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "saveDirPath", "Landroid/graphics/RectF;", "timeRect", "mattingKey", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLcom/oplus/aiunit/vision/nsh;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;Landroid/graphics/RectF;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLcom/oplus/aiunit/vision/nsh;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;Landroid/graphics/RectF;Ljava/lang/String;)Lcom/oplus/aiunit/vision/ap5;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "e", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "Z", CmcdData.STREAMING_FORMAT_HLS, "()Z", "c", "Lcom/oplus/aiunit/vision/nsh;", "d", "()Lcom/oplus/aiunit/vision/nsh;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "Ljava/lang/String;", "getSaveDirPath", "f", "Landroid/graphics/RectF;", "g", "()Landroid/graphics/RectF;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ap5, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DetectRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem item;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isNewImage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final nsh fileStore;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Proto.DeviceInfo deviceInfo;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String saveDirPath;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final RectF timeRect;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String mattingKey;

    public DetectRequest(@NotNull TemplateImageItem item, boolean z, @NotNull nsh fileStore, @NotNull Proto.DeviceInfo deviceInfo, @NotNull String saveDirPath, @Nullable RectF rectF, @Nullable String str) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        this.item = item;
        this.isNewImage = z;
        this.fileStore = fileStore;
        this.deviceInfo = deviceInfo;
        this.saveDirPath = saveDirPath;
        this.timeRect = rectF;
        this.mattingKey = str;
    }

    public static /* synthetic */ DetectRequest b(DetectRequest detectRequest, TemplateImageItem templateImageItem, boolean z, nsh nshVar, Proto.DeviceInfo deviceInfo, String str, RectF rectF, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            templateImageItem = detectRequest.item;
        }
        if ((i & 2) != 0) {
            z = detectRequest.isNewImage;
        }
        if ((i & 4) != 0) {
            nshVar = detectRequest.fileStore;
        }
        if ((i & 8) != 0) {
            deviceInfo = detectRequest.deviceInfo;
        }
        if ((i & 16) != 0) {
            str = detectRequest.saveDirPath;
        }
        if ((i & 32) != 0) {
            rectF = detectRequest.timeRect;
        }
        if ((i & 64) != 0) {
            str2 = detectRequest.mattingKey;
        }
        RectF rectF2 = rectF;
        String str3 = str2;
        String str4 = str;
        nsh nshVar2 = nshVar;
        return detectRequest.a(templateImageItem, z, nshVar2, deviceInfo, str4, rectF2, str3);
    }

    @NotNull
    public final DetectRequest a(@NotNull TemplateImageItem item, boolean isNewImage, @NotNull nsh fileStore, @NotNull Proto.DeviceInfo deviceInfo, @NotNull String saveDirPath, @Nullable RectF timeRect, @Nullable String mattingKey) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        return new DetectRequest(item, isNewImage, fileStore, deviceInfo, saveDirPath, timeRect, mattingKey);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Proto.DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final nsh getFileStore() {
        return this.fileStore;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TemplateImageItem getItem() {
        return this.item;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectRequest)) {
            return false;
        }
        DetectRequest detectRequest = (DetectRequest) other;
        return Intrinsics.areEqual(this.item, detectRequest.item) && this.isNewImage == detectRequest.isNewImage && Intrinsics.areEqual(this.fileStore, detectRequest.fileStore) && Intrinsics.areEqual(this.deviceInfo, detectRequest.deviceInfo) && Intrinsics.areEqual(this.saveDirPath, detectRequest.saveDirPath) && Intrinsics.areEqual(this.timeRect, detectRequest.timeRect) && Intrinsics.areEqual(this.mattingKey, detectRequest.mattingKey);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getMattingKey() {
        return this.mattingKey;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final RectF getTimeRect() {
        return this.timeRect;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsNewImage() {
        return this.isNewImage;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.item.hashCode() * 31) + Boolean.hashCode(this.isNewImage)) * 31) + this.fileStore.hashCode()) * 31) + this.deviceInfo.hashCode()) * 31) + this.saveDirPath.hashCode()) * 31;
        RectF rectF = this.timeRect;
        int iHashCode2 = (iHashCode + (rectF == null ? 0 : rectF.hashCode())) * 31;
        String str = this.mattingKey;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DetectRequest(item=" + this.item + ", isNewImage=" + this.isNewImage + ", fileStore=" + this.fileStore + ", deviceInfo=" + this.deviceInfo + ", saveDirPath=" + this.saveDirPath + ", timeRect=" + this.timeRect + ", mattingKey=" + this.mattingKey + ")";
    }
}
