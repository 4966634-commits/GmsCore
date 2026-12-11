/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import android.content.Context;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

/** Cross-process WearableService warm-up status for diagnostics. */
public final class WearableServiceInitStatus {
    private static final String STATE_DIR = "wear_diag";
    private static final String STATE_FILE = "wear_service_init.state";

    private static volatile boolean onCreateCalled;
    private static volatile boolean initFinished;
    private static volatile boolean initSucceeded;
    private static volatile String lastError;
    private static volatile long initSuccessAtMs;
    private static volatile Context appContext;

    private WearableServiceInitStatus() {}

    public static void ensureInitialized(Context context) {
        if (context == null) return;
        if (appContext != null) return;
        synchronized (WearableServiceInitStatus.class) {
            if (appContext != null) return;
            appContext = context.getApplicationContext();
            readPersistedIntoMemory();
        }
    }

    public static void onServiceCreateBegin() {
        onCreateCalled = true;
        WearDiagnostics.info("wear_service_onCreate_begin");
        persistState();
    }

    public static void onServiceInitSuccess() {
        initFinished = true;
        initSucceeded = true;
        lastError = null;
        initSuccessAtMs = System.currentTimeMillis();
        WearDiagnostics.info("wear_service_init_success");
        persistState();
    }

    public static void onServiceInitFailure(Throwable t) {
        initFinished = true;
        initSucceeded = false;
        lastError = t.getClass().getSimpleName() + ": " + String.valueOf(t.getMessage());
        WearDiagnostics.info("wear_service_init_failed " + lastError);
        persistState();
    }

    public static void noteWarmupStep(String step) {
        WearDiagnostics.info("wear_service_warmup " + step);
    }

    public static void setLastError(String message) {
        lastError = message;
        WearDiagnostics.info("wear_service_error " + message);
        persistState();
    }

    public static String getLastError() {
        if (initSucceeded) return null;
        return lastError;
    }

    /** True if service successfully initialized in this or a previous process (persisted). */
    public static boolean isServiceInitialized() {
        return initSucceeded;
    }

    public static long getInitSuccessAtMs() {
        return initSuccessAtMs;
    }

    public static String describe() {
        if (initSucceeded) return "active";
        if (initFinished && !initSucceeded) return "init_failed";
        if (onCreateCalled) return "onCreate_no_activeImpl";
        return "onCreate_not_called";
    }

    public static String describeForExport(Context context) {
        ensureInitialized(context);
        readPersistedIntoMemory();
        return describe();
    }

    public static boolean isServiceInitializedForExport(Context context) {
        ensureInitialized(context);
        readPersistedIntoMemory();
        WearableImplActive active = queryActiveWearable(context);
        if (active.live) return true;
        return initSucceeded;
    }

    /** Best-effort live impl check without relying on statics in the exporter process. */
    public static WearableImplActive queryActiveWearable(Context context) {
        ensureInitialized(context);
        org.microg.gms.wearable.WearableImpl impl =
                org.microg.gms.wearable.WearableService.getActiveWearableOrNull();
        boolean live = impl != null;
        return new WearableImplActive(live, describe(), initSuccessAtMs);
    }

    public static final class WearableImplActive {
        public final boolean live;
        public final String persistedStatus;
        public final long initSuccessAtMs;

        WearableImplActive(boolean live, String persistedStatus, long initSuccessAtMs) {
            this.live = live;
            this.persistedStatus = persistedStatus;
            this.initSuccessAtMs = initSuccessAtMs;
        }
    }

    private static void persistState() {
        Context ctx = appContext;
        if (ctx == null) return;
        File dir = new File(ctx.getFilesDir(), STATE_DIR);
        if (!dir.exists()) dir.mkdirs();
        File file = new File(dir, STATE_FILE);
        String line = "onCreate=" + onCreateCalled
                + " finished=" + initFinished
                + " success=" + initSucceeded
                + " at=" + initSuccessAtMs
                + " err=" + (lastError != null ? lastError.replace('\n', ' ') : "");
        try (OutputStreamWriter w = new OutputStreamWriter(
                new FileOutputStream(file, false), StandardCharsets.UTF_8)) {
            w.write(line);
        } catch (Exception ignored) {
        }
    }

    private static void readPersistedIntoMemory() {
        Context ctx = appContext;
        if (ctx == null) return;
        File file = new File(new File(ctx.getFilesDir(), STATE_DIR), STATE_FILE);
        if (!file.isFile()) return;
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line = r.readLine();
            if (line == null) return;
            onCreateCalled = line.contains("onCreate=true");
            initFinished = line.contains("finished=true");
            initSucceeded = line.contains("success=true");
            if (initSucceeded) {
                lastError = null;
            }
            int atIdx = line.indexOf(" at=");
            if (atIdx >= 0) {
                int end = line.indexOf(' ', atIdx + 4);
                String num = end > atIdx ? line.substring(atIdx + 4, end) : line.substring(atIdx + 4);
                try {
                    initSuccessAtMs = Long.parseLong(num.trim());
                } catch (NumberFormatException ignored) {
                }
            }
            if (!initSucceeded) {
                int errIdx = line.indexOf(" err=");
                if (errIdx >= 0) {
                    String err = line.substring(errIdx + 5).trim();
                    if (!err.isEmpty()) lastError = err;
                }
            }
        } catch (Exception ignored) {
        }
        if (initSucceeded) {
            lastError = null;
            persistState();
        }
    }
}