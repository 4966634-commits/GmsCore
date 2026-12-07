package com.heytap.health.watch.watchface.datamanager.base;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes2.dex */
public class WatchDetailInfo {

    @SerializedName(ServiceNodeBundleKeys.DEVICE_NAME)
    private String mDeviceName;

    @SerializedName("imageUrl")
    private String mImageUrl;

    @SerializedName("skuList")
    private List<b> mSkuList;

    @SerializedName("slogan")
    private String mSlogan;

    public static class a {

        @SerializedName("imageUrl")
        private String a;

        @SerializedName("imageTypeCode")
        private String b;

        public String a() {
            return this.b;
        }

        public String b() {
            return this.a;
        }

        public String toString() {
            return "ImageList{mImageUrl='" + this.a + "', mImageTypeCode='" + this.b + '\'' + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static class b {

        @SerializedName("defaultSku")
        private int a;

        @SerializedName("skuCode")
        private String b;

        @SerializedName("skuDesc")
        private String c;

        @SerializedName("defaultPackageCode")
        private String d;

        @SerializedName("surfaceType")
        private int e;

        @SerializedName("imageList")
        private List<a> f;

        @SerializedName("rangle")
        private int g;

        public List<a> a() {
            return this.f;
        }

        public int b() {
            return this.g;
        }

        public String c() {
            return this.b;
        }

        public String toString() {
            return "Sku{mDefaultSku=" + this.a + ", mSkuCode='" + this.b + "', mSkuDesc='" + this.c + "', mDefaultPackageCode='" + this.d + "', mSurfaceType=" + this.e + ", mImageList=" + this.f + ", mRangle=" + this.g + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public String getDeviceName() {
        return this.mDeviceName;
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    public List<b> getSkuList() {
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

    public void setSkuList(List<b> list) {
        this.mSkuList = list;
    }

    public void setSlogan(String str) {
        this.mSlogan = str;
    }

    public String toString() {
        return "WatchDetailInfo{mDeviceName='" + this.mDeviceName + "', mSlogan='" + this.mSlogan + "', mImageUrl='" + this.mImageUrl + "', mSkuList=" + this.mSkuList + AbstractJsonLexerKt.END_OBJ;
    }
}
