package com.oplus.aiunit.vision;

import android.os.IBinder;
import com.heytap.sports.recommend.IRecommendAidl;
import com.oplus.health.apiprovider.ClientManager;

/* loaded from: classes7.dex */
public final /* synthetic */ class gn8 implements ClientManager.a {
    @Override // com.oplus.health.apiprovider.ClientManager.a
    public final Object a(IBinder iBinder) {
        return IRecommendAidl.Stub.asInterface(iBinder);
    }
}
