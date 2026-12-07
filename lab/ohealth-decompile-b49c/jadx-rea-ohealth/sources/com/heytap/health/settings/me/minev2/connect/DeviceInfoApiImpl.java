package com.heytap.health.settings.me.minev2.connect;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicemanager.api.DeviceInfoApi;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.me.minev2.connect.DeviceInfoApiImpl;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.lua;
import com.oplus.aiunit.vision.ur5;
import kotlin.jvm.functions.Function1;

@Route(path = "/devicesetting/DeviceInfoApiImpl")
/* loaded from: classes11.dex */
public class DeviceInfoApiImpl implements DeviceInfoApi {
    public final String i = "DeviceInfoApiImpl";

    public static /* synthetic */ String R(UserDeviceInfo userDeviceInfo, Context context, DeviceModel deviceModel) {
        if (userDeviceInfo.isConnectBT()) {
            return deviceModel.L8() ? context.getString(R$string.settings_mode_smart) : "";
        }
        if (userDeviceInfo.isConnectBLE()) {
            return context.getString(deviceModel.o7() == lua.a ? R$string.settings_mode_smart_weak : R$string.settings_device_linked_model_01);
        }
        return (deviceModel.S5() && userDeviceInfo.isDisconnectedByOppo() && userDeviceInfo.isConnectedByWearos()) ? context.getString(R$string.settings_mode_smart) : "";
    }

    @Override // com.heytap.health.devicemanager.api.DeviceInfoApi
    public String a4(String str) {
        String string;
        final UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(str);
        if (boundDeviceInfoByMac == null) {
            gp4.b("DeviceInfoApiImpl", "getDeviceConnectStr " + d7b.a(str) + " is null");
            return "";
        }
        boolean zIsConnect = boundDeviceInfoByMac.isConnect();
        boolean zIsConnecting = boundDeviceInfoByMac.isConnecting();
        final Context contextA = jf8.a();
        if (zIsConnecting) {
            string = contextA.getString(com.heytap.health.settings.R$string.settings_device_linking);
        } else {
            string = contextA.getString(zIsConnect ? R$string.device_settings_device_linked_state : R$string.device_settings_device_disconnect);
        }
        if (zIsConnect) {
            String str2 = (String) ur5.e(boundDeviceInfoByMac.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.wv5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceInfoApiImpl.R(boundDeviceInfoByMac, contextA, (DeviceModel) obj);
                }
            });
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        }
        return string;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
