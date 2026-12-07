package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.OnResultCallback;
import com.oplus.wearable.linkservice.sdk.common.IRemoveBoundCallback;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.io.PrintWriter;

/* loaded from: classes12.dex */
public interface ir9 {
    void connectDevice(DeviceInfo deviceInfo, boolean z, boolean z2, byte[] bArr);

    void disconnectDevice(DeviceInfo deviceInfo);

    void dump(PrintWriter printWriter, String[] strArr);

    void forgetDevice(DeviceInfo deviceInfo, IRemoveBoundCallback iRemoveBoundCallback);

    void getBondNodesOfWearOS(OnResultCallback onResultCallback);

    void getConnectedNodesOfWearOS(OnResultCallback onResultCallback);

    DeviceInfo getDeviceInfoByNodeId(String str);

    String getNodeIdByMacCached(String str);

    void initialize(@NonNull Context context);

    void release(@NonNull Context context);

    void sendData(ModuleInfo moduleInfo, kz0 kz0Var);

    boolean sendMessage(ModuleInfo moduleInfo, kz0 kz0Var);
}
