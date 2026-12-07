package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0012B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/v80;", "", "Lcom/oplus/aiunit/vision/v80$a;", "durationData", "caloriesData", "countData", "<init>", "(Lcom/oplus/aiunit/vision/v80$a;Lcom/oplus/aiunit/vision/v80$a;Lcom/oplus/aiunit/vision/v80$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/v80$a;", "c", "()Lcom/oplus/aiunit/vision/v80$a;", "b", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.v80, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class AllSportModeChatBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final a durationData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final a caloriesData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final a countData;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00070\u0006¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R/\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u000e\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/v80$a;", "", "", "type", "", "value", "", "Lkotlin/Triple;", "", "Landroidx/compose/ui/graphics/Color;", "", "sportList", "<init>", "(IDLjava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "()I", "D", "c", "()D", "setValue", "(D)V", "Ljava/util/List;", "()Ljava/util/List;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.v80$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int type;

        /* renamed from: b, reason: from kotlin metadata */
        public double value;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<Triple<Float, Color, String>> sportList;

        public a(int i, double d, @NotNull List<Triple<Float, Color, String>> sportList) {
            Intrinsics.checkNotNullParameter(sportList, "sportList");
            this.type = i;
            this.value = d;
            this.sportList = sportList;
        }

        @NotNull
        public final List<Triple<Float, Color, String>> a() {
            return this.sportList;
        }

        /* renamed from: b, reason: from getter */
        public final int getType() {
            return this.type;
        }

        /* renamed from: c, reason: from getter */
        public final double getValue() {
            return this.value;
        }
    }

    public AllSportModeChatBean(@Nullable a aVar, @Nullable a aVar2, @Nullable a aVar3) {
        this.durationData = aVar;
        this.caloriesData = aVar2;
        this.countData = aVar3;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final a getCaloriesData() {
        return this.caloriesData;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final a getCountData() {
        return this.countData;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final a getDurationData() {
        return this.durationData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllSportModeChatBean)) {
            return false;
        }
        AllSportModeChatBean allSportModeChatBean = (AllSportModeChatBean) other;
        return Intrinsics.areEqual(this.durationData, allSportModeChatBean.durationData) && Intrinsics.areEqual(this.caloriesData, allSportModeChatBean.caloriesData) && Intrinsics.areEqual(this.countData, allSportModeChatBean.countData);
    }

    public int hashCode() {
        a aVar = this.durationData;
        int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        a aVar2 = this.caloriesData;
        int iHashCode2 = (iHashCode + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        a aVar3 = this.countData;
        return iHashCode2 + (aVar3 != null ? aVar3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AllSportModeChatBean(durationData=" + this.durationData + ", caloriesData=" + this.caloriesData + ", countData=" + this.countData + ")";
    }
}
