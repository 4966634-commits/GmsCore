package com.heytap.databaseengine.model.sunshine;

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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u008b\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\b\u00101\u001a\u00020\u0004H\u0016J\b\u00102\u001a\u00020\u0004H\u0016J\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0004J\b\u00106\u001a\u00020\bH\u0016J\u000e\u00107\u001a\u0002042\u0006\u0010\u0007\u001a\u00020\bJ\b\u00108\u001a\u00020\u0004H\u0016J\t\u00109\u001a\u00020\u0004HÂ\u0003J\t\u0010:\u001a\u00020\u0004HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010<\u001a\u00020\bHÂ\u0003J\t\u0010=\u001a\u00020\bHÆ\u0003J\t\u0010>\u001a\u00020\bHÆ\u0003J\t\u0010?\u001a\u00020\bHÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\t\u0010A\u001a\u00020\u000eHÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\t\u0010C\u001a\u00020\bHÆ\u0003J\t\u0010D\u001a\u00020\bHÆ\u0003J\t\u0010E\u001a\u00020\bHÆ\u0003J\u008d\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\bHÆ\u0001J\u0006\u0010G\u001a\u00020\bJ\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010KHÖ\u0003J\t\u0010L\u001a\u00020\bHÖ\u0001J\u0016\u0010M\u001a\u0002042\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\u001eR\u001a\u0010\u0011\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u001a\u0010\u0012\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001e¨\u0006Q"}, d2 = {"Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "dataClient", "clientModel", "date", "", "totalDuration", "targetDuration", "vitaminD", "vitaminDIngestion", "vitaminDIngestionTime", "", "avgVD", "goalComplete", "favoriteTime", "sunshineType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIJIIII)V", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "getClientModel", "setClientModel", "getTotalDuration", "()I", "setTotalDuration", "(I)V", "getTargetDuration", "setTargetDuration", "getVitaminD", "setVitaminD", "getVitaminDIngestion", "setVitaminDIngestion", "getVitaminDIngestionTime", "()J", "setVitaminDIngestionTime", "(J)V", "getAvgVD", "setAvgVD", "getGoalComplete", "setGoalComplete", "getFavoriteTime", "setFavoriteTime", "getSunshineType", "setSunshineType", "getSsoid", "getDeviceUniqueId", "setSsoid", "", "mSsoid", "getDate", "setDate", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class SunshineStat extends SportHealthData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SunshineStat> CREATOR = new Creator();
    private int avgVD;

    @Nullable
    private String clientModel;

    @NotNull
    private String dataClient;
    private int date;
    private int favoriteTime;
    private int goalComplete;

    @NotNull
    private String ssoid;

    /* renamed from: sunshineType, reason: from kotlin metadata and from toString */
    private int sunlightType;
    private int targetDuration;
    private int totalDuration;
    private int vitaminD;
    private int vitaminDIngestion;
    private long vitaminDIngestionTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SunshineStat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SunshineStat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SunshineStat(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SunshineStat[] newArray(int i) {
            return new SunshineStat[i];
        }
    }

    public SunshineStat() {
        this(null, null, null, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 8191, null);
    }

    /* renamed from: component1, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    /* renamed from: component4, reason: from getter */
    private final int getDate() {
        return this.date;
    }

    /* renamed from: component10, reason: from getter */
    public final int getAvgVD() {
        return this.avgVD;
    }

    /* renamed from: component11, reason: from getter */
    public final int getGoalComplete() {
        return this.goalComplete;
    }

    /* renamed from: component12, reason: from getter */
    public final int getFavoriteTime() {
        return this.favoriteTime;
    }

    /* renamed from: component13, reason: from getter */
    public final int getSunlightType() {
        return this.sunlightType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDataClient() {
        return this.dataClient;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getClientModel() {
        return this.clientModel;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTotalDuration() {
        return this.totalDuration;
    }

    /* renamed from: component6, reason: from getter */
    public final int getTargetDuration() {
        return this.targetDuration;
    }

    /* renamed from: component7, reason: from getter */
    public final int getVitaminD() {
        return this.vitaminD;
    }

    /* renamed from: component8, reason: from getter */
    public final int getVitaminDIngestion() {
        return this.vitaminDIngestion;
    }

    /* renamed from: component9, reason: from getter */
    public final long getVitaminDIngestionTime() {
        return this.vitaminDIngestionTime;
    }

    @NotNull
    public final SunshineStat copy(@NotNull String ssoid, @NotNull String dataClient, @Nullable String clientModel, int date, int totalDuration, int targetDuration, int vitaminD, int vitaminDIngestion, long vitaminDIngestionTime, int avgVD, int goalComplete, int favoriteTime, int sunshineType) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        return new SunshineStat(ssoid, dataClient, clientModel, date, totalDuration, targetDuration, vitaminD, vitaminDIngestion, vitaminDIngestionTime, avgVD, goalComplete, favoriteTime, sunshineType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SunshineStat)) {
            return false;
        }
        SunshineStat sunshineStat = (SunshineStat) other;
        return Intrinsics.areEqual(this.ssoid, sunshineStat.ssoid) && Intrinsics.areEqual(this.dataClient, sunshineStat.dataClient) && Intrinsics.areEqual(this.clientModel, sunshineStat.clientModel) && this.date == sunshineStat.date && this.totalDuration == sunshineStat.totalDuration && this.targetDuration == sunshineStat.targetDuration && this.vitaminD == sunshineStat.vitaminD && this.vitaminDIngestion == sunshineStat.vitaminDIngestion && this.vitaminDIngestionTime == sunshineStat.vitaminDIngestionTime && this.avgVD == sunshineStat.avgVD && this.goalComplete == sunshineStat.goalComplete && this.favoriteTime == sunshineStat.favoriteTime && this.sunlightType == sunshineStat.sunlightType;
    }

    public final int getAvgVD() {
        return this.avgVD;
    }

    @Nullable
    public final String getClientModel() {
        return this.clientModel;
    }

    @NotNull
    public final String getDataClient() {
        return this.dataClient;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public int getDate() {
        return this.date;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getDeviceUniqueId() {
        return this.dataClient;
    }

    public final int getFavoriteTime() {
        return this.favoriteTime;
    }

    public final int getGoalComplete() {
        return this.goalComplete;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getSunshineType() {
        return this.sunlightType;
    }

    public final int getTargetDuration() {
        return this.targetDuration;
    }

    public final int getTotalDuration() {
        return this.totalDuration;
    }

    public final int getVitaminD() {
        return this.vitaminD;
    }

    public final int getVitaminDIngestion() {
        return this.vitaminDIngestion;
    }

    public final long getVitaminDIngestionTime() {
        return this.vitaminDIngestionTime;
    }

    public int hashCode() {
        int iHashCode = ((this.ssoid.hashCode() * 31) + this.dataClient.hashCode()) * 31;
        String str = this.clientModel;
        return ((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.date)) * 31) + Integer.hashCode(this.totalDuration)) * 31) + Integer.hashCode(this.targetDuration)) * 31) + Integer.hashCode(this.vitaminD)) * 31) + Integer.hashCode(this.vitaminDIngestion)) * 31) + Long.hashCode(this.vitaminDIngestionTime)) * 31) + Integer.hashCode(this.avgVD)) * 31) + Integer.hashCode(this.goalComplete)) * 31) + Integer.hashCode(this.favoriteTime)) * 31) + Integer.hashCode(this.sunlightType);
    }

    public final void setAvgVD(int i) {
        this.avgVD = i;
    }

    public final void setClientModel(@Nullable String str) {
        this.clientModel = str;
    }

    public final void setDataClient(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataClient = str;
    }

    public final void setDate(int date) {
        this.date = date;
    }

    public final void setFavoriteTime(int i) {
        this.favoriteTime = i;
    }

    public final void setGoalComplete(int i) {
        this.goalComplete = i;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setSunshineType(int i) {
        this.sunlightType = i;
    }

    public final void setTargetDuration(int i) {
        this.targetDuration = i;
    }

    public final void setTotalDuration(int i) {
        this.totalDuration = i;
    }

    public final void setVitaminD(int i) {
        this.vitaminD = i;
    }

    public final void setVitaminDIngestion(int i) {
        this.vitaminDIngestion = i;
    }

    public final void setVitaminDIngestionTime(long j) {
        this.vitaminDIngestionTime = j;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "SunshineStat(avgVD=" + this.avgVD + ", ssoid='" + this.ssoid + "', dataClient='" + this.dataClient + "', clientModel=" + this.clientModel + ", date=" + this.date + ", totalDuration=" + this.totalDuration + ", targetDuration=" + this.targetDuration + ", vitaminD=" + this.vitaminD + ", vitaminDIngestion=" + this.vitaminDIngestion + ", vitaminDIngestionTime=" + this.vitaminDIngestionTime + ", goalComplete=" + this.goalComplete + ", favoriteTime=" + this.favoriteTime + ", sunlightType=" + this.sunlightType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.dataClient);
        dest.writeString(this.clientModel);
        dest.writeInt(this.date);
        dest.writeInt(this.totalDuration);
        dest.writeInt(this.targetDuration);
        dest.writeInt(this.vitaminD);
        dest.writeInt(this.vitaminDIngestion);
        dest.writeLong(this.vitaminDIngestionTime);
        dest.writeInt(this.avgVD);
        dest.writeInt(this.goalComplete);
        dest.writeInt(this.favoriteTime);
        dest.writeInt(this.sunlightType);
    }

    public /* synthetic */ SunshineStat(String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) == 0 ? str2 : "", (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? 0 : i, (i10 & 16) != 0 ? 0 : i2, (i10 & 32) != 0 ? 20 : i3, (i10 & 64) != 0 ? 0 : i4, (i10 & 128) != 0 ? 0 : i5, (i10 & 256) != 0 ? 0L : j, (i10 & 512) != 0 ? 0 : i6, (i10 & 1024) != 0 ? 0 : i7, (i10 & 2048) != 0 ? 0 : i8, (i10 & 4096) != 0 ? 0 : i9);
    }

    public SunshineStat(@NotNull String ssoid, @NotNull String dataClient, @Nullable String str, int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        this.ssoid = ssoid;
        this.dataClient = dataClient;
        this.clientModel = str;
        this.date = i;
        this.totalDuration = i2;
        this.targetDuration = i3;
        this.vitaminD = i4;
        this.vitaminDIngestion = i5;
        this.vitaminDIngestionTime = j;
        this.avgVD = i6;
        this.goalComplete = i7;
        this.favoriteTime = i8;
        this.sunlightType = i9;
    }
}
