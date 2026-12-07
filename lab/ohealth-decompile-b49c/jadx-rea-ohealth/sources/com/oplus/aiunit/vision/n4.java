package com.oplus.aiunit.vision;

import com.heytap.accessory.utils.XmlReader;
import com.lifesense.plugin.ble.data.LSAppCategory;
import com.lifesense.plugin.ble.data.LSPhoneCallState;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class n4 extends ypa {
    public int b;
    public String c;
    public String d;
    public String e;
    public boolean f;
    public boolean g;
    public int h;
    public LSPhoneCallState i;
    public long j;

    public n4(LSAppCategory lSAppCategory) {
        super(lSAppCategory);
        this.j = System.currentTimeMillis();
    }

    public String c() {
        String str = this.f ? XmlReader.VALUE_ENABLE : XmlReader.VALUE_DISABLE;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        stringBuffer.append("id=" + this.b);
        stringBuffer.append(", packet=" + this.c);
        stringBuffer.append(", type=" + this.a);
        stringBuffer.append(", status=" + str);
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.c;
    }

    public LSPhoneCallState f() {
        return this.i;
    }

    public String g() {
        return this.d;
    }

    public void h(String str) {
        this.e = str;
    }

    public void i(boolean z) {
        this.f = z;
    }

    public void j(String str) {
        this.c = str;
    }

    public void k(LSPhoneCallState lSPhoneCallState) {
        this.i = lSPhoneCallState;
    }

    public void l(String str) {
        this.d = str;
    }

    public String toString() {
        return "ATTextMessage{appId=" + this.b + ", packageName='" + this.c + "', title='" + this.d + "', content='" + this.e + "', enable=" + this.f + ", isWriteSuccess=" + this.g + ", unreadCount=" + this.h + ", msgCategory=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }
}
