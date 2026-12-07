package com.oplus.aiunit.livephotomatting.data;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class VideoMattingResultData {

    @NotNull
    private final List<List<List<Integer>>> brokenDims;

    @NotNull
    private final String maskData;

    @NotNull
    private final List<Integer> seriesBoundRec;

    @NotNull
    private final List<List<List<List<Integer>>>> strokeCoordinates;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoMattingResultData(@NotNull String maskData, @NotNull List<? extends List<? extends List<Integer>>> brokenDims, @NotNull List<Integer> seriesBoundRec, @NotNull List<? extends List<? extends List<? extends List<Integer>>>> strokeCoordinates) {
        Intrinsics.checkNotNullParameter(maskData, "maskData");
        Intrinsics.checkNotNullParameter(brokenDims, "brokenDims");
        Intrinsics.checkNotNullParameter(seriesBoundRec, "seriesBoundRec");
        Intrinsics.checkNotNullParameter(strokeCoordinates, "strokeCoordinates");
        this.maskData = maskData;
        this.brokenDims = brokenDims;
        this.seriesBoundRec = seriesBoundRec;
        this.strokeCoordinates = strokeCoordinates;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoMattingResultData copy$default(VideoMattingResultData videoMattingResultData, String str, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoMattingResultData.maskData;
        }
        if ((i & 2) != 0) {
            list = videoMattingResultData.brokenDims;
        }
        if ((i & 4) != 0) {
            list2 = videoMattingResultData.seriesBoundRec;
        }
        if ((i & 8) != 0) {
            list3 = videoMattingResultData.strokeCoordinates;
        }
        return videoMattingResultData.copy(str, list, list2, list3);
    }

    @NotNull
    public final String component1() {
        return this.maskData;
    }

    @NotNull
    public final List<List<List<Integer>>> component2() {
        return this.brokenDims;
    }

    @NotNull
    public final List<Integer> component3() {
        return this.seriesBoundRec;
    }

    @NotNull
    public final List<List<List<List<Integer>>>> component4() {
        return this.strokeCoordinates;
    }

    @NotNull
    public final VideoMattingResultData copy(@NotNull String maskData, @NotNull List<? extends List<? extends List<Integer>>> brokenDims, @NotNull List<Integer> seriesBoundRec, @NotNull List<? extends List<? extends List<? extends List<Integer>>>> strokeCoordinates) {
        Intrinsics.checkNotNullParameter(maskData, "maskData");
        Intrinsics.checkNotNullParameter(brokenDims, "brokenDims");
        Intrinsics.checkNotNullParameter(seriesBoundRec, "seriesBoundRec");
        Intrinsics.checkNotNullParameter(strokeCoordinates, "strokeCoordinates");
        return new VideoMattingResultData(maskData, brokenDims, seriesBoundRec, strokeCoordinates);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoMattingResultData)) {
            return false;
        }
        VideoMattingResultData videoMattingResultData = (VideoMattingResultData) obj;
        return Intrinsics.areEqual(this.maskData, videoMattingResultData.maskData) && Intrinsics.areEqual(this.brokenDims, videoMattingResultData.brokenDims) && Intrinsics.areEqual(this.seriesBoundRec, videoMattingResultData.seriesBoundRec) && Intrinsics.areEqual(this.strokeCoordinates, videoMattingResultData.strokeCoordinates);
    }

    @NotNull
    public final List<List<List<Integer>>> getBrokenDims() {
        return this.brokenDims;
    }

    @NotNull
    public final String getMaskData() {
        return this.maskData;
    }

    @NotNull
    public final List<Integer> getSeriesBoundRec() {
        return this.seriesBoundRec;
    }

    @NotNull
    public final List<List<List<List<Integer>>>> getStrokeCoordinates() {
        return this.strokeCoordinates;
    }

    public int hashCode() {
        return this.strokeCoordinates.hashCode() + ((this.seriesBoundRec.hashCode() + ((this.brokenDims.hashCode() + (this.maskData.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "VideoMattingResultData(maskData=" + this.maskData + ", brokenDims=" + this.brokenDims + ", seriesBoundRec=" + this.seriesBoundRec + ", strokeCoordinates=" + this.strokeCoordinates + ")";
    }
}
