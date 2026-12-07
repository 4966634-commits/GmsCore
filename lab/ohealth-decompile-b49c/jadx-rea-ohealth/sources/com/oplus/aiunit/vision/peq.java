package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.fragment.app.Fragment;

/* loaded from: classes3.dex */
public final class peq extends yeq {
    public final /* synthetic */ Intent i;
    public final /* synthetic */ Fragment j;
    public final /* synthetic */ int k;

    public peq(Intent intent, Fragment fragment, int i) {
        this.i = intent;
        this.j = fragment;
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
