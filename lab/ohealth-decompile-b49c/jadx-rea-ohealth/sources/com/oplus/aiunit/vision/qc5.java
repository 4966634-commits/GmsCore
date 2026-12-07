package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.yy3;

/* loaded from: classes9.dex */
public class qc5 implements zy3 {
    @Override // com.oplus.aiunit.vision.zy3
    @NonNull
    public yy3 a(@NonNull Context context, @NonNull yy3.a aVar) {
        boolean z = ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z ? new pc5(context, aVar) : new v2d();
    }
}
