package com.heytap.health.watch0.watchface.business.main.bean;

import com.google.gson.annotations.SerializedName;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class WatchDetailInfo {

    @SerializedName(ServiceNodeBundleKeys.DEVICE_NAME)
    private String mDeviceName;

    @SerializedName("imageUrl")
    private String mImageUrl;

    @SerializedName("skuList")
    private List<Sku> mSkuList;

    @SerializedName("slogan")
    private String mSlogan;

    public static class ImageList {

        @SerializedName("imageTypeCode")
        private String mImageTypeCode;

        @SerializedName("imageUrl")
        private String mImageUrl;

        public String getImageTypeCode() {
            return this.mImageTypeCode;
        }

        public String getImageUrl() {
            return this.mImageUrl;
        }

        public void setImageTypeCode(String str) {
            this.mImageTypeCode = str;
        }

        public void setImageUrl(String str) {
            this.mImageUrl = str;
        }

        public String toString() {
            return "ImageList{mImageUrl='" + this.mImageUrl + "', mImageTypeCode='" + this.mImageTypeCode + '\'' + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static class Sku {

        @SerializedName("defaultPackageCode")
        private String mDefaultPackageCode;

        @SerializedName("defaultSku")
        private int mDefaultSku;

        @SerializedName("imageList")
        private List<ImageList> mImageList;

        @SerializedName("rangle")
        private int mRangle;

        @SerializedName("skuCode")
        private String mSkuCode;

        @SerializedName("skuDesc")
        private String mSkuDesc;

        @SerializedName("surfaceType")
        private int mSurfaceType;

        public String getDefaultPackageCode() {
            return this.mDefaultPackageCode;
        }

        public int getDefaultSku() {
            return this.mDefaultSku;
        }

        public List<ImageList> getImageList() {
            return this.mImageList;
        }

        public int getRangle() {
            return this.mRangle;
        }

        public String getSkuCode() {
            return this.mSkuCode;
        }

        public String getSkuDesc() {
            return this.mSkuDesc;
        }

        public int getSurfaceType() {
            return this.mSurfaceType;
        }

        public void setDefaultPackageCode(String str) {
            this.mDefaultPackageCode = str;
        }

        public void setDefaultSku(int i) {
            this.mDefaultSku = i;
        }

        public void setImageList(List<ImageList> list) {
            this.mImageList = list;
        }

        public void setRangle(int i) {
            this.mRangle = i;
        }

        public void setSkuCode(String str) {
            this.mSkuCode = str;
        }

        public void setSkuDesc(String str) {
            this.mSkuDesc = str;
        }

        public void setSurfaceType(int i) {
            this.mSurfaceType = i;
        }

        public String toString() {
            return "Sku{mDefaultSku=" + this.mDefaultSku + ", mSkuCode='" + this.mSkuCode + "', mSkuDesc='" + this.mSkuDesc + "', mDefaultPackageCode='" + this.mDefaultPackageCode + "', mSurfaceType=" + this.mSurfaceType + ", mImageList=" + this.mImageList + ", mRangle=" + this.mRangle + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public String getDeviceName() {
        return this.mDeviceName;
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    public List<Sku> getSkuList() {
        return this.mSkuList;
    }

    public String getSlogan() {
        return this.mSlogan;
    }

    public void setDeviceName(String str) {
        this.mDeviceName = str;
    }

    public void setImageUrl(String str) {
        this.mImageUrl = str;
    }

    public void setSkuList(List<Sku> list) {
        this.mSkuList = list;
    }

    public void setSlogan(String str) {
        this.mSlogan = str;
    }

    public String toString() {
        return "WatchDetailInfo{mDeviceName='" + this.mDeviceName + "', mSlogan='" + this.mSlogan + "', mImageUrl='" + this.mImageUrl + "', mSkuList=" + this.mSkuList + AbstractJsonLexerKt.END_OBJ;
    }
}
