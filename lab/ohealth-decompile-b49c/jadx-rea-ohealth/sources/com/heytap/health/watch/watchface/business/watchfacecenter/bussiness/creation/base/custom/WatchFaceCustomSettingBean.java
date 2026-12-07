package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchFaceCustomSettingBean implements Parcelable {
    public static final Parcelable.Creator<WatchFaceCustomSettingBean> CREATOR = new a();
    private String index;
    private transient List<? extends WatchFaceCustomSettingItemBean> itemBeanList;
    private boolean showBottomLine;
    private String title;
    private String type;

    public class a implements Parcelable.Creator<WatchFaceCustomSettingBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WatchFaceCustomSettingBean createFromParcel(Parcel parcel) {
            return new WatchFaceCustomSettingBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WatchFaceCustomSettingBean[] newArray(int i) {
            return new WatchFaceCustomSettingBean[i];
        }
    }

    public WatchFaceCustomSettingBean() {
        this.type = "type_square_69_69";
        this.showBottomLine = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getIndex() {
        return this.index;
    }

    public List<? extends WatchFaceCustomSettingItemBean> getItemBeanList() {
        return this.itemBeanList;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public boolean isShowBottomLine() {
        return this.showBottomLine;
    }

    public void setIndex(String str) {
        this.index = str;
    }

    public void setItemBeanList(List<? extends WatchFaceCustomSettingItemBean> list) {
        this.itemBeanList = list;
    }

    public void setShowBottomLine(boolean z) {
        this.showBottomLine = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.index);
        parcel.writeString(this.type);
        parcel.writeByte(this.showBottomLine ? (byte) 1 : (byte) 0);
    }

    public WatchFaceCustomSettingBean(Parcel parcel) {
        this.type = "type_square_69_69";
        this.showBottomLine = true;
        this.title = parcel.readString();
        this.index = parcel.readString();
        this.type = parcel.readString();
        this.showBottomLine = parcel.readByte() != 0;
    }
}
