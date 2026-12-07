package com.oplus.aiunit.vision;

import com.heytap.health.device_settings.health.SportHealthSetting;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class bgh {
    public SportHealthSetting a;
    public String b;
    public int c;

    public bgh(SportHealthSetting sportHealthSetting, String str, int i) {
        this.a = sportHealthSetting;
        this.b = str;
        this.c = i;
    }

    public int a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public String toString() {
        return "SHSBean{type=" + this.a + ", value='" + this.b + "', modifyTime=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
