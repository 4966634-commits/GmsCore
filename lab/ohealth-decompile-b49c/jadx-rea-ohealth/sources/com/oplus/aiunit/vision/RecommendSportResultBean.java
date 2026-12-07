package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.recommend.bean.Data2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/ztf;", "", "", "sportName", "duration", "durationDetail", "hr", "Lcom/heytap/sports/recommend/bean/Data2;", TtmlNode.ATTR_TTS_ORIGIN, "", "supportsFatmax", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/sports/recommend/bean/Data2;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "d", "b", "c", "getDurationDetail", "e", "Lcom/heytap/sports/recommend/bean/Data2;", "()Lcom/heytap/sports/recommend/bean/Data2;", "f", "Z", "()Z", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ztf, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RecommendSportResultBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sportName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String duration;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String durationDetail;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String hr;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Data2 origin;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean supportsFatmax;

    public RecommendSportResultBean(@NotNull String sportName, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull Data2 origin, boolean z) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.sportName = sportName;
        this.duration = str;
        this.durationDetail = str2;
        this.hr = str3;
        this.origin = origin;
        this.supportsFatmax = z;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getHr() {
        return this.hr;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Data2 getOrigin() {
        return this.origin;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSportName() {
        return this.sportName;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getSupportsFatmax() {
        return this.supportsFatmax;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendSportResultBean)) {
            return false;
        }
        RecommendSportResultBean recommendSportResultBean = (RecommendSportResultBean) other;
        return Intrinsics.areEqual(this.sportName, recommendSportResultBean.sportName) && Intrinsics.areEqual(this.duration, recommendSportResultBean.duration) && Intrinsics.areEqual(this.durationDetail, recommendSportResultBean.durationDetail) && Intrinsics.areEqual(this.hr, recommendSportResultBean.hr) && Intrinsics.areEqual(this.origin, recommendSportResultBean.origin) && this.supportsFatmax == recommendSportResultBean.supportsFatmax;
    }

    public int hashCode() {
        int iHashCode = this.sportName.hashCode() * 31;
        String str = this.duration;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.durationDetail;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.hr;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.origin.hashCode()) * 31) + Boolean.hashCode(this.supportsFatmax);
    }

    @NotNull
    public String toString() {
        return "RecommendSportResultBean(sportName=" + this.sportName + ", duration=" + this.duration + ", durationDetail=" + this.durationDetail + ", hr=" + this.hr + ", origin=" + this.origin + ", supportsFatmax=" + this.supportsFatmax + ")";
    }
}
