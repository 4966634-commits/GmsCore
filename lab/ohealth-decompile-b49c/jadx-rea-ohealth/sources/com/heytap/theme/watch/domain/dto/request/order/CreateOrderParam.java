package com.heytap.theme.watch.domain.dto.request.order;

import com.oplus.aiunit.vision.tjm;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class CreateOrderParam implements Serializable {
    private static final long serialVersionUID = 1102749371499641525L;

    @tjm(1)
    private Long masterId;

    @tjm(2)
    private Long versionId;

    public Long getMasterId() {
        return this.masterId;
    }

    public Long getVersionId() {
        return this.versionId;
    }

    public void setMasterId(Long l) {
        this.masterId = l;
    }

    public void setVersionId(Long l) {
        this.versionId = l;
    }

    public String toString() {
        return "CreateOrderParam{masterId=" + this.masterId + ", versionId=" + this.versionId + AbstractJsonLexerKt.END_OBJ;
    }
}
