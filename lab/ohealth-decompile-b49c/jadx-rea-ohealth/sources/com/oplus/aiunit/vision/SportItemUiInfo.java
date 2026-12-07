package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\"\u0010.R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b/\u0010\u0019R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010 \u001a\u0004\b,\u0010\u0019R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b1\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b'\u0010\u0019R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010-\u001a\u0004\b%\u0010.R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b*\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0013\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00104R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010 \u001a\u0004\b0\u0010\u0019R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b5\u00104¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/qdk;", "", "", "recordId", "", "sportMode", "sportName", "imageId", "", "startTime", "deviceImageId", "sportValue", "itemName", "sportDuration", "highLevelValue", "highLevelImage", "calories", "", "showBestIcon", "isRepeatRecord", "runItemName", "isFatMode", "<init>", "(Ljava/lang/String;ILjava/lang/String;IJLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZLjava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "g", "b", "I", "j", "c", "k", "d", "e", "J", CmcdData.OBJECT_TYPE_MANIFEST, "()J", "f", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", CmcdData.STREAM_TYPE_LIVE, CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "getShowBestIcon", "()Z", "n", "o", TtmlNode.TAG_P, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qdk, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportItemUiInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String recordId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int sportMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sportName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int imageId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long startTime;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer deviceImageId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sportValue;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemName;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sportDuration;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String highLevelValue;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer highLevelImage;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final String calories;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean showBestIcon;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean isRepeatRecord;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String runItemName;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final boolean isFatMode;

    public SportItemUiInfo(@NotNull String recordId, int i, @NotNull String sportName, int i2, long j, @Nullable Integer num, @NotNull String sportValue, @NotNull String itemName, @NotNull String sportDuration, @Nullable String str, @Nullable Integer num2, @Nullable String str2, boolean z, boolean z2, @NotNull String runItemName, boolean z3) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(sportValue, "sportValue");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(sportDuration, "sportDuration");
        Intrinsics.checkNotNullParameter(runItemName, "runItemName");
        this.recordId = recordId;
        this.sportMode = i;
        this.sportName = sportName;
        this.imageId = i2;
        this.startTime = j;
        this.deviceImageId = num;
        this.sportValue = sportValue;
        this.itemName = itemName;
        this.sportDuration = sportDuration;
        this.highLevelValue = str;
        this.highLevelImage = num2;
        this.calories = str2;
        this.showBestIcon = z;
        this.isRepeatRecord = z2;
        this.runItemName = runItemName;
        this.isFatMode = z3;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getCalories() {
        return this.calories;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getDeviceImageId() {
        return this.deviceImageId;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getHighLevelImage() {
        return this.highLevelImage;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getHighLevelValue() {
        return this.highLevelValue;
    }

    /* renamed from: e, reason: from getter */
    public final int getImageId() {
        return this.imageId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportItemUiInfo)) {
            return false;
        }
        SportItemUiInfo sportItemUiInfo = (SportItemUiInfo) other;
        return Intrinsics.areEqual(this.recordId, sportItemUiInfo.recordId) && this.sportMode == sportItemUiInfo.sportMode && Intrinsics.areEqual(this.sportName, sportItemUiInfo.sportName) && this.imageId == sportItemUiInfo.imageId && this.startTime == sportItemUiInfo.startTime && Intrinsics.areEqual(this.deviceImageId, sportItemUiInfo.deviceImageId) && Intrinsics.areEqual(this.sportValue, sportItemUiInfo.sportValue) && Intrinsics.areEqual(this.itemName, sportItemUiInfo.itemName) && Intrinsics.areEqual(this.sportDuration, sportItemUiInfo.sportDuration) && Intrinsics.areEqual(this.highLevelValue, sportItemUiInfo.highLevelValue) && Intrinsics.areEqual(this.highLevelImage, sportItemUiInfo.highLevelImage) && Intrinsics.areEqual(this.calories, sportItemUiInfo.calories) && this.showBestIcon == sportItemUiInfo.showBestIcon && this.isRepeatRecord == sportItemUiInfo.isRepeatRecord && Intrinsics.areEqual(this.runItemName, sportItemUiInfo.runItemName) && this.isFatMode == sportItemUiInfo.isFatMode;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getRecordId() {
        return this.recordId;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getRunItemName() {
        return this.runItemName;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.recordId.hashCode() * 31) + Integer.hashCode(this.sportMode)) * 31) + this.sportName.hashCode()) * 31) + Integer.hashCode(this.imageId)) * 31) + Long.hashCode(this.startTime)) * 31;
        Integer num = this.deviceImageId;
        int iHashCode2 = (((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.sportValue.hashCode()) * 31) + this.itemName.hashCode()) * 31) + this.sportDuration.hashCode()) * 31;
        String str = this.highLevelValue;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.highLevelImage;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.calories;
        return ((((((((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.showBestIcon)) * 31) + Boolean.hashCode(this.isRepeatRecord)) * 31) + this.runItemName.hashCode()) * 31) + Boolean.hashCode(this.isFatMode);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getSportDuration() {
        return this.sportDuration;
    }

    /* renamed from: j, reason: from getter */
    public final int getSportMode() {
        return this.sportMode;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getSportName() {
        return this.sportName;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getSportValue() {
        return this.sportValue;
    }

    /* renamed from: m, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getIsFatMode() {
        return this.isFatMode;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getIsRepeatRecord() {
        return this.isRepeatRecord;
    }

    @NotNull
    public String toString() {
        return "SportItemUiInfo(recordId=" + this.recordId + ", sportMode=" + this.sportMode + ", sportName=" + this.sportName + ", imageId=" + this.imageId + ", startTime=" + this.startTime + ", deviceImageId=" + this.deviceImageId + ", sportValue=" + this.sportValue + ", itemName=" + this.itemName + ", sportDuration=" + this.sportDuration + ", highLevelValue=" + this.highLevelValue + ", highLevelImage=" + this.highLevelImage + ", calories=" + this.calories + ", showBestIcon=" + this.showBestIcon + ", isRepeatRecord=" + this.isRepeatRecord + ", runItemName=" + this.runItemName + ", isFatMode=" + this.isFatMode + ")";
    }
}
