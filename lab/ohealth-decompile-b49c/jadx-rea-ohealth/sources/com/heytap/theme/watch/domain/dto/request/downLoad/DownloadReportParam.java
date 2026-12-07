package com.heytap.theme.watch.domain.dto.request.downLoad;

import com.oplus.aiunit.vision.tjm;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class DownloadReportParam implements Serializable {
    private static final long serialVersionUID = -9078489340718545157L;

    @tjm(1)
    private Long masterId;

    @tjm(2)
    private String pkgNameMd5;

    @tjm(3)
    private Long versionId;

    public Long getMasterId() {
        return this.masterId;
    }

    public String getPkgNameMd5() {
        return this.pkgNameMd5;
    }

    public Long getVersionId() {
        return this.versionId;
    }

    public void setMasterId(Long l) {
        this.masterId = l;
    }

    public void setPkgNameMd5(String str) {
        this.pkgNameMd5 = str;
    }

    public void setVersionId(Long l) {
        this.versionId = l;
    }

    public String toString() {
        return "DownloadReportParam{masterId=" + this.masterId + ", pkgNameMd5='" + this.pkgNameMd5 + "', versionId=" + this.versionId + AbstractJsonLexerKt.END_OBJ;
    }
}
