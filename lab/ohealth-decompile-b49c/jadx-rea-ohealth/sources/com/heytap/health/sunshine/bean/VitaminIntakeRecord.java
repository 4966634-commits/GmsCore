package com.heytap.health.sunshine.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Parcelize
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0005J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/sunshine/bean/VitaminIntakeRecord;", "Landroid/os/Parcelable;", "timestampMillis", "", "intakeIU", "", "<init>", "(JI)V", "getTimestampMillis", "()J", "getIntakeIU", "()I", "component1", "component2", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class VitaminIntakeRecord implements Parcelable {
    private final int intakeIU;
    private final long timestampMillis;

    @NotNull
    public static final Parcelable.Creator<VitaminIntakeRecord> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<VitaminIntakeRecord> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VitaminIntakeRecord createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VitaminIntakeRecord(parcel.readLong(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final VitaminIntakeRecord[] newArray(int i) {
            return new VitaminIntakeRecord[i];
        }
    }

    public VitaminIntakeRecord(long j, int i) {
        this.timestampMillis = j;
        this.intakeIU = i;
    }

    public static /* synthetic */ VitaminIntakeRecord copy$default(VitaminIntakeRecord vitaminIntakeRecord, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = vitaminIntakeRecord.timestampMillis;
        }
        if ((i2 & 2) != 0) {
            i = vitaminIntakeRecord.intakeIU;
        }
        return vitaminIntakeRecord.copy(j, i);
    }

    /* renamed from: component1, reason: from getter */
    public final long getTimestampMillis() {
        return this.timestampMillis;
    }

    /* renamed from: component2, reason: from getter */
    public final int getIntakeIU() {
        return this.intakeIU;
    }

    @NotNull
    public final VitaminIntakeRecord copy(long timestampMillis, int intakeIU) {
        return new VitaminIntakeRecord(timestampMillis, intakeIU);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VitaminIntakeRecord)) {
            return false;
        }
        VitaminIntakeRecord vitaminIntakeRecord = (VitaminIntakeRecord) other;
        return this.timestampMillis == vitaminIntakeRecord.timestampMillis && this.intakeIU == vitaminIntakeRecord.intakeIU;
    }

    public final int getIntakeIU() {
        return this.intakeIU;
    }

    public final long getTimestampMillis() {
        return this.timestampMillis;
    }

    public int hashCode() {
        return (Long.hashCode(this.timestampMillis) * 31) + Integer.hashCode(this.intakeIU);
    }

    @NotNull
    public String toString() {
        return "VitaminIntakeRecord(timestampMillis=" + this.timestampMillis + ", intakeIU=" + this.intakeIU + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.timestampMillis);
        dest.writeInt(this.intakeIU);
    }
}
