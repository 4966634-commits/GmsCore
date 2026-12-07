package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/dkk;", "", "", "sportName", "primaryText", "secondaryText", "", "primaryIsDuration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "d", "Z", "getPrimaryIsDuration", "()Z", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.dkk, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class SportRecordEndSummary {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sportName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primaryText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String secondaryText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean primaryIsDuration;

    public SportRecordEndSummary(@NotNull String sportName, @NotNull String primaryText, @NotNull String secondaryText, boolean z) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
        this.sportName = sportName;
        this.primaryText = primaryText;
        this.secondaryText = secondaryText;
        this.primaryIsDuration = z;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSecondaryText() {
        return this.secondaryText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSportName() {
        return this.sportName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportRecordEndSummary)) {
            return false;
        }
        SportRecordEndSummary sportRecordEndSummary = (SportRecordEndSummary) other;
        return Intrinsics.areEqual(this.sportName, sportRecordEndSummary.sportName) && Intrinsics.areEqual(this.primaryText, sportRecordEndSummary.primaryText) && Intrinsics.areEqual(this.secondaryText, sportRecordEndSummary.secondaryText) && this.primaryIsDuration == sportRecordEndSummary.primaryIsDuration;
    }

    public int hashCode() {
        return (((((this.sportName.hashCode() * 31) + this.primaryText.hashCode()) * 31) + this.secondaryText.hashCode()) * 31) + Boolean.hashCode(this.primaryIsDuration);
    }

    @NotNull
    public String toString() {
        return "SportRecordEndSummary(sportName=" + this.sportName + ", primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ", primaryIsDuration=" + this.primaryIsDuration + ")";
    }
}
