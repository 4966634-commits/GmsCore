package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public class nyo extends kyo {
    public String u;
    public boolean v;

    @Override // com.oplus.aiunit.vision.wg1
    public void C(Bundle bundle) {
        if (TextUtils.isEmpty(this.u)) {
            hnp.g("WatchFaceStoreDetailPresenter", "[initDataAfterSync] storeUrl is empty,and return.");
            r();
        } else if (j() != 0) {
            ((lyo) j()).z4(this.u);
        }
    }

    @Override // com.oplus.aiunit.vision.wg1, com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        super.k(intent);
        String stringExtra = intent.getStringExtra("website");
        this.u = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            this.u = intent.getStringExtra("store_url");
        }
        this.v = intent.getBooleanExtra("auto_apply", false);
        hnp.d("WatchFaceStoreDetailPresenter", "[initArguments] storeUrl=" + this.u + ", autoApply=" + this.v);
    }

    @Override // com.oplus.aiunit.vision.wg1, com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        super.l(bundle);
    }
}
