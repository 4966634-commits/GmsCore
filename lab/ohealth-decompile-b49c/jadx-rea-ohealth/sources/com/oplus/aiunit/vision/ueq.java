package com.oplus.aiunit.vision;

import android.content.Intent;

/* loaded from: classes3.dex */
public final class ueq extends yeq {
    public final /* synthetic */ Intent i;
    public final /* synthetic */ vta j;

    public ueq(Intent intent, vta vtaVar, int i) {
        this.i = intent;
        this.j = vtaVar;
    }

    @Override // com.oplus.aiunit.vision.yeq
    public final void a() {
        Intent intent = this.i;
        if (intent != null) {
            this.j.startActivityForResult(intent, 2);
        }
    }
}
