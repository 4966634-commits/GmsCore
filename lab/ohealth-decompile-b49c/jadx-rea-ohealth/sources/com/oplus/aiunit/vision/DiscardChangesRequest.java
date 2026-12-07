package com.oplus.aiunit.vision;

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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/ja6;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/oplus/aiunit/vision/nsh;", "()Lcom/oplus/aiunit/vision/nsh;", "c", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "getDeviceInfo", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ja6, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DiscardChangesRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem item;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final nsh fileStore;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Proto.DeviceInfo deviceInfo;

    public DiscardChangesRequest(@NotNull TemplateImageItem item, @NotNull nsh fileStore, @NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.item = item;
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

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscardChangesRequest)) {
            return false;
        }
        DiscardChangesRequest discardChangesRequest = (DiscardChangesRequest) other;
        return Intrinsics.areEqual(this.item, discardChangesRequest.item) && Intrinsics.areEqual(this.fileStore, discardChangesRequest.fileStore) && Intrinsics.areEqual(this.deviceInfo, discardChangesRequest.deviceInfo);
    }

    public int hashCode() {
        return (((this.item.hashCode() * 31) + this.fileStore.hashCode()) * 31) + this.deviceInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscardChangesRequest(item=" + this.item + ", fileStore=" + this.fileStore + ", deviceInfo=" + this.deviceInfo + ")";
    }
}
