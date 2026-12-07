package com.oplus.aiunit.vision;

import com.heytap.health.account.IAccount;

/* loaded from: classes8.dex */
public class dpd extends au9 {
    public static final dpd c = new dpd();

    public static dpd e() {
        return c;
    }

    @Override // com.oplus.aiunit.vision.au9
    public String a() {
        IAccount.HealthBrand healthBrandX = bm.a().x();
        return healthBrandX == IAccount.HealthBrand.OPPO ? "oppo" : healthBrandX == IAccount.HealthBrand.ONEPLUS ? "oneplus" : "";
    }

    @Override // com.oplus.aiunit.vision.au9
    public boolean c() {
        return bm.a().isLogin();
    }
}
