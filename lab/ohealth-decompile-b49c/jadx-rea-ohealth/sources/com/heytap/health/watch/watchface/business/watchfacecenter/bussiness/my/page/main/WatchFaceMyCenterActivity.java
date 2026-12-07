package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.heytap.health.watch.watchface.business.flexible.util.FlexibleLaunchGuider;
import com.heytap.health.watch.watchface.business.main.util.GirdItemDecoration;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumHomeActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.edit.OutfitEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.business.PaintEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.edit.EditWatchFace2Activity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyCenterActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyFacesAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.uninstall.UninstallByWearOsActivity;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.util.TemplateLaunchGuider;
import com.oplus.aiunit.vision.WatchFaceCenterCollapsePlan;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.aw4;
import com.oplus.aiunit.vision.cxe;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.enp;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.fto;
import com.oplus.aiunit.vision.fwo;
import com.oplus.aiunit.vision.god;
import com.oplus.aiunit.vision.gp9;
import com.oplus.aiunit.vision.h7l;
import com.oplus.aiunit.vision.h96;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jfh;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.pkp;
import com.oplus.aiunit.vision.qh1;
import com.oplus.aiunit.vision.rh1;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.sz3;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.ukp;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.vd8;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.wkp;
import com.oplus.aiunit.vision.xkp;
import com.oplus.aiunit.vision.y4p;
import com.oplus.aiunit.vision.ykp;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

