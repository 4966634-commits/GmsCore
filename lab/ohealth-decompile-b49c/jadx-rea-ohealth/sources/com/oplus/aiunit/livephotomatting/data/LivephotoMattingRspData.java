package com.oplus.aiunit.livephotomatting.data;

import androidx.annotation.Keep;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class LivephotoMattingRspData {

    @NotNull
    private final String dstType;

    @Nullable
    private final Map<String, Object> extension;

    @Nullable
    private final List<ImageMattingResultData> imageMattingResult;

    @NotNull
    private final VideoMattingResultData videoMattingResult;

    public LivephotoMattingRspData(@NotNull String dstType, @Nullable List<ImageMattingResultData> list, @NotNull VideoMattingResultData videoMattingResult, @Nullable Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(dstType, "dstType");
        Intrinsics.checkNotNullParameter(videoMattingResult, "videoMattingResult");
        this.dstType = dstType;
        this.imageMattingResult = list;
        this.videoMattingResult = videoMattingResult;
        this.extension = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LivephotoMattingRspData copy$default(LivephotoMattingRspData livephotoMattingRspData, String str, List list, VideoMattingResultData videoMattingResultData, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = livephotoMattingRspData.dstType;
        }
        if ((i & 2) != 0) {
            list = livephotoMattingRspData.imageMattingResult;
        }
        if ((i & 4) != 0) {
            videoMattingResultData = livephotoMattingRspData.videoMattingResult;
        }
        if ((i & 8) != 0) {
            map = livephotoMattingRspData.extension;
        }
        return livephotoMattingRspData.copy(str, list, videoMattingResultData, map);
    }

    @NotNull
    public final String component1() {
        return this.dstType;
    }

    @Nullable
    public final List<ImageMattingResultData> component2() {
        return this.imageMattingResult;
    }

    @NotNull
    public final VideoMattingResultData component3() {
        return this.videoMattingResult;
    }

    @Nullable
    public final Map<String, Object> component4() {
        return this.extension;
    }

    @NotNull
    public final LivephotoMattingRspData copy(@NotNull String dstType, @Nullable List<ImageMattingResultData> list, @NotNull VideoMattingResultData videoMattingResult, @Nullable Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(dstType, "dstType");
        Intrinsics.checkNotNullParameter(videoMattingResult, "videoMattingResult");
        return new LivephotoMattingRspData(dstType, list, videoMattingResult, map);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LivephotoMattingRspData)) {
            return false;
        }
        LivephotoMattingRspData livephotoMattingRspData = (LivephotoMattingRspData) obj;
        return Intrinsics.areEqual(this.dstType, livephotoMattingRspData.dstType) && Intrinsics.areEqual(this.imageMattingResult, livephotoMattingRspData.imageMattingResult) && Intrinsics.areEqual(this.videoMattingResult, livephotoMattingRspData.videoMattingResult) && Intrinsics.areEqual(this.extension, livephotoMattingRspData.extension);
    }

    @NotNull
    public final String getDstType() {
        return this.dstType;
    }

    @Nullable
    public final Map<String, Object> getExtension() {
        return this.extension;
    }

    @Nullable
    public final List<ImageMattingResultData> getImageMattingResult() {
        return this.imageMattingResult;
    }

    @NotNull
    public final VideoMattingResultData getVideoMattingResult() {
        return this.videoMattingResult;
    }

    public int hashCode() {
        int iHashCode = this.dstType.hashCode() * 31;
        List<ImageMattingResultData> list = this.imageMattingResult;
        int iHashCode2 = (this.videoMattingResult.hashCode() + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        Map<String, Object> map = this.extension;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LivephotoMattingRspData(dstType=" + this.dstType + ", imageMattingResult=" + this.imageMattingResult + ", videoMattingResult=" + this.videoMattingResult + ", extension=" + this.extension + ")";
    }

    public /* synthetic */ LivephotoMattingRspData(String str, List list, VideoMattingResultData videoMattingResultData, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, videoMattingResultData, (i & 8) != 0 ? null : map);
    }
}
