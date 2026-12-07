package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class o6p extends wq5<UserDeviceInfo> {
    public List<String> c = new ArrayList();

    @Override // com.oplus.aiunit.vision.z5
    public int c() {
        UserDeviceInfo userDeviceInfoF = f();
        if (userDeviceInfoF == null) {
            return 6;
        }
        String model = userDeviceInfoF.getModel();
        return (TextUtils.isEmpty(model) || this.c.isEmpty() || this.c.contains(model)) ? 6 : 9;
    }

    @Override // com.oplus.aiunit.vision.wq5
    public String e() {
        UserDeviceInfo userDeviceInfoF = f();
        return userDeviceInfoF == null ? "" : userDeviceInfoF.getMac();
    }

    public UserDeviceInfo f() {
        return b();
    }
}