@Route(path = "/watch_face/main/WatchFaceMyCenterActivity")
/* loaded from: classes2.dex */
public class WatchFaceMyCenterActivity extends BaseWatchFaceSyncActivity<Object, fwo> implements aw4, gp9, WatchFaceMyFacesAdapter.b, a.b, a.InterfaceC0425a {
    public boolean A;
    public GridLayoutManager o;
    public RecyclerView p;
    public WatchFaceMyFacesAdapter q;
    public AlertDialog r;
    public com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a u;
    public String w;
    public boolean x;
    public boolean y;
    public boolean z;
    public List<qh1> s = new ArrayList();
    public List<qh1> t = new ArrayList();
    public GridLayoutManager.SpanSizeLookup v = new a();

    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (WatchFaceMyCenterActivity.this.q.E(i)) {
                return 1;
            }
            return WatchFaceMyCenterActivity.this.o.getSpanCount();
        }
    }

    public class b implements zde.f {
        public final /* synthetic */ String a;
        public final /* synthetic */ u51 b;
        public final /* synthetic */ BaseWatchFaceBean c;

        public b(String str, u51 u51Var, BaseWatchFaceBean baseWatchFaceBean) {
            this.a = str;
            this.b = u51Var;
            this.c = baseWatchFaceBean;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            if (tkp.a(this.a).l2(this.b.h().getFirmwareVersion())) {
                u1.c().a("/watch_face/main/StyleChangeActivity").withString("currentMac", this.a).withString("WatchFaceManagerContract.OPERATE_BLE_MAC_ADDRESS", this.a).withParcelable("bundle_style_change", this.c).addFlags(268435456).navigation();
            } else {
                AlbumHomeActivity.Kb(WatchFaceMyCenterActivity.this.j);
            }
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class c implements zde.f {
        public final /* synthetic */ u51 a;
        public final /* synthetic */ BaseWatchFaceBean b;

        public c(u51 u51Var, BaseWatchFaceBean baseWatchFaceBean) {
            this.a = u51Var;
            this.b = baseWatchFaceBean;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            FlexibleLaunchGuider.a.y(WatchFaceMyCenterActivity.this.j, this.a.h(), this.b.getWfPkgName(), this.b.getWfUnique());
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public static /* synthetic */ void Ha(BaseWatchFaceBean baseWatchFaceBean, Boolean bool) {
        god.b(baseWatchFaceBean.getWfUnique(), baseWatchFaceBean.getCurrentStyleIndex());
        h7l.a(-1, 4);
        cxe.e().h();
    }

    public static void ib(Context context, String str) {
        u51 u51VarK = onp.l().k(str);
        if (u51VarK == null) {
            hnp.g("WatchFaceMyCenterFragment", "[skipToMyWatchFacePage] dataManager=null ");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) WatchFaceMyCenterActivity.class);
        intent.putExtra("currentMac", str);
        intent.putExtra("is_from_home_page", true);
        intent.putExtra("bundle_device_info", u51VarK.h().toByteArray());
        intent.addFlags(335544320);
        context.startActivity(intent);
    }

    public final void Qa(List<qh1> list) {
        List<qh1> listM;
        com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a aVar = this.u;
        if (aVar == null || (listM = aVar.m()) == null || listM.isEmpty()) {
            return;
        }
        list.addAll(listM);
    }

    public final void Ra(boolean z) {
        if (z) {
            this.z = false;
        }
        List<BaseWatchFaceBean> listI = onp.l().i();
        hnp.a("WatchFaceMyCenterFragment", "[getWfItemData] --> favorites = " + listI);
        if (listI == null) {
            return;
        }
        List<qh1> listUa = Ua(listI);
        this.s.clear();
        this.s.addAll(listUa);
        WatchFaceMyFacesAdapter watchFaceMyFacesAdapter = this.q;
        if (watchFaceMyFacesAdapter != null) {
            watchFaceMyFacesAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyFacesAdapter.b
    public void S2(int i, BaseWatchFaceBean baseWatchFaceBean) {
        hb(i, baseWatchFaceBean);
    }

    public final void Sa() {
        AlertDialog alertDialog = this.r;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a.InterfaceC0425a
    public void T5() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.bwo
            @Override // java.lang.Runnable
            public final void run() {
                this.i.eb();
            }
        });
    }

    public final CharSequence Ta(boolean z) {
        int i = z ? R$string.watch_face_already_current_watch_face : R$string.watch_face_set_it_as_cur_watch_face;
        int i2 = z ? R$color.watch_face_common_gray : R$color.watch_face_dialog_unselect_text_color;
        SpannableString spannableString = new SpannableString(this.mContext.getResources().getString(i));
        spannableString.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(i2)), 0, spannableString.length(), 17);
        return spannableString;
    }

    public final synchronized List<qh1> Ua(List<BaseWatchFaceBean> list) {
        ArrayList arrayList;
        ArrayList arrayList2;
        BaseWatchFaceBean baseWatchFaceBean;
        try {
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            baseWatchFaceBean = null;
            if (list != null && list.size() != 0) {
                for (BaseWatchFaceBean baseWatchFaceBean2 : list) {
                    if (baseWatchFaceBean2.isCurrent()) {
                        baseWatchFaceBean = baseWatchFaceBean2;
                    }
                    (baseWatchFaceBean2.isUniversal() ? arrayList : arrayList2).add(new ukp(baseWatchFaceBean2));
                }
            }
            if (!this.y && baseWatchFaceBean != null) {
                u1o.k(1, baseWatchFaceBean.getWfName());
                this.y = true;
            }
            hnp.a("WatchFaceMyCenterFragment", "[getWfItemData] --> universalWfBeans = " + arrayList);
            hnp.a("WatchFaceMyCenterFragment", "[historyWfBeans] --> historyWfBeans = " + arrayList2);
        } catch (Throwable th) {
            throw th;
        }
        return jb(baseWatchFaceBean, arrayList, arrayList2);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Va, reason: merged with bridge method [inline-methods] */
    public fwo sa() {
        return new fwo();
    }

    public final /* synthetic */ void Wa(Rect rect, int i, int i2) {
        WatchFaceMyFacesAdapter watchFaceMyFacesAdapter = this.q;
        if (watchFaceMyFacesAdapter == null) {
            return;
        }
        if (watchFaceMyFacesAdapter.F(i)) {
            rect.bottom = 0;
        } else if (this.q.N(i)) {
            rect.bottom += getResources().getDimensionPixelSize(R$dimen.watch_face_padding_12);
        }
    }

    public final /* synthetic */ void Xa(NearUIConfig.Status status) {
        if (this.q == null || this.o == null) {
            return;
        }
        Ra(false);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a.InterfaceC0425a
    public void Y2(final qh1 qh1Var) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.uvo
            @Override // java.lang.Runnable
            public final void run() {
                this.i.ab(qh1Var);
            }
        });
    }

    public final /* synthetic */ void Ya(NearUIConfig.Status status) {
        if (status == NearUIConfig.Status.FOLD) {
            this.o.setSpanCount(3);
        } else {
            this.o.setSpanCount(6);
        }
        WatchFaceMyFacesAdapter watchFaceMyFacesAdapter = this.q;
        if (watchFaceMyFacesAdapter != null) {
            watchFaceMyFacesAdapter.notifyDataSetChanged();
        }
    }

    public final /* synthetic */ void Za(int i, int i2) {
        if (i == -1 && ((fwo) this.k).F()) {
            if (i2 == 3) {
                S5();
            }
            Sa();
            Ra(false);
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyFacesAdapter.b
    public void a1() {
        if (ph6.c()) {
            return;
        }
        this.z = !this.z;
        Ra(false);
    }

    public final /* synthetic */ void ab(qh1 qh1Var) {
        int iIndexOf;
        List<qh1> list = this.s;
        if (list == null || this.q == null || qh1Var == null || (iIndexOf = list.indexOf(qh1Var)) < 0) {
            return;
        }
        this.q.notifyItemChanged(iIndexOf);
    }

    public final /* synthetic */ void bb(BaseWatchFaceBean baseWatchFaceBean, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (baseWatchFaceBean.isCurrent()) {
            return;
        }
        fb(baseWatchFaceBean);
    }

    public final /* synthetic */ void cb(BaseWatchFaceBean baseWatchFaceBean, boolean z, DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        if (!baseWatchFaceBean.isLowPower() && tkp.a(this.w).l()) {
            gb(baseWatchFaceBean);
        } else {
            if (z) {
                return;
            }
            fb(baseWatchFaceBean);
        }
    }

    public final /* synthetic */ void db(DialogInterface dialogInterface) {
        if (this.r != null) {
            this.r = null;
        }
    }

    public final void eb() {
        ArrayList arrayList = new ArrayList(this.t);
        Qa(arrayList);
        this.s.clear();
        this.s.addAll(arrayList);
        WatchFaceMyFacesAdapter watchFaceMyFacesAdapter = this.q;
        if (watchFaceMyFacesAdapter != null) {
            watchFaceMyFacesAdapter.notifyDataSetChanged();
        }
    }

    @SuppressLint({"AutoDispose"})
    public final void fb(final BaseWatchFaceBean baseWatchFaceBean) {
        pkp pkpVarA = tkp.a(this.w);
        if (!pkpVarA.isConnected()) {
            hnp.g("WatchFaceMyCenterFragment", "setCurrentWfEvent is not Connected");
            iin.e(jf8.a().getString(pkpVarA.b2()));
            return;
        }
        HashMap map = new HashMap();
        map.put("dial_name", baseWatchFaceBean.getWfName());
        map.put("moduleid", Integer.valueOf(baseWatchFaceBean.isUniversal() ? 2 : 3));
        dxg.g(String.valueOf(2002), map);
        u51 u51VarK = onp.l().k(this.w);
        if (u51VarK == null || !(u51VarK.j() instanceof y4p)) {
            ((wdd) enp.i().q(baseWatchFaceBean.getWfUnique(), baseWatchFaceBean.getCurrentStyleIndex()).m(jfh.c()).P0(kfh.a(this))).d(new a04() { // from class: com.oplus.aiunit.vision.awo
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    WatchFaceMyCenterActivity.Ha(baseWatchFaceBean, (Boolean) obj);
                }
            });
            return;
        }
        y4p y4pVar = (y4p) u51VarK.j();
        if (baseWatchFaceBean.getCompanionWatchFace() instanceof FavoriteWatchFace) {
            y4pVar.l((FavoriteWatchFace) baseWatchFaceBean.getCompanionWatchFace());
        } else {
            y4pVar.a(baseWatchFaceBean.getCompanionWatchFace());
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyFacesAdapter.b
    public void g3(qh1 qh1Var) {
        com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a aVar;
        if (ph6.c() || (aVar = this.u) == null) {
            return;
        }
        aVar.w(qh1Var);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyFacesAdapter.b
    public void g5(int i, BaseWatchFaceBean baseWatchFaceBean) {
        hnp.a("WatchFaceMyCenterFragment", "[onItemClickListener] --> bean " + baseWatchFaceBean);
        u51 u51VarG = onp.l().g();
        ConfigHolder configHolderE = u51VarG.e();
        if (configHolderE == null) {
            hnp.g("WatchFaceMyCenterFragment", "[onItemClickListener] --> configHolder=null ");
            return;
        }
        if (TextUtils.equals(configHolderE.getAlbumWfUnique(), baseWatchFaceBean.getWfUnique())) {
            new zde.d(this, 6).o(rj8.a).n(new b(u51VarG.i(), u51VarG, baseWatchFaceBean)).t();
            return;
        }
        if (TextUtils.equals(configHolderE.getOutfitWfUnique(), baseWatchFaceBean.getWfUnique())) {
            OutfitEditActivity.Ab(this.j, true, this.w, u51VarG.h().toByteArray());
            return;
        }
        if (TextUtils.equals(configHolderE.getHandPaintWfUnique(), baseWatchFaceBean.getWfUnique())) {
            this.j.startActivity(PaintEditActivity.wb(this.j, true));
            return;
        }
        if (TextUtils.equals(configHolderE.getVideoWfUnique(), baseWatchFaceBean.getWfUnique())) {
            u1.c().a("/watch_face/main/VideoCustomActivity").withString("currentMac", this.w).withByteArray("bundle_device_info", u51VarG.h().toByteArray()).navigation();
            return;
        }
        sz3 sz3Var = sz3.a;
        if (sz3Var.p(baseWatchFaceBean.getWfPkgName())) {
            new zde.d(this, 6).o(rj8.a).n(new c(u51VarG, baseWatchFaceBean)).t();
        } else if (sz3Var.s(baseWatchFaceBean.getWfPkgName())) {
            TemplateLaunchGuider.a.h(this.j, u51VarG.h(), baseWatchFaceBean.getWfPkgName());
        } else {
            u1.c().a("/watch_face/main/StyleChangeActivity").withString("currentMac", this.w).withString("WatchFaceManagerContract.OPERATE_BLE_MAC_ADDRESS", this.w).withParcelable("bundle_style_change", baseWatchFaceBean).addFlags(268435456).navigation();
        }
    }

    public final void gb(final BaseWatchFaceBean baseWatchFaceBean) throws Resources.NotFoundException {
        String strS1 = tkp.a(this.w).s1();
        if (TextUtils.isEmpty(strS1)) {
            return;
        }
        new COUIAlertDialogBuilder(this).setTitle(getString(R$string.watch_face_high_power_title)).setMessage(strS1).setPositiveButton(getString(R$string.watch_face_again_apply), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.dwo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.bb(baseWatchFaceBean, dialogInterface, i);
            }
        }).setNegativeButton(getString(R$string.watch_face_not_apply), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tvo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a.b
    public Proto.DeviceInfo getDeviceInfo() {
        P p = this.k;
        return (p == 0 || ((fwo) p).s() == null) ? onp.l().h() : ((fwo) this.k).s();
    }

    @Override // com.oplus.aiunit.vision.aw4
    public String getDeviceMac() {
        return ((fwo) this.k).getDeviceMac();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a.b
    public Context getHostContext() {
        return this;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void hb(int i, final BaseWatchFaceBean baseWatchFaceBean) {
        final boolean zIsCurrent = baseWatchFaceBean.isCurrent();
        AlertDialog alertDialogC = h96.a.c(this, Ta(zIsCurrent), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.yvo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) throws Resources.NotFoundException {
                this.i.cb(baseWatchFaceBean, zIsCurrent, dialogInterface, i2);
            }
        });
        this.r = alertDialogC;
        alertDialogC.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.zvo
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.i.db(dialogInterface);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyFacesAdapter.b
    public void j9(int i, View view) {
        int i2;
        if (i == 0) {
            startActivity(new Intent(this.j, (Class<?>) EditWatchFace2Activity.class));
            i2 = 1;
        } else if (this.A) {
            startActivity(new Intent(this.j, (Class<?>) UninstallByWearOsActivity.class));
            i2 = 2;
        } else {
            i2 = 0;
        }
        u1o.b(2, 1);
        HashMap map = new HashMap();
        map.put("moduleid", 2);
        map.put("position1", Integer.valueOf(i2));
        dxg.g(String.valueOf(2002), map);
    }

    public final List<qh1> jb(BaseWatchFaceBean baseWatchFaceBean, List<qh1> list, List<qh1> list2) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        if (baseWatchFaceBean == null && list != null && list.size() > 0) {
            baseWatchFaceBean = list.get(0).a();
        }
        arrayList.add(new wkp(baseWatchFaceBean));
        boolean z2 = (list2 == null || list2.size() <= 0 || ((Boolean) ur5.d(this.w).a(new Function1() { // from class: com.oplus.aiunit.vision.svo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).D8(es5.BaseDevice.a.b.c));
            }
        })).booleanValue()) ? false : true;
        int size = list == null ? 0 : list.size();
        GridLayoutManager gridLayoutManager = this.o;
        int spanCount = gridLayoutManager == null ? 3 : gridLayoutManager.getSpanCount();
        WatchFaceCenterCollapsePlan watchFaceCenterCollapsePlanA = fto.a(size, z2, spanCount, this.z);
        if (size > 0) {
            arrayList.add(new xkp(0, getString(R$string.watch_face_center_common_face), getString(R$string.watch_face_store_edit)));
            arrayList.addAll(list.subList(0, watchFaceCenterCollapsePlanA.visibleCommonCount));
        }
        WatchFaceMyFacesAdapter watchFaceMyFacesAdapter = this.q;
        if (watchFaceMyFacesAdapter != null) {
            if (!watchFaceCenterCollapsePlanA.showToggle && size > 0 && size <= spanCount) {
                z = true;
            }
            watchFaceMyFacesAdapter.V(z);
        }
        if (watchFaceCenterCollapsePlanA.showToggle) {
            arrayList.add(new ykp(watchFaceCenterCollapsePlanA.expanded));
        }
        if (watchFaceCenterCollapsePlanA.includeHistory) {
            arrayList.add(new xkp(1, getString(R$string.watch_face_title_collection), this.A ? getString(R$string.watch_face_uninstall) : ""));
            arrayList.addAll(list2);
        }
        this.t = new ArrayList(arrayList);
        Qa(arrayList);
        hnp.a("WatchFaceMyCenterFragment", "[getWfItemData] --> objects = " + arrayList);
        return arrayList;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a aVar = this.u;
        if (aVar != null) {
            aVar.k();
        }
        super.onDestroy();
        onp.l().r(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a aVar = this.u;
        if (aVar != null) {
            aVar.x();
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ra(Bundle bundle) {
        super.ra(bundle);
        onp.l().o(this);
        this.w = ((fwo) this.k).getDeviceMac();
    }

    @Override // com.oplus.aiunit.vision.aw4
    public void v7(rh1 rh1Var) {
        final int iB = rh1Var.b();
        final int iA = rh1Var.a();
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.cwo
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Za(iB, iA);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public View wa() {
        return View.inflate(this, R$layout.watch_face_fragment_watch_face_my_center, null);
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void z6(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.watch_face_center_tab_my));
        initToolbar(this.mToolbar, true);
        RecyclerTopLineView recyclerTopLineView = (RecyclerTopLineView) findViewById(R$id.v_top_line);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.rv_watch_face);
        this.p = recyclerView;
        recyclerTopLineView.b(this, recyclerView);
        this.p.setHasFixedSize(true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 3);
        this.o = gridLayoutManager;
        gridLayoutManager.setSpanSizeLookup(this.v);
        this.p.setLayoutManager(this.o);
        this.p.setItemAnimator(null);
        com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a aVar = new com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a(this, this);
        this.u = aVar;
        aVar.n();
        this.x = getIntent().getBooleanExtra("is_from_home_page", false);
        onp onpVarL = onp.l();
        List<BaseWatchFaceBean> listI = onpVarL.i();
        hnp.a("WatchFaceMyCenterFragment", "[getWfItemData] --> favorites = " + listI);
        if (listI == null) {
            finish();
            return;
        }
        Proto.DeviceInfo deviceInfoH = onpVarL.h();
        if (deviceInfoH == null) {
            hnp.g("WatchFaceMyCenterFragment", "[initNormalView] currentDeviceInfo=null");
            finish();
            return;
        }
        this.A = tkp.a(deviceInfoH.getDeviceMac()).V2(deviceInfoH.getFirmwareVersion());
        WatchFaceMyFacesAdapter watchFaceMyFacesAdapter = new WatchFaceMyFacesAdapter(this, this.s);
        this.q = watchFaceMyFacesAdapter;
        watchFaceMyFacesAdapter.setHasStableIds(true);
        this.p.setAdapter(this.q);
        this.q.setOnItemClickListener(this);
        vd8.c(this, this.o, this.q, this.p).b(new GirdItemDecoration.b() { // from class: com.oplus.aiunit.vision.vvo
            @Override // com.heytap.health.watch.watchface.business.main.util.GirdItemDecoration.b
            public final void a(Rect rect, int i, int i2) {
                this.a.Wa(rect, i, i2);
            }
        });
        Ra(true);
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.wvo
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Xa((NearUIConfig.Status) obj);
            }
        });
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.xvo
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ya((NearUIConfig.Status) obj);
            }
        });
    }
}
