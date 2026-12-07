package com.heytap.databaseengine.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\u0017"}, d2 = {"Lcom/heytap/databaseengine/model/IndicatorStatExtends;", "Landroid/os/Parcelable;", "isAnalysisNew", "", "<init>", "(I)V", "()I", "setAnalysisNew", "component1", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class IndicatorStatExtends implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<IndicatorStatExtends> CREATOR = new Creator();
    private int isAnalysisNew;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<IndicatorStatExtends> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IndicatorStatExtends createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new IndicatorStatExtends(parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IndicatorStatExtends[] newArray(int i) {
            return new IndicatorStatExtends[i];
        }
    }

    public IndicatorStatExtends() {
        this(0, 1, null);
    }

    public static /* synthetic */ IndicatorStatExtends copy$default(IndicatorStatExtends indicatorStatExtends, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = indicatorStatExtends.isAnalysisNew;
        }
        return indicatorStatExtends.copy(i);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIsAnalysisNew() {
        return this.isAnalysisNew;
    }

    @NotNull
    public final IndicatorStatExtends copy(int isAnalysisNew) {
        return new IndicatorStatExtends(isAnalysisNew);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IndicatorStatExtends) && this.isAnalysisNew == ((IndicatorStatExtends) other).isAnalysisNew;
    }

    public int hashCode() {
        return Integer.hashCode(this.isAnalysisNew);
    }

    public final int isAnalysisNew() {
        return this.isAnalysisNew;
    }

    public final void setAnalysisNew(int i) {
        this.isAnalysisNew = i;
    }

    @NotNull
    public String toString() {
        return "IndicatorStatExtends(isAnalysisNew=" + this.isAnalysisNew + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isAnalysisNew);
    }

    public IndicatorStatExtends(int i) {
        this.isAnalysisNew = i;
    }

    public /* synthetic */ IndicatorStatExtends(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
