package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public class h7d {
    public static String a(long j) {
        return j < 1000 ? String.format("%.0f B", Double.valueOf(j)) : j < 1024 ? "1 KB" : j < 1024000 ? String.format("%.0f KB", Double.valueOf(j / 1024.0d)) : j < 1048576 ? "1.0 MB" : j < 104857600 ? String.format("%.1f MB", Double.valueOf(j / 1048576.0d)) : j < 1048576000 ? String.format("%.0f MB", Double.valueOf(j / 1048576.0d)) : j < 1073741824 ? "0.98 GB" : j < 10737418240L ? String.format("%.2f GB", Double.valueOf(j / 1.073741824E9d)) : String.format("%.1f GB", Double.valueOf(j / 1.073741824E9d));
    }
}
