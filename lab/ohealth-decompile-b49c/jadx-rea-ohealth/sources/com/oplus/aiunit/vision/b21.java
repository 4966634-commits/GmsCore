package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public class b21 extends gb1 {
    @Override // com.oplus.aiunit.vision.gb1
    public void a(Context context, cy5 cy5Var) {
    }

    @Override // com.oplus.aiunit.vision.gb1
    public void b(Context context, cy5 cy5Var) {
        u1.c().a("/band/BandWatchFaceOverViewActivity").withString("currentMac", cy5Var.c()).withInt("WatchFaceManagerContract.CONNECT_STATUS", cy5Var.b()).navigation(context);
    }

    @Override // com.oplus.aiunit.vision.gb1
    public void c(AppCompatActivity appCompatActivity, cy5 cy5Var) {
        b(appCompatActivity, cy5Var);
    }
}
