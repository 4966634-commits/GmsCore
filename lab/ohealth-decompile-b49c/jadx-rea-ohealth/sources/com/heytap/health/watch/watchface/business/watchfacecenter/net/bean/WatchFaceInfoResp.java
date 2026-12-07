package com.heytap.health.watch.watchface.business.watchfacecenter.net.bean;

import androidx.annotation.Keep;
import com.heytap.theme.watch.domain.dto.response.ThemewProductItemDto;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes2.dex */
public class WatchFaceInfoResp {
    private List<ThemewProductItemDto> items;

    public List<ThemewProductItemDto> getItems() {
        return this.items;
    }

    public void setItems(List<ThemewProductItemDto> list) {
        this.items = list;
    }

    public String toString() {
        return "WatchFaceInfoResp{items=" + this.items + AbstractJsonLexerKt.END_OBJ;
    }
}
