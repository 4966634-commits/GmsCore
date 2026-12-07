package com.heytap.theme.watch.domain.dto.response;

import com.oplus.aiunit.vision.tjm;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class UpgradeDto {

    @tjm(1)
    private List<UpgradeInfo> infos;

    public List<UpgradeInfo> getInfos() {
        return this.infos;
    }

    public void setInfos(List<UpgradeInfo> list) {
        this.infos = list;
    }

    public String toString() {
        return "UpgradeDto{infos=" + this.infos + AbstractJsonLexerKt.END_OBJ;
    }
}
