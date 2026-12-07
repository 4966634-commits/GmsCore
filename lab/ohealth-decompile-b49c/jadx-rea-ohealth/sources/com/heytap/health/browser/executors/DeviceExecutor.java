package com.heytap.health.browser.executors;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.devicemanager.api.DeviceCommService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.u1;

/* loaded from: classes8.dex */
public final class DeviceExecutor extends IJsExecutor {
    public static final String TAG = "DeviceExecutor";

    @Override // com.heytap.health.core.webservice.js.IJsExecutor
    public JsResult onMethodCall(Context context, String str, String str2) {
        String asString;
        JsonObject asJsonObject;
        f2b.o(TAG, "method: " + str + ",param: " + str2);
        try {
            asString = null;
            asJsonObject = !TextUtils.isEmpty(str2) ? new JsonParser().parse(str2).getAsJsonObject() : null;
        } catch (Exception e) {
            f2b.c(TAG, "Exception: " + e.getMessage());
        }
        if ("launchWatchApp".equals(str)) {
            String asString2 = asJsonObject.get("packageName") == null ? null : asJsonObject.get("packageName").getAsString();
            if (asJsonObject.get(Constants.EXTRA_INTENT_ACTION) != null) {
                asString = asJsonObject.get(Constants.EXTRA_INTENT_ACTION).getAsString();
            }
            ((DeviceCommService) u1.c().a("/watch/pair/DeviceCommServiceImpl").navigation()).p1(asString2, asString);
            return JsResult.NO_RESULT;
        }
        if ("syncDataFromDevice".equals(str)) {
            ((IDataSyncService) u1.c().g(IDataSyncService.class)).b0(2, asJsonObject.get("syncType").getAsInt());
        } else {
            if ("getCurDevicePageDeviceInfo".equals(str)) {
                UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
                if (userDeviceInfoH == null) {
                    return JsResult.NO_RESULT;
                }
                userDeviceInfoH.fixConnectStateToOnlyOafConnectState();
                return JsResult.result(new Gson().toJson(userDeviceInfoH));
            }
            if ("getCurDevicePageDeviceInfo".equals(str)) {
                UserDeviceInfo userDeviceInfoH2 = lo4.managerApi.h();
                return userDeviceInfoH2 != null ? JsResult.result(new Gson().toJson(userDeviceInfoH2)) : JsResult.NO_RESULT;
            }
        }
        return JsResult.NOT_INVOKED;
    }
}
