package com.heytap.theme.watch.domain.dto.response;

import com.oplus.aiunit.vision.tjm;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class ProductItemListDto {

    @tjm(1)
    private List<ThemewProductItemDto> items;

    public List<ThemewProductItemDto> getItems() {
        return this.items;
    }

    public void setItems(List<ThemewProductItemDto> list) {
        this.items = list;
    }

    public String toString() {
        return "ProductItemListDto{items=" + this.items + AbstractJsonLexerKt.END_OBJ;
    }
}
