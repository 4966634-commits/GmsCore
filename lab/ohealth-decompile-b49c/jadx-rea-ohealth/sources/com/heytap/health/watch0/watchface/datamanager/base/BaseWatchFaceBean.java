package com.heytap.health.watch0.watchface.datamanager.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import java.util.List;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes2.dex */
public class BaseWatchFaceBean implements Parcelable, Comparable<BaseWatchFaceBean> {
    public static final Parcelable.Creator<BaseWatchFaceBean> CREATOR = new a();
    public static final String TAG = "BaseWatchFaceBean";
    protected int mCurrentStyleIndex;
    protected boolean mIsCurrent;
    private boolean mIsHidden;
    protected boolean mIsSelected;
    protected int mPositionIndex;
    private List<String> mPreviewResNames;
    private List<String> mPreviewUrls;
    protected int mStyleCount;
    private String mWfAuthor;
    private int mWfCategory;
    private String mWfDescription;
    private String mWfDescriptionEn;
    private String mWfDesigner;
    private String mWfName;
    private String mWfNameEn;
    private String mWfUnique;
    private String mWfVersion;

    public class a implements Parcelable.Creator<BaseWatchFaceBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaseWatchFaceBean createFromParcel(Parcel parcel) {
            return new BaseWatchFaceBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaseWatchFaceBean[] newArray(int i) {
            return new BaseWatchFaceBean[i];
        }
    }

    public BaseWatchFaceBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof BaseWatchFaceBean) && getWfUnique().equals(((BaseWatchFaceBean) obj).getWfUnique());
    }

    public String getCurrentPreviewUrl() {
        int i;
        List<String> list = this.mPreviewUrls;
        if (list != null && (i = this.mCurrentStyleIndex) > -1 && i < list.size()) {
            return this.mPreviewUrls.get(this.mCurrentStyleIndex);
        }
        hnp.b("BaseWatchFaceBean", "[getCurrentPreviewUrl] --> preview url error");
        return "";
    }

    public int getCurrentStyleIndex() {
        return this.mCurrentStyleIndex;
    }

    public int getPositionIndex() {
        return this.mPositionIndex;
    }

    public List<String> getPreviewResNames() {
        return this.mPreviewResNames;
    }

    public List<String> getPreviewUrls() {
        return this.mPreviewUrls;
    }

    public int getStyleCount() {
        return this.mStyleCount;
    }

    public String getWfAuthor() {
        return this.mWfAuthor;
    }

    public int getWfCategory() {
        return this.mWfCategory;
    }

    public String getWfDescription() {
        return this.mWfDescription;
    }

    public String getWfDescriptionEn() {
        return this.mWfDescriptionEn;
    }

    public String getWfDesigner() {
        return this.mWfDesigner;
    }

    public String getWfName() {
        Locale locale = jf8.a().getResources().getConfiguration().getLocales().get(0);
        String language = locale.getLanguage();
        String country = locale.getCountry();
        if ("zh".equalsIgnoreCase(language) && "CN".equalsIgnoreCase(country)) {
            String str = this.mWfName;
            return str == null ? "" : str;
        }
        String str2 = this.mWfNameEn;
        return str2 == null ? "" : str2;
    }

    public String getWfUnique() {
        return this.mWfUnique;
    }

    public String getWfVersion() {
        return this.mWfVersion;
    }

    public boolean isCurrent() {
        return this.mIsCurrent;
    }

    public boolean isHidden() {
        return this.mIsHidden;
    }

    public boolean isSelected() {
        return this.mIsSelected;
    }

    public void setCurrent(boolean z) {
        this.mIsCurrent = z;
    }

    public void setCurrentStyleIndex(int i) {
        this.mCurrentStyleIndex = i;
    }

    public void setHidden(boolean z) {
        this.mIsHidden = z;
    }

    public void setPositionIndex(int i) {
        this.mPositionIndex = i;
    }

    public void setPreviewResNames(List<String> list) {
        this.mPreviewResNames = list;
    }

    public void setPreviewUrls(List<String> list) {
        this.mPreviewUrls = list;
    }

    public void setSelected(boolean z) {
        this.mIsSelected = z;
    }

    public void setStyleCount(int i) {
        this.mStyleCount = i;
    }

    public void setWfAuthor(String str) {
        this.mWfAuthor = str;
    }

    public void setWfCategory(int i) {
        this.mWfCategory = i;
    }

    public void setWfDescription(String str) {
        this.mWfDescription = str;
    }

    public void setWfDescriptionEn(String str) {
        this.mWfDescriptionEn = str;
    }

    public void setWfDesigner(String str) {
        this.mWfDesigner = str;
    }

    public void setWfName(String str) {
        this.mWfName = str;
    }

    public void setWfNameEn(String str) {
        this.mWfNameEn = str;
    }

    public void setWfUnique(String str) {
        this.mWfUnique = str;
    }

    public void setWfVersion(String str) {
        this.mWfVersion = str;
    }

    public String toString() {
        return "BaseWatchFaceBean{mIsCurrent=" + this.mIsCurrent + ", mWfUnique='" + this.mWfUnique + "', mWfName='" + this.mWfName + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mWfCategory);
        parcel.writeByte(this.mIsSelected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsCurrent ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mCurrentStyleIndex);
        parcel.writeString(this.mWfUnique);
        parcel.writeString(this.mWfVersion);
        parcel.writeString(this.mWfName);
        parcel.writeString(this.mWfNameEn);
        parcel.writeString(this.mWfDescription);
        parcel.writeString(this.mWfDescriptionEn);
        parcel.writeString(this.mWfAuthor);
        parcel.writeString(this.mWfDesigner);
        parcel.writeStringList(this.mPreviewResNames);
        parcel.writeStringList(this.mPreviewUrls);
        parcel.writeInt(this.mStyleCount);
    }

    public BaseWatchFaceBean(Parcel parcel) {
        this.mWfCategory = parcel.readInt();
        this.mIsSelected = parcel.readByte() != 0;
        this.mIsCurrent = parcel.readByte() != 0;
        this.mCurrentStyleIndex = parcel.readInt();
        this.mWfUnique = parcel.readString();
        this.mWfVersion = parcel.readString();
        this.mWfName = parcel.readString();
        this.mWfNameEn = parcel.readString();
        this.mWfDescription = parcel.readString();
        this.mWfDescriptionEn = parcel.readString();
        this.mWfAuthor = parcel.readString();
        this.mWfDesigner = parcel.readString();
        this.mPreviewResNames = parcel.createStringArrayList();
        this.mPreviewUrls = parcel.createStringArrayList();
        this.mStyleCount = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public int compareTo(BaseWatchFaceBean baseWatchFaceBean) {
        return this.mPositionIndex - baseWatchFaceBean.getPositionIndex();
    }
}
