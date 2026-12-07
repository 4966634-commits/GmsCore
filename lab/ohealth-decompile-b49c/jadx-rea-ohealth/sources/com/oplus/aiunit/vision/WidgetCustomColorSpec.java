package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.api.model.style.HealthBoundType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/jpp;", "", "Lcom/heytap/facekit/api/model/style/HealthBoundType;", "boundType", "", "Lcom/oplus/aiunit/vision/ipp;", "items", "<init>", "(Lcom/heytap/facekit/api/model/style/HealthBoundType;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/facekit/api/model/style/HealthBoundType;", "()Lcom/heytap/facekit/api/model/style/HealthBoundType;", "b", "Ljava/util/List;", "()Ljava/util/List;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.jpp, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class WidgetCustomColorSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final HealthBoundType boundType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<WidgetCustomColorRow> items;

    public WidgetCustomColorSpec(@Nullable HealthBoundType healthBoundType, @NotNull List<WidgetCustomColorRow> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.boundType = healthBoundType;
        this.items = items;
        if (items.isEmpty()) {
            throw new IllegalArgumentException("WidgetCustomColorSpec.items 不能为空");
        }
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final HealthBoundType getBoundType() {
        return this.boundType;
    }

    @NotNull
    public final List<WidgetCustomColorRow> b() {
        return this.items;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetCustomColorSpec)) {
            return false;
        }
        WidgetCustomColorSpec widgetCustomColorSpec = (WidgetCustomColorSpec) other;
        return this.boundType == widgetCustomColorSpec.boundType && Intrinsics.areEqual(this.items, widgetCustomColorSpec.items);
    }

    public int hashCode() {
        HealthBoundType healthBoundType = this.boundType;
        return ((healthBoundType == null ? 0 : healthBoundType.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "WidgetCustomColorSpec(boundType=" + this.boundType + ", items=" + this.items + ")";
    }
}
