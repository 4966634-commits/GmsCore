package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0017\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/gkn;", "", "", DBHealthReviewPlan.TITLE, "leftData", "rightData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "setTitle", "(Ljava/lang/String;)V", "b", "setLeftData", "setRightData", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.gkn, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class TouchdownBalanceEvaluationCriteriaBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public String leftData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public String rightData;

    public TouchdownBalanceEvaluationCriteriaBean(@NotNull String title, @NotNull String leftData, @NotNull String rightData) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(leftData, "leftData");
        Intrinsics.checkNotNullParameter(rightData, "rightData");
        this.title = title;
        this.leftData = leftData;
        this.rightData = rightData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLeftData() {
        return this.leftData;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRightData() {
        return this.rightData;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TouchdownBalanceEvaluationCriteriaBean)) {
            return false;
        }
        TouchdownBalanceEvaluationCriteriaBean touchdownBalanceEvaluationCriteriaBean = (TouchdownBalanceEvaluationCriteriaBean) other;
        return Intrinsics.areEqual(this.title, touchdownBalanceEvaluationCriteriaBean.title) && Intrinsics.areEqual(this.leftData, touchdownBalanceEvaluationCriteriaBean.leftData) && Intrinsics.areEqual(this.rightData, touchdownBalanceEvaluationCriteriaBean.rightData);
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.leftData.hashCode()) * 31) + this.rightData.hashCode();
    }

    @NotNull
    public String toString() {
        return "TouchdownBalanceEvaluationCriteriaBean(title=" + this.title + ", leftData=" + this.leftData + ", rightData=" + this.rightData + ")";
    }
}
