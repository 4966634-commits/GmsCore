package com.heytap.health.account_impl;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.account.IAccount;
import com.heytap.health.account.internal.IInternal;
import com.oplus.aiunit.vision.apd;
import com.oplus.aiunit.vision.f2b;

@Route(path = "/account_impl/Internal")
/* loaded from: classes8.dex */
public class InternalImpl implements IInternal {
    @Override // com.heytap.health.account.internal.IInternal
    public IAccount getAccount() {
        return apd.n0();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        f2b.o("InternalImpl", "init | context = " + context);
    }
}
