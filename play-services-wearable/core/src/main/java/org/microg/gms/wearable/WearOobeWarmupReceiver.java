package org.microg.gms.wearable;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import org.microg.gms.wearable.diag.WearDiagnostics;
import org.microg.gms.wearable.diag.WearableServiceInitStatus;

/**
 * Pre-warms {@link WearableService} after APK update / boot so the first OOBE bond is not the
 * first cold {@link WearableImpl} init while OHealth cycles {@code WearProxyService}.
 */
public final class WearOobeWarmupReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) return;
        String action = intent.getAction();
        if (!Intent.ACTION_MY_PACKAGE_REPLACED.equals(action)
                && !Intent.ACTION_BOOT_COMPLETED.equals(action)) {
            return;
        }
        Context app = context.getApplicationContext();
        WearableServiceInitStatus.ensureInitialized(app);
        WearDiagnostics.ensureInitialized(app);
        OobeCompanionPairingCoordinator.get().notePackageWarmup(action);
        try {
            Intent svc = new Intent(app, WearableService.class);
            svc.setPackage(app.getPackageName());
            app.startService(svc);
            WearDiagnostics.info("oobe_warmup_receiver started WearableService action=" + action);
        } catch (Exception e) {
            WearDiagnostics.info("oobe_warmup_receiver_failed action=" + action
                    + " err=" + e.getMessage());
        }
    }
}