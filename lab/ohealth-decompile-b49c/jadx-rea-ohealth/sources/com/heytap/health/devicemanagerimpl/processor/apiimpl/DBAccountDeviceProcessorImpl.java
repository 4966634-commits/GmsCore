package com.heytap.health.devicemanagerimpl.processor.apiimpl;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.api.DBAccountDeviceProcessorApi;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.devicemanagerimpl.processor.apiimpl.DBAccountDeviceProcessorImpl;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.z2h;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/devicemanager/DBAccountDeviceProcessorApi")
/* loaded from: classes10.dex */
public class DBAccountDeviceProcessorImpl implements DBAccountDeviceProcessorApi {
    public static /* synthetic */ Boolean J2(z2h z2hVar) {
        return (Boolean) z2hVar.a(Boolean.FALSE);
    }

    public static /* synthetic */ List R(z2h z2hVar) {
        return (List) z2hVar.a(new ArrayList());
    }

    @Override // com.heytap.health.devicemanager.api.DBAccountDeviceProcessorApi
    public ocd<Boolean> Y3(Context context, String str) {
        return DMLocalDeviceManager.a.z(str).n().e0(new g98() { // from class: com.oplus.aiunit.vision.sm4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return DBAccountDeviceProcessorImpl.J2((z2h) obj);
            }
        });
    }

    @Override // com.heytap.health.devicemanager.api.DBAccountDeviceProcessorApi
    public ocd<List<UserDeviceInfo>> a1(Context context) {
        return DMLocalDeviceManager.a.H().n().e0(new g98() { // from class: com.oplus.aiunit.vision.tm4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return DBAccountDeviceProcessorImpl.R((z2h) obj);
            }
        });
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
