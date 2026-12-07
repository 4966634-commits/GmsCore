package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.business;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomSettingItemBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.delete.DeleteActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean.HandPaintClockStyleItemBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.WatchFaceHomeActivity;
import com.oplus.aiunit.vision.g5e;
import com.oplus.aiunit.vision.h5e;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.l5e;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.u1o;

/* loaded from: classes2.dex */
public class PaintCustomActivity extends BaseWatchFaceCustomActivity<h5e, g5e> implements h5e {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    @Override // com.oplus.aiunit.vision.h5e
    public void I0(final Bitmap bitmap) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.d5e
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ya(bitmap);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity
    public void Ra() {
        ((g5e) this.k).w();
        u1o.a(2);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Xa, reason: merged with bridge method [inline-methods] */
    public l5e sa() {
        return new l5e();
    }

    public final /* synthetic */ void Ya(Bitmap bitmap) {
        Qa(bitmap);
    }

    public final /* synthetic */ void Za(DialogInterface dialogInterface, int i) {
        startActivity(DeleteActivity.xa(this, 2, ((g5e) this.k).u(), getString(R$string.watch_face_my_paint)));
        dialogInterface.dismiss();
    }

    public final /* synthetic */ void ab() {
        AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(this.mContext);
        int i = R$string.watch_face_delete_style;
        builder.setTitle(getString(i)).setMessage(getResources().getString(R$string.watch_face_delete_style_tips, Integer.valueOf(onp.l().g().f().a().a()))).setPositiveButton(getString(i), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.f5e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.i.Za(dialogInterface, i2);
            }
        }).setNegativeButton(getString(R$string.watch_face_cancel), new a()).create().show();
    }

    public final void bb(WatchFaceCustomSettingItemBean watchFaceCustomSettingItemBean) {
        this.q.setWatchFaceImage(watchFaceCustomSettingItemBean.getBitmap());
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.h5e
    public void i0(boolean z, boolean z2) {
        hnp.a(this.l, "[onTransferResult] ...isSuccess " + z + " changed " + z2);
        if (!z) {
            Q4(0, getString(R$string.watch_face_add_new_watch_face), 0.0f);
            return;
        }
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId)) {
            hnp.a(this.l, "onTransferResult currentConnectId is null.");
        } else {
            WatchFaceHomeActivity.Pa(this, true, currentConnectId);
            finish();
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomSettingAdapter.a
    public void s9(String str, int i, WatchFaceCustomSettingItemBean watchFaceCustomSettingItemBean) {
        if (watchFaceCustomSettingItemBean instanceof HandPaintClockStyleItemBean) {
            ((g5e) this.k).x((HandPaintClockStyleItemBean) watchFaceCustomSettingItemBean);
        }
        bb(watchFaceCustomSettingItemBean);
    }

    @Override // com.oplus.aiunit.vision.h5e
    public void t0() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.e5e
            @Override // java.lang.Runnable
            public final void run() {
                this.i.ab();
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        super.ta(bundle);
        Q4(0, getString(R$string.watch_face_add_new_watch_face), 0.0f);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomSettingAdapter.a
    public boolean y8(String str, int i, WatchFaceCustomSettingItemBean watchFaceCustomSettingItemBean) {
        if (((g5e) this.k).v()) {
            iin.e(getString(R$string.watch_face_transferring_tip));
            return false;
        }
        if (watchFaceCustomSettingItemBean instanceof HandPaintClockStyleItemBean) {
            ((g5e) this.k).x((HandPaintClockStyleItemBean) watchFaceCustomSettingItemBean);
            u1o.b(1, i + 1);
        }
        bb(watchFaceCustomSettingItemBean);
        return true;
    }
}
