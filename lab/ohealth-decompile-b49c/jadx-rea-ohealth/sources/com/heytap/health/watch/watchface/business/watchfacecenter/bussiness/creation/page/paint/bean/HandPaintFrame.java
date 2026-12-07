package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes2.dex */
public class HandPaintFrame implements Parcelable {
    public static final Parcelable.Creator<HandPaintFrame> CREATOR = new a();
    public List<HandPaintColor> Colors;
    public List<HandPaintPointsCount> PointsCounts;
    public List<HandPaintStep> Steps;

    public class a implements Parcelable.Creator<HandPaintFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HandPaintFrame createFromParcel(Parcel parcel) {
            return new HandPaintFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HandPaintFrame[] newArray(int i) {
            return new HandPaintFrame[i];
        }
    }

    public HandPaintFrame(Parcel parcel) {
        this.Colors = parcel.createTypedArrayList(HandPaintColor.CREATOR);
        this.PointsCounts = parcel.createTypedArrayList(HandPaintPointsCount.CREATOR);
        this.Steps = parcel.createTypedArrayList(HandPaintStep.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.Colors);
        parcel.writeTypedList(this.PointsCounts);
        parcel.writeTypedList(this.Steps);
    }
}
