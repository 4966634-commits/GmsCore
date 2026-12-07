package com.heytap.theme.watch.domain.dto.request.downLoad;

import com.oplus.aiunit.vision.tjm;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class TestReportParam implements Serializable {
    private static final long serialVersionUID = -9078489340718545157L;

    @tjm(1)
    private Long masterId;

    public Long getMasterId() {
        return this.masterId;
    }

    public void setMasterId(Long l) {
        this.masterId = l;
    }

    public String toString() {
        return "TestReportParam{masterId=" + this.masterId + AbstractJsonLexerKt.END_OBJ;
    }
}
