package com.heytap.theme.watch.domain.dto.response;

import com.oplus.aiunit.vision.tjm;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class TagDto implements Serializable {
    private static final long serialVersionUID = -8484001714719315743L;

    @tjm(1)
    private long id;

    @tjm(2)
    private String name;

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "TagDto{id=" + this.id + ", name='" + this.name + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
