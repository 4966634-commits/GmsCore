package com.heytap.theme.watch.domain.dto.request;

import com.oplus.aiunit.vision.tjm;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class PageBaseParam {

    @tjm(3)
    private int offset;

    @tjm(2)
    private int size;

    @tjm(1)
    private int start;

    @tjm(4)
    private String token;

    public int getOffset() {
        return this.offset;
    }

    public int getSize() {
        return this.size;
    }

    public int getStart() {
        return this.start;
    }

    public String getToken() {
        return this.token;
    }

    public void setOffset(int i) {
        this.offset = i;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String toString() {
        return "PageBaseParam{start=" + this.start + ", size=" + this.size + ", offset=" + this.offset + ", token='" + this.token + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
