package com.heytap.health.band.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.jf8;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class DialTypeBean {

    @SerializedName("dialType")
    public String dialType;

    @SerializedName("dialTypeEnglishName")
    public String dialTypeEnglishName;

    @SerializedName("dialTypeName")
    public String dialTypeName;
    public String displayName;

    public String getDialTypeName() {
        if (TextUtils.isEmpty(this.displayName)) {
            Locale locale = jf8.a().getResources().getConfiguration().getLocales().get(0);
            String language = locale.getLanguage();
            String country = locale.getCountry();
            if ("zh".equalsIgnoreCase(language) && "CN".equalsIgnoreCase(country)) {
                String str = this.dialTypeName;
                this.displayName = str != null ? str : "";
            } else {
                String str2 = this.dialTypeEnglishName;
                this.displayName = str2 != null ? str2 : "";
            }
        }
        return this.displayName;
    }

    public String toString() {
        return "DialTypeBean{dialType='" + this.dialType + "', dialTypeName='" + this.dialTypeName + "', displayName='" + this.displayName + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
