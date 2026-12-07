package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.data.SymptomType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/tzl;", "", "", "createTime", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "symptomType", "<init>", "(JLcom/heytap/health/menstrual_period/data/SymptomType;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "b", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "()Lcom/heytap/health/menstrual_period/data/SymptomType;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.tzl, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class SymptomWithTime {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long createTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SymptomType symptomType;

    public SymptomWithTime(long j, @NotNull SymptomType symptomType) {
        Intrinsics.checkNotNullParameter(symptomType, "symptomType");
        this.createTime = j;
        this.symptomType = symptomType;
    }

    /* renamed from: a, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SymptomType getSymptomType() {
        return this.symptomType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SymptomWithTime)) {
            return false;
        }
        SymptomWithTime symptomWithTime = (SymptomWithTime) other;
        return this.createTime == symptomWithTime.createTime && Intrinsics.areEqual(this.symptomType, symptomWithTime.symptomType);
    }

    public int hashCode() {
        return (Long.hashCode(this.createTime) * 31) + this.symptomType.hashCode();
    }

    @NotNull
    public String toString() {
        return "SymptomWithTime(createTime=" + this.createTime + ", symptomType=" + this.symptomType + ")";
    }
}
