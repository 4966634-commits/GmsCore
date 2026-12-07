package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.model.DeviceInfo;
import com.heytap.databaseengine.model.UserBoundDevice;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class u35 {
    public static List<UserDeviceInfo> b(List<UserBoundDevice> list, List<DeviceInfo> list2) {
        if (bwa.a(list) || bwa.a(list2)) {
            gp4.e("DataTransferHelper", "mergeBoundDeviceAndDeviceInfo param empty");
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (UserBoundDevice userBoundDevice : list) {
            Iterator<DeviceInfo> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    final DeviceInfo next = it.next();
                    if (TextUtils.equals(next.getDeviceUniqueId(), userBoundDevice.getDeviceUniqueId())) {
                        UserDeviceInfo userDeviceInfo = new UserDeviceInfo();
                        userDeviceInfo.setImei(userBoundDevice.getRm());
                        userDeviceInfo.setDeviceOsVersion(userBoundDevice.getOsVersion());
                        userDeviceInfo.setDeviceName(next.getDeviceName());
                        userDeviceInfo.setDeviceType(next.getDeviceType());
                        userDeviceInfo.setDeviceUniqueId(next.getDeviceUniqueId());
                        userDeviceInfo.setFirmwareVersion(next.getFirmwareVersion());
                        userDeviceInfo.setHardwareVersion(next.getHardwareVersion());
                        userDeviceInfo.setOtaVersion(next.getOtaVersion());
                        userDeviceInfo.setManufacturer(next.getManufacturer());
                        userDeviceInfo.setModel(next.getModel());
                        userDeviceInfo.setDeviceSn(next.getDeviceSn());
                        userDeviceInfo.setMac(next.getMac());
                        userDeviceInfo.setBleMac(next.getMicroMac());
                        userDeviceInfo.setBleSecretMetadata(next.getBleSecretMetadata());
                        userDeviceInfo.setAppTerminalId(xim.i());
                        userDeviceInfo.setBindingTime(next.getCreateTime());
                        userDeviceInfo.setSku(next.getSku());
                        userDeviceInfo.setSkuCode(next.getSkuCode());
                        userDeviceInfo.setDeviceManageIdImage(next.getPictureIdImage());
                        userDeviceInfo.setProjectId(next.getProjectId());
                        userDeviceInfo.setBoardId(next.getBoardId());
                        userDeviceInfo.setSubDeviceType(((Integer) ur5.e(next.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.t35
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                DeviceInfo deviceInfo = next;
                                return Integer.valueOf(((DeviceModel) obj).u7(deviceInfo.getBoardId(), deviceInfo.getProjectId()));
                            }
                        })).intValue());
                        userDeviceInfo.setDeviceMarketName(next.getDeviceMarketName());
                        userDeviceInfo.setSkuMarketName(next.getSkuMarketName());
                        arrayList.add(userDeviceInfo);
                        break;
                    }
                }
            }
        }
        gp4.a("DataTransferHelper", "mergeBoundDeviceAndDeviceInfo, boundDevices:" + list.size() + ", deviceInfos" + list2.size() + ", userDeviceInfos:" + arrayList.size());
        return arrayList;
    }
}
