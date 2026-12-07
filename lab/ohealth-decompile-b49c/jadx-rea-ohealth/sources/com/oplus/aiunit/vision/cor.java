package com.oplus.aiunit.vision;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes3.dex */
public final class cor extends ContentObserver {
    public final /* synthetic */ vnr a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cor(vnr vnrVar, Handler handler) {
        super(null);
        this.a = vnrVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.e();
    }
}
