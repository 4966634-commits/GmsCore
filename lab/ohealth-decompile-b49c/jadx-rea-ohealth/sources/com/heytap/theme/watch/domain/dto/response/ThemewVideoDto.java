package com.heytap.theme.watch.domain.dto.response;

import com.oplus.aiunit.vision.tjm;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class ThemewVideoDto {

    @tjm(1)
    private String pic;

    @tjm(2)
    private String url;

    public String getPic() {
        return this.pic;
    }

    public String getUrl() {
        return this.url;
    }

    public void setPic(String str) {
        this.pic = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "ThemewVideoDto{pic='" + this.pic + "', url='" + this.url + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
