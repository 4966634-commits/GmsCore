package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/dm0;", "", "", "outResPath", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "persistedImageItems", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.dm0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ApplyExportResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String outResPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateImageItem> persistedImageItems;

    public ApplyExportResult(@NotNull String outResPath, @NotNull List<TemplateImageItem> persistedImageItems) {
        Intrinsics.checkNotNullParameter(outResPath, "outResPath");
        Intrinsics.checkNotNullParameter(persistedImageItems, "persistedImageItems");
        this.outResPath = outResPath;
        this.persistedImageItems = persistedImageItems;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getOutResPath() {
        return this.outResPath;
    }

    @NotNull
    public final List<TemplateImageItem> b() {
        return this.persistedImageItems;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyExportResult)) {
            return false;
        }
        ApplyExportResult applyExportResult = (ApplyExportResult) other;
        return Intrinsics.areEqual(this.outResPath, applyExportResult.outResPath) && Intrinsics.areEqual(this.persistedImageItems, applyExportResult.persistedImageItems);
    }

    public int hashCode() {
        return (this.outResPath.hashCode() * 31) + this.persistedImageItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "ApplyExportResult(outResPath=" + this.outResPath + ", persistedImageItems=" + this.persistedImageItems + ")";
    }
}
