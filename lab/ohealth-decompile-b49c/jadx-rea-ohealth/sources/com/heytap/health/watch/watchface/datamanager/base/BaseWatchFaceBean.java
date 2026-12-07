package com.heytap.health.watch.watchface.datamanager.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.p6b;
import java.util.List;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes2.dex */
public class BaseWatchFaceBean implements Parcelable, Comparable<BaseWatchFaceBean> {
    public static final Parcelable.Creator<BaseWatchFaceBean> CREATOR = new a();
    public static final int PAY_STATUS_FREE = 2;
    public static final int PAY_STATUS_HAD_PAY = 1;
    public static final int PAY_STATUS_NO_PAY = 0;
    public static final String TAG = "BaseWatchFaceBean";
    private boolean hasUpdate;
    private boolean isCreationWf;
    private String jumpUrl;
    protected boolean mCanEdit;
    private WatchFace mCompanionWatchFace;
    protected int mCurrentStyleIndex;
    protected boolean mIsCurrent;
    private boolean mIsHidden;
    protected boolean mIsSelected;
    private boolean mIsUniversal;
    private boolean mLowPower;
    protected int mPositionIndex;
    private List<String> mPreviewResNames;
    private List<String> mPreviewUrls;
    protected int mStyleCount;
    private String mStyleUnique;
    private String mWfAuthor;
    private int mWfCategory;
    private String mWfDescription;
    private String mWfDescriptionEn;
    private String mWfDesigner;
    private String mWfName;
    private String mWfNameEn;
    private String mWfPkgName;
    private String mWfUnique;
    private String mWfVersion;
    private long masterId;
    private long size;
    private long versionId;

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

    public static String generateWfUnique(String str) {
        return p6b.b(str);
    }

    public boolean canEdit() {
        return this.mCanEdit;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof BaseWatchFaceBean) && getWfUnique().equals(((BaseWatchFaceBean) obj).getWfUnique());
    }

    public String getAdaptedLangWfName() {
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

    public WatchFace getCompanionWatchFace() {
        return this.mCompanionWatchFace;
    }

    public String getCurrentPreviewUrl() {
        int i;
        List<String> list = this.mPreviewUrls;
        if (list != null && (i = this.mCurrentStyleIndex) > -1) {
            if (i < list.size()) {
                return this.mPreviewUrls.get(this.mCurrentStyleIndex);
            }
            if (!this.mPreviewUrls.isEmpty()) {
                hnp.g("BaseWatchFaceBean", "[getCurrentPreviewUrl] --> preview url error styleIndex over previewUrls arrays item, mCurrentStyleIndex " + this.mCurrentStyleIndex);
                return this.mPreviewUrls.get(0);
            }
        }
        hnp.g("BaseWatchFaceBean", "[getCurrentPreviewUrl] --> preview url error");
        return "";
    }

    public int getCurrentStyleIndex() {
        return this.mCurrentStyleIndex;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public long getMasterId() {
        return this.masterId;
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

    public long getSize() {
        return this.size;
    }

    public int getStyleCount() {
        return this.mStyleCount;
    }

    public String getStyleUnique() {
        return this.mStyleUnique;
    }

    public long getVersionId() {
        return this.versionId;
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
        return this.mWfName;
    }

    public String getWfPkgName() {
        return this.mWfPkgName;
    }

    public String getWfUnique() {
        return this.mWfUnique;
    }

    public String getWfVersion() {
        return this.mWfVersion;
    }

    public boolean isCreationWf() {
        return this.isCreationWf;
    }

    public boolean isCurrent() {
        return this.mIsCurrent;
    }

    public boolean isHasUpdate() {
        return this.hasUpdate;
    }

    public boolean isHidden() {
        return this.mIsHidden;
    }

    public boolean isLowPower() {
        return this.mLowPower;
    }

    public boolean isNoPay() {
        return false;
    }

    public boolean isSelected() {
        return this.mIsSelected;
    }

    public boolean isUniversal() {
        return this.mIsUniversal;
    }

    public void setCanEdit(boolean z) {
        this.mCanEdit = z;
    }

    public void setCompanionWatchFace(WatchFace watchFace) {
        this.mCompanionWatchFace = watchFace;
    }

    public void setCreationWf(boolean z) {
        this.isCreationWf = z;
    }

    public void setCurrent(boolean z) {
        this.mIsCurrent = z;
    }

    public void setCurrentStyleIndex(int i) {
        this.mCurrentStyleIndex = i;
    }

    public void setHasUpdate(boolean z) {
        this.hasUpdate = z;
    }

    public void setHidden(boolean z) {
        this.mIsHidden = z;
    }

    public void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public void setLowPower(boolean z) {
        this.mLowPower = z;
    }

    public void setMasterId(long j) {
        this.masterId = j;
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

    public void setSize(long j) {
        this.size = j;
    }

    public void setStyleCount(int i) {
        this.mStyleCount = i;
    }

    public void setStyleUnique(String str) {
        this.mStyleUnique = str;
    }

    public void setUniversal(boolean z) {
        this.mIsUniversal = z;
    }

    public void setVersionId(long j) {
        this.versionId = j;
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

    public void setWfPkgName(String str) {
        this.mWfPkgName = str;
    }

    public void setWfUnique(String str) {
        this.mWfUnique = str;
    }

    public void setWfVersion(String str) {
        this.mWfVersion = str;
    }

    public String toString() {
        return "BaseWatchFaceBean{  mWfName='" + this.mWfName + "'  mWfUnique='" + this.mWfUnique + "'  mWfPkgName='" + this.mWfPkgName + "', mIsCurrent=" + this.mIsCurrent + "', mPreviewUrls=" + this.mPreviewUrls + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mWfCategory);
        parcel.writeByte(this.mIsSelected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsCurrent ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mCanEdit ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mCurrentStyleIndex);
        parcel.writeInt(this.mStyleCount);
        parcel.writeInt(this.mPositionIndex);
        parcel.writeString(this.mStyleUnique);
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
        parcel.writeByte(this.mIsUniversal ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsHidden ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mWfPkgName);
    }

    public BaseWatchFaceBean(Parcel parcel) {
        this.mWfCategory = parcel.readInt();
        this.mIsSelected = parcel.readByte() != 0;
        this.mIsCurrent = parcel.readByte() != 0;
        this.mCanEdit = parcel.readByte() != 0;
        this.mCurrentStyleIndex = parcel.readInt();
        this.mStyleCount = parcel.readInt();
        this.mPositionIndex = parcel.readInt();
        this.mStyleUnique = parcel.readString();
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
        this.mIsUniversal = parcel.readByte() != 0;
        this.mIsHidden = parcel.readByte() != 0;
        this.mWfPkgName = parcel.readString();
    }

    @Override // java.lang.Comparable
    public int compareTo(BaseWatchFaceBean baseWatchFaceBean) {
        return this.mPositionIndex - baseWatchFaceBean.getPositionIndex();
    }
}
