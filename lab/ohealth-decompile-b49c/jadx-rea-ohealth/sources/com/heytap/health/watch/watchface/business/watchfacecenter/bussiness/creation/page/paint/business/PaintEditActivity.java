package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.business;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.delete.DeleteActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditV2Activity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ac4;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.ec4;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.rlp;
import com.oplus.aiunit.vision.rr6;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.v5e;
import com.oplus.aiunit.vision.wdd;

/* loaded from: classes2.dex */
public class PaintEditActivity extends BaseEditV2Activity {
    public static Intent wb(Context context, boolean z) {
        Bundle bundleEa = BaseEditActivity.Ea(2, z);
        Intent intent = new Intent(context, (Class<?>) PaintEditActivity.class);
        intent.putExtras(bundleEa);
        return intent;
    }

    public final /* synthetic */ void Ab(add addVar) throws Throwable {
        addVar.onNext(Integer.valueOf(Cb()));
    }

    public final /* synthetic */ void Bb(Integer num) throws Throwable {
        if (num.intValue() >= onp.l().g().f().a().a()) {
            t0();
            return;
        }
        ec4 ec4VarB = this.s.B();
        Intent intent = new Intent(this, (Class<?>) PaintCustomActivity.class);
        intent.putExtra("extra_paint_index", ec4VarB.b);
        intent.putExtra("extra_paint_style_position", this.s.C());
        intent.putExtra("extra_paint_remark", ec4VarB.i);
        intent.putExtra("bundle_device_info", onp.l().h().toByteArray());
        this.j.startActivityForResult(intent, 2);
    }

    public int Cb() {
        return CreationDatabase.g().f().x(2, onp.l().h().getDeviceMac());
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity
    public void Na() {
        if (rlp.l().s("WF://handPainted")) {
            iin.e(getResources().getString(R$string.watch_face_transferring_tip));
        } else {
            ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.r5e
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.Ab(addVar);
                }
            }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this))).d(new a04() { // from class: com.oplus.aiunit.vision.s5e
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.Bb((Integer) obj);
                }
            });
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity
    public void Oa() {
        startActivity(DeleteActivity.ya(this, 2, ((rr6) this.k).r(), ((rr6) this.k).s(), getString(R$string.watch_face_my_paint)));
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity
    public void Y1() {
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.t5e
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.yb(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this))).d(new a04() { // from class: com.oplus.aiunit.vision.u5e
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.zb((Integer) obj);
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
        boolean zP = u51VarG.p();
        return new ac4(2, u51VarG.e().getHandPaintWfUnique(), u51VarG.n().A(str, zP), "WF://handPainted", "paint");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 2) {
            finish();
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        super.ta(bundle);
        Ta(getString(R$string.watch_face_my_paint));
        Ua(((rr6) this.k).q());
        Wa(getString(R$string.watch_face_edit_menu_text));
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: xb, reason: merged with bridge method [inline-methods] */
    public rr6 sa() {
        return new v5e();
    }

    public final /* synthetic */ void yb(add addVar) throws Throwable {
        addVar.onNext(Integer.valueOf(Cb()));
    }

    public final /* synthetic */ void zb(Integer num) throws Throwable {
        if (num.intValue() >= onp.l().g().f().a().a()) {
            t0();
            return;
        }
        try {
            startActivity(new Intent(this, (Class<?>) PaintCreationActivity.class));
        } catch (Throwable th) {
            iin.e(getString(R$string.watch_face_paint_creation_error_tip));
            hnp.b("BaseEditV2Activity", th.getMessage());
        }
    }
}
