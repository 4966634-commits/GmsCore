package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\b\u0010\"R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010\u0014R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0019\u001a\u0004\b(\u0010\u0012R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u0012R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/e1l;", "", "", "accountNick", "avatarUrl", "", "fatReduceHr", "", "isShowNoData", "recordCount", "hasEvaluate", "generalReview", "mentorInfo", "", "items", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZIZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getAccountNick", "b", "getAvatarUrl", "c", "I", "getFatReduceHr", "d", "Z", "()Z", "e", "getRecordCount", "f", "getHasEvaluate", "g", "getGeneralReview", CmcdData.STREAMING_FORMAT_HLS, "getMentorInfo", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.e1l, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportsHomeGeneralReviewBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accountNick;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String avatarUrl;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int fatReduceHr;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isShowNoData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int recordCount;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean hasEvaluate;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String generalReview;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mentorInfo;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Object> items;

    public SportsHomeGeneralReviewBean() {
        this(null, null, 0, false, 0, false, null, null, null, 511, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportsHomeGeneralReviewBean)) {
            return false;
        }
        SportsHomeGeneralReviewBean sportsHomeGeneralReviewBean = (SportsHomeGeneralReviewBean) other;
        return Intrinsics.areEqual(this.accountNick, sportsHomeGeneralReviewBean.accountNick) && Intrinsics.areEqual(this.avatarUrl, sportsHomeGeneralReviewBean.avatarUrl) && this.fatReduceHr == sportsHomeGeneralReviewBean.fatReduceHr && this.isShowNoData == sportsHomeGeneralReviewBean.isShowNoData && this.recordCount == sportsHomeGeneralReviewBean.recordCount && this.hasEvaluate == sportsHomeGeneralReviewBean.hasEvaluate && Intrinsics.areEqual(this.generalReview, sportsHomeGeneralReviewBean.generalReview) && Intrinsics.areEqual(this.mentorInfo, sportsHomeGeneralReviewBean.mentorInfo) && Intrinsics.areEqual(this.items, sportsHomeGeneralReviewBean.items);
    }

    public int hashCode() {
        return (((((((((((((((this.accountNick.hashCode() * 31) + this.avatarUrl.hashCode()) * 31) + Integer.hashCode(this.fatReduceHr)) * 31) + Boolean.hashCode(this.isShowNoData)) * 31) + Integer.hashCode(this.recordCount)) * 31) + Boolean.hashCode(this.hasEvaluate)) * 31) + this.generalReview.hashCode()) * 31) + this.mentorInfo.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportsHomeGeneralReviewBean(accountNick=" + this.accountNick + ", avatarUrl=" + this.avatarUrl + ", fatReduceHr=" + this.fatReduceHr + ", isShowNoData=" + this.isShowNoData + ", recordCount=" + this.recordCount + ", hasEvaluate=" + this.hasEvaluate + ", generalReview=" + this.generalReview + ", mentorInfo=" + this.mentorInfo + ", items=" + this.items + ")";
    }

    public SportsHomeGeneralReviewBean(@NotNull String accountNick, @NotNull String avatarUrl, int i, boolean z, int i2, boolean z2, @NotNull String generalReview, @NotNull String mentorInfo, @NotNull List<Object> items) {
        Intrinsics.checkNotNullParameter(accountNick, "accountNick");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(generalReview, "generalReview");
        Intrinsics.checkNotNullParameter(mentorInfo, "mentorInfo");
        Intrinsics.checkNotNullParameter(items, "items");
        this.accountNick = accountNick;
        this.avatarUrl = avatarUrl;
        this.fatReduceHr = i;
        this.isShowNoData = z;
        this.recordCount = i2;
        this.hasEvaluate = z2;
        this.generalReview = generalReview;
        this.mentorInfo = mentorInfo;
        this.items = items;
    }

    public /* synthetic */ SportsHomeGeneralReviewBean(String str, String str2, int i, boolean z, int i2, boolean z2, String str3, String str4, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? "" : str3, (i3 & 128) != 0 ? "" : str4, (i3 & 256) != 0 ? new ArrayList() : list);
    }
}
