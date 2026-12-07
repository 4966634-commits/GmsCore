package com.heytap.accessory.discovery;

import com.heytap.accessory.bean.DeviceInfo;

/* loaded from: classes3.dex */
public interface IScanCallback {
    void onCancel();

    void onDeviceFound(DeviceInfo deviceInfo);
}
