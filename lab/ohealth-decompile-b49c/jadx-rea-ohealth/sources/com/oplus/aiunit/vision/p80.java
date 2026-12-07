package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;
import com.heytap.accessory.pair.connectivity.ble.constant.BleConstants;

/* loaded from: classes9.dex */
public final class p80 extends ppd {
    public p80() {
    }

    @Override // com.oplus.aiunit.vision.ppd
    public int e() {
        return BleConstants.MAXIMUM_TRANSPORT_SIZE_IN_BYTES;
    }

    public boolean h() {
        return c(512);
    }

    public boolean i() {
        return c(4096);
    }

    public boolean j() {
        return d() == 0;
    }

    public p80 k(boolean z) {
        f(BleConstants.MAXIMUM_TRANSPORT_SIZE_IN_BYTES, z);
        return this;
    }

    public p80 l(boolean z) {
        f(1536, z);
        return this;
    }

    public m1f m() throws XMPException {
        return new m1f(d());
    }

    public p80(int i) throws XMPException {
        super(i);
    }
}
