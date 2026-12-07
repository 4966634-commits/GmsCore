package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.mlkit.vision.barcode.BarcodeScanner;

/* loaded from: classes4.dex */
public class c31 {
    @NonNull
    public static BarcodeScanner a(@NonNull b31 b31Var) {
        ise.m(b31Var, "You must provide a valid BarcodeScannerOptions.");
        return ((vlr) hac.c().a(vlr.class)).a(b31Var);
    }
}
