package com.oplus.aiunit.livephotomatting.data;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class ImageMattingResultRspData {

    @Nullable
    private final String bucketName;

    @NotNull
    private final List<ImageMattingResultData> imageMattingResult;

    @Nullable
    private final String objId;

    public ImageMattingResultRspData(@NotNull List<ImageMattingResultData> imageMattingResult, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(imageMattingResult, "imageMattingResult");
        this.imageMattingResult = imageMattingResult;
        this.objId = str;
        this.bucketName = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageMattingResultRspData copy$default(ImageMattingResultRspData imageMattingResultRspData, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = imageMattingResultRspData.imageMattingResult;
        }
        if ((i & 2) != 0) {
            str = imageMattingResultRspData.objId;
        }
        if ((i & 4) != 0) {
            str2 = imageMattingResultRspData.bucketName;
        }
        return imageMattingResultRspData.copy(list, str, str2);
    }

    @NotNull
    public final List<ImageMattingResultData> component1() {
        return this.imageMattingResult;
    }

    @Nullable
    public final String component2() {
        return this.objId;
    }

    @Nullable
    public final String component3() {
        return this.bucketName;
    }

    @NotNull
    public final ImageMattingResultRspData copy(@NotNull List<ImageMattingResultData> imageMattingResult, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(imageMattingResult, "imageMattingResult");
        return new ImageMattingResultRspData(imageMattingResult, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageMattingResultRspData)) {
            return false;
        }
        ImageMattingResultRspData imageMattingResultRspData = (ImageMattingResultRspData) obj;
        return Intrinsics.areEqual(this.imageMattingResult, imageMattingResultRspData.imageMattingResult) && Intrinsics.areEqual(this.objId, imageMattingResultRspData.objId) && Intrinsics.areEqual(this.bucketName, imageMattingResultRspData.bucketName);
    }

    @Nullable
    public final String getBucketName() {
        return this.bucketName;
    }

    @NotNull
    public final List<ImageMattingResultData> getImageMattingResult() {
        return this.imageMattingResult;
    }

    @Nullable
    public final String getObjId() {
        return this.objId;
    }

    public int hashCode() {
        int iHashCode = this.imageMattingResult.hashCode() * 31;
        String str = this.objId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bucketName;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImageMattingResultRspData(imageMattingResult=" + this.imageMattingResult + ", objId=" + this.objId + ", bucketName=" + this.bucketName + ")";
    }

    public /* synthetic */ ImageMattingResultRspData(List list, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }
}
