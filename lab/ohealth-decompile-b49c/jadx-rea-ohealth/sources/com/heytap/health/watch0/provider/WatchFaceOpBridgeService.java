package com.heytap.health.watch0.provider;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.watch0.provider.WatchFaceOpBridgeService;
import com.heytap.health.watchface.WatchFaceApi;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bgd;
import com.oplus.aiunit.vision.fxe;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.u1;

@Route(path = "/watch_face_oneplus/getCurrentPreview")
/* loaded from: classes2.dex */
public class WatchFaceOpBridgeService implements WatchFaceApi {
    public static /* synthetic */ void R(String str, add addVar) {
        fxe.c().d(str);
        addVar.onComplete();
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void C2(AppCompatActivity appCompatActivity, String str, String str2, int i, int i2, String str3) {
        hnp.a("WatchFaceOpBridgeService", "[skipWfPage] --> macAddress=" + i2 + " pageType ");
        if (i2 == 0 || i2 == 2) {
            u1.c().a("/watch_face_oplus/main/WatchFaceOverViewActivity").withString("currentMac", str).withString("WatchFaceManagerContract.OPERATE_BLE_MAC_ADDRESS", str2).navigation(appCompatActivity);
        }
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void E(String str, String str2) {
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void V(String str, bgd bgdVar) {
        fxe.c().g(str, bgdVar);
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void e(String str) {
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        hnp.a("WatchFaceOpBridgeService", "[init] --> WatchFaceOpBridgeService init()");
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void l3(AppCompatActivity appCompatActivity, String str, String str2) {
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void onDeviceConnected(String str) {
        hnp.a("WatchFaceOpBridgeService", "[onDeviceConnected] --> macAddress=" + str);
    }

    @Override // com.heytap.health.watchface.WatchFaceApi
    public void t3(final String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            hnp.g("WatchFaceOpBridgeService", "[getCurrentPreview] --> macAddress==null");
            return;
        }
        hnp.a("WatchFaceOpBridgeService", "[requestLatestPreview] --> macAddress=" + str + " isForceSyncDevice " + z);
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.gxo
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                WatchFaceOpBridgeService.R(str, addVar);
            }
        }).D0(pz8.a()).h0(pz8.a()).c();
    }
}
