package com.heytap.health.watch0.watchface.business.online.local.bean;

import com.oplus.aiunit.vision.wzg;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class LocalDialConfig {
    private String dialType;
    private List<LocalDialBean> dials;
    private int hide;
    private String typeName;

    public String getDialType() {
        return this.dialType;
    }

    public List<LocalDialBean> getDials() {
        return this.dials;
    }

    public int getHide() {
        return this.hide;
    }

    public String getTypeName() {
        return wzg.a(this.typeName);
    }

    public void setDialType(String str) {
        this.dialType = str;
    }

    public void setDials(List<LocalDialBean> list) {
        this.dials = list;
    }

    public void setHide(int i) {
        this.hide = i;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }

    public String toString() {
        return "LocalOnlineConfig{dialType='" + this.dialType + "', typeName=" + this.typeName + ", dials=" + this.dials + AbstractJsonLexerKt.END_OBJ;
    }
}
