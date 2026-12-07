package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
class HandPaintPoint implements Parcelable {
    public static final Parcelable.Creator<HandPaintPoint> CREATOR = new a();
    public double X;
    public double Y;

    public class a implements Parcelable.Creator<HandPaintPoint> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HandPaintPoint createFromParcel(Parcel parcel) {
            return new HandPaintPoint(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HandPaintPoint[] newArray(int i) {
            return new HandPaintPoint[i];
        }
    }

    public HandPaintPoint(Parcel parcel) {
        this.X = parcel.readDouble();
        this.Y = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.X);
        parcel.writeDouble(this.Y);
    }
}
