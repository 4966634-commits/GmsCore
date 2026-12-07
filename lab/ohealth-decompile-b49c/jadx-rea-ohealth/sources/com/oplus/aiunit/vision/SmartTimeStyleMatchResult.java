package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/nhj;", "", "", "Lcom/oplus/aiunit/vision/nab;", "matchedList", "", "unmatchedImageKeys", "Lcom/oplus/aiunit/vision/jhj;", "imageUpdates", "versionTag", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "()Ljava/util/List;", "getUnmatchedImageKeys", "c", "d", "Ljava/lang/String;", "getVersionTag", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.nhj, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SmartTimeStyleMatchResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<MatchedTimeStyleItem> matchedList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> unmatchedImageKeys;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SmartTimeImageUpdate> imageUpdates;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String versionTag;

    public SmartTimeStyleMatchResult(@NotNull List<MatchedTimeStyleItem> matchedList, @NotNull List<String> unmatchedImageKeys, @NotNull List<SmartTimeImageUpdate> imageUpdates, @Nullable String str) {
        Intrinsics.checkNotNullParameter(matchedList, "matchedList");
        Intrinsics.checkNotNullParameter(unmatchedImageKeys, "unmatchedImageKeys");
        Intrinsics.checkNotNullParameter(imageUpdates, "imageUpdates");
        this.matchedList = matchedList;
        this.unmatchedImageKeys = unmatchedImageKeys;
        this.imageUpdates = imageUpdates;
        this.versionTag = str;
    }

    @NotNull
    public final List<SmartTimeImageUpdate> a() {
        return this.imageUpdates;
    }

    @NotNull
    public final List<MatchedTimeStyleItem> b() {
        return this.matchedList;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartTimeStyleMatchResult)) {
            return false;
        }
        SmartTimeStyleMatchResult smartTimeStyleMatchResult = (SmartTimeStyleMatchResult) other;
        return Intrinsics.areEqual(this.matchedList, smartTimeStyleMatchResult.matchedList) && Intrinsics.areEqual(this.unmatchedImageKeys, smartTimeStyleMatchResult.unmatchedImageKeys) && Intrinsics.areEqual(this.imageUpdates, smartTimeStyleMatchResult.imageUpdates) && Intrinsics.areEqual(this.versionTag, smartTimeStyleMatchResult.versionTag);
    }

    public int hashCode() {
        int iHashCode = ((((this.matchedList.hashCode() * 31) + this.unmatchedImageKeys.hashCode()) * 31) + this.imageUpdates.hashCode()) * 31;
        String str = this.versionTag;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "SmartTimeStyleMatchResult(matchedList=" + this.matchedList + ", unmatchedImageKeys=" + this.unmatchedImageKeys + ", imageUpdates=" + this.imageUpdates + ", versionTag=" + this.versionTag + ")";
    }

    public /* synthetic */ SmartTimeStyleMatchResult(List list, List list2, List list3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3, (i & 8) != 0 ? null : str);
    }
}
