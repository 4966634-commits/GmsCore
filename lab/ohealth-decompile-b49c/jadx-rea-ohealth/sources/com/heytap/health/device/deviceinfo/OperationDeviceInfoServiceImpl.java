package com.heytap.health.device.deviceinfo;

import android.content.Context;
import android.graphics.Bitmap;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.core.operation.IOperationDeviceInfoService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.vr5;

@Route(path = "/device_settings_impl/connect/operation")
/* loaded from: classes10.dex */
public class OperationDeviceInfoServiceImpl implements IOperationDeviceInfoService {
    public UserDeviceInfo i;

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String C3() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getRm();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String E1() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getDeviceName();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public long E2() {
        UserDeviceInfo userDeviceInfo = this.i;
        return (userDeviceInfo == null ? null : Long.valueOf(userDeviceInfo.getBindingTime())).longValue();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String F2() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getMac();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public Bitmap G1() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getDeviceIcon();
    }

    public final /* synthetic */ void J2(UserDeviceInfo userDeviceInfo, int i) {
        f2b.c("OperationDeviceInfo", "DeviceMac = " + userDeviceInfo.getMac() + ",state = " + i);
        if (UserDeviceInfo.isConnected(i)) {
            this.i = lo4.managerApi.h();
        }
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String J3() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getAppTerminalId();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public int N0() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return -1;
        }
        return userDeviceInfo.getConnectionState();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String P() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getDeviceUniqueId();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public long P0() {
        UserDeviceInfo userDeviceInfo = this.i;
        return (userDeviceInfo == null ? null : Long.valueOf(userDeviceInfo.getMarketModeTimestamp())).longValue();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String P2() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getDeviceSn();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String P3() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getProjectId();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String Q2() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getDeviceMarketName();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String R0() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getBleSecretMetadata();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public int R3() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return -1;
        }
        return userDeviceInfo.getCapacityPercent();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String S1() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getModel();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public boolean S3() {
        UserDeviceInfo userDeviceInfo = this.i;
        return (userDeviceInfo == null ? null : Boolean.valueOf(userDeviceInfo.isClickable())).booleanValue();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String W3() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getSkuCode();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String X2() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getDeviceManageIdImage();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String c4() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getBleMac();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public int f0() {
        UserDeviceInfo userDeviceInfo = this.i;
        return (userDeviceInfo == null ? null : Integer.valueOf(userDeviceInfo.getSubDeviceType())).intValue();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public int g3() {
        UserDeviceInfo userDeviceInfo = this.i;
        return (userDeviceInfo == null ? null : Integer.valueOf(userDeviceInfo.getMarketMode())).intValue();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo userDeviceInfoH = ip4Var.h();
        this.i = userDeviceInfoH;
        if (userDeviceInfoH != null) {
            f2b.c("OperationDeviceInfo", "DeviceMac = " + this.i.getMac() + ",state = " + this.i.getConnectionState());
        }
        ip4Var.q(new vr5() { // from class: com.oplus.aiunit.vision.pmd
            @Override // com.oplus.aiunit.vision.vr5
            public final void M6(UserDeviceInfo userDeviceInfo, int i) {
                this.i.J2(userDeviceInfo, i);
            }
        });
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String j0() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getDeviceIconPath();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String k1() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getSkuMarketName();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String n2() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getDeviceOsVersion();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public int n3() {
        UserDeviceInfo userDeviceInfo = this.i;
        return (userDeviceInfo == null ? null : Integer.valueOf(userDeviceInfo.getDeviceType())).intValue();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String v() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getSku();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String w2() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getHardwareVersion();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String w3() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getFirmwareVersion();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String y1() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getOtaVersion();
    }

    @Override // com.heytap.health.core.operation.IOperationDeviceInfoService
    public String z0() {
        UserDeviceInfo userDeviceInfo = this.i;
        if (userDeviceInfo == null) {
            return null;
        }
        return userDeviceInfo.getBoardId();
    }
}
