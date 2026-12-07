package com.heytap.accessory.pair.connectivity.param.connect;

import java.util.UUID;

/* loaded from: classes8.dex */
public class FPBtConParam extends FPConParam {
    public UUID mUUID;

    public FPBtConParam(String str) {
        super(str, 2);
    }

    public FPBtConParam(String str, UUID uuid) {
        super(str, 2);
        this.mUUID = uuid;
    }
}
