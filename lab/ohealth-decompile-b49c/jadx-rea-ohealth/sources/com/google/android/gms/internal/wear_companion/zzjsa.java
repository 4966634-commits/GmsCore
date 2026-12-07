package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;

/* loaded from: classes3.dex */
public final class zzjsa {
    public static int zza(double d) {
        if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            return -1;
        }
        return d == AudioStats.AUDIO_AMPLITUDE_NONE ? 0 : 1;
    }

    public static int zzb(int i, int i2, int i3) {
        if (i3 < 0) {
            return 0;
        }
        if (i3 > 255) {
            return 255;
        }
        return i3;
    }

    public static double zzc(double d, double d2, double d3) {
        return d3 < d ? d : d3 > d2 ? d2 : d3;
    }

    public static int zzd(int i) {
        int i2 = i % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        return i2 < 0 ? i2 + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE : i2;
    }

    public static double zze(double d) {
        double d2 = d % 360.0d;
        return d2 < AudioStats.AUDIO_AMPLITUDE_NONE ? d2 + 360.0d : d2;
    }

    public static double[] zzf(double[] dArr, double[][] dArr2) {
        double d = dArr[0];
        double[] dArr3 = dArr2[0];
        double d2 = dArr3[0] * d;
        double d3 = dArr[1];
        double d4 = dArr3[1] * d3;
        double d5 = dArr[2];
        double d6 = dArr3[2] * d5;
        double[] dArr4 = dArr2[1];
        double d7 = dArr4[0] * d;
        double d8 = dArr4[1] * d3;
        double d9 = dArr4[2] * d5;
        double[] dArr5 = dArr2[2];
        return new double[]{d2 + d4 + d6, d7 + d8 + d9, (d * dArr5[0]) + (d3 * dArr5[1]) + (d5 * dArr5[2])};
    }
}
