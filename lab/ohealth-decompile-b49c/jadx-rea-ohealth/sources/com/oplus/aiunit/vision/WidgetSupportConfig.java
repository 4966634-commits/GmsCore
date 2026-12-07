package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/vpp;", "", "Lcom/oplus/aiunit/vision/vqa;", DBHealthReviewPlan.TITLE, "", "Lcom/oplus/aiunit/vision/hpp;", "items", "<init>", "(Lcom/oplus/aiunit/vision/vqa;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/vqa;", "b", "()Lcom/oplus/aiunit/vision/vqa;", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.vpp, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class WidgetSupportConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName(DBHealthReviewPlan.TITLE)
    @NotNull
    private final LangDesc title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("items")
    @NotNull
    private final List<WidgetConfigItem> items;

    public WidgetSupportConfig(@NotNull LangDesc title, @NotNull List<WidgetConfigItem> items) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(items, "items");
        this.title = title;
        this.items = items;
    }

    @NotNull
    public final List<WidgetConfigItem> a() {
        return this.items;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final LangDesc getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetSupportConfig)) {
            return false;
        }
        WidgetSupportConfig widgetSupportConfig = (WidgetSupportConfig) other;
        return Intrinsics.areEqual(this.title, widgetSupportConfig.title) && Intrinsics.areEqual(this.items, widgetSupportConfig.items);
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "WidgetSupportConfig(title=" + this.title + ", items=" + this.items + ")";
    }
}
