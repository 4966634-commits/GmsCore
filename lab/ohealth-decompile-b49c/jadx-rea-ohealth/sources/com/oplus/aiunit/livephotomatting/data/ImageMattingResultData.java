package com.oplus.aiunit.livephotomatting.data;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class ImageMattingResultData {

    @NotNull
    private final List<Integer> brokenDims;

    @NotNull
    private final String maskData;
    private final int mattingIndex;

    @NotNull
    private final List<List<Integer>> strokeCoordinates;

    /* JADX WARN: Multi-variable type inference failed */
    public ImageMattingResultData(int i, @NotNull String maskData, @NotNull List<Integer> brokenDims, @NotNull List<? extends List<Integer>> strokeCoordinates) {
        Intrinsics.checkNotNullParameter(maskData, "maskData");
        Intrinsics.checkNotNullParameter(brokenDims, "brokenDims");
        Intrinsics.checkNotNullParameter(strokeCoordinates, "strokeCoordinates");
        this.mattingIndex = i;
        this.maskData = maskData;
        this.brokenDims = brokenDims;
        this.strokeCoordinates = strokeCoordinates;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageMattingResultData copy$default(ImageMattingResultData imageMattingResultData, int i, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = imageMattingResultData.mattingIndex;
        }
        if ((i2 & 2) != 0) {
            str = imageMattingResultData.maskData;
        }
        if ((i2 & 4) != 0) {
            list = imageMattingResultData.brokenDims;
        }
        if ((i2 & 8) != 0) {
            list2 = imageMattingResultData.strokeCoordinates;
        }
        return imageMattingResultData.copy(i, str, list, list2);
    }

    public final int component1() {
        return this.mattingIndex;
    }

    @NotNull
    public final String component2() {
        return this.maskData;
    }

    @NotNull
    public final List<Integer> component3() {
        return this.brokenDims;
    }

    @NotNull
    public final List<List<Integer>> component4() {
        return this.strokeCoordinates;
    }

    @NotNull
    public final ImageMattingResultData copy(int i, @NotNull String maskData, @NotNull List<Integer> brokenDims, @NotNull List<? extends List<Integer>> strokeCoordinates) {
        Intrinsics.checkNotNullParameter(maskData, "maskData");
        Intrinsics.checkNotNullParameter(brokenDims, "brokenDims");
        Intrinsics.checkNotNullParameter(strokeCoordinates, "strokeCoordinates");
        return new ImageMattingResultData(i, maskData, brokenDims, strokeCoordinates);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageMattingResultData)) {
            return false;
        }
        ImageMattingResultData imageMattingResultData = (ImageMattingResultData) obj;
        return this.mattingIndex == imageMattingResultData.mattingIndex && Intrinsics.areEqual(this.maskData, imageMattingResultData.maskData) && Intrinsics.areEqual(this.brokenDims, imageMattingResultData.brokenDims) && Intrinsics.areEqual(this.strokeCoordinates, imageMattingResultData.strokeCoordinates);
    }

    @NotNull
    public final List<Integer> getBrokenDims() {
        return this.brokenDims;
    }

    @NotNull
    public final String getMaskData() {
        return this.maskData;
    }

    public final int getMattingIndex() {
        return this.mattingIndex;
    }

    @NotNull
    public final List<List<Integer>> getStrokeCoordinates() {
        return this.strokeCoordinates;
    }

    public int hashCode() {
        return this.strokeCoordinates.hashCode() + ((this.brokenDims.hashCode() + ((this.maskData.hashCode() + (Integer.hashCode(this.mattingIndex) * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "ImageMattingResultData(mattingIndex=" + this.mattingIndex + ", maskData=" + this.maskData + ", brokenDims=" + this.brokenDims + ", strokeCoordinates=" + this.strokeCoordinates + ")";
    }
}
