package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watch.watchface.business.flexible.util.FlexibleLaunchGuider;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumHomeActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.edit.OutfitEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.business.PaintEditActivity;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watchface.business.creation.category.template.util.TemplateLaunchGuider;
import com.oplus.aiunit.vision.zde;

/* loaded from: classes2.dex */
public class vwn extends gb1 {
    public final String a = "TwoGenJumpPageImpl";

    public class a implements zde.f {
        public final /* synthetic */ String a;
        public final /* synthetic */ u51 b;
        public final /* synthetic */ BaseWatchFaceBean c;
        public final /* synthetic */ AppCompatActivity d;

        public a(String str, u51 u51Var, BaseWatchFaceBean baseWatchFaceBean, AppCompatActivity appCompatActivity) {
            this.a = str;
            this.b = u51Var;
            this.c = baseWatchFaceBean;
            this.d = appCompatActivity;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            if (tkp.a(this.a).l2(this.b.h().getFirmwareVersion())) {
                u1.c().a("/watch_face/main/StyleChangeActivity").withString("currentMac", this.a).withString("WatchFaceManagerContract.OPERATE_BLE_MAC_ADDRESS", this.a).withParcelable("bundle_style_change", this.c).addFlags(268435456).navigation();
            } else {
                AlbumHomeActivity.Kb(this.d);
            }
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class b implements zde.f {
        public final /* synthetic */ AppCompatActivity a;
        public final /* synthetic */ u51 b;
        public final /* synthetic */ BaseWatchFaceBean c;

        public b(AppCompatActivity appCompatActivity, u51 u51Var, BaseWatchFaceBean baseWatchFaceBean) {
            this.a = appCompatActivity;
            this.b = u51Var;
            this.c = baseWatchFaceBean;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            FlexibleLaunchGuider.a.y(this.a, this.b.h(), this.c.getWfPkgName(), this.c.getWfUnique());
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    @Override // com.oplus.aiunit.vision.gb1
    public void a(Context context, cy5 cy5Var) {
        u1.c().a("/watch_face/main/WatchFaceHomeActivity").withString("currentMac", cy5Var.c()).withString("WatchFaceManagerContract.OPERATE_BLE_MAC_ADDRESS", cy5Var.a()).navigation(context);
    }

    @Override // com.oplus.aiunit.vision.gb1
    public void b(Context context, cy5 cy5Var) {
        if (context == null) {
            hnp.g("TwoGenJumpPageImpl", "[toWfDetailPage]--> context==null");
            return;
        }
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(cy5Var.c());
        if (boundDeviceInfoByMac == null) {
            hnp.g("TwoGenJumpPageImpl", "[toWfDetailPage]--> boundDeviceInfoByMac == null");
        } else if (UserDeviceInfo.isConnected(boundDeviceInfoByMac.getConnectionState())) {
            u1.c().a("/watch_face/main/WatchFaceMyCenterActivity").withString("currentMac", cy5Var.c()).navigation(context);
        } else {
            iin.e(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_store_no_connect_tips));
        }
    }

    @Override // com.oplus.aiunit.vision.gb1
    public void c(AppCompatActivity appCompatActivity, cy5 cy5Var) {
        u51 u51VarG = onp.l().g();
        if (u51VarG == null) {
            hnp.g("TwoGenJumpPageImpl", "[toWfDetailPage]--> currentDataManager is null");
            return;
        }
        ConfigHolder configHolderE = u51VarG.e();
        if (configHolderE == null) {
            hnp.g("TwoGenJumpPageImpl", "[toWfDetailPage]--> configHolder is null");
            return;
        }
        BaseWatchFaceBean baseWatchFaceBeanC = nto.c(u51VarG.k(), cy5Var.d());
        if (baseWatchFaceBeanC == null) {
            hnp.g("TwoGenJumpPageImpl", "[toWfDetailPage]--> bean is null");
            return;
        }
        if (TextUtils.equals(configHolderE.getAlbumWfUnique(), cy5Var.d())) {
            new zde.d(appCompatActivity, 6).o(rj8.a).n(new a(u51VarG.i(), u51VarG, baseWatchFaceBeanC, appCompatActivity)).t();
            return;
        }
        if (TextUtils.equals(configHolderE.getOutfitWfUnique(), baseWatchFaceBeanC.getWfUnique())) {
            OutfitEditActivity.Ab(appCompatActivity, false, cy5Var.c(), u51VarG.h().toByteArray());
            return;
        }
        if (TextUtils.equals(configHolderE.getHandPaintWfUnique(), baseWatchFaceBeanC.getWfUnique())) {
            Intent intent = new Intent(appCompatActivity, (Class<?>) PaintEditActivity.class);
            intent.putExtra("currentMac", cy5Var.c());
            intent.putExtra("tag_type", 2);
            intent.putExtra("tag_add_new", false);
            appCompatActivity.startActivity(intent);
            return;
        }
        if (TextUtils.equals(configHolderE.getVideoWfUnique(), baseWatchFaceBeanC.getWfUnique())) {
            u1.c().a("/watch_face/main/VideoCustomActivity").withString("currentMac", cy5Var.c()).withByteArray("bundle_device_info", u51VarG.h().toByteArray()).navigation();
            return;
        }
        sz3 sz3Var = sz3.a;
        if (sz3Var.p(baseWatchFaceBeanC.getWfPkgName())) {
            new zde.d(appCompatActivity, 6).o(rj8.a).n(new b(appCompatActivity, u51VarG, baseWatchFaceBeanC)).t();
        } else if (sz3Var.s(baseWatchFaceBeanC.getWfPkgName())) {
            TemplateLaunchGuider.a.h(appCompatActivity, u51VarG.h(), baseWatchFaceBeanC.getWfPkgName());
        } else {
            u1.c().a("/watch_face/main/StyleChangeActivity").withString("currentMac", cy5Var.c()).withString("WatchFaceManagerContract.OPERATE_BLE_MAC_ADDRESS", cy5Var.a()).withParcelable("bundle_style_change", baseWatchFaceBeanC).addFlags(268435456).navigation();
        }
    }
}
