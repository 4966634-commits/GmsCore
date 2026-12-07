package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;

/* loaded from: classes3.dex */
public final /* synthetic */ class zziec {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[LiveWatchFaceEditor.PreviewCompressionType.values().length];
        try {
            iArr[LiveWatchFaceEditor.PreviewCompressionType.WEBP_LOSSLESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LiveWatchFaceEditor.PreviewCompressionType.WEBP_LOSSY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
    }
}
