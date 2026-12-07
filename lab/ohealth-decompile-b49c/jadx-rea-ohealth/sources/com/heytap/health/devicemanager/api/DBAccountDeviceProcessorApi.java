package com.heytap.health.devicemanager.api;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.ocd;
import java.util.List;

/* loaded from: classes10.dex */
public interface DBAccountDeviceProcessorApi extends IProvider {
    ocd<Boolean> Y3(Context context, String str);

    ocd<List<UserDeviceInfo>> a1(Context context);
}
