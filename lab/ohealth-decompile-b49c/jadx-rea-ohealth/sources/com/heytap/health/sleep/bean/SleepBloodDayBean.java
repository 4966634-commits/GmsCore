package com.heytap.health.sleep.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class SleepBloodDayBean implements Parcelable {
    public static final Parcelable.Creator<SleepBloodDayBean> CREATOR = new a();
    private int averageBlood;
    private int below85Count;
    private List<TimeStampedData> bloodOxDataList;
    private boolean hasDotBloodLine;
    private int minBlood;
    private int noDataFor24MinutesCount;

    public class a implements Parcelable.Creator<SleepBloodDayBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SleepBloodDayBean createFromParcel(Parcel parcel) {
            return new SleepBloodDayBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SleepBloodDayBean[] newArray(int i) {
            return new SleepBloodDayBean[i];
        }
    }

    public SleepBloodDayBean() {
        this.below85Count = 0;
        this.hasDotBloodLine = false;
        this.noDataFor24MinutesCount = 0;
        this.bloodOxDataList = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAverageBlood() {
        return this.averageBlood;
    }

    public int getBelow85Count() {
        return this.below85Count;
    }

    public List<TimeStampedData> getBloodOxDataList() {
        return this.bloodOxDataList;
    }

    public int getMinBlood() {
        return this.minBlood;
    }

    public int getNoDataFor24MinutesCount() {
        return this.noDataFor24MinutesCount;
    }

    public boolean hasDotBloodLine() {
        return this.hasDotBloodLine;
    }

    public boolean isEmptyData() {
        List<TimeStampedData> list = this.bloodOxDataList;
        return list == null || list.size() == 0;
    }

    public void setAverageBlood(int i) {
        this.averageBlood = i;
    }

    public void setBelow85Count(int i) {
        this.below85Count = i;
    }

    public void setBloodOxDataList(List<TimeStampedData> list) {
        this.bloodOxDataList = list;
    }

    public void setHasDotBloodLine(boolean z) {
        this.hasDotBloodLine = z;
    }

    public void setMinBlood(int i) {
        this.minBlood = i;
    }

    public void setNoDataFor24MinutesCount(int i) {
        this.noDataFor24MinutesCount = i;
    }

    @NonNull
    public String toString() {
        return "SleepBloodDayBean{averageBlood=" + this.averageBlood + ", minBlood=" + this.minBlood + ", below85Count=" + this.below85Count + ", hasDotBloodLine=" + this.hasDotBloodLine + ", noDataFor24MinutesCount=" + this.noDataFor24MinutesCount + ", bloodOxDataList=" + this.bloodOxDataList.size() + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.averageBlood);
        parcel.writeInt(this.minBlood);
        parcel.writeInt(this.below85Count);
        parcel.writeByte(this.hasDotBloodLine ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.noDataFor24MinutesCount);
        parcel.writeTypedList(this.bloodOxDataList);
    }

    public SleepBloodDayBean(Parcel parcel) {
        this.below85Count = 0;
        this.hasDotBloodLine = false;
        this.noDataFor24MinutesCount = 0;
        this.bloodOxDataList = new ArrayList();
        this.averageBlood = parcel.readInt();
        this.minBlood = parcel.readInt();
        this.below85Count = parcel.readInt();
        this.hasDotBloodLine = parcel.readByte() != 0;
        this.noDataFor24MinutesCount = parcel.readInt();
        this.bloodOxDataList = parcel.createTypedArrayList(TimeStampedData.CREATOR);
    }
}
