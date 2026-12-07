package com.heytap.health.devicemanagerimpl.manager;

import android.app.Activity;
import com.heytap.health.devicemanager.manager.IDMMainProcessManager;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.wjd;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/manager/DMMainProcessManager;", "Lcom/heytap/health/devicemanager/manager/IDMMainProcessManager$Stub;", "<init>", "()V", "TAG", "", "checkIsOobeing", "", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DMMainProcessManager extends IDMMainProcessManager.Stub {

    @NotNull
    public static final DMMainProcessManager INSTANCE = new DMMainProcessManager();

    @NotNull
    private static final String TAG = "DMMainProcessManager";

    private DMMainProcessManager() {
    }

    @Override // com.heytap.health.devicemanager.manager.IDMMainProcessManager
    public boolean checkIsOobeing() {
        Activity activityL = bt.j().l();
        if (activityL == null) {
            gp4.d(TAG, "checkIsOobeing top ac is null");
            return false;
        }
        boolean z = activityL instanceof wjd;
        gp4.d(TAG, "checkIsOobeing " + z + " " + activityL.getClass().getSimpleName());
        return z;
    }
}
