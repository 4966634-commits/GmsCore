package com.heytap.health.health.familymode.request;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/health/familymode/request/FamilySportRecordObject;", "", "sportRecordList", "", "Lcom/heytap/health/health/familymode/request/FamilySportRecord;", "<init>", "(Ljava/util/List;)V", "getSportRecordList", "()Ljava/util/List;", "setSportRecordList", "toString", "", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class FamilySportRecordObject {

    @NotNull
    private List<FamilySportRecord> sportRecordList;

    public FamilySportRecordObject(@NotNull List<FamilySportRecord> sportRecordList) {
        Intrinsics.checkNotNullParameter(sportRecordList, "sportRecordList");
        this.sportRecordList = sportRecordList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FamilySportRecordObject copy$default(FamilySportRecordObject familySportRecordObject, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = familySportRecordObject.sportRecordList;
        }
        return familySportRecordObject.copy(list);
    }

    @NotNull
    public final List<FamilySportRecord> component1() {
        return this.sportRecordList;
    }

    @NotNull
    public final FamilySportRecordObject copy(@NotNull List<FamilySportRecord> sportRecordList) {
        Intrinsics.checkNotNullParameter(sportRecordList, "sportRecordList");
        return new FamilySportRecordObject(sportRecordList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FamilySportRecordObject) && Intrinsics.areEqual(this.sportRecordList, ((FamilySportRecordObject) other).sportRecordList);
    }

    @NotNull
    public final List<FamilySportRecord> getSportRecordList() {
        return this.sportRecordList;
    }

    public int hashCode() {
        return this.sportRecordList.hashCode();
    }

    public final void setSportRecordList(@NotNull List<FamilySportRecord> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sportRecordList = list;
    }

    @NotNull
    public String toString() {
        return "FamilySportRecordObject(sportRecordList=" + this.sportRecordList + ")";
    }
}
