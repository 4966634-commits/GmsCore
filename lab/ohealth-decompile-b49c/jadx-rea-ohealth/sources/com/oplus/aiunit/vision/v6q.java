package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes7.dex */
public class v6q {
    public com.lifesense.plugin.ble.device.proto.a a;
    public byte[] b;
    public ArrayList c;

    public v6q(com.lifesense.plugin.ble.device.proto.a aVar, byte[] bArr) {
        b(aVar);
        c(bArr);
    }

    public com.lifesense.plugin.ble.device.proto.a a() {
        return this.a;
    }

    public void b(com.lifesense.plugin.ble.device.proto.a aVar) {
        this.a = aVar;
    }

    public void c(byte[] bArr) {
        this.b = bArr;
    }

    public String toString() {
        return "IProtoMessage [operatingDirective=" + this.a + ", commandData=" + Arrays.toString(this.b) + ", packets=" + this.c + "]";
    }
}
