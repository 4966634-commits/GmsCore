package com.heytap.health.band.bean;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class DeviceVersionBean {
    public String firmwareId;
    public String firmwareUrl;
    public String firmwareVersion;
    public boolean forceUpdate;
    public int importance;
    public boolean isOppoOta;
    public String shortVersion;
    public String size;
    public String summary;
    public long updateTime;

    public String toString() {
        return "DeviceVersionBean{firmwareId='" + this.firmwareId + "', firmwareVersion='" + this.firmwareVersion + "', firmwareUrl='" + this.firmwareUrl + "', updateTime=" + this.updateTime + ", importance=" + this.importance + ", isOppoOta=" + this.isOppoOta + ", size='" + this.size + "', summary='" + this.summary + "', shortVersion='" + this.shortVersion + "', forceUpdate=" + this.forceUpdate + AbstractJsonLexerKt.END_OBJ;
    }
}
