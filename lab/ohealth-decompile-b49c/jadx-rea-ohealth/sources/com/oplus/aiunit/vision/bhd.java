package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public class bhd extends gb1 {
    @Override // com.oplus.aiunit.vision.gb1
    public void a(Context context, cy5 cy5Var) {
    }

    @Override // com.oplus.aiunit.vision.gb1
    public void b(Context context, cy5 cy5Var) {
        u1.c().a("/watch_face/main/WatchFaceOverViewActivity").withString("currentMac", cy5Var.c()).withString("WatchFaceManagerContract.OPERATE_BLE_MAC_ADDRESS", cy5Var.a()).navigation(context);
    }

    @Override // com.oplus.aiunit.vision.gb1
    public void c(AppCompatActivity appCompatActivity, cy5 cy5Var) {
        b(appCompatActivity, cy5Var);
    }
}
