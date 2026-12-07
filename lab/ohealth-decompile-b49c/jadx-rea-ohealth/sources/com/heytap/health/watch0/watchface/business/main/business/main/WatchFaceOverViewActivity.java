package com.heytap.health.watch0.watchface.business.main.business.main;

import android.app.DialogFragment;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$color;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.album.business.edit.AlbumWatchFaceEditActivity;
import com.heytap.health.watch0.watchface.business.main.adapter.OverViewWatchFacesAdapter;
import com.heytap.health.watch0.watchface.business.main.business.style.WatchFaceStyleChangeActivity;
import com.heytap.health.watch0.watchface.business.online.business.WatchFaceOnlineActivity;
import com.heytap.health.watch0.watchface.business.outfits.business.guide.OutfitsWatchFaceGuideDialog;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch0.watchface.view.GItemDecoration;
import com.oplus.aiunit.vision.bt3;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.fxe;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.hp9;
import com.oplus.aiunit.vision.j8m;
import com.oplus.aiunit.vision.jtd;
import com.oplus.aiunit.vision.oxo;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.txo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.zde;
import com.oplus.aiunit.vision.zv4;

@Route(path = "/watch_face_oplus/main/WatchFaceOverViewActivity")
/* loaded from: classes2.dex */
public class WatchFaceOverViewActivity extends BaseWatchFaceActivity<Object, oxo> implements hp9, OverViewWatchFacesAdapter.b, zv4, hgd {
    public OverViewWatchFacesAdapter k;
    public GridLayoutManager l;
    public DevicePageLayout m;
    public AlertDialog n;
    public BaseWatchFaceBean o;
    public final GridLayoutManager.SpanSizeLookup p = new a();
    public final OutfitsWatchFaceGuideDialog.a q = new OutfitsWatchFaceGuideDialog.a() { // from class: com.oplus.aiunit.vision.hxo
        @Override // com.heytap.health.watch0.watchface.business.outfits.business.guide.OutfitsWatchFaceGuideDialog.a
        public final void a(DialogFragment dialogFragment, View view) {
            this.a.Ga(dialogFragment, view);
        }
    };
    public final DialogInterface.OnClickListener r = new b();

    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (WatchFaceOverViewActivity.this.k.z(i)) {
                return WatchFaceOverViewActivity.this.l.getSpanCount();
            }
            return 1;
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            hnp.a("WatchFaceOverViewActivity", "[onClick] DialogInterface.OnClickListener which =" + i);
            if (WatchFaceOverViewActivity.this.o == null) {
                return;
            }
            WatchFaceOverViewActivity watchFaceOverViewActivity = WatchFaceOverViewActivity.this;
            watchFaceOverViewActivity.La(watchFaceOverViewActivity.o);
        }
    }

    public class c implements eli<Boolean> {
        public final /* synthetic */ BaseWatchFaceBean i;

        public c(BaseWatchFaceBean baseWatchFaceBean) {
            this.i = baseWatchFaceBean;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            WatchFaceOverViewActivity.this.k.A(this.i);
            fxe.c().f();
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("WatchFaceOverViewActivity", "[onSubscribe] --> setCurrentSelectWatchFace ");
        }
    }

    public class d implements jtd.b {

        public class a implements zde.f {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.zde.f
            public void a() {
                jtd.b().e(WatchFaceOverViewActivity.this);
            }

            @Override // com.oplus.aiunit.vision.zde.f
            public void b() {
            }
        }

        public d() {
        }

        @Override // com.oplus.aiunit.vision.jtd.b
        public void a() {
            jtd.b().e(WatchFaceOverViewActivity.this);
        }

        @Override // com.oplus.aiunit.vision.jtd.b
        public void request() {
            new zde.d(WatchFaceOverViewActivity.this, 6).o(new String[]{"android.permission.CAMERA"}).n(new a()).t();
        }
    }

    private CharSequence Da(boolean z) {
        int i = z ? R$string.watch_face_already_current_watch_face : R$string.watch_face_set_it_as_cur_watch_face;
        int i2 = z ? R$color.watch_face_common_gray : R$color.watch_face_common_black;
        SpannableString spannableString = new SpannableString(this.mContext.getResources().getString(i));
        spannableString.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(i2)), 0, spannableString.length(), 17);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ga(DialogFragment dialogFragment, View view) {
        dialogFragment.dismiss();
        Fa();
    }

    public final void Ca(Bundle bundle) {
        OutfitsWatchFaceGuideDialog outfitsWatchFaceGuideDialog;
        if (bundle == null || (outfitsWatchFaceGuideDialog = (OutfitsWatchFaceGuideDialog) getFragmentManager().findFragmentByTag("tag_outfits_guide_dialog")) == null) {
            return;
        }
        outfitsWatchFaceGuideDialog.setOnConfirmListener(this.q);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ea, reason: merged with bridge method [inline-methods] */
    public oxo ra() {
        return new txo();
    }

    public final void Fa() {
        jtd.b().d(this, this.q, new d());
    }

    public final /* synthetic */ void Ha(int i, int i2) {
        if (i == 16 || i == 17) {
            return;
        }
        if (i == 4) {
            Ja();
        }
        if (i2 == -1) {
            this.m.setCurrentPageType(DevicePageType.NORMAL);
            OverViewWatchFacesAdapter overViewWatchFacesAdapter = this.k;
            if (overViewWatchFacesAdapter != null) {
                overViewWatchFacesAdapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (i2 == 1) {
            o();
            return;
        }
        if (i2 == 0) {
            j();
            return;
        }
        if (i2 == 3) {
            c();
            return;
        }
        if (i2 == 4) {
            r1();
        } else if (i2 == 6) {
            Ka();
        } else {
            W();
        }
    }

    public final /* synthetic */ void Ia(DialogInterface dialogInterface) {
        if (this.n != null) {
            this.n = null;
        }
    }

    public final void Ja() {
        if (this.n == null || this.o == null) {
            return;
        }
        boolean z = false;
        BaseWatchFaceBean baseWatchFaceBean = null;
        for (BaseWatchFaceBean baseWatchFaceBean2 : rnp.j().f()) {
            if (baseWatchFaceBean2.isCurrent()) {
                baseWatchFaceBean = baseWatchFaceBean2;
            }
            if (TextUtils.equals(baseWatchFaceBean2.getWfUnique(), this.o.getWfUnique())) {
                z = true;
            }
        }
        if (baseWatchFaceBean == null) {
            hnp.b("WatchFaceOverViewActivity", "[onGetBaseEvent] --> error= no current , wrong status");
            return;
        }
        if (!z || !this.n.isShowing()) {
            this.n.dismiss();
            return;
        }
        boolean zEquals = TextUtils.equals(baseWatchFaceBean.getWfUnique(), this.o.getWfUnique());
        CharSequence charSequenceDa = Da(zEquals);
        hnp.a("WatchFaceOverViewActivity", "[onWatchFaceSetCurrent] currentDialogText " + ((Object) charSequenceDa));
        Button button = this.n.getButton(-3);
        if (button != null) {
            button.setText(charSequenceDa);
        }
        this.n.setButton(-3, charSequenceDa, zEquals ? null : this.r);
    }

    @Override // com.heytap.health.watch0.watchface.business.main.adapter.OverViewWatchFacesAdapter.b
    public void K9(int i, int i2, BaseWatchFaceBean baseWatchFaceBean) {
        this.o = baseWatchFaceBean;
        hnp.a("WatchFaceOverViewActivity", "[onItemLongClickListener] mCurrentDialogWatchFaceBean " + this.o);
        boolean z = i2 == i;
        AlertDialog alertDialogCreate = new AlertDismissDialog.Builder(this).f0(80).setNeutralButton(Da(z), z ? null : this.r).setNegativeButton(R$string.watch_face_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.lxo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                dialogInterface.dismiss();
            }
        }).create();
        this.n = alertDialogCreate;
        alertDialogCreate.show();
        this.n.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.mxo
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.i.Ia(dialogInterface);
            }
        });
    }

    public void Ka() {
        this.m.setCurrentPageType(DevicePageType.LOADING);
        this.m.setLoadingTips(getString(R$string.watch_face_main_loading_resource));
    }

    public final void La(BaseWatchFaceBean baseWatchFaceBean) {
        ((oxo) this.j).q(baseWatchFaceBean, new c(baseWatchFaceBean));
    }

    public final void Ma() {
        new AlertDismissDialog.Builder(this).setTitle(getString(R$string.watch_face_rom_not_support)).setPositiveButton(getString(com.heytap.health.base.R$string.lib_base_dialog_ok), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.jxo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    public void W() {
        this.m.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
    }

    @Override // com.heytap.health.watch0.watchface.business.main.adapter.OverViewWatchFacesAdapter.b
    public void Z4(int i, BaseWatchFaceBean baseWatchFaceBean) {
        hnp.a("WatchFaceOverViewActivity", "[onItemClickListener] bean " + baseWatchFaceBean);
        String wfUnique = baseWatchFaceBean.getWfUnique();
        ConfigHolder configHolderC = rnp.j().g(rnp.j().e()).c();
        String outfitWfUnique = configHolderC.getOutfitWfUnique();
        String albumWfUnique = configHolderC.getAlbumWfUnique();
        if (TextUtils.equals(wfUnique, outfitWfUnique)) {
            Fa();
        } else {
            if (TextUtils.equals(wfUnique, albumWfUnique)) {
                AlbumWatchFaceEditActivity.Aa(this);
                return;
            }
            Intent intent = new Intent(this, (Class<?>) WatchFaceStyleChangeActivity.class);
            intent.putExtra("bundle_style_change", baseWatchFaceBean);
            startActivityForResult(intent, 2);
        }
    }

    public void c() {
        this.m.setCurrentPageType(DevicePageType.ON_STUB_MODULE);
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        ((oxo) this.j).r();
        return false;
    }

    @Override // com.oplus.aiunit.vision.zv4
    public void g8(final int i, final int i2) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nxo
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ha(i2, i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.zv4
    public String getDeviceMac() {
        return ((txo) this.j).s();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void j() {
        this.m.setCurrentPageType(DevicePageType.SERVER_INTERNAL_ERROR);
    }

    public void o() {
        this.m.setCurrentPageType(DevicePageType.NETWORK_ERROR);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return LayoutInflater.from(this).inflate(R$layout.watch_face_op_activity_watch_face_over_view, (ViewGroup) null);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Ca(bundle);
        rnp.j().m(this);
        ((oxo) this.j).r();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rnp.j().n(this);
        j8m.c().e();
        ((oxo) this.j).p();
    }

    @Override // com.heytap.health.watch0.watchface.business.main.adapter.OverViewWatchFacesAdapter.b
    public void onSelectClickListener(View view) throws NumberFormatException {
        int id = view.getId();
        if (id == R$id.iv_discover) {
            Proto.DeviceInfo deviceInfoB = bt3.b(((txo) this.j).s());
            if (deviceInfoB != null) {
                int i = Integer.parseInt(deviceInfoB.getDeviceCategory());
                if (i == 1) {
                    u1.c().a("/watch_face_oplus/main/find/FindPanelsActivity").navigation();
                    return;
                } else {
                    if (i == 3) {
                        startActivity(new Intent(this, (Class<?>) WatchFaceOnlineActivity.class));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (id == R$id.iv_outfit) {
            ConfigHolder configHolderC = rnp.j().c();
            if (configHolderC == null || !TextUtils.isEmpty(configHolderC.getOutfitWfUnique())) {
                Fa();
                return;
            } else {
                Ma();
                return;
            }
        }
        if (id != R$id.iv_photos) {
            if (id == R$id.tv_edit) {
                u1.c().a("/watch_face_oplus/main/edit/EditWatchPanelActivity").navigation(this, 2);
            }
        } else {
            ConfigHolder configHolderC2 = rnp.j().c();
            if (configHolderC2 == null || TextUtils.isEmpty(configHolderC2.getAlbumWfUnique())) {
                Ma();
            } else {
                AlbumWatchFaceEditActivity.Aa(this);
            }
        }
    }

    public void r1() {
        this.m.setCurrentPageType(DevicePageType.DEVICE_SYNC_TIMEOUT);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        this.m = (DevicePageLayout) findViewById(R$id.rpl_view);
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.rv_watch_face);
        this.m.setOnRetryListener(this);
        this.mToolbar.setTitle(getResources().getString(R$string.watch_face_manage_watch_faces));
        initToolbar(this.mToolbar, true);
        recyclerView.setHasFixedSize(true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        this.l = gridLayoutManager;
        gridLayoutManager.setSpanSizeLookup(this.p);
        recyclerView.addItemDecoration(new GItemDecoration());
        recyclerView.setLayoutManager(this.l);
        OverViewWatchFacesAdapter overViewWatchFacesAdapter = new OverViewWatchFacesAdapter();
        this.k = overViewWatchFacesAdapter;
        overViewWatchFacesAdapter.setOnItemClickListener(this);
        recyclerView.setAdapter(this.k);
    }
}
