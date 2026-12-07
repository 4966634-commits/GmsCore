package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/mbe;", "", "", "imageKey", "timeStyleId", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "baseTimeState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mbe, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PerImageTimeResolveRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imageKey;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String timeStyleId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateTimeState baseTimeState;

    public PerImageTimeResolveRequest(@NotNull String imageKey, @NotNull String timeStyleId, @NotNull TemplateTimeState baseTimeState) {
        Intrinsics.checkNotNullParameter(imageKey, "imageKey");
        Intrinsics.checkNotNullParameter(timeStyleId, "timeStyleId");
        Intrinsics.checkNotNullParameter(baseTimeState, "baseTimeState");
        this.imageKey = imageKey;
        this.timeStyleId = timeStyleId;
        this.baseTimeState = baseTimeState;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TemplateTimeState getBaseTimeState() {
        return this.baseTimeState;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getImageKey() {
        return this.imageKey;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTimeStyleId() {
        return this.timeStyleId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerImageTimeResolveRequest)) {
            return false;
        }
        PerImageTimeResolveRequest perImageTimeResolveRequest = (PerImageTimeResolveRequest) other;
        return Intrinsics.areEqual(this.imageKey, perImageTimeResolveRequest.imageKey) && Intrinsics.areEqual(this.timeStyleId, perImageTimeResolveRequest.timeStyleId) && Intrinsics.areEqual(this.baseTimeState, perImageTimeResolveRequest.baseTimeState);
    }

    public int hashCode() {
        return (((this.imageKey.hashCode() * 31) + this.timeStyleId.hashCode()) * 31) + this.baseTimeState.hashCode();
    }

    @NotNull
    public String toString() {
        return "PerImageTimeResolveRequest(imageKey=" + this.imageKey + ", timeStyleId=" + this.timeStyleId + ", baseTimeState=" + this.baseTimeState + ")";
    }
}
