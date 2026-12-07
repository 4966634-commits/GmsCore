package com.heytap.databaseengine.model.healtharchive;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengine.model.SportHealthData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BQ\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010!\u001a\u00020\u0004H\u0016J\b\u0010\"\u001a\u00020\u0004H\u0016J\t\u0010#\u001a\u00020\u0004HÂ\u0003J\t\u0010$\u001a\u00020\u0004HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003JS\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0006\u0010+\u001a\u00020,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u00020,HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020,R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001e¨\u00067"}, d2 = {"Lcom/heytap/databaseengine/model/healtharchive/HealthIndicatorFocus;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "name", "indicatorDetail", "Lcom/heytap/databaseengine/model/healtharchive/HealthIndicatorDetail;", "owner", "summary", "dataCreatedTimestamp", "", "modifiedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/databaseengine/model/healtharchive/HealthIndicatorDetail;Ljava/lang/String;Ljava/lang/String;JJ)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getIndicatorDetail", "()Lcom/heytap/databaseengine/model/healtharchive/HealthIndicatorDetail;", "setIndicatorDetail", "(Lcom/heytap/databaseengine/model/healtharchive/HealthIndicatorDetail;)V", "getOwner", "setOwner", "getSummary", "setSummary", "getDataCreatedTimestamp", "()J", "setDataCreatedTimestamp", "(J)V", "getModifiedTimestamp", "setModifiedTimestamp", "getSsoid", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class HealthIndicatorFocus extends SportHealthData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HealthIndicatorFocus> CREATOR = new Creator();
    private long dataCreatedTimestamp;

    @Nullable
    private IndicatorStat indicatorDetail;
    private long modifiedTimestamp;

    @NotNull
    private String name;

    @Nullable
    private String owner;

    @NotNull
    private String ssoid;

    @NotNull
    private String summary;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<HealthIndicatorFocus> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HealthIndicatorFocus createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HealthIndicatorFocus(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : IndicatorStat.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HealthIndicatorFocus[] newArray(int i) {
            return new HealthIndicatorFocus[i];
        }
    }

    public HealthIndicatorFocus() {
        this(null, null, null, null, null, 0L, 0L, 127, null);
    }

    /* renamed from: component1, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    public static /* synthetic */ HealthIndicatorFocus copy$default(HealthIndicatorFocus healthIndicatorFocus, String str, String str2, IndicatorStat indicatorStat, String str3, String str4, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = healthIndicatorFocus.ssoid;
        }
        if ((i & 2) != 0) {
            str2 = healthIndicatorFocus.name;
        }
        if ((i & 4) != 0) {
            indicatorStat = healthIndicatorFocus.indicatorDetail;
        }
        if ((i & 8) != 0) {
            str3 = healthIndicatorFocus.owner;
        }
        if ((i & 16) != 0) {
            str4 = healthIndicatorFocus.summary;
        }
        if ((i & 32) != 0) {
            j = healthIndicatorFocus.dataCreatedTimestamp;
        }
        if ((i & 64) != 0) {
            j2 = healthIndicatorFocus.modifiedTimestamp;
        }
        long j3 = j2;
        long j4 = j;
        String str5 = str4;
        IndicatorStat indicatorStat2 = indicatorStat;
        return healthIndicatorFocus.copy(str, str2, indicatorStat2, str3, str5, j4, j3);
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final IndicatorStat getIndicatorDetail() {
        return this.indicatorDetail;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* renamed from: component6, reason: from getter */
    public final long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    /* renamed from: component7, reason: from getter */
    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @NotNull
    public final HealthIndicatorFocus copy(@NotNull String ssoid, @NotNull String name, @Nullable IndicatorStat indicatorDetail, @Nullable String owner, @NotNull String summary, long dataCreatedTimestamp, long modifiedTimestamp) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(summary, "summary");
        return new HealthIndicatorFocus(ssoid, name, indicatorDetail, owner, summary, dataCreatedTimestamp, modifiedTimestamp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthIndicatorFocus)) {
            return false;
        }
        HealthIndicatorFocus healthIndicatorFocus = (HealthIndicatorFocus) other;
        return Intrinsics.areEqual(this.ssoid, healthIndicatorFocus.ssoid) && Intrinsics.areEqual(this.name, healthIndicatorFocus.name) && Intrinsics.areEqual(this.indicatorDetail, healthIndicatorFocus.indicatorDetail) && Intrinsics.areEqual(this.owner, healthIndicatorFocus.owner) && Intrinsics.areEqual(this.summary, healthIndicatorFocus.summary) && this.dataCreatedTimestamp == healthIndicatorFocus.dataCreatedTimestamp && this.modifiedTimestamp == healthIndicatorFocus.modifiedTimestamp;
    }

    public final long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    @Nullable
    public final IndicatorStat getIndicatorDetail() {
        return this.indicatorDetail;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getOwner() {
        return this.owner;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    @NotNull
    public final String getSummary() {
        return this.summary;
    }

    public int hashCode() {
        int iHashCode = ((this.ssoid.hashCode() * 31) + this.name.hashCode()) * 31;
        IndicatorStat indicatorStat = this.indicatorDetail;
        int iHashCode2 = (iHashCode + (indicatorStat == null ? 0 : indicatorStat.hashCode())) * 31;
        String str = this.owner;
        return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.summary.hashCode()) * 31) + Long.hashCode(this.dataCreatedTimestamp)) * 31) + Long.hashCode(this.modifiedTimestamp);
    }

    public final void setDataCreatedTimestamp(long j) {
        this.dataCreatedTimestamp = j;
    }

    public final void setIndicatorDetail(@Nullable IndicatorStat indicatorStat) {
        this.indicatorDetail = indicatorStat;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setOwner(@Nullable String str) {
        this.owner = str;
    }

    public final void setSummary(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.summary = str;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "HealthIndicatorFocus(ssoid='" + this.ssoid + "', name=" + this.name + ", indicatorDetail='" + this.indicatorDetail + "', summary='" + this.summary + "',   owner='" + this.owner + "', dataCreatedTimestamp='" + this.dataCreatedTimestamp + "',  modifiedTimestamp='" + this.modifiedTimestamp + "')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.name);
        IndicatorStat indicatorStat = this.indicatorDetail;
        if (indicatorStat == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            indicatorStat.writeToParcel(dest, flags);
        }
        dest.writeString(this.owner);
        dest.writeString(this.summary);
        dest.writeLong(this.dataCreatedTimestamp);
        dest.writeLong(this.modifiedTimestamp);
    }

    public /* synthetic */ HealthIndicatorFocus(String str, String str2, IndicatorStat indicatorStat, String str3, String str4, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : indicatorStat, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? 0L : j, (i & 64) != 0 ? 0L : j2);
    }

    public HealthIndicatorFocus(@NotNull String ssoid, @NotNull String name, @Nullable IndicatorStat indicatorStat, @Nullable String str, @NotNull String summary, long j, long j2) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.ssoid = ssoid;
        this.name = name;
        this.indicatorDetail = indicatorStat;
        this.owner = str;
        this.summary = summary;
        this.dataCreatedTimestamp = j;
        this.modifiedTimestamp = j2;
    }
}
