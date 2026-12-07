package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0018R4\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR4\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0014\u0010\u001b\"\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/omo;", "", "", "startDate", "", "Lkotlin/Pair;", "", "sunshineEntries", "manualEntries", "<init>", "(ILjava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "e", "(I)V", "Ljava/util/List;", "c", "()Ljava/util/List;", "f", "(Ljava/util/List;)V", "d", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.omo, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class VitaminChartData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int startDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public List<Pair<Integer, Float>> sunshineEntries;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public List<Pair<Integer, Float>> manualEntries;

    public VitaminChartData() {
        this(0, null, null, 7, null);
    }

    @NotNull
    public final List<Pair<Integer, Float>> a() {
        return this.manualEntries;
    }

    /* renamed from: b, reason: from getter */
    public final int getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final List<Pair<Integer, Float>> c() {
        return this.sunshineEntries;
    }

    public final void d(@NotNull List<Pair<Integer, Float>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.manualEntries = list;
    }

    public final void e(int i) {
        this.startDate = i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VitaminChartData)) {
            return false;
        }
        VitaminChartData vitaminChartData = (VitaminChartData) other;
        return this.startDate == vitaminChartData.startDate && Intrinsics.areEqual(this.sunshineEntries, vitaminChartData.sunshineEntries) && Intrinsics.areEqual(this.manualEntries, vitaminChartData.manualEntries);
    }

    public final void f(@NotNull List<Pair<Integer, Float>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sunshineEntries = list;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.startDate) * 31) + this.sunshineEntries.hashCode()) * 31) + this.manualEntries.hashCode();
    }

    @NotNull
    public String toString() {
        return "VitaminChartData(startDate=" + this.startDate + ", sunshineEntries=" + this.sunshineEntries + ", manualEntries=" + this.manualEntries + ")";
    }

    public VitaminChartData(int i, @NotNull List<Pair<Integer, Float>> sunshineEntries, @NotNull List<Pair<Integer, Float>> manualEntries) {
        Intrinsics.checkNotNullParameter(sunshineEntries, "sunshineEntries");
        Intrinsics.checkNotNullParameter(manualEntries, "manualEntries");
        this.startDate = i;
        this.sunshineEntries = sunshineEntries;
        this.manualEntries = manualEntries;
    }

    public /* synthetic */ VitaminChartData(int i, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
