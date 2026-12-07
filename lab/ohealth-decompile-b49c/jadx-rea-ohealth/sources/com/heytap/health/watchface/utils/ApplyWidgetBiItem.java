package com.heytap.health.watchface.utils;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchface/utils/ApplyWidgetBiItem;", "", "slotId", "", "currentProviderId", "", "<init>", "(Ljava/lang/String;I)V", "getSlotId", "()Ljava/lang/String;", "getCurrentProviderId", "()I", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ApplyWidgetBiItem {
    public static final int $stable = 0;
    private final int currentProviderId;

    @NotNull
    private final String slotId;

    public ApplyWidgetBiItem(@NotNull String slotId, int i) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        this.slotId = slotId;
        this.currentProviderId = i;
    }

    public static /* synthetic */ ApplyWidgetBiItem copy$default(ApplyWidgetBiItem applyWidgetBiItem, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = applyWidgetBiItem.slotId;
        }
        if ((i2 & 2) != 0) {
            i = applyWidgetBiItem.currentProviderId;
        }
        return applyWidgetBiItem.copy(str, i);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCurrentProviderId() {
        return this.currentProviderId;
    }

    @NotNull
    public final ApplyWidgetBiItem copy(@NotNull String slotId, int currentProviderId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        return new ApplyWidgetBiItem(slotId, currentProviderId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyWidgetBiItem)) {
            return false;
        }
        ApplyWidgetBiItem applyWidgetBiItem = (ApplyWidgetBiItem) other;
        return Intrinsics.areEqual(this.slotId, applyWidgetBiItem.slotId) && this.currentProviderId == applyWidgetBiItem.currentProviderId;
    }

    public final int getCurrentProviderId() {
        return this.currentProviderId;
    }

    @NotNull
    public final String getSlotId() {
        return this.slotId;
    }

    public int hashCode() {
        return (this.slotId.hashCode() * 31) + Integer.hashCode(this.currentProviderId);
    }

    @NotNull
    public String toString() {
        return "ApplyWidgetBiItem(slotId=" + this.slotId + ", currentProviderId=" + this.currentProviderId + ")";
    }
}
