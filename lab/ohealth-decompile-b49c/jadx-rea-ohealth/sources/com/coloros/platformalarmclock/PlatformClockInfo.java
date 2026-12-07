package com.coloros.platformalarmclock;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class PlatformClockInfo implements Parcelable {
    public static final Parcelable.Creator<PlatformClockInfo> CREATOR = new a();
    public long a;
    public long b;
    public boolean c;
    public String d;
    public String e;

    public class a implements Parcelable.Creator<PlatformClockInfo> {
        @Override // android.os.Parcelable.Creator
        public PlatformClockInfo createFromParcel(Parcel parcel) {
            return new PlatformClockInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PlatformClockInfo[] newArray(int i) {
            return new PlatformClockInfo[i];
        }
    }

    public PlatformClockInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAlarmTime() {
        return this.b;
    }

    public String getLanguage() {
        return this.e;
    }

    public long getScheduleId() {
        return this.a;
    }

    public String getTagName() {
        return this.d;
    }

    public boolean isDelayReminder() {
        return this.c;
    }

    public void setAlarmTime(long j) {
        this.b = j;
    }

    public void setDelayReminder(boolean z) {
        this.c = z;
    }

    public void setLanguage(String str) {
        this.e = str;
    }

    public void setScheduleId(long j) {
        this.a = j;
    }

    public void setTagName(String str) {
        this.d = str;
    }

    public String toString() {
        return "PlatformClockInfo{mScheduleId=" + this.a + ", mAlarmTime=" + this.b + ", mDelayReminder=" + this.c + ", mTagName='" + this.d + ", mLanguage='" + this.e + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
    }

    public PlatformClockInfo(long j, long j2, boolean z, String str, String str2) {
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = str;
        this.e = str2;
    }

    public PlatformClockInfo(Parcel parcel) {
        this.a = parcel.readLong();
        this.b = parcel.readLong();
        this.c = parcel.readByte() != 0;
        this.d = parcel.readString();
        this.e = parcel.readString();
    }
}
