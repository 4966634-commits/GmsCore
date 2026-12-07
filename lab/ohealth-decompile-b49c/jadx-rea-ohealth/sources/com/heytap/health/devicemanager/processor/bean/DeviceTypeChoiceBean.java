package com.heytap.health.devicemanager.processor.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class DeviceTypeChoiceBean implements Parcelable {
    public static final Parcelable.Creator<DeviceTypeChoiceBean> CREATOR = new a();
    private String content;
    private String deviceModel;
    private int imageResId;
    private String imageUrl;
    private String keyword;
    private String title;
    private int type;

    public class a implements Parcelable.Creator<DeviceTypeChoiceBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceTypeChoiceBean createFromParcel(Parcel parcel) {
            return new DeviceTypeChoiceBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeviceTypeChoiceBean[] newArray(int i) {
            return new DeviceTypeChoiceBean[i];
        }
    }

    public DeviceTypeChoiceBean(Parcel parcel) {
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.deviceModel = parcel.readString();
        this.type = parcel.readInt();
        this.imageUrl = parcel.readString();
        this.imageResId = parcel.readInt();
        this.keyword = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getContent() {
        return this.content;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public int getImageResId() {
        return this.imageResId;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setImageResId(int i) {
        this.imageResId = i;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "DeviceTypeChoiceBean{title='" + this.title + "', content='" + this.content + "', deviceModel='" + this.deviceModel + "', type=" + this.type + ", keyword=" + this.keyword + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeString(this.deviceModel);
        parcel.writeInt(this.type);
        parcel.writeString(this.imageUrl);
        parcel.writeInt(this.imageResId);
        parcel.writeString(this.keyword);
    }

    public DeviceTypeChoiceBean() {
    }
}
