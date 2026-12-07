package com.heytap.accessory.pair.provider.bleserver.pairing;

/* loaded from: classes8.dex */
public class BluetoothEdrPair extends BluetoothPair {
    public BluetoothEdrPair(String str) {
        super(str);
    }

    @Override // com.heytap.accessory.pair.provider.bleserver.pairing.AbsConnection
    public int getPairType() {
        return 1;
    }
}
