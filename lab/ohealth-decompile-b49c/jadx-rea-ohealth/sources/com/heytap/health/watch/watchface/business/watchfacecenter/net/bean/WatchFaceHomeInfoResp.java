package com.heytap.health.watch.watchface.business.watchfacecenter.net.bean;

import androidx.annotation.Keep;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes2.dex */
public class WatchFaceHomeInfoResp {
    private List<WatchFaceHomeCard> cards;
    private boolean isEnd;
    private long pageKey;
    private String title;

    public List<WatchFaceHomeCard> getCards() {
        return this.cards;
    }

    public boolean getIsEnd() {
        return this.isEnd;
    }

    public long getPageKey() {
        return this.pageKey;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCards(List<WatchFaceHomeCard> list) {
        this.cards = list;
    }

    public void setIsEnd(boolean z) {
        this.isEnd = z;
    }

    public void setPageKey(long j) {
        this.pageKey = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "WatchFaceHomeInfoResp{cards=" + this.cards + ", isEnd=" + this.isEnd + ", pageKey=" + this.pageKey + ", title='" + this.title + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
