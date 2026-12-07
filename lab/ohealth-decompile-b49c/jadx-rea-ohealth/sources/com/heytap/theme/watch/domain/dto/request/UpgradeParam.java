package com.heytap.theme.watch.domain.dto.request;

import com.oplus.aiunit.vision.tjm;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class UpgradeParam {

    @tjm(1)
    private List<AppImpInfo> items;

    @tjm(2)
    private String token;

    public List<AppImpInfo> getItems() {
        return this.items;
    }

    public String getToken() {
        return this.token;
    }

    public void setItems(List<AppImpInfo> list) {
        this.items = list;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String toString() {
        return "UpgradeParam{items=" + this.items + ", token='" + this.token + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
