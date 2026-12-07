package com.heytap.accessory.pair.seeker.pairing.protocols.bluetooth;

import com.heytap.accessory.pair.seeker.pairing.protocols.AbsPairProtocol;
import com.heytap.accessory.pair.seeker.pairing.workers.AbsWorker;

/* loaded from: classes8.dex */
public class BluetoothLePair extends BluetoothPair {
    public BluetoothLePair(String str, AbsWorker absWorker, AbsPairProtocol.CallBack callBack) {
        super(str, absWorker, callBack);
    }

    @Override // com.heytap.accessory.pair.seeker.pairing.protocols.AbsPairProtocol
    public int getPairType() {
        return 3;
    }
}
