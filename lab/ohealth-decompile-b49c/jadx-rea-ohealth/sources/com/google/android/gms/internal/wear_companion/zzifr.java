package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzifr {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[LiveWatchFaceEditor.PhotoSupportType.values().length];
        try {
            iArr[LiveWatchFaceEditor.PhotoSupportType.SUPPORT_SINGLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LiveWatchFaceEditor.PhotoSupportType.SUPPORT_MULTIPLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
    }
}
