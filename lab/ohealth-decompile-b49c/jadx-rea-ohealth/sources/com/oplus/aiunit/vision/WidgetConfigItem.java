package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/hpp;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/vqa;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/vqa;", "()Lcom/oplus/aiunit/vision/vqa;", "name", "b", "I", "providerId", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.hpp, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class WidgetConfigItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("name")
    @NotNull
    private final LangDesc name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("providerId")
    private final int providerId;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final LangDesc getName() {
        return this.name;
    }

    /* renamed from: b, reason: from getter */
    public final int getProviderId() {
        return this.providerId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetConfigItem)) {
            return false;
        }
        WidgetConfigItem widgetConfigItem = (WidgetConfigItem) other;
        return Intrinsics.areEqual(this.name, widgetConfigItem.name) && this.providerId == widgetConfigItem.providerId;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + Integer.hashCode(this.providerId);
    }

    @NotNull
    public String toString() {
        return "WidgetConfigItem(name=" + this.name + ", providerId=" + this.providerId + ")";
    }
}
