package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010JJ\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(\"\u0004\b)\u0010*R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/xh4;", "", "", "startDate", "endDate", "", "Lcom/oplus/aiunit/vision/rbe;", TypedValues.CycleType.S_WAVE_PERIOD, "Lcom/oplus/aiunit/vision/zzd;", "ovulation", "", "isPredict", "<init>", "(JJLjava/util/List;Lcom/oplus/aiunit/vision/zzd;Z)V", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJLjava/util/List;Lcom/oplus/aiunit/vision/zzd;Z)Lcom/oplus/aiunit/vision/xh4;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "J", "f", "()J", "k", "(J)V", "b", "c", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/List;", "e", "()Ljava/util/List;", "j", "(Ljava/util/List;)V", "d", "Lcom/oplus/aiunit/vision/zzd;", "()Lcom/oplus/aiunit/vision/zzd;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/zzd;)V", "Z", "g", "()Z", "menstrual_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.xh4, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class Cycle {

    /* renamed from: a, reason: from kotlin metadata */
    public long startDate;

    /* renamed from: b, reason: from kotlin metadata */
    public long endDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public List<Period> period;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public zzd ovulation;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean isPredict;

    public Cycle(long j, long j2, @NotNull List<Period> period, @Nullable zzd zzdVar, boolean z) {
        Intrinsics.checkNotNullParameter(period, "period");
        this.startDate = j;
        this.endDate = j2;
        this.period = period;
        this.ovulation = zzdVar;
        this.isPredict = z;
    }

    public static /* synthetic */ Cycle b(Cycle cycle, long j, long j2, List list, zzd zzdVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = cycle.startDate;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = cycle.endDate;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            list = cycle.period;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            zzdVar = cycle.ovulation;
        }
        zzd zzdVar2 = zzdVar;
        if ((i & 16) != 0) {
            z = cycle.isPredict;
        }
        return cycle.a(j3, j4, list2, zzdVar2, z);
    }

    @NotNull
    public final Cycle a(long startDate, long endDate, @NotNull List<Period> period, @Nullable zzd ovulation, boolean isPredict) {
        Intrinsics.checkNotNullParameter(period, "period");
        return new Cycle(startDate, endDate, period, ovulation, isPredict);
    }

    /* renamed from: c, reason: from getter */
    public final long getEndDate() {
        return this.endDate;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final zzd getOvulation() {
        return this.ovulation;
    }

    @NotNull
    public final List<Period> e() {
        return this.period;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cycle)) {
            return false;
        }
        Cycle cycle = (Cycle) other;
        return this.startDate == cycle.startDate && this.endDate == cycle.endDate && Intrinsics.areEqual(this.period, cycle.period) && Intrinsics.areEqual(this.ovulation, cycle.ovulation) && this.isPredict == cycle.isPredict;
    }

    /* renamed from: f, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsPredict() {
        return this.isPredict;
    }

    public final void h(long j) {
        this.endDate = j;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.startDate) * 31) + Long.hashCode(this.endDate)) * 31) + this.period.hashCode()) * 31;
        zzd zzdVar = this.ovulation;
        return ((iHashCode + (zzdVar == null ? 0 : zzdVar.hashCode())) * 31) + Boolean.hashCode(this.isPredict);
    }

    public final void i(@Nullable zzd zzdVar) {
        this.ovulation = zzdVar;
    }

    public final void j(@NotNull List<Period> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.period = list;
    }

    public final void k(long j) {
        this.startDate = j;
    }

    @NotNull
    public String toString() {
        String str = "Cycle(startDate=" + y45.A(this.startDate, null, 1, null) + Consistents.CONTACT_DOS + "endDate=" + y45.A(this.endDate, null, 1, null) + Consistents.CONTACT_DOS + "\nperiod=" + this.period + Consistents.CONTACT_DOS + "\novulation=" + this.ovulation + ",isPredict:" + this.isPredict + ")";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public /* synthetic */ Cycle(long j, long j2, List list, zzd zzdVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, list, (i & 8) != 0 ? null : zzdVar, (i & 16) != 0 ? false : z);
    }
}
