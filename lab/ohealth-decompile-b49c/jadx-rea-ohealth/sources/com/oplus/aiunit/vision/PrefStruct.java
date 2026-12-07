package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/oue;", "", "", DBHealthReviewPlan.TITLE, "summary", "assignment", "", "isCheck", "isVisible", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "getAssignment", "d", "Z", "()Z", "e", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.oue, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class PrefStruct {
    public static final int f = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String summary;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String assignment;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isCheck;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isVisible;

    public PrefStruct(@NotNull String title, @NotNull String summary, @NotNull String assignment, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        this.title = title;
        this.summary = summary;
        this.assignment = assignment;
        this.isCheck = z;
        this.isVisible = z2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsCheck() {
        return this.isCheck;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrefStruct)) {
            return false;
        }
        PrefStruct prefStruct = (PrefStruct) other;
        return Intrinsics.areEqual(this.title, prefStruct.title) && Intrinsics.areEqual(this.summary, prefStruct.summary) && Intrinsics.areEqual(this.assignment, prefStruct.assignment) && this.isCheck == prefStruct.isCheck && this.isVisible == prefStruct.isVisible;
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.summary.hashCode()) * 31) + this.assignment.hashCode()) * 31) + Boolean.hashCode(this.isCheck)) * 31) + Boolean.hashCode(this.isVisible);
    }

    @NotNull
    public String toString() {
        return "PrefStruct(title=" + this.title + ", summary=" + this.summary + ", assignment=" + this.assignment + ", isCheck=" + this.isCheck + ", isVisible=" + this.isVisible + ")";
    }

    public /* synthetic */ PrefStruct(String str, String str2, String str3, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? true : z, (i & 16) != 0 ? true : z2);
    }
}
