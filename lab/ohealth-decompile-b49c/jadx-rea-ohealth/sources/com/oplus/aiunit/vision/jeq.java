package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes3.dex */
public final class jeq extends yeq {
    public final /* synthetic */ Intent i;
    public final /* synthetic */ Activity j;
    public final /* synthetic */ int k;

    public jeq(Intent intent, Activity activity, int i) {
        this.i = intent;
        this.j = activity;
        this.k = i;
    }

    @Override // com.oplus.aiunit.vision.yeq
    public final void a() {
        Intent intent = this.i;
        if (intent != null) {
            this.j.startActivityForResult(intent, this.k);
        }
    }
}
