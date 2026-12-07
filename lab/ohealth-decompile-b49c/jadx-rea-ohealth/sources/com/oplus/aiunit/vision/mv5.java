package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.other.BroadcastNameMatchWay;

/* loaded from: classes7.dex */
public class mv5 {
    public String a;
    public BroadcastNameMatchWay b;

    public synchronized String a() {
        return this.a;
    }

    public synchronized BroadcastNameMatchWay b() {
        return this.b;
    }

    public String c() {
        return "[matchWay=" + this.b + ",value=" + this.a + "]";
    }

    public String toString() {
        return "DeviceFiterInfo [broadcastName=" + this.a + ", matchWay=" + this.b + "]";
    }
}
