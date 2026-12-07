package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/b4n;", "", "", "widgetId", "Landroid/net/Uri;", "sourceUri", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "mediaType", "exportFilePath", "coverFilePath", "<init>", "(Ljava/lang/String;Landroid/net/Uri;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "e", "b", "Landroid/net/Uri;", "d", "()Landroid/net/Uri;", "c", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.b4n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateVideoTrimJob {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String widgetId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Uri sourceUri;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateSlotMediaType mediaType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String exportFilePath;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String coverFilePath;

    public TemplateVideoTrimJob(@NotNull String widgetId, @NotNull Uri sourceUri, @NotNull TemplateSlotMediaType mediaType, @NotNull String exportFilePath, @NotNull String coverFilePath) {
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(exportFilePath, "exportFilePath");
        Intrinsics.checkNotNullParameter(coverFilePath, "coverFilePath");
        this.widgetId = widgetId;
        this.sourceUri = sourceUri;
        this.mediaType = mediaType;
        this.exportFilePath = exportFilePath;
        this.coverFilePath = coverFilePath;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCoverFilePath() {
        return this.coverFilePath;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getExportFilePath() {
        return this.exportFilePath;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TemplateSlotMediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Uri getSourceUri() {
        return this.sourceUri;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateVideoTrimJob)) {
            return false;
        }
        TemplateVideoTrimJob templateVideoTrimJob = (TemplateVideoTrimJob) other;
        return Intrinsics.areEqual(this.widgetId, templateVideoTrimJob.widgetId) && Intrinsics.areEqual(this.sourceUri, templateVideoTrimJob.sourceUri) && this.mediaType == templateVideoTrimJob.mediaType && Intrinsics.areEqual(this.exportFilePath, templateVideoTrimJob.exportFilePath) && Intrinsics.areEqual(this.coverFilePath, templateVideoTrimJob.coverFilePath);
    }

    public int hashCode() {
        return (((((((this.widgetId.hashCode() * 31) + this.sourceUri.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + this.exportFilePath.hashCode()) * 31) + this.coverFilePath.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplateVideoTrimJob(widgetId=" + this.widgetId + ", sourceUri=" + this.sourceUri + ", mediaType=" + this.mediaType + ", exportFilePath=" + this.exportFilePath + ", coverFilePath=" + this.coverFilePath + ")";
    }
}
