/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

/** Cross-thread WearableService warm-up status for diagnostics. */
public final class WearableServiceInitStatus {
    private static volatile boolean onCreateCalled;
    private static volatile boolean initFinished;
    private static volatile boolean initSucceeded;
    private static volatile String lastError;

    private WearableServiceInitStatus() {}

    public static void onServiceCreateBegin() {
        onCreateCalled = true;
        WearDiagnostics.info("wear_service_onCreate_begin");
    }

    public static void onServiceInitSuccess() {
        initFinished = true;
        initSucceeded = true;
        lastError = null;
        WearDiagnostics.info("wear_service_init_success");
    }

    public static void onServiceInitFailure(Throwable t) {
        initFinished = true;
        initSucceeded = false;
        lastError = t.getClass().getSimpleName() + ": " + String.valueOf(t.getMessage());
        WearDiagnostics.info("wear_service_init_failed " + lastError);
    }

    public static void noteWarmupStep(String step) {
        WearDiagnostics.info("wear_service_warmup " + step);
    }

    public static void setLastError(String message) {
        lastError = message;
        WearDiagnostics.info("wear_service_error " + message);
    }

    public static String getLastError() {
        return lastError;
    }

    public static String describe() {
        if (initSucceeded) return "active";
        if (initFinished && !initSucceeded) return "init_failed";
        if (onCreateCalled) return "onCreate_no_activeImpl";
        return "onCreate_not_called";
    }
}