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
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Append-only WearDiag log on disk (survives process restarts). */
final class WearDiagnosticsLogStore {
    private static final String DIR = "wear_diag";
    private static final String FILE = "wear_diag_events.log";
    private static final int MAX_PERSISTED_LINES = 500;

    private final File logFile;
    private final Object writeLock = new Object();

    WearDiagnosticsLogStore(Context context) {
        File dir = new File(context.getFilesDir(), DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        logFile = new File(dir, FILE);
    }

    void appendLine(String line) {
        synchronized (writeLock) {
            try (OutputStreamWriter w = new OutputStreamWriter(
                    new FileOutputStream(logFile, true), StandardCharsets.UTF_8)) {
                w.write(line);
                w.write('\n');
            } catch (IOException ignored) {
            }
            trimIfNeeded();
        }
    }

    List<String> readAllLines() {
        synchronized (writeLock) {
            if (!logFile.isFile()) return new ArrayList<>();
            List<String> lines = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream(logFile), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    lines.add(line);
                }
            } catch (IOException ignored) {
            }
            return lines;
        }
    }

    List<String> readTail(int maxLines) {
        List<String> all = readAllLines();
        if (all.size() <= maxLines) return all;
        return all.subList(all.size() - maxLines, all.size());
    }

    private void trimIfNeeded() {
        List<String> all = readAllLines();
        if (all.size() <= MAX_PERSISTED_LINES) return;
        List<String> tail = all.subList(all.size() - MAX_PERSISTED_LINES, all.size());
        try (OutputStreamWriter w = new OutputStreamWriter(
                new FileOutputStream(logFile, false), StandardCharsets.UTF_8)) {
            for (String line : tail) {
                w.write(line);
                w.write('\n');
            }
        } catch (IOException ignored) {
        }
    }
}