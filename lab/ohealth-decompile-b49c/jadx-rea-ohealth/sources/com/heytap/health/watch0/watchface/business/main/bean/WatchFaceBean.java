package com.heytap.health.watch0.watchface.business.main.bean;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.outfits.vector.VectorDrawableCompatLocal;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.bzg;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jn1;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.pg3;
import com.oplus.aiunit.vision.vfl;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class WatchFaceBean extends BaseWatchFaceBean implements Parcelable {
    private static final String COLOR_BLACK = "#000000";
    public static final Parcelable.Creator<WatchFaceBean> CREATOR = new Parcelable.Creator<WatchFaceBean>() { // from class: com.heytap.health.watch0.watchface.business.main.bean.WatchFaceBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WatchFaceBean createFromParcel(Parcel parcel) {
            return new WatchFaceBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WatchFaceBean[] newArray(int i) {
            return new WatchFaceBean[i];
        }
    };
    public static final String MAIN_COLOR = "mainColor";
    private static final String PURE_B = "pure_b";
    private static final String PURE_D = "pure_d";
    public static final String SECOND_COLOR = "secondColor";
    public static final String TAG = "WatchFaceBean";
    public static final String TAG_M_COLOR = "mColor";
    public static final String TAG_M_COLORS = "mColors";
    public static final String TAG_M_ENGINE_BACKGROUND = "mEngineBackground";
    public static final String TAG_M_EXTRA_JSON = "mExtraJson";
    public static final String TAG_M_FROM_SDCARD = "mFromSdcard";
    public static final String TAG_M_INDEX = "mIndex";
    public static final String TAG_M_TIME_HAND_CONFIG = "mTimeHandConfig";
    public static final String TAG_M_TIME_PRE_VIEW = "mTimePreView";
    public static final String TAG_M_TIME_STYLE = "mTimeStyle";
    public static final String TAG_M_TIME_TEXT_CONFIG = "mTimeTextConfig";
    public static final String TAG_M_TIME_TEXT_DIVERSITY_CONFIG = "mTimeTextDiversityConfig";
    public static final String TAG_M_TIME_TEXT_FONT_PACKAGE_CONFIG = "mTimeFontPackageConfig";
    public static final String THIRD_COLOR = "thirdColor";
    private transient Bitmap mBitmap;
    private Proto.DeviceInfo mDeviceInfo;
    private int mNameId;
    private String mPackageName;
    private int mPreviewId;
    private bzg mResourcesManager;
    private String mServiceName;
    private vfl mStoreHelper;
    private JSONArray mStyles;
    private String mStylesStr;

    public WatchFaceBean() {
    }

    private Bitmap getDefaultBitmap() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(402, 476, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(Color.parseColor(COLOR_BLACK));
        return bitmapCreateBitmap;
    }

    private void refreshBitmap() {
        refreshStyles();
        try {
            if (this.mCurrentStyleIndex < this.mStyles.length()) {
                int i = this.mPreviewId;
                if (i != 0) {
                    this.mBitmap = jn1.t(this.mResourcesManager.f(this.mPackageName, i), this.mDeviceInfo.getScreenWidth(), this.mDeviceInfo.getScreenHeight());
                    return;
                } else {
                    this.mBitmap = getPreViewBitmap((JSONObject) this.mStyles.get(this.mCurrentStyleIndex), this.mPackageName);
                    return;
                }
            }
            JSONObject jSONObjectL = jp7.l(this.mStoreHelper.s(), getPackageName(), getServiceName());
            hnp.a("WatchFaceBean", "[refreshBitmap] style " + jSONObjectL);
            if (jSONObjectL == null) {
                setDefaultWatchFacePreview();
                return;
            }
            this.mStyles.put(this.mCurrentStyleIndex, jSONObjectL);
            this.mStylesStr = this.mStyles.toString();
            this.mBitmap = getPreViewBitmap(jSONObjectL, getPackageName());
        } catch (Throwable th) {
            hnp.a("WatchFaceBean", "[refreshBitmap] --> reset styleIndex=0 , error=" + th.getMessage());
            setDefaultWatchFacePreview();
        }
    }

    private void refreshStyles() {
        if (this.mStyles != null || this.mStylesStr == null) {
            return;
        }
        try {
            this.mStyles = new JSONArray(this.mStylesStr);
        } catch (JSONException unused) {
            hnp.a("WatchFaceBean", "[getStyles] --> json parse error ,mStylesStr = " + this.mStylesStr);
        }
    }

    private void setDefaultWatchFacePreview() {
        try {
            JSONObject jSONObjectOptJSONObject = this.mStyles.optJSONObject(0);
            this.mCurrentStyleIndex = 0;
            setPreviewId(this.mResourcesManager.i(jSONObjectOptJSONObject, this.mPackageName));
            this.mBitmap = this.mResourcesManager.f(this.mPackageName, this.mPreviewId);
        } catch (Exception e) {
            hnp.a("WatchFaceBean", "[refreshBitmap] --> when reset styleIndex=0 , error=" + e.getMessage());
        }
    }

    @Override // com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bitmap getBitmap() {
        if (this.mBitmap == null) {
            refreshBitmap();
        }
        Bitmap bitmap = this.mBitmap;
        return bitmap == null ? getDefaultBitmap() : bitmap;
    }

    @Override // com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean
    public int getCurrentStyleIndex() {
        return this.mCurrentStyleIndex;
    }

    public int getNameId() {
        return this.mNameId;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public Bitmap getPreViewBitmap(JSONObject jSONObject, String str) {
        try {
            String strOptString = jSONObject.optString("mEngineBackground");
            Resources resourcesM = this.mResourcesManager.m(str);
            if (resourcesM == null) {
                hnp.b("WatchFaceBean", "[getPreViewBitmap] --> resources = null");
                return null;
            }
            VectorDrawableCompatLocal vectorDrawableCompatLocalCreate = VectorDrawableCompatLocal.create(resourcesM, this.mResourcesManager.h(resourcesM, strOptString, str), null);
            if (vectorDrawableCompatLocalCreate == null) {
                hnp.b("WatchFaceBean", "[getPreViewBitmap] --> vector = null");
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("mExtraJson"));
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("mColors");
            vectorDrawableCompatLocalCreate.setAllowCaching(false);
            VectorDrawableCompatLocal.VFullPath vFullPath = (VectorDrawableCompatLocal.VFullPath) vectorDrawableCompatLocalCreate.getTargetByName("mainColor");
            VectorDrawableCompatLocal.VFullPath vFullPath2 = (VectorDrawableCompatLocal.VFullPath) vectorDrawableCompatLocalCreate.getTargetByName("secondColor");
            VectorDrawableCompatLocal.VFullPath vFullPath3 = (VectorDrawableCompatLocal.VFullPath) vectorDrawableCompatLocalCreate.getTargetByName("thirdColor");
            if (jSONArrayOptJSONArray.length() > 2) {
                if (vFullPath != null) {
                    vFullPath.setFillColor(jSONArrayOptJSONArray.getInt(0));
                }
                if (vFullPath2 != null) {
                    vFullPath2.setFillColor(jSONArrayOptJSONArray.getInt(1));
                }
                if (vFullPath3 != null) {
                    vFullPath3.setFillColor(jSONArrayOptJSONArray.getInt(2));
                }
            } else if (jSONArrayOptJSONArray.length() > 1) {
                if (vFullPath != null) {
                    vFullPath.setFillColor(jSONArrayOptJSONArray.getInt(0));
                }
                if (vFullPath2 != null) {
                    vFullPath2.setFillColor(jSONArrayOptJSONArray.getInt(1));
                }
            } else if (jSONArrayOptJSONArray.length() > 0) {
                if (vFullPath != null) {
                    vFullPath.setFillColor(jSONArrayOptJSONArray.getInt(0));
                }
                int iE = pg3.e(jSONArrayOptJSONArray.getInt(0));
                if (strOptString.contains(PURE_B)) {
                    hnp.a("WatchFaceBean", "[getPreViewDrawable] --> category = b or d");
                    iE = pg3.d(jSONArrayOptJSONArray.getInt(0));
                }
                if (vFullPath2 != null) {
                    vFullPath2.setFillColor(iE);
                }
                if (vFullPath3 != null) {
                    vFullPath3.setFillColor(iE);
                }
            }
            Bitmap bitmapH = jn1.h(vectorDrawableCompatLocalCreate);
            if (strOptString.contains(PURE_D)) {
                return bitmapH;
            }
            int iH = this.mResourcesManager.h(resourcesM, jSONObject2.optString("mTimePreView"), str);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return jn1.j(bitmapH, BitmapFactory.decodeResource(resourcesM, iH, options));
        } catch (Exception e) {
            hnp.b("WatchFaceBean", "[getPreViewDrawable] --> " + e.getMessage());
            return null;
        }
    }

    public int getPreviewId() {
        return this.mPreviewId;
    }

    public String getServiceName() {
        return this.mServiceName;
    }

    @Override // com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean
    public int getStyleCount() {
        return this.mStyleCount;
    }

    public JSONArray getStyles() {
        refreshStyles();
        return this.mStyles;
    }

    @Override // com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean
    public String getWfName() {
        return this.mResourcesManager.j(this.mPackageName, this.mNameId);
    }

    @Override // com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean
    public String getWfUnique() {
        if (TextUtils.isEmpty(this.mPackageName) || TextUtils.isEmpty(this.mServiceName)) {
            return "";
        }
        if (this.mServiceName.startsWith(".")) {
            this.mServiceName = this.mPackageName + this.mServiceName;
        }
        return this.mPackageName + "/" + this.mServiceName;
    }

    @Override // com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean
    public void setCurrentStyleIndex(int i) {
        refreshStyles();
        try {
            JSONArray jSONArray = this.mStyles;
            if (jSONArray == null || i >= jSONArray.length()) {
                JSONArray jSONArray2 = this.mStyles;
                if (jSONArray2 == null || i != jSONArray2.length()) {
                    hnp.a("WatchFaceBean", "[setCurrentStyleIndex] --> error reset styleIndex=0");
                    this.mCurrentStyleIndex = 0;
                    JSONArray jSONArray3 = this.mStyles;
                    if (jSONArray3 != null) {
                        setPreviewId(this.mResourcesManager.i(jSONArray3.optJSONObject(0), this.mPackageName));
                    }
                } else {
                    this.mCurrentStyleIndex = i;
                }
            } else {
                this.mCurrentStyleIndex = i;
                setPreviewId(this.mResourcesManager.i(this.mStyles.optJSONObject(i), this.mPackageName));
            }
        } catch (Exception e) {
            hnp.a("WatchFaceBean", "[setCurrentStyleIndex] --> currentStyleIndex=" + i + " , error=" + e.getMessage());
        }
        refreshBitmap();
    }

    public void setNameId(int i) {
        this.mNameId = i;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }

    public void setPreviewId(int i) {
        this.mPreviewId = i;
    }

    public void setServiceName(String str) {
        this.mServiceName = str;
    }

    @Override // com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean
    public void setStyleCount(int i) {
        this.mStyleCount = i;
    }

    public void setStyles(JSONArray jSONArray) {
        this.mStylesStr = jSONArray.toString();
        this.mStyles = jSONArray;
    }

    @Override // com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean
    public String toString() {
        return "WatchFaceBean{mIsSelected=" + this.mIsSelected + ", mIsCurrent=" + this.mIsCurrent + ", mWfUnique='" + getWfUnique() + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public void updateStyle() throws Throwable {
        try {
            JSONObject jSONObjectL = jp7.l(this.mStoreHelper.s(), getPackageName(), getServiceName());
            JSONArray jSONArray = this.mStyles;
            if (jSONArray == null || jSONObjectL == null) {
                return;
            }
            jSONArray.put(this.mCurrentStyleIndex, jSONObjectL);
            this.mStylesStr = this.mStyles.toString();
            this.mBitmap = getPreViewBitmap(jSONObjectL, getPackageName());
        } catch (Exception e) {
            hnp.a("WatchFaceBean", "[updateStyle] --> updata from sdcard ... exception = " + e.getMessage());
        }
    }

    @Override // com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.mIsSelected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsCurrent ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mPackageName);
        parcel.writeString(this.mServiceName);
        parcel.writeInt(this.mPreviewId);
        parcel.writeInt(this.mNameId);
        parcel.writeInt(this.mStyleCount);
        parcel.writeInt(this.mPositionIndex);
        parcel.writeInt(this.mCurrentStyleIndex);
        parcel.writeString(this.mStylesStr);
    }

    public WatchFaceBean(bzg bzgVar, vfl vflVar, Proto.DeviceInfo deviceInfo) {
        this.mResourcesManager = bzgVar;
        this.mStoreHelper = vflVar;
        this.mDeviceInfo = deviceInfo;
    }

    public WatchFaceBean(Parcel parcel) {
        this.mIsSelected = parcel.readByte() != 0;
        this.mIsCurrent = parcel.readByte() != 0;
        this.mPackageName = parcel.readString();
        this.mServiceName = parcel.readString();
        this.mPreviewId = parcel.readInt();
        this.mNameId = parcel.readInt();
        this.mStyleCount = parcel.readInt();
        this.mPositionIndex = parcel.readInt();
        this.mCurrentStyleIndex = parcel.readInt();
        this.mStylesStr = parcel.readString();
    }
}
