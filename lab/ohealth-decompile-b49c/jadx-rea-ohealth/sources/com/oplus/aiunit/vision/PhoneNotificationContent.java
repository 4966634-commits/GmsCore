package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/pfe;", "", "", DBHealthReviewPlan.TITLE, "contentText", "subText", "", "requestPromoted", "showWhen", "useLargeSportIcon", "attachCustomCard", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "f", "b", "c", "e", "d", "Z", "()Z", "g", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.pfe, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class PhoneNotificationContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String contentText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String subText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean requestPromoted;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showWhen;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean useLargeSportIcon;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean attachCustomCard;

    public PhoneNotificationContent(@NotNull String title, @Nullable String str, @Nullable String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.contentText = str;
        this.subText = str2;
        this.requestPromoted = z;
        this.showWhen = z2;
        this.useLargeSportIcon = z3;
        this.attachCustomCard = z4;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAttachCustomCard() {
        return this.attachCustomCard;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getContentText() {
        return this.contentText;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getRequestPromoted() {
        return this.requestPromoted;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShowWhen() {
        return this.showWhen;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneNotificationContent)) {
            return false;
        }
        PhoneNotificationContent phoneNotificationContent = (PhoneNotificationContent) other;
        return Intrinsics.areEqual(this.title, phoneNotificationContent.title) && Intrinsics.areEqual(this.contentText, phoneNotificationContent.contentText) && Intrinsics.areEqual(this.subText, phoneNotificationContent.subText) && this.requestPromoted == phoneNotificationContent.requestPromoted && this.showWhen == phoneNotificationContent.showWhen && this.useLargeSportIcon == phoneNotificationContent.useLargeSportIcon && this.attachCustomCard == phoneNotificationContent.attachCustomCard;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getUseLargeSportIcon() {
        return this.useLargeSportIcon;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.contentText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subText;
        return ((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.requestPromoted)) * 31) + Boolean.hashCode(this.showWhen)) * 31) + Boolean.hashCode(this.useLargeSportIcon)) * 31) + Boolean.hashCode(this.attachCustomCard);
    }

    @NotNull
    public String toString() {
        return "PhoneNotificationContent(title=" + this.title + ", contentText=" + this.contentText + ", subText=" + this.subText + ", requestPromoted=" + this.requestPromoted + ", showWhen=" + this.showWhen + ", useLargeSportIcon=" + this.useLargeSportIcon + ", attachCustomCard=" + this.attachCustomCard + ")";
    }
}
