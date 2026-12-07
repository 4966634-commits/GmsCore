package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.style;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.style.StyleGridViewAdapter;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.StyleBean;
import com.oplus.aiunit.vision.aw4;
import com.oplus.aiunit.vision.c8e;
import com.oplus.aiunit.vision.fvo;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jrl;
import com.oplus.aiunit.vision.krl;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nto;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.rh1;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.wrl;
import java.util.List;

@Route(path = "/watch_face/main/StyleChangeActivity")
/* loaded from: classes2.dex */
public class StyleChangeActivity extends BaseWatchFaceSyncActivity<krl, jrl> implements krl, View.OnClickListener, StyleGridViewAdapter.a, aw4 {
    public WatchFaceView o;
    public COUIButton p;
    public View q;
    public TextView r;
    public String s;
    public boolean t;
    public boolean u;

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ba, reason: merged with bridge method [inline-methods] */
    public jrl sa() {
        return new wrl();
    }

    public final /* synthetic */ void Ca() {
        ((jrl) this.k).Q();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.style.StyleGridViewAdapter.a
    public void a(int i) {
    }

    @Override // com.oplus.aiunit.vision.krl
    public void c0(List<StyleBean> list, int i) {
        if (list == null || list.size() <= i) {
            return;
        }
        StyleBean styleBean = list.get(i);
        this.s = styleBean.getWfUnique();
        this.r.setText(styleBean.getWfName());
        this.q.setVisibility(styleBean.getIsCurrent() ? 0 : 8);
        hnp.a("StyleChangeActivity", "styleBeans " + list);
        l4a.u(p0(), styleBean, onp.l().h());
    }

    @Override // com.oplus.aiunit.vision.aw4
    public String getDeviceMac() {
        return fvo.a();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.krl
    public void n1(boolean z, boolean z2) {
        if (!z2 || z || this.u || !this.t) {
            this.p.setEnabled(z);
            this.p.setText(z ? R$string.watch_face_set_it_as_cur_watch_face : R$string.watch_face_had_settinged);
        } else {
            this.p.setEnabled(true);
            this.p.setText(R$string.watch_face_widgets_edit_custom);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ph6.d(view);
        ((jrl) this.k).P();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        onp.l().o(this);
        this.t = tkp.a(lo4.managerApi.getCurrentConnectId()).l();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        onp.l().r(this);
    }

    @Override // com.oplus.aiunit.vision.krl
    public ImageView p0() {
        return this.o.getIvWatchFaceImage();
    }

    @Override // com.oplus.aiunit.vision.aw4
    public void v7(rh1 rh1Var) {
        int iB = rh1Var.b();
        rh1Var.a();
        hnp.d("StyleChangeActivity", "[onDataChanged] --> need update, status = " + iB);
        if (iB == -1) {
            if (!nto.i(this.s) && ((jrl) this.k).F()) {
                finish();
            } else if (!this.t) {
                runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.irl
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.Ca();
                    }
                });
            } else {
                ((jrl) this.k).R(nto.b(this.s));
            }
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public View wa() {
        return View.inflate(this, R$layout.watch_face_activity_main_change_style2, null);
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void z6(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        this.o = (WatchFaceView) findViewById(R$id.wfv_watch);
        this.q = findViewById(R$id.tv_small_tag);
        this.r = (TextView) findViewById(R$id.tv_watch_face_name);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.cb_select_finish);
        this.p = cOUIButton;
        cOUIButton.setOnClickListener(this);
        this.o.setWatchFaceInfo(onp.l().h());
        this.u = c8e.a.a(lo4.managerApi.getCurrentConnectId());
    }
}
