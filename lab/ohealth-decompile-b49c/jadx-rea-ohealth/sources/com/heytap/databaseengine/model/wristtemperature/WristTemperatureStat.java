package com.heytap.databaseengine.model.wristtemperature;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.oplus.aiunit.vision.h55;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0097\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015B\t\b\u0016¢\u0006\u0004\b\u0014\u0010\u0016J\b\u00105\u001a\u00020\u0004H\u0016J\u000e\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u0004J\b\u00109\u001a\u00020\bH\u0016J\u000e\u0010:\u001a\u0002072\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010;\u001a\u00020\u0004H\u0016J\u0006\u0010<\u001a\u00020\bJ\u0016\u0010=\u001a\u0002072\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010 \"\u0004\b,\u0010\"R\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u0010\u0013\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"¨\u0006A"}, d2 = {"Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "dataClient", "clientModel", "date", "", "timezone", "dayBaseLineWristTemperature", "confidence", "wristTemperature", "min", "max", "symptoms", DBWristTemperatureStat.ACTIONS, "updateTimestamp", "", "syncStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIIIIIJI)V", "()V", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "getClientModel", "setClientModel", "getTimezone", "setTimezone", "getDayBaseLineWristTemperature", "()I", "setDayBaseLineWristTemperature", "(I)V", "getConfidence", "setConfidence", "getWristTemperature", "setWristTemperature", "getMin", "setMin", "getMax", "setMax", "getSymptoms", "setSymptoms", "getActions", "setActions", "getUpdateTimestamp", "()J", "setUpdateTimestamp", "(J)V", "getSyncStatus", "setSyncStatus", "getSsoid", "setSsoid", "", "mSsoid", "getDate", "setDate", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class WristTemperatureStat extends SportHealthData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<WristTemperatureStat> CREATOR = new Creator();
    private int actions;

    @Nullable
    private String clientModel;
    private int confidence;

    @Nullable
    private String dataClient;
    private int date;
    private int dayBaseLineWristTemperature;
    private int max;
    private int min;

    @NotNull
    private String ssoid;
    private int symptoms;
    private int syncStatus;

    @NotNull
    private String timezone;
    private long updateTimestamp;
    private int wristTemperature;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WristTemperatureStat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WristTemperatureStat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new WristTemperatureStat(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WristTemperatureStat[] newArray(int i) {
            return new WristTemperatureStat[i];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WristTemperatureStat(String str, String str2, String str3, int i, String str4, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String strS;
        String str5 = (i10 & 1) != 0 ? "" : str;
        String str6 = (i10 & 2) != 0 ? null : str2;
        String str7 = (i10 & 4) != 0 ? null : str3;
        int i11 = (i10 & 8) != 0 ? 0 : i;
        if ((i10 & 16) != 0) {
            strS = h55.s(null);
            Intrinsics.checkNotNullExpressionValue(strS, "getTimeZone(...)");
        } else {
            strS = str4;
        }
        this(str5, str6, str7, i11, strS, (i10 & 32) != 0 ? 0 : i2, (i10 & 64) != 0 ? 0 : i3, (i10 & 128) != 0 ? 0 : i4, (i10 & 256) != 0 ? 0 : i5, (i10 & 512) != 0 ? 0 : i6, (i10 & 1024) != 0 ? 0 : i7, (i10 & 2048) != 0 ? 0 : i8, (i10 & 4096) != 0 ? 0L : j, (i10 & 8192) != 0 ? 0 : i9);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int getActions() {
        return this.actions;
    }

    @Nullable
    public final String getClientModel() {
        return this.clientModel;
    }

    public final int getConfidence() {
        return this.confidence;
    }

    @Nullable
    public final String getDataClient() {
        return this.dataClient;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public int getDate() {
        return this.date;
    }

    public final int getDayBaseLineWristTemperature() {
        return this.dayBaseLineWristTemperature;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getSymptoms() {
        return this.symptoms;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    @NotNull
    public final String getTimezone() {
        return this.timezone;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public final int getWristTemperature() {
        return this.wristTemperature;
    }

    public final void setActions(int i) {
        this.actions = i;
    }

    public final void setClientModel(@Nullable String str) {
        this.clientModel = str;
    }

    public final void setConfidence(int i) {
        this.confidence = i;
    }

    public final void setDataClient(@Nullable String str) {
        this.dataClient = str;
    }

    public final void setDate(int date) {
        this.date = date;
    }

    public final void setDayBaseLineWristTemperature(int i) {
        this.dayBaseLineWristTemperature = i;
    }

    public final void setMax(int i) {
        this.max = i;
    }

    public final void setMin(int i) {
        this.min = i;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setSymptoms(int i) {
        this.symptoms = i;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setTimezone(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timezone = str;
    }

    public final void setUpdateTimestamp(long j) {
        this.updateTimestamp = j;
    }

    public final void setWristTemperature(int i) {
        this.wristTemperature = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "WristTemperatureStat(ssoid='" + this.ssoid + "', clientModel=" + this.clientModel + ", date=" + this.date + ", timezone='" + this.timezone + "', dayBaseLineWristTemperature=" + this.dayBaseLineWristTemperature + ", confidence=" + this.confidence + ", wristTemperature=" + this.wristTemperature + ", min=" + this.min + ", max=" + this.max + ", symptoms=" + this.symptoms + ", actions=" + this.actions + ", updateTimestamp=" + this.updateTimestamp + ", syncStatus=" + this.syncStatus + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.dataClient);
        dest.writeString(this.clientModel);
        dest.writeInt(this.date);
        dest.writeString(this.timezone);
        dest.writeInt(this.dayBaseLineWristTemperature);
        dest.writeInt(this.confidence);
        dest.writeInt(this.wristTemperature);
        dest.writeInt(this.min);
        dest.writeInt(this.max);
        dest.writeInt(this.symptoms);
        dest.writeInt(this.actions);
        dest.writeLong(this.updateTimestamp);
        dest.writeInt(this.syncStatus);
    }

    public WristTemperatureStat(@NotNull String ssoid, @Nullable String str, @Nullable String str2, int i, @NotNull String timezone, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, int i9) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        this.ssoid = ssoid;
        this.dataClient = str;
        this.clientModel = str2;
        this.date = i;
        this.timezone = timezone;
        this.dayBaseLineWristTemperature = i2;
        this.confidence = i3;
        this.wristTemperature = i4;
        this.min = i5;
        this.max = i6;
        this.symptoms = i7;
        this.actions = i8;
        this.updateTimestamp = j;
        this.syncStatus = i9;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WristTemperatureStat() {
        String strS = h55.s(null);
        Intrinsics.checkNotNullExpressionValue(strS, "getTimeZone(...)");
        this("", "", null, 0, strS, 0, 0, 0, 0, 0, 0, 0, 0L, 0);
    }
}
