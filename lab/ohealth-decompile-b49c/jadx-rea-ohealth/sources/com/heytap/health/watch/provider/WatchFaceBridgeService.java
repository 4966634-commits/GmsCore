package com.heytap.health.watch.provider;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.R$string;
import com.heytap.health.watch.watchface.business.flexible.FlexibleRouterInterceptor;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watchface.WatchFaceApi;
import com.heytap.health.watchface.business.creation.category.template.util.TemplateLaunchGuider;
import com.oplus.aiunit.vision.bgd;
import com.oplus.aiunit.vision.by5;
import com.oplus.aiunit.vision.cxe;
import com.oplus.aiunit.vision.cy5;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.dse;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.k8m;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.p6b;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.zrd;

@Route(path = "/watch_face/getCurrentPreview")
/* loaded from: classes2.dex */
public class WatchFaceBridgeService implements WatchFaceApi {
    @Override // com.heytap.health.watchface.WatchFaceApi
    public void C2(AppCompatActivity appCompatActivity, String str, String str2, int i, int i2, String str3) {
        new by5(new cy5(str, str2, i, str3)).h(appCompatActivity, i2);
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void E(String str, String str2) {
        hnp.d("WatchFacePreviewService", "[unbound] --> model " + str);
        J2(str2);
    }

    public final void J2(String str) {
        hnp.d("WatchFacePreviewService", "[clearDeviceCache] --> device mac " + d7b.a(str));
        ufl.b(p6b.a(str));
        CreationDatabase.g().f().delete(str);
        FlexibleRouterInterceptor.R();
        onp.l().q(str);
        cxe.e().b(str);
        zrd.p().j(str);
        dse.a(str);
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void V(String str, bgd bgdVar) {
        cxe.e().k(str, bgdVar);
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void e(String str) {
        cxe.e().b(str);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        f2b.c("WatchFacePreviewService", "[init] --> WatchFacePreviewService init()");
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void l3(AppCompatActivity appCompatActivity, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            hnp.g("WatchFacePreviewService", "[skipTemplateEdit] packageName is empty");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = lo4.managerApi.getCurrentConnectId();
        }
        if (TextUtils.isEmpty(str)) {
            if (appCompatActivity != null) {
                iin.e(appCompatActivity.getString(R$string.lib_base_disconnect_error));
            }
            hnp.g("WatchFacePreviewService", "[skipTemplateEdit] device is not connected");
            return;
        }
        u51 u51VarK = onp.l().k(str);
        if (u51VarK != null) {
            TemplateLaunchGuider.a.h(appCompatActivity, u51VarK.h(), str2);
            return;
        }
        hnp.g("WatchFacePreviewService", "[skipTemplateEdit] dataManager is null mac=" + d7b.a(str));
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void onDeviceConnected(String str) {
        hnp.a("WatchFacePreviewService", "[onDeviceConnected] --> macAddress=" + str);
        k8m.f().m(str);
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void t3(final String str, final boolean z) {
        if (TextUtils.isEmpty(str)) {
            hnp.g("WatchFacePreviewService", "[getCurrentPreview] --> macAddress==null");
            return;
        }
        hnp.a("WatchFacePreviewService", "[getCurrentPreview] --> macAddress=" + str);
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.dto
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                cxe.e().i(str, z);
            }
        }).D0(mqh.d()).h0(mqh.d()).c();
    }
}
