package androidx.health.platform.client.impl.sdkservice;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.lbn;
import java.util.concurrent.Executors;

/* loaded from: classes5.dex */
public final class HealthDataSdkService extends Service {

    @VisibleForTesting
    static final String BIND_ACTION = "androidx.health.platform.client.ACTION_BIND_SDK_SERVICE";
    private static final String TAG = "HealthDataSdkService";

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@NonNull Intent intent) {
        String action = intent.getAction();
        if (BIND_ACTION.equals(action)) {
            return new HealthDataSdkServiceStubImpl(getApplicationContext(), Executors.newSingleThreadExecutor(new lbn().f("HealthData-HealthDataSdkService-%d").b()));
        }
        Log.i(TAG, String.format("Bind request with an invalid action [%s]", action));
        return null;
    }
}
