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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/am0;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "enabled", "", "bgColor", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLjava/lang/Integer;Lcom/oplus/aiunit/vision/nsh;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "Z", "()Z", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "d", "Lcom/oplus/aiunit/vision/nsh;", "getFileStore", "()Lcom/oplus/aiunit/vision/nsh;", "e", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "getDeviceInfo", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.am0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ApplyCutoutRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem item;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer bgColor;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final nsh fileStore;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Proto.DeviceInfo deviceInfo;

    public ApplyCutoutRequest(@NotNull TemplateImageItem item, boolean z, @Nullable Integer num, @NotNull nsh fileStore, @NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.item = item;
        this.enabled = z;
        this.bgColor = num;
        this.fileStore = fileStore;
        this.deviceInfo = deviceInfo;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Integer getBgColor() {
        return this.bgColor;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TemplateImageItem getItem() {
        return this.item;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyCutoutRequest)) {
            return false;
        }
        ApplyCutoutRequest applyCutoutRequest = (ApplyCutoutRequest) other;
        return Intrinsics.areEqual(this.item, applyCutoutRequest.item) && this.enabled == applyCutoutRequest.enabled && Intrinsics.areEqual(this.bgColor, applyCutoutRequest.bgColor) && Intrinsics.areEqual(this.fileStore, applyCutoutRequest.fileStore) && Intrinsics.areEqual(this.deviceInfo, applyCutoutRequest.deviceInfo);
    }

    public int hashCode() {
        int iHashCode = ((this.item.hashCode() * 31) + Boolean.hashCode(this.enabled)) * 31;
        Integer num = this.bgColor;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.fileStore.hashCode()) * 31) + this.deviceInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "ApplyCutoutRequest(item=" + this.item + ", enabled=" + this.enabled + ", bgColor=" + this.bgColor + ", fileStore=" + this.fileStore + ", deviceInfo=" + this.deviceInfo + ")";
    }
}
