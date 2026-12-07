package com.oplus.aiunit.vision;

import com.heytap.health.account.IAccount;
import com.heytap.health.account.internal.IInternal;

/* loaded from: classes8.dex */
public class bm {
    public static IAccount a() {
        return ((IInternal) u1.c().a("/account_impl/Internal").navigation()).getAccount();
    }
}
