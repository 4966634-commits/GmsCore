package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSDeviceType;
import com.lifesense.plugin.ble.data.LSProtocolType;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class lr9 {
    public UUID a;
    public LSProtocolType b;
    public LSDeviceType c;

    public LSDeviceType a() {
        return this.c;
    }

    public LSProtocolType b() {
        return this.b;
    }

    public UUID c() {
        return this.a;
    }

    public void d(LSDeviceType lSDeviceType) {
        this.c = lSDeviceType;
    }

    public void e(LSProtocolType lSProtocolType) {
        this.b = lSProtocolType;
    }

    public void f(UUID uuid) {
        this.a = uuid;
    }

    public String toString() {
        return "IDeviceProtocol{service=" + this.a + ", protocol=" + this.b + ", deviceType=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
