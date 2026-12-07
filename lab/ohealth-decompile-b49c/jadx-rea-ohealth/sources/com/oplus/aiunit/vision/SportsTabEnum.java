package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R+\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b$\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b%\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b&\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b \u0010\u001d¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/g3l;", "", "", "fragmentTabKey", "fragmentHomeCardBg", "", "responseCode", "Lkotlin/Triple;", "statistics", "sportName", "sportIcon", "sportRecordName", "allStatisticTrack", "moreRecordsTrack", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Lkotlin/Triple;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Ljava/lang/String;", "e", "d", "Lkotlin/Triple;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lkotlin/Triple;", "g", "f", CmcdData.STREAMING_FORMAT_HLS, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.g3l, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportsTabEnum {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int fragmentTabKey;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer fragmentHomeCardBg;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String responseCode;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Triple<Integer, Integer, Integer> statistics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer sportName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer sportIcon;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer sportRecordName;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer allStatisticTrack;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer moreRecordsTrack;

    public SportsTabEnum(int i, @Nullable Integer num, @Nullable String str, @Nullable Triple<Integer, Integer, Integer> triple, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5, @Nullable Integer num6) {
        this.fragmentTabKey = i;
        this.fragmentHomeCardBg = num;
        this.responseCode = str;
        this.statistics = triple;
        this.sportName = num2;
        this.sportIcon = num3;
        this.sportRecordName = num4;
        this.allStatisticTrack = num5;
        this.moreRecordsTrack = num6;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Integer getAllStatisticTrack() {
        return this.allStatisticTrack;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getFragmentHomeCardBg() {
        return this.fragmentHomeCardBg;
    }

    /* renamed from: c, reason: from getter */
    public final int getFragmentTabKey() {
        return this.fragmentTabKey;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Integer getMoreRecordsTrack() {
        return this.moreRecordsTrack;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportsTabEnum)) {
            return false;
        }
        SportsTabEnum sportsTabEnum = (SportsTabEnum) other;
        return this.fragmentTabKey == sportsTabEnum.fragmentTabKey && Intrinsics.areEqual(this.fragmentHomeCardBg, sportsTabEnum.fragmentHomeCardBg) && Intrinsics.areEqual(this.responseCode, sportsTabEnum.responseCode) && Intrinsics.areEqual(this.statistics, sportsTabEnum.statistics) && Intrinsics.areEqual(this.sportName, sportsTabEnum.sportName) && Intrinsics.areEqual(this.sportIcon, sportsTabEnum.sportIcon) && Intrinsics.areEqual(this.sportRecordName, sportsTabEnum.sportRecordName) && Intrinsics.areEqual(this.allStatisticTrack, sportsTabEnum.allStatisticTrack) && Intrinsics.areEqual(this.moreRecordsTrack, sportsTabEnum.moreRecordsTrack);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final Integer getSportIcon() {
        return this.sportIcon;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Integer getSportName() {
        return this.sportName;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final Integer getSportRecordName() {
        return this.sportRecordName;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.fragmentTabKey) * 31;
        Integer num = this.fragmentHomeCardBg;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.responseCode;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Triple<Integer, Integer, Integer> triple = this.statistics;
        int iHashCode4 = (iHashCode3 + (triple == null ? 0 : triple.hashCode())) * 31;
        Integer num2 = this.sportName;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.sportIcon;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.sportRecordName;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.allStatisticTrack;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.moreRecordsTrack;
        return iHashCode8 + (num6 != null ? num6.hashCode() : 0);
    }

    @Nullable
    public final Triple<Integer, Integer, Integer> i() {
        return this.statistics;
    }

    @NotNull
    public String toString() {
        return "SportsTabEnum(fragmentTabKey=" + this.fragmentTabKey + ", fragmentHomeCardBg=" + this.fragmentHomeCardBg + ", responseCode=" + this.responseCode + ", statistics=" + this.statistics + ", sportName=" + this.sportName + ", sportIcon=" + this.sportIcon + ", sportRecordName=" + this.sportRecordName + ", allStatisticTrack=" + this.allStatisticTrack + ", moreRecordsTrack=" + this.moreRecordsTrack + ")";
    }
}
