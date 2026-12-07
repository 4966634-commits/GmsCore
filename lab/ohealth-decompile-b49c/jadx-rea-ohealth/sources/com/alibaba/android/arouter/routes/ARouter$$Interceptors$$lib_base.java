package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.heytap.health.base.crosscountry.ShareInterceptor;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Interceptors$$lib_base implements IInterceptorGroup {
    @Override // com.alibaba.android.arouter.facade.template.IInterceptorGroup
    public void loadInto(Map<Integer, Class<? extends IInterceptor>> map) {
        map.put(5, ShareInterceptor.class);
    }
}
