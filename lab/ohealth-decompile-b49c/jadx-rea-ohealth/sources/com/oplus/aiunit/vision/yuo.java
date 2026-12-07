package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.heytap.health.watch.watchface.business.flexible.util.FlexibleLaunchGuider;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyCenterActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.WatchFaceHomeDownloadDialog;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page.WatchFaceStoreActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page.WatchFaceStoreHomeActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.theme.watch.domain.dto.response.BulletinDto;
import com.oplus.aiunit.vision.zde;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class yuo extends kuo {
    public String k;
    public String l = "";
    public int m = 0;
    public BulletinDto n;

    public class a implements zde.f {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            w85.h(yuo.this.i(), this.a);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class b implements zde.f {
        public final /* synthetic */ Context a;
        public final /* synthetic */ u51 b;

        public b(Context context, u51 u51Var) {
            this.a = context;
            this.b = u51Var;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            FlexibleLaunchGuider.a.A(this.a, 9, this.b.h());
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class c implements zde.f {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            w85.h(yuo.this.i(), this.a);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class d implements zde.f {
        public final /* synthetic */ String a;
        public final /* synthetic */ BaseWatchFaceBean b;

        public d(String str, BaseWatchFaceBean baseWatchFaceBean) {
            this.a = str;
            this.b = baseWatchFaceBean;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            u1.c().a("/watch_face/main/StyleChangeActivity").withString("currentMac", this.a).withString("WatchFaceManagerContract.OPERATE_BLE_MAC_ADDRESS", this.a).withParcelable("bundle_style_change", this.b).addFlags(268435456).navigation();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public static /* synthetic */ void q(int i, String str, Context context, u51 u51Var, BulletinDto bulletinDto) {
        String themeWatchH5Url = bulletinDto.getThemeWatchH5Url();
        hnp.a("WatchFaceHomePresenter", "[launchNewH5Page] actionType " + i + " actionParam " + str + " storeUrl " + themeWatchH5Url);
        w85.b(context, u51Var, themeWatchH5Url, i, str);
    }

    public final String A(String str) {
        ConfigHolder configHolderE;
        configHolderE = onp.l().g().e();
        str.getClass();
        switch (str) {
            case "healthap://app/path=403":
                return configHolderE.getAlbumWfUnique();
            case "healthap://app/path=404":
                return configHolderE.getOutfitWfUnique();
            case "healthap://app/path=406":
                return configHolderE.getHandPaintWfUnique();
            default:
                return null;
        }
    }

    public final /* synthetic */ void B(BulletinDto bulletinDto) throws Throwable {
        String themeWatchH5Url = bulletinDto.getThemeWatchH5Url();
        Context contextI = i();
        u51 u51VarG = onp.l().g();
        if (contextI == null || TextUtils.isEmpty(themeWatchH5Url) || u51VarG == null) {
            return;
        }
        hnp.a("WatchFaceHomePresenter", "[onFootClick] storeUrl " + themeWatchH5Url);
        Intent intent = new Intent(contextI, (Class<?>) WatchFaceStoreHomeActivity.class);
        intent.putExtra("store_url", themeWatchH5Url);
        intent.putExtra("bundle_device_info", u51VarG.h().toByteArray());
        contextI.startActivity(intent);
    }

    public final /* synthetic */ void C(a04 a04Var, BulletinDto bulletinDto) throws Throwable {
        if (a04Var != null) {
            this.n = bulletinDto;
            a04Var.accept(bulletinDto);
        }
    }

    public final void D(final Context context, final u51 u51Var, final String str, final int i) {
        J(new a04() { // from class: com.oplus.aiunit.vision.tuo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                yuo.q(i, str, context, u51Var, (BulletinDto) obj);
            }
        });
    }

    public void E(int i, String str) {
        hnp.a("WatchFaceHomePresenter", "[onActionClick] --> actionType " + i + ",actionParam " + str);
        Context contextI = i();
        if (contextI != null) {
            u51 u51VarK = onp.l().k(this.k);
            if (u51VarK == null) {
                hnp.g("WatchFaceHomePresenter", "[onOnlineWfClick] --> dataManager=null. ");
            } else {
                D(contextI, u51VarK, str, i);
            }
        }
    }

    public void F(String str) {
        BaseWatchFaceBean next;
        hnp.a("WatchFaceHomePresenter", "onCreationWfClick " + str);
        pkp pkpVarA = tkp.a(lo4.managerApi.getCurrentConnectId());
        if (!pkpVarA.isConnected()) {
            hnp.g("WatchFaceHomePresenter", "onCreationWfClick is not Connected");
            iin.e(jf8.a().getString(pkpVarA.b2()));
            return;
        }
        Context contextI = i();
        if (contextI != null) {
            u51 u51VarG = onp.l().g();
            if (u51VarG.f().a().e(A(str))) {
                hnp.g("WatchFaceHomePresenter", "[onCreationWfClick] --> device has no space，and need remove watch face. ");
                clp.d(contextI);
                return;
            }
            if (!TextUtils.equals(str, "healthap://app/path=403")) {
                if (TextUtils.equals(str, "healthap://app/path=406")) {
                    try {
                        w85.h(i(), str);
                        return;
                    } catch (Throwable th) {
                        iin.e(contextI.getString(com.heytap.health.watch.watchface.R$string.watch_face_paint_creation_error_tip));
                        hnp.b("WatchFaceHomePresenter", th.getMessage());
                        return;
                    }
                }
                if (TextUtils.equals(str, "healthap://app/path=415")) {
                    new zde.d((AppCompatActivity) contextI, 6).o(rj8.a).n(new b(contextI, u51VarG)).t();
                    return;
                } else if (TextUtils.equals(str, "healthap://app/path=417")) {
                    new zde.d((AppCompatActivity) contextI, 6).o(rj8.a).n(new c(str)).t();
                    return;
                } else {
                    w85.h(i(), str);
                    return;
                }
            }
            String strI = u51VarG.i();
            if (!tkp.a(strI).l2(u51VarG.h().getFirmwareVersion())) {
                new zde.d((AppCompatActivity) contextI, 6).o(rj8.a).n(new a(str)).t();
                return;
            }
            boolean zBooleanValue = ((Boolean) ur5.d(strI).a(new Function1() { // from class: com.oplus.aiunit.vision.uuo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(((uv5) obj).p8());
                }
            })).booleanValue();
            Iterator<BaseWatchFaceBean> it = u51VarG.k().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if ((zBooleanValue && TextUtils.equals(next.getWfUnique(), "a2bba1a3480548f023cf806dfd39c49b")) || TextUtils.equals(next.getWfUnique(), "1078a089f16ea3529ab277c30a47ccf7")) {
                    break;
                }
            }
            if (next != null) {
                L(contextI, next, strI);
            } else {
                hnp.g("WatchFaceHomePresenter", "onCreationWfClick error not find album watchface.");
            }
        }
    }

    public void G() {
        if (!tkp.a(lo4.managerApi.getCurrentConnectId()).l()) {
            J(new a04() { // from class: com.oplus.aiunit.vision.vuo
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.B((BulletinDto) obj);
                }
            });
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/category/WATCH_FACE"));
        Context contextI = i();
        if (contextI != null) {
            contextI.startActivity(intent);
        }
    }

    public void H(Intent intent) {
        y(intent);
    }

    public void I(WatchFaceHomeCard.Item item) {
        Context contextI = i();
        if (contextI != null) {
            String pkgName = item.getPkgName();
            u51 u51VarG = onp.l().g();
            if (!tkp.a(lo4.managerApi.getCurrentConnectId()).t2()) {
                Intent intent = new Intent(contextI, (Class<?>) WatchFaceStoreActivity.class);
                intent.putExtra("store_url", item.getJumpUrl());
                intent.putExtra("bundle_device_info", u51VarG.h().toByteArray());
                contextI.startActivity(intent);
                return;
            }
            if (!u51VarG.f().a().e(pkgName)) {
                new WatchFaceHomeDownloadDialog(contextI, item).show();
            } else {
                hnp.g("WatchFaceHomePresenter", "[downloadAndInstall] --> device has no space，and need remove watch face. ");
                clp.d(contextI);
            }
        }
    }

    public void J(final a04<BulletinDto> a04Var) {
        BulletinDto bulletinDto = this.n;
        if (bulletinDto == null) {
            ocd<BulletinDto> ocdVarF = onp.l().g().g().f();
            if (ocdVarF == null) {
                hnp.a("WatchFaceHomePresenter", "[requestStoreConfig] configInfo = null and not support.");
                return;
            } else {
                ((wdd) ocdVarF.P0(kfh.a((AppCompatActivity) i()))).b(new a04() { // from class: com.oplus.aiunit.vision.wuo
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) throws Throwable {
                        this.i.C(a04Var, (BulletinDto) obj);
                    }
                }, new a04() { // from class: com.oplus.aiunit.vision.xuo
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) {
                        hnp.g("WatchFaceHomePresenter", "[requestStoreUrl] getConfigInfo " + ((Throwable) obj).getMessage());
                    }
                });
                return;
            }
        }
        if (a04Var != null) {
            try {
                a04Var.accept(bulletinDto);
            } catch (Throwable th) {
                hnp.g("WatchFaceHomePresenter", "[requestStoreUrl] getConfigInfo " + th.getMessage());
            }
        }
    }

    public void K(boolean z) {
        ip4 ip4Var = lo4.managerApi;
        hnp.a("WatchFaceHomePresenter", "[syncWatchFaceData] current connect device mac is " + ip4Var.getCurrentConnectId());
        if (this.k != null && ip4Var.isStubModule()) {
            hnp.b("WatchFaceHomePresenter", "[syncWatchFaceData] --> current operate watch  is in stub module");
            j().c();
            return;
        }
        String str = this.k;
        if (str != null && !tkp.a(str).isConnected()) {
            h7l.a(2, 2);
            hnp.b("WatchFaceHomePresenter", "[syncWatchFaceData] --> current operate watch  is not connected");
            j().W();
            return;
        }
        if (!wrc.f(jf8.a()) && !tkp.a(ip4Var.getCurrentConnectId()).t2()) {
            hnp.g("WatchFaceHomePresenter", "[syncWatchFaceData] --> loadResources failed, network not enable");
            j().e0();
            return;
        }
        h7l.a(6, 2);
        if (z) {
            j().E3();
            k8m.f().e();
        }
        hnp.d("WatchFaceHomePresenter", "[syncWatchFaceData] --> start sync isForceUpdate " + z);
        rvo.c(2, null);
        k8m.f().l(this.l);
    }

    public final void L(Context context, BaseWatchFaceBean baseWatchFaceBean, String str) {
        new zde.d((AppCompatActivity) context, 6).o(rj8.a).n(new d(str, baseWatchFaceBean)).t();
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        this.m = intent.getIntExtra("skip_page_type", 0);
        this.k = intent.getStringExtra("currentMac");
        this.l = fvo.a();
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        hnp.a("WatchFaceHomePresenter", "[initData] mCardMacAddress =" + this.k + ", mConnectedMacAddress = " + this.l);
        K(x(this.k));
    }

    public boolean x(String str) {
        u51 u51VarK = onp.l().k(str);
        return (u51VarK == null || TextUtils.equals(u51VarK.l(), bra.e())) ? false : true;
    }

    public void y(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("is_skip_my_watch_face_page", false);
        hnp.a("WatchFaceHomePresenter", "[onNewIntent] isSkipMyWatchFacePage " + booleanExtra);
        Context contextI = i();
        if (!booleanExtra || contextI == null) {
            return;
        }
        WatchFaceMyCenterActivity.ib(contextI, this.k);
    }

    public String z() {
        return this.k;
    }
}
