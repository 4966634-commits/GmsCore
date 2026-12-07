package com.heytap.health.band.bean;

import android.text.TextUtils;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nk8;
import java.io.Serializable;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class DialOnlineBean implements Serializable {
    private static final String TAG = "DialOnlineBean";
    public String chineseDesc;
    private String chineseName;
    public String dialKey;
    public String dialType;
    public String dialTypeEnglishName;
    public String dialTypeName;
    public String displayName;
    public String englishDesc;
    private String englishName;
    public boolean hasChoosed;
    public String previewImg;
    public String resPackageMd5;
    public int resPackageSize;
    public String resPackageUrl;
    public int version;
    public long versionTime;

    public static DialOnlineBean jsonItem(String str) {
        try {
            return (DialOnlineBean) nk8.a(str, DialOnlineBean.class);
        } catch (Exception e) {
            f2b.v(TAG, "jsonItem " + e);
            return null;
        }
    }

    public String getName() {
        if (TextUtils.isEmpty(this.displayName)) {
            Locale locale = jf8.a().getResources().getConfiguration().getLocales().get(0);
            String language = locale.getLanguage();
            String country = locale.getCountry();
            if ("zh".equalsIgnoreCase(language) && "CN".equalsIgnoreCase(country)) {
                String str = this.chineseName;
                this.displayName = str != null ? str : "";
            } else {
                String str2 = this.englishName;
                this.displayName = str2 != null ? str2 : "";
            }
        }
        return this.displayName;
    }

    public String getPreviewImg() {
        return this.previewImg;
    }

    public String jsonData() {
        try {
            return nk8.g(this);
        } catch (Exception e) {
            f2b.v(TAG, "jsonData " + e);
            return "";
        }
    }

    public String toString() {
        return "DialOnlineBean{previewImg='" + this.previewImg + "', dialType='" + this.dialType + "', dialTypeName='" + this.dialTypeName + "', chineseName='" + this.chineseName + "', previewImg='" + this.previewImg + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
