package com.heytap.health.watch0.watchface.business.find.business.home;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.find.business.detail.WatchFaceFindDetailDialog;
import com.heytap.health.watch0.watchface.business.find.business.home.FindAdapter;
import com.heytap.health.watch0.watchface.business.main.adapter.BaseAdapter;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceGroupBean;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.eq7;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.nq7;
import com.oplus.aiunit.vision.qh6;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.snd;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vp7;
import com.oplus.aiunit.vision.wp7;
import com.oplus.aiunit.vision.zv4;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

@Route(path = "/watch_face_oplus/main/find/FindPanelsActivity")
/* loaded from: classes2.dex */
public class FindActivity extends BaseWatchFaceActivity<wp7, vp7> implements wp7, FindAdapter.c, BaseAdapter.c, zv4, hgd {
    public FindAdapter k;
    public DevicePageLayout l;
    public ImageView m;
    public RecyclerView n;
    public boolean o;
    public WatchFaceFindDetailDialog p;
    public Proto.DeviceInfo q;
    public eq7 r;
    public snd s;

    public class a implements eli<Boolean> {
        public final /* synthetic */ int i;

        public a(int i) {
            this.i = i;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            FindActivity.this.k.notifyItemChanged(this.i);
            iin.e(FindActivity.this.getResources().getString(R$string.watch_face_add_to_my_watch_face_family));
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("FindActivity", "[onSubscribe] --> onAddNewWatchFace position=" + this.i);
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            u1.c().a("/watch_face_oplus/main/edit/EditWatchPanelActivity").navigation(FindActivity.this, 2);
            dialogInterface.dismiss();
        }
    }

    private void wa() {
        this.n.setHasFixedSize(true);
        this.n.setLayoutManager(new LinearLayoutManager(this));
        FindAdapter findAdapter = new FindAdapter(this, this, this.r);
        this.k = findAdapter;
        findAdapter.setOnLoadMoreListener(this);
        this.k.X(R$layout.watch_face_op_foot_loading_more);
        this.k.U(R$layout.watch_face_op_foot_loading_end);
        this.n.setAdapter(this.k);
    }

    @Override // com.oplus.aiunit.vision.wp7
    public void N2(List<WatchFaceGroupBean> list, boolean z, int i) {
        hnp.a("FindActivity", "[bindData] beanList " + list + " isFinishedLoad " + z + " pageNo " + i);
        this.l.setCurrentPageType(DevicePageType.NORMAL);
        if (this.n.getVisibility() != 0) {
            this.n.setVisibility(0);
        }
        this.m.setVisibility(8);
        if (i == -1) {
            this.k.Z(list);
            return;
        }
        if (i == 1) {
            this.o = true;
            this.n.scrollToPosition(0);
            this.k.Z(list);
        } else if (!z) {
            this.k.W(list);
        } else {
            this.k.R();
            this.k.W(list);
        }
    }

    @Override // com.oplus.aiunit.vision.wp7
    public void W7() {
        hnp.a("FindActivity", "[onRetryLoadResource] retry load resource ...");
        this.l.setCurrentPageType(DevicePageType.LOADING);
    }

    @Override // com.heytap.health.watch0.watchface.business.find.business.home.FindAdapter.c
    public void Y3(View view, WatchFaceGroupBean watchFaceGroupBean) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (qh6.c()) {
            return;
        }
        ya(watchFaceGroupBean);
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        W7();
        ((vp7) this.j).r();
        return true;
    }

    @Override // com.oplus.aiunit.vision.zv4
    public void g8(int i, final int i2) {
        hnp.a("FindActivity", "[onDataChanged] status = " + i + " commandId = " + i2);
        if (i == -1) {
            runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.sp7
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.xa(i2);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.zv4
    public String getDeviceMac() {
        return this.q.getDeviceMac();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch0.watchface.business.find.business.home.FindAdapter.c
    public void i7(WatchFaceGroupBean watchFaceGroupBean, int i) {
        if (qh6.c()) {
            return;
        }
        String str = watchFaceGroupBean.getPackageName() + "/" + watchFaceGroupBean.getDialKey();
        if (rnp.j().g(this.q).c().checkSelectCount(str)) {
            this.s.h(str, new a(i));
        } else {
            j0();
        }
    }

    @Override // com.oplus.aiunit.vision.wp7
    public void j() {
        this.l.setCurrentPageType(DevicePageType.SERVER_INTERNAL_ERROR);
    }

    public void j0() {
        new AlertDismissDialog.Builder(this).setTitle(getResources().getString(R$string.watch_face_watch_face_count_touch_max)).setMessage(String.format(Locale.getDefault(), getString(R$string.watch_face_watch_face_count_touch_max_tips), Integer.valueOf(rnp.j().g(this.q).c().getMaxCount()))).setPositiveButton(getString(R$string.watch_face_remove_form_my), new c()).setNegativeButton(getString(R$string.watch_face_cancel), new b()).create().show();
    }

    @Override // com.heytap.health.watch0.watchface.business.main.adapter.BaseAdapter.c
    public void n(boolean z) {
        if (this.o) {
            ((vp7) this.j).q();
        }
    }

    @Override // com.oplus.aiunit.vision.wp7
    public void o() {
        this.l.setCurrentPageType(DevicePageType.NETWORK_ERROR);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return LayoutInflater.from(this).inflate(R$layout.watch_face_op_activity_find_watch_faces, (ViewGroup) null);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rnp.j().m(this);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((vp7) this.j).t();
        rnp.j().n(this);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void qa(Bundle bundle) {
        super.qa(bundle);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        this.l = (DevicePageLayout) findViewById(R$id.dpl_layout);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.watch_face_main_banner_find));
        initToolbar(this.mToolbar, true);
        this.m = (ImageView) findViewById(R$id.iv_no_data);
        this.n = (RecyclerView) findViewById(R$id.rv_find_watch);
        wa();
        this.l.setCurrentPageType(DevicePageType.NORMAL);
        this.l.setOnRetryListener(this);
        ((vp7) this.j).p();
        ((vp7) this.j).r();
    }

    @Override // com.oplus.aiunit.vision.wp7
    public void u3() {
        FindAdapter findAdapter = this.k;
        if (findAdapter != null) {
            findAdapter.F();
        }
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: va, reason: merged with bridge method [inline-methods] */
    public vp7 ra() {
        Proto.DeviceInfo deviceInfoE = rnp.j().e();
        this.q = deviceInfoE;
        this.r = new eq7(deviceInfoE);
        this.s = new snd(this.q);
        return new nq7(this.r);
    }

    public final /* synthetic */ void xa(int i) {
        if (i == 3) {
            ((vp7) this.j).s();
        } else {
            this.k.notifyDataSetChanged();
        }
    }

    @Override // com.oplus.aiunit.vision.wp7
    public Dialog y0() {
        return this.p;
    }

    public final void ya(WatchFaceGroupBean watchFaceGroupBean) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        WatchFaceFindDetailDialog watchFaceFindDetailDialog = new WatchFaceFindDetailDialog(this, watchFaceGroupBean, this.r);
        this.p = watchFaceFindDetailDialog;
        if (!watchFaceFindDetailDialog.isShowing()) {
            this.p.show();
        } else {
            this.p.dismiss();
            this.p = null;
        }
    }
}
