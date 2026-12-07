package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ2\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/g2n;", "", "", "imageKey", "matchedTimeStyleId", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "timeState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Lcom/oplus/aiunit/vision/g2n;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "c", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "d", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.g2n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateTimeRenderItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String imageKey;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String matchedTimeStyleId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateTimeState timeState;

    public TemplateTimeRenderItem() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final TemplateTimeRenderItem a(@Nullable String imageKey, @Nullable String matchedTimeStyleId, @NotNull TemplateTimeState timeState) {
        Intrinsics.checkNotNullParameter(timeState, "timeState");
        return new TemplateTimeRenderItem(imageKey, matchedTimeStyleId, timeState);
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getImageKey() {
        return this.imageKey;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getMatchedTimeStyleId() {
        return this.matchedTimeStyleId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TemplateTimeState getTimeState() {
        return this.timeState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateTimeRenderItem)) {
            return false;
        }
        TemplateTimeRenderItem templateTimeRenderItem = (TemplateTimeRenderItem) other;
        return Intrinsics.areEqual(this.imageKey, templateTimeRenderItem.imageKey) && Intrinsics.areEqual(this.matchedTimeStyleId, templateTimeRenderItem.matchedTimeStyleId) && Intrinsics.areEqual(this.timeState, templateTimeRenderItem.timeState);
    }

    public int hashCode() {
        String str = this.imageKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.matchedTimeStyleId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.timeState.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplateTimeRenderItem(imageKey=" + this.imageKey + ", matchedTimeStyleId=" + this.matchedTimeStyleId + ", timeState=" + this.timeState + ")";
    }

    public TemplateTimeRenderItem(@Nullable String str, @Nullable String str2, @NotNull TemplateTimeState timeState) {
        Intrinsics.checkNotNullParameter(timeState, "timeState");
        this.imageKey = str;
        this.matchedTimeStyleId = str2;
        this.timeState = timeState;
    }

    public /* synthetic */ TemplateTimeRenderItem(String str, String str2, TemplateTimeState templateTimeState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) == 0 ? str2 : null, (i & 4) != 0 ? new TemplateTimeState(null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null) : templateTimeState);
    }
}
