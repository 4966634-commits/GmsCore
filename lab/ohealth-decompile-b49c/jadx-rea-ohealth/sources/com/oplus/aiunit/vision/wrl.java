package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.common.base.Optional;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class wrl extends jrl {
    public List<StyleBean> u;
    public BaseWatchFaceBean v;
    public int w;
    public int x;
    public boolean y;

    public class a implements zde.f {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            WidgetsEditActivity.eb(this.a, wrl.this.v.getWfName(), wrl.this.v.getWfUnique());
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public static /* synthetic */ void S(Context context, Boolean bool) {
        if (context != null) {
            Activity activity = (Activity) context;
            activity.setResult(-1, new Intent());
            activity.finish();
        }
    }

    public static /* synthetic */ void W(List list, BaseWatchFaceBean baseWatchFaceBean, List list2, add addVar) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                StyleBean styleBean = new StyleBean(baseWatchFaceBean.getWfUnique(), baseWatchFaceBean.getWfCategory(), baseWatchFaceBean.getWfName(), baseWatchFaceBean.isCurrent());
                styleBean.g(str);
                list2.add(styleBean);
            }
        }
        addVar.onNext(list2);
        addVar.onComplete();
    }

    public static /* synthetic */ void X(StyleBean styleBean, List list, add addVar, Optional optional) {
        if (optional.isPresent()) {
            styleBean.f((Drawable) optional.get());
            list.add(styleBean);
            addVar.onNext(list);
            addVar.onComplete();
        }
    }

    public static /* synthetic */ void b0(krl krlVar, BaseWatchFaceBean baseWatchFaceBean, List list) {
        krlVar.n1(!baseWatchFaceBean.isCurrent(), baseWatchFaceBean.canEdit());
        krlVar.c0(list, 0);
    }

    private void o0(int i) {
        List<StyleBean> list = this.u;
        if (list != null) {
            StyleBean styleBean = list.get(this.w);
            krl krlVar = (krl) j();
            if (krlVar == null || styleBean == null) {
                return;
            }
            krlVar.n1((this.w == i && this.y) ? false : true, this.v.canEdit());
            l4a.u(krlVar.p0(), styleBean, onp.l().h());
        }
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void C(Bundle bundle) {
        if (onp.l().j(this.l) != null) {
            this.v = nto.b(this.v.getWfUnique());
        }
        this.x = this.v.getCurrentStyleIndex();
        this.y = this.v.isCurrent();
        n0(this.v);
    }

    @Override // com.oplus.aiunit.vision.jrl
    public void P() throws Resources.NotFoundException {
        if (this.v.canEdit() && this.v.isCurrent()) {
            m0();
        } else {
            e0();
        }
    }

    @Override // com.oplus.aiunit.vision.jrl
    public void Q() {
        List<BaseWatchFaceBean> listI = onp.l().i();
        if (listI == null || listI.size() == 0) {
            return;
        }
        this.x = -1;
        Iterator<BaseWatchFaceBean> it = listI.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseWatchFaceBean next = it.next();
            if (TextUtils.equals(next.getWfUnique(), this.v.getWfUnique())) {
                this.x = next.getCurrentStyleIndex();
                this.y = next.isCurrent();
                this.w = this.x;
                hnp.a("WatchFaceStyleChangePresenter", " [updateSelectedPosition] mSelectedPosition " + this.x);
                o0(this.x);
                break;
            }
        }
        int i = this.x;
        if (i == -1) {
            this.w = 0;
            o0(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.jrl
    public void R(final BaseWatchFaceBean baseWatchFaceBean) {
        if (baseWatchFaceBean == null) {
            hnp.g("WatchFaceStyleChangePresenter", "updateWearOsWfPreview bean = null.");
            return;
        }
        this.v = baseWatchFaceBean;
        StyleBean styleBean = new StyleBean(baseWatchFaceBean.getWfUnique(), baseWatchFaceBean.getWfCategory(), baseWatchFaceBean.getWfName(), baseWatchFaceBean.isCurrent());
        styleBean.g(baseWatchFaceBean.getCurrentPreviewUrl());
        final ArrayList arrayList = new ArrayList();
        arrayList.add(styleBean);
        final krl krlVar = (krl) j();
        if (krlVar != 0) {
            ((AppCompatActivity) krlVar).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.mrl
                @Override // java.lang.Runnable
                public final void run() {
                    wrl.b0(krlVar, baseWatchFaceBean, arrayList);
                }
            });
        }
    }

    public final void e0() throws Resources.NotFoundException {
        pkp pkpVarA = tkp.a(this.l.getDeviceMac());
        if (!pkpVarA.isConnected()) {
            hnp.g("WatchFaceStyleChangePresenter", "setCurrentWfEvent is not Connected");
            iin.e(jf8.a().getString(pkpVarA.b2()));
            return;
        }
        HashMap map = new HashMap();
        map.put("dial_name", this.v.getWfName());
        map.put("moduleid", Integer.valueOf(this.v.isUniversal() ? 2 : 3));
        dxg.g(String.valueOf(2002), map);
        u51 u51VarJ = onp.l().j(this.l);
        if (u51VarJ == null || !(u51VarJ.j() instanceof y4p)) {
            ((wdd) iop.w(this.v.getWfUnique(), this.w).m(jfh.c()).P0(kfh.a((AppCompatActivity) i()))).d(new a04() { // from class: com.oplus.aiunit.vision.lrl
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.g0((Boolean) obj);
                }
            });
            return;
        }
        if (this.v.isLowPower()) {
            f0(u51VarJ);
            return;
        }
        hnp.g("WatchFaceStyleChangePresenter", "watch face is high power,bean" + this.v);
        p0(u51VarJ);
    }

    public final void f0(final u51 u51Var) {
        final Context contextI = i();
        if (contextI == null) {
            return;
        }
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.nrl
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.h0(u51Var, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b((AppCompatActivity) contextI))).d(new a04() { // from class: com.oplus.aiunit.vision.orl
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                wrl.S(contextI, (Boolean) obj);
            }
        });
    }

    public final /* synthetic */ void g0(Boolean bool) throws Throwable {
        l0();
    }

    public final /* synthetic */ void h0(u51 u51Var, add addVar) throws Throwable {
        y4p y4pVar = (y4p) u51Var.j();
        if (this.v.getCompanionWatchFace() instanceof FavoriteWatchFace) {
            y4pVar.l((FavoriteWatchFace) this.v.getCompanionWatchFace());
        } else {
            y4pVar.a(this.v.getCompanionWatchFace());
        }
        addVar.onNext(Boolean.TRUE);
        addVar.onComplete();
    }

    public final /* synthetic */ void i0(BaseWatchFaceBean baseWatchFaceBean, final List list, final add addVar) throws Throwable {
        final StyleBean styleBean = new StyleBean(baseWatchFaceBean.getWfUnique(), baseWatchFaceBean.getWfCategory(), baseWatchFaceBean.getWfName(), baseWatchFaceBean.isCurrent());
        baseWatchFaceBean.getCompanionWatchFace().getRecyclablePreview().get().toLiveData().observe((LifecycleOwner) i(), new Observer() { // from class: com.oplus.aiunit.vision.vrl
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                wrl.X(styleBean, list, addVar, (Optional) obj);
            }
        });
    }

    public final /* synthetic */ void j0(BaseWatchFaceBean baseWatchFaceBean, List list) throws Throwable {
        this.u = list;
        this.w = this.x;
        if (j() != 0) {
            ((krl) j()).n1(!this.y, baseWatchFaceBean.canEdit());
            ((krl) j()).c0(list, this.x);
        }
    }

    @Override // com.oplus.aiunit.vision.wg1, com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        super.k(intent);
        this.v = (BaseWatchFaceBean) oea.f(intent, "bundle_style_change");
        hnp.a("WatchFaceStyleChangePresenter", "[initArguments]  mWatchFaceBean " + this.v);
    }

    public final /* synthetic */ void k0(u51 u51Var, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        f0(u51Var);
    }

    public final void l0() {
        god.b(this.v.getWfUnique(), this.w);
        h7l.a(-1, 4);
        cxe.e().h();
        Context contextI = i();
        if (contextI != null) {
            Activity activity = (Activity) contextI;
            activity.setResult(-1, new Intent());
            activity.finish();
        }
    }

    public final void m0() {
        Context contextI = i();
        if (contextI == null) {
            return;
        }
        FavoriteWatchFace favoriteWatchFace = (FavoriteWatchFace) this.v.getCompanionWatchFace();
        if (favoriteWatchFace == null) {
            hnp.g("WatchFaceStyleChangePresenter", "onCustomEdit favoriteWatchFace = null");
            return;
        }
        if (!favoriteWatchFace.getSupportsBuiltInEditor()) {
            if (favoriteWatchFace.getThirdPartyWatchFaceConfigModel().isSupportedByWatchFace()) {
                if (favoriteWatchFace.getThirdPartyWatchFaceConfigModel().isInstalledOnPhone()) {
                    favoriteWatchFace.getThirdPartyWatchFaceConfigModel().startConfigActivity();
                    return;
                } else {
                    favoriteWatchFace.getThirdPartyWatchFaceConfigModel().openAppStore();
                    return;
                }
            }
            return;
        }
        pkp pkpVarA = tkp.a(this.l.getDeviceMac());
        if (!pkpVarA.isConnected()) {
            hnp.g("WatchFaceStyleChangePresenter", "wf edit failed,and is not Connected");
            iin.e(jf8.a().getString(pkpVarA.b2()));
        } else if (pkpVarA.V0(this.l.getFirmwareVersion(), this.v.getWfUnique())) {
            new zde.d((AppCompatActivity) contextI, 6).o(rj8.a).n(new a(contextI)).t();
        } else {
            WidgetsEditActivity.eb(contextI, this.v.getWfName(), this.v.getWfUnique());
        }
    }

    @SuppressLint({"CheckResult"})
    public final void n0(final BaseWatchFaceBean baseWatchFaceBean) {
        if (i() == null) {
            hnp.g("WatchFaceStyleChangePresenter", "parseStyle context = null and return.");
            return;
        }
        final List<String> previewUrls = baseWatchFaceBean.getPreviewUrls();
        final ArrayList arrayList = new ArrayList();
        (baseWatchFaceBean.getCompanionWatchFace() != null ? ocd.q(new odd() { // from class: com.oplus.aiunit.vision.prl
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.i0(baseWatchFaceBean, arrayList, addVar);
            }
        }).D0(oc0.b()).h0(oc0.b()) : ocd.q(new odd() { // from class: com.oplus.aiunit.vision.qrl
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                wrl.W(previewUrls, baseWatchFaceBean, arrayList, addVar);
            }
        }).D0(oc0.b()).h0(oc0.b())).b(new a04() { // from class: com.oplus.aiunit.vision.rrl
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.j0(baseWatchFaceBean, (List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.srl
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.b("WatchFaceStyleChangePresenter", "[parseStyle] --> " + ((Throwable) obj).getMessage());
            }
        });
    }

    public final void p0(final u51 u51Var) throws Resources.NotFoundException {
        Context contextI = i();
        if (contextI == null) {
            return;
        }
        String strS1 = tkp.a(this.l.getDeviceMac()).s1();
        if (TextUtils.isEmpty(strS1)) {
            return;
        }
        new COUIAlertDialogBuilder(contextI).setTitle(contextI.getString(com.heytap.health.watch.watchface.R$string.watch_face_high_power_title)).setMessage(strS1).setPositiveButton(contextI.getString(com.heytap.health.watch.watchface.R$string.watch_face_again_apply), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.trl
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.k0(u51Var, dialogInterface, i);
            }
        }).setNegativeButton(contextI.getString(com.heytap.health.watch.watchface.R$string.watch_face_not_apply), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.url
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }
}
