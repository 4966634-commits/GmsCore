package com.heytap.health.base.base;

import android.app.Service;
import android.content.Intent;

/* loaded from: classes8.dex */
public abstract class BaseService extends Service {
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        return 2;
    }
}
