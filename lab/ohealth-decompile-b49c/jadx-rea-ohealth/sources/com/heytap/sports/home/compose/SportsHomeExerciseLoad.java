package com.heytap.sports.home.compose;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00060\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0011J@\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00060\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/heytap/sports/home/compose/SportsHomeExerciseLoad;", "", "state", "", "list", "", "Lkotlin/Pair;", "", "lastDateTime", "", "<init>", "(ILjava/util/List;Ljava/lang/Long;)V", "getState", "()I", "getList", "()Ljava/util/List;", "getLastDateTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(ILjava/util/List;Ljava/lang/Long;)Lcom/heytap/sports/home/compose/SportsHomeExerciseLoad;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class SportsHomeExerciseLoad {
    public static final int $stable = 8;

    @Nullable
    private final Long lastDateTime;

    @NotNull
    private final List<Pair<Integer, Float>> list;
    private final int state;

    public SportsHomeExerciseLoad() {
        this(0, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SportsHomeExerciseLoad copy$default(SportsHomeExerciseLoad sportsHomeExerciseLoad, int i, List list, Long l, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sportsHomeExerciseLoad.state;
        }
        if ((i2 & 2) != 0) {
            list = sportsHomeExerciseLoad.list;
        }
        if ((i2 & 4) != 0) {
            l = sportsHomeExerciseLoad.lastDateTime;
        }
        return sportsHomeExerciseLoad.copy(i, list, l);
    }

    /* renamed from: component1, reason: from getter */
    public final int getState() {
        return this.state;
    }

    @NotNull
    public final List<Pair<Integer, Float>> component2() {
        return this.list;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Long getLastDateTime() {
        return this.lastDateTime;
    }

    @NotNull
    public final SportsHomeExerciseLoad copy(int state, @NotNull List<Pair<Integer, Float>> list, @Nullable Long lastDateTime) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new SportsHomeExerciseLoad(state, list, lastDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportsHomeExerciseLoad)) {
            return false;
        }
        SportsHomeExerciseLoad sportsHomeExerciseLoad = (SportsHomeExerciseLoad) other;
        return this.state == sportsHomeExerciseLoad.state && Intrinsics.areEqual(this.list, sportsHomeExerciseLoad.list) && Intrinsics.areEqual(this.lastDateTime, sportsHomeExerciseLoad.lastDateTime);
    }

    @Nullable
    public final Long getLastDateTime() {
        return this.lastDateTime;
    }

    @NotNull
    public final List<Pair<Integer, Float>> getList() {
        return this.list;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.state) * 31) + this.list.hashCode()) * 31;
        Long l = this.lastDateTime;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    @NotNull
    public String toString() {
        return "SportsHomeExerciseLoad(state=" + this.state + ", list=" + this.list + ", lastDateTime=" + this.lastDateTime + ")";
    }

    public SportsHomeExerciseLoad(int i, @NotNull List<Pair<Integer, Float>> list, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.state = i;
        this.list = list;
        this.lastDateTime = l;
    }

    public /* synthetic */ SportsHomeExerciseLoad(int i, List list, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -2 : i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? null : l);
    }
}
