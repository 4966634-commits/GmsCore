package com.google.android.libraries.barhopper;

import android.graphics.Bitmap;
import android.util.Log;

/* loaded from: classes4.dex */
public class Barhopper {
    static {
        try {
            System.loadLibrary("barhopper");
        } catch (UnsatisfiedLinkError unused) {
            Log.w("Barhopper", "Barhopper so is not available. To use this library correctly, either depend on the :barhopper BUILD target or link the barhopper/jni target directly. This warning can be safely ignored if doing the latter.");
        }
    }

    public static Barcode[] a(int i, int i2, byte[] bArr, com.google.android.libraries.barhopper.companion.RecognitionOptions recognitionOptions) {
        return recognizeNative(i, i2, bArr, recognitionOptions);
    }

    public static Barcode[] b(Bitmap bitmap, com.google.android.libraries.barhopper.companion.RecognitionOptions recognitionOptions) {
        return recognizeBitmapNative(bitmap, recognitionOptions);
    }

    public static native Barcode[] recognizeBitmapNative(Bitmap bitmap, com.google.android.libraries.barhopper.companion.RecognitionOptions recognitionOptions);

    public static native Barcode[] recognizeNative(int i, int i2, byte[] bArr, com.google.android.libraries.barhopper.companion.RecognitionOptions recognitionOptions);
}
