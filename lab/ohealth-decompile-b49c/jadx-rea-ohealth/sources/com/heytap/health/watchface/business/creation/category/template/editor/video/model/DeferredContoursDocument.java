package com.heytap.health.watchface.business.creation.category.template.editor.video.model;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0005\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00050\u00050\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u0015\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0005HÆ\u0003J\u001b\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00050\u00050\u0005HÆ\u0003J}\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u00052\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00050\u00050\u0005HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\bHÖ\u0001J\t\u0010-\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R#\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00050\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016¨\u0006."}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/DeferredContoursDocument;", "", "frameBoundingBox", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/ContourRect;", "timestamps", "", "", "frameRate", "", "contourScaleX", "", "contourScaleY", "dstType", "", "subjectBoundingBoxes", "subjectPaths", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/ContourPoint;", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/ContourRect;Ljava/util/List;IFFLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getFrameBoundingBox", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/ContourRect;", "getTimestamps", "()Ljava/util/List;", "getFrameRate", "()I", "getContourScaleX", "()F", "getContourScaleY", "getDstType", "()Ljava/lang/String;", "getSubjectBoundingBoxes", "getSubjectPaths", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DeferredContoursDocument {
    public static final int $stable = 8;
    private final float contourScaleX;
    private final float contourScaleY;

    @NotNull
    private final String dstType;

    @NotNull
    private final ContourRect frameBoundingBox;
    private final int frameRate;

    @NotNull
    private final List<List<ContourRect>> subjectBoundingBoxes;

    @NotNull
    private final List<List<List<ContourPoint>>> subjectPaths;

    @NotNull
    private final List<Long> timestamps;

    /* JADX WARN: Multi-variable type inference failed */
    public DeferredContoursDocument(@NotNull ContourRect frameBoundingBox, @NotNull List<Long> timestamps, int i, float f, float f2, @NotNull String dstType, @NotNull List<? extends List<ContourRect>> subjectBoundingBoxes, @NotNull List<? extends List<? extends List<ContourPoint>>> subjectPaths) {
        Intrinsics.checkNotNullParameter(frameBoundingBox, "frameBoundingBox");
        Intrinsics.checkNotNullParameter(timestamps, "timestamps");
        Intrinsics.checkNotNullParameter(dstType, "dstType");
        Intrinsics.checkNotNullParameter(subjectBoundingBoxes, "subjectBoundingBoxes");
        Intrinsics.checkNotNullParameter(subjectPaths, "subjectPaths");
        this.frameBoundingBox = frameBoundingBox;
        this.timestamps = timestamps;
        this.frameRate = i;
        this.contourScaleX = f;
        this.contourScaleY = f2;
        this.dstType = dstType;
        this.subjectBoundingBoxes = subjectBoundingBoxes;
        this.subjectPaths = subjectPaths;
    }

    public static /* synthetic */ DeferredContoursDocument copy$default(DeferredContoursDocument deferredContoursDocument, ContourRect contourRect, List list, int i, float f, float f2, String str, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            contourRect = deferredContoursDocument.frameBoundingBox;
        }
        if ((i2 & 2) != 0) {
            list = deferredContoursDocument.timestamps;
        }
        if ((i2 & 4) != 0) {
            i = deferredContoursDocument.frameRate;
        }
        if ((i2 & 8) != 0) {
            f = deferredContoursDocument.contourScaleX;
        }
        if ((i2 & 16) != 0) {
            f2 = deferredContoursDocument.contourScaleY;
        }
        if ((i2 & 32) != 0) {
            str = deferredContoursDocument.dstType;
        }
        if ((i2 & 64) != 0) {
            list2 = deferredContoursDocument.subjectBoundingBoxes;
        }
        if ((i2 & 128) != 0) {
            list3 = deferredContoursDocument.subjectPaths;
        }
        List list4 = list2;
        List list5 = list3;
        float f3 = f2;
        String str2 = str;
        return deferredContoursDocument.copy(contourRect, list, i, f, f3, str2, list4, list5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContourRect getFrameBoundingBox() {
        return this.frameBoundingBox;
    }

    @NotNull
    public final List<Long> component2() {
        return this.timestamps;
    }

    /* renamed from: component3, reason: from getter */
    public final int getFrameRate() {
        return this.frameRate;
    }

    /* renamed from: component4, reason: from getter */
    public final float getContourScaleX() {
        return this.contourScaleX;
    }

    /* renamed from: component5, reason: from getter */
    public final float getContourScaleY() {
        return this.contourScaleY;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getDstType() {
        return this.dstType;
    }

    @NotNull
    public final List<List<ContourRect>> component7() {
        return this.subjectBoundingBoxes;
    }

    @NotNull
    public final List<List<List<ContourPoint>>> component8() {
        return this.subjectPaths;
    }

    @NotNull
    public final DeferredContoursDocument copy(@NotNull ContourRect frameBoundingBox, @NotNull List<Long> timestamps, int frameRate, float contourScaleX, float contourScaleY, @NotNull String dstType, @NotNull List<? extends List<ContourRect>> subjectBoundingBoxes, @NotNull List<? extends List<? extends List<ContourPoint>>> subjectPaths) {
        Intrinsics.checkNotNullParameter(frameBoundingBox, "frameBoundingBox");
        Intrinsics.checkNotNullParameter(timestamps, "timestamps");
        Intrinsics.checkNotNullParameter(dstType, "dstType");
        Intrinsics.checkNotNullParameter(subjectBoundingBoxes, "subjectBoundingBoxes");
        Intrinsics.checkNotNullParameter(subjectPaths, "subjectPaths");
        return new DeferredContoursDocument(frameBoundingBox, timestamps, frameRate, contourScaleX, contourScaleY, dstType, subjectBoundingBoxes, subjectPaths);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeferredContoursDocument)) {
            return false;
        }
        DeferredContoursDocument deferredContoursDocument = (DeferredContoursDocument) other;
        return Intrinsics.areEqual(this.frameBoundingBox, deferredContoursDocument.frameBoundingBox) && Intrinsics.areEqual(this.timestamps, deferredContoursDocument.timestamps) && this.frameRate == deferredContoursDocument.frameRate && Float.compare(this.contourScaleX, deferredContoursDocument.contourScaleX) == 0 && Float.compare(this.contourScaleY, deferredContoursDocument.contourScaleY) == 0 && Intrinsics.areEqual(this.dstType, deferredContoursDocument.dstType) && Intrinsics.areEqual(this.subjectBoundingBoxes, deferredContoursDocument.subjectBoundingBoxes) && Intrinsics.areEqual(this.subjectPaths, deferredContoursDocument.subjectPaths);
    }

    public final float getContourScaleX() {
        return this.contourScaleX;
    }

    public final float getContourScaleY() {
        return this.contourScaleY;
    }

    @NotNull
    public final String getDstType() {
        return this.dstType;
    }

    @NotNull
    public final ContourRect getFrameBoundingBox() {
        return this.frameBoundingBox;
    }

    public final int getFrameRate() {
        return this.frameRate;
    }

    @NotNull
    public final List<List<ContourRect>> getSubjectBoundingBoxes() {
        return this.subjectBoundingBoxes;
    }

    @NotNull
    public final List<List<List<ContourPoint>>> getSubjectPaths() {
        return this.subjectPaths;
    }

    @NotNull
    public final List<Long> getTimestamps() {
        return this.timestamps;
    }

    public int hashCode() {
        return (((((((((((((this.frameBoundingBox.hashCode() * 31) + this.timestamps.hashCode()) * 31) + Integer.hashCode(this.frameRate)) * 31) + Float.hashCode(this.contourScaleX)) * 31) + Float.hashCode(this.contourScaleY)) * 31) + this.dstType.hashCode()) * 31) + this.subjectBoundingBoxes.hashCode()) * 31) + this.subjectPaths.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeferredContoursDocument(frameBoundingBox=" + this.frameBoundingBox + ", timestamps=" + this.timestamps + ", frameRate=" + this.frameRate + ", contourScaleX=" + this.contourScaleX + ", contourScaleY=" + this.contourScaleY + ", dstType=" + this.dstType + ", subjectBoundingBoxes=" + this.subjectBoundingBoxes + ", subjectPaths=" + this.subjectPaths + ")";
    }

    public /* synthetic */ DeferredContoursDocument(ContourRect contourRect, List list, int i, float f, float f2, String str, List list2, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(contourRect, list, i, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? 1.0f : f2, (i2 & 32) != 0 ? "" : str, list2, list3);
    }
}
