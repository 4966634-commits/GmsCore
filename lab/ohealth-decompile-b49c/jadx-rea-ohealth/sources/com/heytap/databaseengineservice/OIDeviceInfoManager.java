package com.heytap.databaseengineservice;

import com.heytap.databaseengine.apiv2.device.IDeviceInfoManager;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.xwa;

/* loaded from: classes8.dex */
public class OIDeviceInfoManager extends IDeviceInfoManager.Stub {
    @Override // com.heytap.databaseengine.apiv2.device.IDeviceInfoManager
    public void getUserBoundDevices(ICommonListener iCommonListener) {
        xwa.a(iCommonListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE, null);
    }
}
