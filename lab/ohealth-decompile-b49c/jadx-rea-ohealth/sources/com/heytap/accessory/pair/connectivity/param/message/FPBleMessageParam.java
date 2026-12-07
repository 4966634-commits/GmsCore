package com.heytap.accessory.pair.connectivity.param.message;

import java.util.UUID;

/* loaded from: classes8.dex */
public class FPBleMessageParam extends FPMessageParam {
    public UUID mCharacter;
    public UUID mService;

    public FPBleMessageParam(String str) {
        super(str, 1);
    }
}
