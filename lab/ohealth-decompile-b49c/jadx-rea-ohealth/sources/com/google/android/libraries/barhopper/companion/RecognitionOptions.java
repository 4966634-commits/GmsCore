package com.google.android.libraries.barhopper.companion;

import com.google.android.apps.common.proguard.UsedByNative;

@UsedByNative("jni_common.cc")
/* loaded from: classes4.dex */
public class RecognitionOptions {

    @UsedByNative("jni_common.cc")
    private int barcodeFormats = 0;

    @UsedByNative("jni_common.cc")
    private boolean outputUnrecognizedBarcodes = false;

    @UsedByNative("jni_common.cc")
    private boolean useQrMobilenetV3 = false;

    @UsedByNative("jni_common.cc")
    private boolean useHalideAffineCrop = false;

    @UsedByNative("jni_common.cc")
    private MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();

    @UsedByNative("jni_common.cc")
    private MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();

    @UsedByNative("jni_common.cc")
    private OnedRecognitionOptions onedRecognitionOptions = new OnedRecognitionOptions();

    @UsedByNative("jni_common.cc")
    private boolean qrEnableFourthCornerApproximation = true;

    @UsedByNative("jni_common.cc")
    private boolean useDetectionAsCornerPointsForOneD = false;

    @UsedByNative("jni_common.cc")
    private boolean qrEnableNoQuietZoneDetection = false;

    @UsedByNative("jni_common.cc")
    private boolean qrEnableAlignmentPatternShapeFunction = false;

    @UsedByNative("jni_common.cc")
    private boolean allowDecodingWithoutDetectionModel = false;

    @UsedByNative("jni_common.cc")
    private boolean useDynamicMinConsistentLinesForEan13 = false;

    @UsedByNative("jni_common.cc")
    private boolean enableQrNoQuietZoneDetection = false;

    public void a(int i) {
        this.barcodeFormats = i;
    }
}
