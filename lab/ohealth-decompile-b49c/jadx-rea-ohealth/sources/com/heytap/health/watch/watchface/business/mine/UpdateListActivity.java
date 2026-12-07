package com.heytap.health.watch.watchface.business.mine;

import android.os.Bundle;
import android.view.View;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.mine.base.BaseInstallStatusActivity;
import com.oplus.aiunit.vision.aw6;
import com.oplus.aiunit.vision.f3o;
import com.oplus.aiunit.vision.f7l;
import com.oplus.aiunit.vision.ia1;
import java.util.List;

/* loaded from: classes2.dex */
public class UpdateListActivity extends BaseInstallStatusActivity {
    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity
    public aw6 Ca() {
        return new aw6(R$drawable.watch_face_empty_no_upate, R$string.watch_face_store_empty_update);
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity
    public int Ea() {
        return R$string.watch_face_my_update;
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity
    public boolean Ha() {
        return false;
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallStatusActivity
    public int Pa() {
        return getResources().getDimensionPixelSize(R$dimen.watch_face_width_48);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ra, reason: merged with bridge method [inline-methods] */
    public ia1 sa() {
        return new f3o();
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallStatusActivity, com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity, com.oplus.aiunit.vision.ja1
    public void u1(boolean z, boolean z2, List<f7l> list) {
        super.u1(z, z2, list);
        boolean z3 = (list == null || list.isEmpty()) ? false : true;
        if (!z || z3) {
            getCustomLayout().setVisibility(0);
        } else {
            getCustomLayout().setVisibility(8);
        }
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity, com.oplus.aiunit.vision.gp9
    public void z6(Bundle bundle) {
        super.z6(bundle);
        g4().setText(R$string.watch_face_all_update);
    }
}
