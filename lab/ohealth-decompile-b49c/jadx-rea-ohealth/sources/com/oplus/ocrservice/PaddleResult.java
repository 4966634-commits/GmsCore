package com.oplus.ocrservice;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public final class PaddleResult implements Parcelable {
    public static final Parcelable.Creator<PaddleResult> CREATOR = new a();
    public int mImageHeight;
    public int mImageWidth;
    public RectF mResultRectF;

    public class a implements Parcelable.Creator<PaddleResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PaddleResult createFromParcel(Parcel parcel) {
            PaddleResult paddleResult = new PaddleResult();
            paddleResult.mResultRectF = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
            paddleResult.mImageWidth = parcel.readInt();
            paddleResult.mImageHeight = parcel.readInt();
            return paddleResult;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PaddleResult[] newArray(int i) {
            return new PaddleResult[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mResultRectF, i);
        parcel.writeInt(this.mImageWidth);
        parcel.writeInt(this.mImageHeight);
    }
}
