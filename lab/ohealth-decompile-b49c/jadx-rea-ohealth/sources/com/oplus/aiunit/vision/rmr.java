package com.oplus.aiunit.vision;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes3.dex */
public final class rmr extends ContentObserver {
    public final /* synthetic */ lmr a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rmr(lmr lmrVar, Handler handler) {
        super(null);
        this.a = lmrVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.a.set(true);
    }
}
