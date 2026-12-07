package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/gm0;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", Constants.EXTRA_PARAMS, "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/oplus/aiunit/vision/nsh;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "Lcom/oplus/aiunit/vision/nsh;", "()Lcom/oplus/aiunit/vision/nsh;", "d", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "getDeviceInfo", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.gm0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ApplyStrokeRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem item;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final StrokeParams params;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final nsh fileStore;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Proto.DeviceInfo deviceInfo;

    public ApplyStrokeRequest(@NotNull TemplateImageItem item, @NotNull StrokeParams params, @NotNull nsh fileStore, @NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.item = item;
        this.params = params;
        this.fileStore = fileStore;
        this.deviceInfo = deviceInfo;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final nsh getFileStore() {
        return this.fileStore;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TemplateImageItem getItem() {
        return this.item;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final StrokeParams getParams() {
        return this.params;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyStrokeRequest)) {
            return false;
        }
        ApplyStrokeRequest applyStrokeRequest = (ApplyStrokeRequest) other;
        return Intrinsics.areEqual(this.item, applyStrokeRequest.item) && Intrinsics.areEqual(this.params, applyStrokeRequest.params) && Intrinsics.areEqual(this.fileStore, applyStrokeRequest.fileStore) && Intrinsics.areEqual(this.deviceInfo, applyStrokeRequest.deviceInfo);
    }

    public int hashCode() {
        return (((((this.item.hashCode() * 31) + this.params.hashCode()) * 31) + this.fileStore.hashCode()) * 31) + this.deviceInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "ApplyStrokeRequest(item=" + this.item + ", params=" + this.params + ", fileStore=" + this.fileStore + ", deviceInfo=" + this.deviceInfo + ")";
    }
}
