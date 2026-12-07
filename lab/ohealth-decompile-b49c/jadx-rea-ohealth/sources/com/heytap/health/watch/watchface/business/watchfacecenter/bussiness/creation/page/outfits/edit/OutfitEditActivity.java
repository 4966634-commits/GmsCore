package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.edit;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.delete.DeleteActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditV2Activity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeVideoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.camera.OutfitsCameraActivity;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ac4;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.dc4;
import com.oplus.aiunit.vision.ec4;
import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.rr6;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.wdd;
import java.io.IOException;
import java.util.List;

@Route(path = "/watch_face/edit/OutfitEditActivity")
/* loaded from: classes2.dex */
public class OutfitEditActivity extends BaseEditV2Activity {
    public static void Ab(Context context, boolean z, String str, byte[] bArr) {
        Bundle bundleEa = BaseEditActivity.Ea(1, z);
        bundleEa.putBoolean("tag_jump", true);
        bundleEa.putString("currentMac", str);
        bundleEa.putByteArray("bundle_device_info", bArr);
        u1.c().a("/watch_face/edit/OutfitEditActivity").with(bundleEa).navigation(context);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity
    public void Na() {
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity
    public void Oa() {
        startActivity(DeleteActivity.ya(this, 1, ((rr6) this.k).r(), ((rr6) this.k).s(), getString(R$string.watch_face_my_outfit)));
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity
    /* renamed from: Qa */
    public void Ka(Bitmap bitmap, dc4 dc4Var) {
        if (TextUtils.isEmpty(dc4Var.i)) {
            super.Ka(bitmap, dc4Var);
            return;
        }
        final OutfitAlternativeVideoBean outfitAlternativeVideoBean = (OutfitAlternativeVideoBean) new Gson().fromJson(dc4Var.i, OutfitAlternativeVideoBean.class);
        final Bitmap bitmapF = ln1.f(outfitAlternativeVideoBean.timeFilePath.replace(".json", ".png"));
        if (TextUtils.isEmpty(outfitAlternativeVideoBean.backgroundPath)) {
            super.Ka(bitmap, dc4Var);
        } else {
            runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dsd
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                    this.i.yb(bitmapF, outfitAlternativeVideoBean);
                }
            });
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity, com.oplus.aiunit.vision.sr6
    public void X(List<ec4> list) {
        super.X(list);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity
    public void Y1() {
        hnp.d("OutfitEditActivity", "[onAddClick] --> outfit add new ");
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.esd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.wb(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this))).d(new a04() { // from class: com.oplus.aiunit.vision.fsd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.xb((Integer) obj);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditV2Activity, com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditV2Activity
    public ac4 kb(String str) {
        u51 u51VarG = onp.l().g();
        return new ac4(1, u51VarG.e().getOutfitWfUnique(), u51VarG.n().u(str, u51VarG.p()), "WF://outfit/addStyle", "outfits");
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditV2Activity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ra(Bundle bundle) {
        super.ra(bundle);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        super.ta(bundle);
        this.l.l();
        Ta(getString(R$string.watch_face_my_outfit));
        Ua(false);
        Wa(getString(R$string.watch_face_edit_menu_text));
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: vb, reason: merged with bridge method [inline-methods] */
    public rr6 sa() {
        return new gsd();
    }

    public final /* synthetic */ void wb(add addVar) throws Throwable {
        addVar.onNext(Integer.valueOf(zb()));
    }

    public final /* synthetic */ void xb(Integer num) throws Throwable {
        if (num.intValue() >= onp.l().g().f().a().a()) {
            t0();
            return;
        }
        Intent intent = new Intent(this.j, (Class<?>) OutfitsCameraActivity.class);
        intent.putExtra("bundle_skip_from", 4);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        this.j.startActivity(intent);
    }

    public final /* synthetic */ void yb(Bitmap bitmap, OutfitAlternativeVideoBean outfitAlternativeVideoBean) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.l.setWatchFaceImage(bitmap);
        this.l.n(outfitAlternativeVideoBean, outfitAlternativeVideoBean.backgroundPath);
    }

    public int zb() {
        return CreationDatabase.g().f().x(1, onp.l().h().getDeviceMac());
    }
}
