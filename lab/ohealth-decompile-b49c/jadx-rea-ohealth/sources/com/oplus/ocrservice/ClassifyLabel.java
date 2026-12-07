package com.oplus.ocrservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class ClassifyLabel implements Parcelable {
    public static final Parcelable.Creator<ClassifyLabel> CREATOR = new a();
    public int mId = 0;
    public float mScore = 0.0f;
    public String mLabel = null;

    public class a implements Parcelable.Creator<ClassifyLabel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassifyLabel createFromParcel(Parcel parcel) {
            ClassifyLabel classifyLabel = new ClassifyLabel();
            classifyLabel.mId = parcel.readInt();
            classifyLabel.mScore = parcel.readFloat();
            classifyLabel.mLabel = parcel.readString();
            return classifyLabel;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassifyLabel[] newArray(int i) {
            return new ClassifyLabel[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ClassifyLabel [mId=" + this.mId + ", mScore=" + this.mScore + ", mLabel=" + this.mLabel + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mId);
        parcel.writeFloat(this.mScore);
        parcel.writeString(this.mLabel);
    }
}
