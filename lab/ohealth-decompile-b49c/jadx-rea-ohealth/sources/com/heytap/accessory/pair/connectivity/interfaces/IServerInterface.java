package com.heytap.accessory.pair.connectivity.interfaces;

/* loaded from: classes8.dex */
public interface IServerInterface {
    void registerCallback(IServerEventListener iServerEventListener);

    boolean start();

    void stop();

    void unregisterCallback();
}
