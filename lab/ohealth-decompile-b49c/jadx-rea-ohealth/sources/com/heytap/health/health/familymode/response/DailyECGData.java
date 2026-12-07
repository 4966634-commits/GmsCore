package com.heytap.health.health.familymode.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class DailyECGData implements Parcelable {
    public static final Parcelable.Creator<DailyECGData> CREATOR = new a();
    private String ecgMaxClientId;
    private long ecgMaxModifiedTimestamp;

    public class a implements Parcelable.Creator<DailyECGData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DailyECGData createFromParcel(Parcel parcel) {
            return new DailyECGData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DailyECGData[] newArray(int i) {
            return new DailyECGData[i];
        }
    }

    public DailyECGData(Parcel parcel) {
        this.ecgMaxClientId = parcel.readString();
        this.ecgMaxModifiedTimestamp = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getEcgMaxClientId() {
        return this.ecgMaxClientId;
    }

    public long getEcgMaxModifiedTimestamp() {
        return this.ecgMaxModifiedTimestamp;
    }

    public void setEcgMaxClientId(String str) {
        this.ecgMaxClientId = str;
    }

    public void setEcgMaxModifiedTimestamp(long j) {
        this.ecgMaxModifiedTimestamp = j;
    }

    public String toString() {
        return "DailyECGData{ecgMaxClientId='" + this.ecgMaxClientId + "', ecgMaxModifiedTimestamp=" + this.ecgMaxModifiedTimestamp + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ecgMaxClientId);
        parcel.writeLong(this.ecgMaxModifiedTimestamp);
    }
}
