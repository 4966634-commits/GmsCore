package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes2.dex */
class HandPaintStep implements Parcelable {
    public static final Parcelable.Creator<HandPaintStep> CREATOR = new a();
    public List<HandPaintPoint> Points;

    public class a implements Parcelable.Creator<HandPaintStep> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HandPaintStep createFromParcel(Parcel parcel) {
            return new HandPaintStep(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HandPaintStep[] newArray(int i) {
            return new HandPaintStep[i];
        }
    }

    public HandPaintStep(Parcel parcel) {
        this.Points = parcel.createTypedArrayList(HandPaintPoint.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.Points);
    }
}
