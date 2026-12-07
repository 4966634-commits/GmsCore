package com.badlogic.gdx.utils;

import com.heytap.accessory.pair.seeker.IDeviceEvent;

/* loaded from: classes9.dex */
public enum Os {
    Windows,
    Linux,
    MacOsX,
    Android,
    IOS;

    public String getJniPlatform() {
        return this == Windows ? "win32" : this == Linux ? "linux" : this == MacOsX ? IDeviceEvent.FLAG_MAC : "";
    }

    public String getLibExtension() {
        return this == Windows ? "dll" : this == Linux ? "so" : this == MacOsX ? "dylib" : this == Android ? "so" : "";
    }

    public String getLibPrefix() {
        return (this == Linux || this == Android || this == MacOsX) ? "lib" : "";
    }
}
