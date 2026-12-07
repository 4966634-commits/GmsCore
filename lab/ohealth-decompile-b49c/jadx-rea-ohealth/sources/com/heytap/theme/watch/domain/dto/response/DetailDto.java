package com.heytap.theme.watch.domain.dto.response;

import com.oplus.aiunit.vision.tjm;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class DetailDto {

    @tjm(3)
    private List<Object> cards;

    @tjm(1)
    private ThemewProductItemDto item;

    @tjm(2)
    private List<Object> tags;

    public List<Object> getCards() {
        return this.cards;
    }

    public ThemewProductItemDto getItem() {
        return this.item;
    }

    public List<Object> getTags() {
        return this.tags;
    }

    public void setCards(List<Object> list) {
        this.cards = list;
    }

    public void setItem(ThemewProductItemDto themewProductItemDto) {
        this.item = themewProductItemDto;
    }

    public void setTags(List<Object> list) {
        this.tags = list;
    }

    public String toString() {
        return "DetailDto{item=" + this.item + ", tags=" + this.tags + ", cards=" + this.cards + AbstractJsonLexerKt.END_OBJ;
    }
}
