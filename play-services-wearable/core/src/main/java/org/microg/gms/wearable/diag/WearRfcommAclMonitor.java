/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

import org.microg.gms.wearable.bluetooth.WearRfcommReconnectPrefs;
import org.microg.gms.wearable.bluetooth.WearableBtUuid;

/** Logs ACL connect/disconnect during Wear RFCOMM experiments (debug). */
public final class WearRfcommAclMonitor {
    private static volatile boolean registered;

    private WearRfcommAclMonitor() {}

    public static void ensureRegistered(Context context) {
        if (context == null) return;
        if (registered) return;
        synchronized (WearRfcommAclMonitor.class) {
            if (registered) return;
            Context app = context.getApplicationContext();
            IntentFilter filter = new IntentFilter();
            filter.addAction(BluetoothDevice.ACTION_ACL_DISCONNECTED);
            filter.addAction(BluetoothDevice.ACTION_ACL_CONNECTED);
            app.registerReceiver(new BroadcastReceiver() {
                @Override
                public void onReceive(Context ctx, Intent intent) {
                    if (intent == null) return;
                    BluetoothDevice device = intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE);
                    if (device == null) return;
                    String address = device.getAddress();
                    String action = intent.getAction();
                    int bond = device.getBondState();
                    long since = WearRfcommTiming.msSinceOutboundConnect(address);
                    WearDiagnostics.info("acl_event action=" + action + " address=" + address
                            + " bond_state=" + bond + " rfcomm_since_connect_ms=" + since);
                    if (BluetoothDevice.ACTION_ACL_DISCONNECTED.equals(action)
                            && WearableBtUuid.shouldAttemptWearRfcomm(device)) {
                        WearRfcommReconnectPrefs.markPreferInsecureAfterTransportFailure(address);
                    }
                }
            }, filter);
            registered = true;
        }
    }
}