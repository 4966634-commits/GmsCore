package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSDeviceInfo;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class cqa extends zo9 {
    public boolean a;
    public long b = 10000;
    public long c = 10000;
    public LSDeviceInfo d;

    public final String a() {
        LSDeviceInfo lSDeviceInfo = this.d;
        if (lSDeviceInfo != null) {
            return lSDeviceInfo.getBroadcastID();
        }
        return null;
    }

    public LSDeviceInfo b() {
        return this.d;
    }

    public long c() {
        return this.c;
    }

    public long d() {
        return this.b;
    }

    public boolean e() {
        return this.a;
    }

    public String toString() {
        return "LSScanIntervalConfig{enable=" + this.a + ", scanTime=" + this.b + ", pausesTime=" + this.c + ", pairDevice=" + a() + AbstractJsonLexerKt.END_OBJ;
    }
}
