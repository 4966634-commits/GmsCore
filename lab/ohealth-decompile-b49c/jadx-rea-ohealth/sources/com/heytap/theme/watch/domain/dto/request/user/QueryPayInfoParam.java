package com.heytap.theme.watch.domain.dto.request.user;

import com.heytap.theme.watch.domain.dto.request.AppImpInfo;
import com.oplus.aiunit.vision.tjm;
import java.io.Serializable;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class QueryPayInfoParam implements Serializable {
    private static final long serialVersionUID = 1807113536111198834L;

    @tjm(1)
    private List<AppImpInfo> appImpInfoList;

    public List<AppImpInfo> getAppImpInfoList() {
        return this.appImpInfoList;
    }

    public void setAppImpInfoList(List<AppImpInfo> list) {
        this.appImpInfoList = list;
    }

    public String toString() {
        return "QueryPayInfoParam{appImpInfoList=" + this.appImpInfoList + AbstractJsonLexerKt.END_OBJ;
    }
}
