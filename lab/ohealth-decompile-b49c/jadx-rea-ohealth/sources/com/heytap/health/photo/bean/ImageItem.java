package com.heytap.health.photo.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.f2b;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class ImageItem implements Parcelable {
    public static final Parcelable.Creator<ImageItem> CREATOR = new Parcelable.Creator<ImageItem>() { // from class: com.heytap.health.photo.bean.ImageItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageItem createFromParcel(Parcel parcel) {
            return new ImageItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageItem[] newArray(int i) {
            return new ImageItem[i];
        }
    };
    public static final String TAG = "ImageItem";
    public long mAddTime;
    public int mHeight;
    public long mId;
    public boolean mIsGray;
    public String mMimeType;
    public String mName;
    public String mPath;
    public long mSize;
    public String mUriPath;
    public int mWidth;

    public ImageItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        String str;
        String str2 = this.mPath;
        if (str2 != null) {
            try {
                ImageItem imageItem = (ImageItem) obj;
                if (imageItem != null && (str = imageItem.mPath) != null) {
                    return str2.equalsIgnoreCase(str);
                }
                return false;
            } catch (ClassCastException e) {
                f2b.g("ImageItem", "[equals] --> " + e.getMessage());
            }
        }
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return "ImageItem{mId=" + this.mId + ", mName='" + this.mName + "', mPath='" + this.mPath + "', mUriPath='" + this.mUriPath + "', mSize=" + this.mSize + ", mWidth=" + this.mWidth + ", mHeight=" + this.mHeight + ", mMimeType='" + this.mMimeType + "', mAddTime=" + this.mAddTime + ", mIsGray=" + this.mIsGray + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mName);
        parcel.writeString(this.mPath);
        parcel.writeLong(this.mSize);
        parcel.writeInt(this.mWidth);
        parcel.writeInt(this.mHeight);
        parcel.writeString(this.mMimeType);
        parcel.writeLong(this.mAddTime);
        parcel.writeByte(this.mIsGray ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.mId);
        parcel.writeString(this.mUriPath);
    }

    public ImageItem(Parcel parcel) {
        this.mName = parcel.readString();
        this.mPath = parcel.readString();
        this.mSize = parcel.readLong();
        this.mWidth = parcel.readInt();
        this.mHeight = parcel.readInt();
        this.mMimeType = parcel.readString();
        this.mAddTime = parcel.readLong();
        this.mIsGray = parcel.readByte() != 0;
        this.mId = parcel.readLong();
        this.mUriPath = parcel.readString();
    }
}
