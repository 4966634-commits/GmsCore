package com.heytap.health.watch.watchface.business.mine;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.mine.base.BaseInstallStatusActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.util.TemplateLaunchGuider;
import com.oplus.aiunit.vision.aw6;
import com.oplus.aiunit.vision.f7l;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ia1;
import com.oplus.aiunit.vision.rj6;
import com.oplus.aiunit.vision.tkp;

@Route(path = "/watch_face/main/DownloadInfoActivity")
/* loaded from: classes2.dex */
public class DownloadInfoActivity extends BaseInstallStatusActivity {
    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity
    public aw6 Ca() {
        return new aw6(R$drawable.watch_face_empty_no_download, R$string.watch_face_store_empty_downloading);
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity
    public int Ea() {
        return R$string.watch_face_my_downloading_list;
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity
    public boolean Ha() {
        return false;
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemAdapter.a
    public void N1(int i, f7l f7lVar) {
        hnp.d("DownloadInfoActivity", "[onItemClick] position " + i + ",bean " + f7lVar);
        if (Ja() && f7lVar != null) {
            Proto.DeviceInfo deviceInfoS = ((ia1) this.k).s();
            if (deviceInfoS == null) {
                hnp.g("DownloadInfoActivity", "[onItemClick] deviceInfo==null");
                return;
            }
            if (f7lVar.d() == 12) {
                String strG = f7lVar.g();
                if (TextUtils.isEmpty(strG)) {
                    hnp.g("DownloadInfoActivity", "[onItemClick] template packageName==null");
                    return;
                } else {
                    TemplateLaunchGuider.a.h(this, deviceInfoS, strG);
                    return;
                }
            }
            String strE = f7lVar.e();
            if (TextUtils.isEmpty(strE)) {
                hnp.g("DownloadInfoActivity", "[onItemClick] jumpUrl==null");
            } else {
                tkp.b(deviceInfoS.getModel()).K2(this, deviceInfoS, strE, f7lVar.f(), null);
            }
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ra, reason: merged with bridge method [inline-methods] */
    public ia1 sa() {
        return new rj6();
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallStatusActivity, com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }
}
