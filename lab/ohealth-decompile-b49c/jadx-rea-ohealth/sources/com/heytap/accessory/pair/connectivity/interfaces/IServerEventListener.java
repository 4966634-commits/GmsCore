package com.heytap.accessory.pair.connectivity.interfaces;

import com.heytap.accessory.pair.connectivity.param.connect.FPConParam;

/* loaded from: classes8.dex */
public interface IServerEventListener {
    void onConnectionAccepted(FPConParam fPConParam);

    void onConnectionRequested();

    void onError(int i, FPConParam fPConParam);

    void onServicePrepared();
}
