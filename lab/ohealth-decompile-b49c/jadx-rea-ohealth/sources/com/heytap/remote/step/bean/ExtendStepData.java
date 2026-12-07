package com.heytap.remote.step.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class ExtendStepData implements Parcelable {
    public static final Parcelable.Creator<ExtendStepData> CREATOR = new a();
    private int curStep;
    private List<Double> floors;
    private List<Integer> sportType;
    private long startTime;
    private List<Integer> steps;

    public class a implements Parcelable.Creator<ExtendStepData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ExtendStepData createFromParcel(Parcel parcel) {
            return new ExtendStepData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExtendStepData[] newArray(int i) {
            return new ExtendStepData[i];
        }
    }

    public ExtendStepData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCurStep() {
        return this.curStep;
    }

    public List<Double> getFloors() {
        return this.floors;
    }

    public List<Integer> getSportType() {
        return this.sportType;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public List<Integer> getSteps() {
        return this.steps;
    }

    public void setCurStep(int i) {
        this.curStep = i;
    }

    public void setFloors(List<Double> list) {
        this.floors = list;
    }

    public void setSportType(List<Integer> list) {
        this.sportType = list;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public void setSteps(List<Integer> list) {
        this.steps = list;
    }

    public String toString() {
        return "ExtendStepData{startTime=" + this.startTime + ", curStep=" + this.curStep + ", steps=" + this.steps + ", floors=" + this.floors + ", sportType=" + this.sportType + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.startTime);
        parcel.writeInt(this.curStep);
        parcel.writeList(this.steps);
        parcel.writeList(this.floors);
        parcel.writeList(this.sportType);
    }

    public ExtendStepData(Parcel parcel) {
        this.startTime = parcel.readLong();
        this.curStep = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.steps = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.floors = arrayList2;
        parcel.readList(arrayList2, Integer.class.getClassLoader());
        ArrayList arrayList3 = new ArrayList();
        this.sportType = arrayList3;
        parcel.readList(arrayList3, Integer.class.getClassLoader());
    }
}
