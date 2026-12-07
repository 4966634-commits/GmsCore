package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.theme.watch.domain.dto.response.BulletinDto;

/* loaded from: classes2.dex */
public class ryo extends kyo {
    public String u;

    @Override // com.oplus.aiunit.vision.wg1
    public void C(Bundle bundle) {
        String deviceMac = this.l.getDeviceMac();
        if (TextUtils.isEmpty(this.u)) {
            T(deviceMac);
        } else {
            ((lyo) j()).h();
            ((lyo) j()).z4(this.u);
        }
    }

    public final /* synthetic */ void R(BulletinDto bulletinDto) throws Throwable {
        if (j() != 0) {
            ((lyo) j()).z4(bulletinDto.getThemeWatchH5Url());
        }
    }

    public final /* synthetic */ void S(Throwable th) throws Throwable {
        hnp.g("WatchFaceStorePresenter", "[getConfigInfo] --> error " + th.getMessage());
        if (j() != 0) {
            ((lyo) j()).w2();
        }
    }

    public final void T(String str) {
        u51 u51VarK = onp.l().k(str);
        if (u51VarK == null) {
            hnp.g("WatchFaceStorePresenter", "[onDataChanged] dataManager = null");
        } else {
            u51VarK.g().f().b(new a04() { // from class: com.oplus.aiunit.vision.pyo
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.R((BulletinDto) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.qyo
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.S((Throwable) obj);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.wg1, com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        super.k(intent);
        this.u = intent.getStringExtra("store_url");
    }
}
