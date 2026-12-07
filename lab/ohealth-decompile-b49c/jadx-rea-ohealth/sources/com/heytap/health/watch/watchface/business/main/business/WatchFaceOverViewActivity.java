package com.heytap.health.watch.watchface.business.main.business;

import android.app.DialogFragment;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.watch.colorconnect.event.ColorConnectAnnotation;
import com.heytap.health.watch.colorconnect.event.ColorConnectEventController;
import com.heytap.health.watch.colorconnect.event.ThreadMode;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.album.business.edit.AlbumWatchFaceEditActivity;
import com.heytap.health.watch.watchface.business.main.adapter.OverViewWatchFacesAdapter;
import com.heytap.health.watch.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch.watchface.business.main.widget.ErrorPageView;
import com.heytap.health.watch.watchface.business.outfits.business.camera.OutfitsWatchFaceCustomCameraActivity;
import com.heytap.health.watch.watchface.business.outfits.widget.OutfitsWatchFaceGuideDialog;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.a1h;
import com.oplus.aiunit.vision.cxe;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gtd;
import com.oplus.aiunit.vision.hto;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.pxo;
import com.oplus.aiunit.vision.qxo;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.uxo;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.zde;
import com.support.dialog.R$style;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Route(path = "/watch_face/main/WatchFaceOverViewActivity")
/* loaded from: classes2.dex */
public class WatchFaceOverViewActivity extends BaseWatchFaceActivity<qxo, pxo> implements qxo, OverViewWatchFacesAdapter.b {
    public View l;
    public OverViewWatchFacesAdapter m;
    public GridLayoutManager n;
    public AlertDialog o;
    public ErrorPageView p;
    public RecyclerView q;
    public long s;
    public boolean r = false;
    public final GridLayoutManager.SpanSizeLookup t = new a();
    public final OutfitsWatchFaceGuideDialog.b u = new OutfitsWatchFaceGuideDialog.b() { // from class: com.oplus.aiunit.vision.kxo
        @Override // com.heytap.health.watch.watchface.business.outfits.widget.OutfitsWatchFaceGuideDialog.b
        public final void a(DialogFragment dialogFragment, View view) {
            this.a.Ga(dialogFragment, view);
        }
    };

    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (WatchFaceOverViewActivity.this.m.A(i)) {
                return WatchFaceOverViewActivity.this.n.getSpanCount();
            }
            return 1;
        }
    }

    public class b implements gtd.c {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.gtd.c
        public void a() {
            Intent intent = new Intent(WatchFaceOverViewActivity.this, (Class<?>) OutfitsWatchFaceCustomCameraActivity.class);
            intent.putExtra("bundle_skip_from", 1);
            WatchFaceOverViewActivity.this.startActivity(intent);
        }

        @Override // com.oplus.aiunit.vision.gtd.c
        public void request() {
            WatchFaceOverViewActivity.this.Ha();
        }
    }

    public class c implements zde.f {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            AlbumWatchFaceEditActivity.Ca(WatchFaceOverViewActivity.this);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class d implements zde.f {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            Intent intent = new Intent(WatchFaceOverViewActivity.this, (Class<?>) OutfitsWatchFaceCustomCameraActivity.class);
            intent.putExtra("bundle_skip_from", 1);
            WatchFaceOverViewActivity.this.startActivity(intent);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class e implements eli<Boolean> {
        public final /* synthetic */ WatchFaceBean i;

        public e(WatchFaceBean watchFaceBean) {
            this.i = watchFaceBean;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            f2b.c("WatchFaceOverViewActivity", "[setCurrentSelectWatchFace] -->  " + this.i.getWfUnique());
            WatchFaceOverViewActivity.this.m.C(this.i.getWfUnique());
            cxe.e().h();
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            f2b.c("WatchFaceOverViewActivity", "[onSubscribe] --> setCurrentSelectWatchFace ");
        }
    }

    public final void Ba() {
        f2b.c("WatchFaceOverViewActivity", "[checkPermissions] --> granted");
        ((pxo) this.k).s(true);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ca, reason: merged with bridge method [inline-methods] */
    public pxo sa() {
        return new uxo();
    }

    public final boolean Da() {
        return new File(hto.k().b() + "/watchface-outfit.res").exists();
    }

    public final boolean Ea() {
        return xim.E() && "CPH1613".equalsIgnoreCase(Build.MODEL);
    }

    public final /* synthetic */ void Fa(NearUIConfig.Status status) {
        if (status == NearUIConfig.Status.FOLD) {
            this.n.setSpanCount(3);
        } else {
            this.n.setSpanCount(6);
        }
        OverViewWatchFacesAdapter overViewWatchFacesAdapter = this.m;
        if (overViewWatchFacesAdapter != null) {
            overViewWatchFacesAdapter.notifyDataSetChanged();
        }
    }

    public final /* synthetic */ void Ga(DialogFragment dialogFragment, View view) {
        dialogFragment.dismiss();
        if (!zde.j(6, "android.permission.CAMERA")) {
            Ha();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) OutfitsWatchFaceCustomCameraActivity.class);
        intent.putExtra("bundle_skip_from", 1);
        startActivity(intent);
    }

    @Override // com.oplus.aiunit.vision.qxo
    public void H2() {
        h();
        this.l.setVisibility(8);
        this.q.setVisibility(8);
        this.p.setVisibility(0);
        this.p.setErrorPage(5);
        View viewB = this.p.b(5);
        if (viewB != null) {
            ((TextView) viewB.findViewById(R$id.tv_disconnect_title)).setText(R$string.watch_face_sync_wf_timeout_title);
            ((TextView) viewB.findViewById(R$id.tv_disconnect_tips)).setText(R$string.watch_face_sync_wf_timeout_tips);
        }
    }

    public final void Ha() {
        new zde.d(this, 6).o(new String[]{"android.permission.CAMERA"}).n(new d()).t();
    }

    public final void Ia() {
        ((pxo) this.k).s(true);
    }

    public final void Ja(WatchFaceBean watchFaceBean) {
        ((pxo) this.k).r(watchFaceBean, new e(watchFaceBean));
    }

    @Override // com.oplus.aiunit.vision.qxo
    public void L2(List<WatchFaceBean> list) {
        f2b.c("WatchFaceOverViewActivity", "[onGetWatchFaceDate]  watchFaceBeans " + list);
        dxg.f("660102");
        this.q.setVisibility(0);
        this.l.setVisibility(8);
        this.p.setVisibility(8);
        this.m.E(list);
    }

    @Override // com.oplus.aiunit.vision.qxo
    public void W() {
        h();
        this.l.setVisibility(8);
        this.q.setVisibility(8);
        this.p.setVisibility(0);
        this.p.setErrorPage(2);
    }

    @Override // com.heytap.health.watch.watchface.business.main.adapter.OverViewWatchFacesAdapter.b
    public void Z0(boolean z, CharSequence charSequence, WatchFaceBean watchFaceBean) {
    }

    @Override // com.oplus.aiunit.vision.qxo
    public void c() {
        h();
        this.l.setVisibility(8);
        this.q.setVisibility(8);
        this.p.setVisibility(0);
        this.p.setErrorPage(4);
    }

    @Override // com.heytap.health.watch.watchface.business.main.adapter.OverViewWatchFacesAdapter.b
    public void e7(int i, WatchFaceBean watchFaceBean) {
        f2b.c("WatchFaceOverViewActivity", "[onItemClickListener] bean " + watchFaceBean);
        if (watchFaceBean == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.s < 1000) {
            iin.e(getString(R$string.watch_face_too_fast_try_again_later));
            return;
        }
        this.s = jCurrentTimeMillis;
        Ja(watchFaceBean);
        HashMap map = new HashMap();
        map.put("key", watchFaceBean.getWfUnique());
        dxg.g("660104", map);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void h() {
        AlertDialog alertDialog = this.o;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.o.dismiss();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.qxo
    public void j() {
        h();
        this.l.setVisibility(8);
        this.q.setVisibility(8);
        this.p.setVisibility(0);
        this.p.setErrorPage(1);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void l() {
        if (this.o == null) {
            this.o = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).setCancelable(true).setTitle(R$string.watch_face_loading_watch_face_res).create();
        }
        ed0.a(this.o);
    }

    @Override // com.oplus.aiunit.vision.qxo
    public void o() {
        h();
        this.l.setVisibility(8);
        this.q.setVisibility(8);
        this.p.setVisibility(0);
        this.p.setErrorPage(0);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return LayoutInflater.from(this).inflate(R$layout.watch_face_activity_watch_face_over_view, (ViewGroup) null);
    }

    @ColorConnectAnnotation(thread = ThreadMode.MAIN_THREAD)
    public void onColorConnectEvent(Proto.WatchFaceMessage watchFaceMessage) {
        StringBuilder sb = new StringBuilder();
        sb.append("[onColorConnectEvent] --> CommandId :");
        sb.append((watchFaceMessage == null || watchFaceMessage.getHeader() == null) ? AbstractJsonLexerKt.NULL : Integer.valueOf(watchFaceMessage.getHeader().getCommandId()));
        f2b.c("WatchFaceOverViewActivity", sb.toString());
        if (watchFaceMessage == null) {
            return;
        }
        Proto.WatchFacesActionEvent actionEvent = watchFaceMessage.getBody().getActionEvent();
        if (this.m == null || actionEvent == null || TextUtils.isEmpty(actionEvent.getPresent())) {
            return;
        }
        this.m.C(actionEvent.getPresent());
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ColorConnectEventController.getInstance().register(this);
        Ba();
        dxg.f("660101");
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((pxo) this.k).q();
        ColorConnectEventController.getInstance().unregister(this);
        a1h.d().b();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        f2b.c("WatchFaceOverViewActivity", "[onResume] --> mCheckPermissionAgain=" + this.r);
        if (this.r) {
            Ia();
            this.r = false;
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.watch.watchface.business.main.widget.ErrorPageView.a
    public void onRetryConnectServer(View view) {
        ((pxo) this.k).s(true);
    }

    @Override // com.heytap.health.watch.watchface.business.main.adapter.OverViewWatchFacesAdapter.b
    public void onSelectClickListener(View view) {
        int id = view.getId();
        if (id != R$id.iv_outfit) {
            if (id == R$id.iv_photos) {
                new zde.d(this, 6).o(rj8.a).n(new c()).t();
            }
        } else if (Ea()) {
            iin.e(getResources().getString(R$string.watch_face_ai_no_support));
        } else if (Da()) {
            gtd.b().d(this, this.u, new b());
        } else {
            iin.e(getResources().getString(R$string.watch_face_ai_loading_resource));
        }
    }

    @Override // com.oplus.aiunit.vision.qxo
    public void r1() {
        h();
        this.l.setVisibility(8);
        this.q.setVisibility(8);
        this.p.setVisibility(0);
        this.p.setErrorPage(5);
        View viewB = this.p.b(5);
        if (viewB != null) {
            ((TextView) viewB.findViewById(R$id.tv_disconnect_title)).setText(R$string.watch_face_communication_fail_timeout);
            ((TextView) viewB.findViewById(R$id.tv_disconnect_tips)).setText(R$string.watch_face_communication_fail_timeout_retry);
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        this.l = findViewById(R$id.iv_no_data);
        this.p = (ErrorPageView) findViewById(R$id.error_page);
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.q = (RecyclerView) findViewById(R$id.rv_watch_face);
        this.p.setOnRetryListener(this);
        this.mToolbar.setTitle(getResources().getString(R$string.watch_face_manage_watch_faces));
        initToolbar(this.mToolbar, true);
        this.q.setHasFixedSize(true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        this.n = gridLayoutManager;
        gridLayoutManager.setSpanSizeLookup(this.t);
        this.q.setLayoutManager(this.n);
        OverViewWatchFacesAdapter overViewWatchFacesAdapter = new OverViewWatchFacesAdapter(this);
        this.m = overViewWatchFacesAdapter;
        overViewWatchFacesAdapter.setOnItemClickListener(this);
        this.q.setAdapter(this.m);
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ixo
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Fa((NearUIConfig.Status) obj);
            }
        });
    }
}
