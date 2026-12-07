package com.heytap.health.watch0.watchface.business.main.business.style;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.main.business.style.WatchFaceStyleGridViewAdapter;
import com.heytap.health.watch0.watchface.business.main.util.GirdSpacesItemDecoration;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsStyleBean;
import com.heytap.health.watch0.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.gvo;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.m4a;
import com.oplus.aiunit.vision.mto;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qh6;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.rzo;
import com.oplus.aiunit.vision.szo;
import com.oplus.aiunit.vision.wzo;
import com.oplus.aiunit.vision.zv4;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchFaceStyleChangeActivity extends BaseWatchFaceActivity<szo, rzo> implements szo, View.OnClickListener, WatchFaceStyleGridViewAdapter.a, zv4 {
    public WatchFaceView k;
    public COUIButton l;
    public RecyclerView m;
    public WatchFaceStyleGridViewAdapter n;
    public String o;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void va() {
        ((rzo) this.j).r();
    }

    @Override // com.oplus.aiunit.vision.szo
    public void P7(int i) {
        this.n.x(i);
        this.n.notifyDataSetChanged();
    }

    @Override // com.heytap.health.watch0.watchface.business.main.business.style.WatchFaceStyleGridViewAdapter.a
    public void a(int i) {
        this.n.y(i);
        ((rzo) this.j).p(i);
    }

    @Override // com.oplus.aiunit.vision.szo
    public void c0(List<OutfitsStyleBean> list, int i) {
        if (list == null || list.size() <= i) {
            return;
        }
        OutfitsStyleBean outfitsStyleBean = list.get(i);
        this.o = outfitsStyleBean.getWfUnique();
        ImageView imageViewP0 = p0();
        if (outfitsStyleBean.getWfCategory() == 0) {
            imageViewP0.setImageBitmap(outfitsStyleBean.getBitmap());
        } else {
            m4a.i(imageViewP0, outfitsStyleBean.getPreUrl());
        }
        int size = list.size();
        if (size < 3 && size > 0) {
            this.m.setLayoutManager(new GridLayoutManager(this.mContext, size));
        }
        this.n.t(list);
        this.n.x(i);
        this.n.notifyDataSetChanged();
    }

    @Override // com.oplus.aiunit.vision.zv4
    public void g8(int i, int i2) {
        hnp.d("WatchFaceStyleChangeActivity", "[onDataChanged] --> need update, status = " + i);
        if (i == -1) {
            if (mto.b(this.o)) {
                runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.qzo
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.va();
                    }
                });
            } else {
                finish();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zv4
    public String getDeviceMac() {
        return gvo.a();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_op_activity_main_change_style, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        qh6.e(view);
        ((rzo) this.j).q();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rnp.j().m(this);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rnp.j().n(this);
    }

    @Override // com.oplus.aiunit.vision.szo
    public ImageView p0() {
        return this.k.getIvWatchFaceImage();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        this.k = (WatchFaceView) findViewById(R$id.wfv_watch);
        this.m = (RecyclerView) findViewById(R$id.crv_photo);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.cb_select_finish);
        this.l = cOUIButton;
        cOUIButton.setOnClickListener(this);
        this.m.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.k.setWatchFaceInfo(rnp.j().e());
        this.m.addItemDecoration(new GirdSpacesItemDecoration(oth.a(this, 10.0f), oth.a(this, 10.0f)));
        WatchFaceStyleGridViewAdapter watchFaceStyleGridViewAdapter = new WatchFaceStyleGridViewAdapter(this);
        this.n = watchFaceStyleGridViewAdapter;
        this.m.setAdapter(watchFaceStyleGridViewAdapter);
        this.n.setOnItemClickListener(this);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: ua, reason: merged with bridge method [inline-methods] */
    public rzo ra() {
        return new wzo();
    }

    @Override // com.oplus.aiunit.vision.szo
    public void y7(boolean z) {
        this.l.setEnabled(z);
        this.l.setText(z ? R$string.watch_face_set_it_as_cur_watch_face : R$string.watch_face_had_settinged);
    }
}
