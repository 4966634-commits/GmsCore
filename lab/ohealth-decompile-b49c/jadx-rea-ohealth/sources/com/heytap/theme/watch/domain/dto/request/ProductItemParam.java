package com.heytap.theme.watch.domain.dto.request;

import com.oplus.aiunit.vision.tjm;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class ProductItemParam {

    @tjm(1)
    private List<AppImpInfo> infos;

    @tjm(2)
    private String token;

    @tjm(3)
    private int type;

    public List<AppImpInfo> getInfos() {
        return this.infos;
    }

    public String getToken() {
        return this.token;
    }

    public int getType() {
        return this.type;
    }

    public void setInfos(List<AppImpInfo> list) {
        this.infos = list;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "ProductItemParam{infos=" + this.infos + ", token='" + this.token + "', type=" + this.type + AbstractJsonLexerKt.END_OBJ;
    }
}
