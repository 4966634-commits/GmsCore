package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.databaseengineservice.db.AppDatabase;

/* loaded from: classes8.dex */
public abstract class tck implements vw9 {
    public Context a;
    public AppDatabase b;

    public tck() {
        Context contextC = q42.common.c();
        this.a = contextC;
        this.b = AppDatabase.M(contextC);
    }
}
