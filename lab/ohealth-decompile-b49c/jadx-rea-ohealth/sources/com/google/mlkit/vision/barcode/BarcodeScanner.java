package com.google.mlkit.vision.barcode;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.mlkit.vision.interfaces.Detector;
import com.oplus.aiunit.vision.hpd;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.r7a;
import com.oplus.aiunit.vision.x21;
import java.util.List;

/* loaded from: classes4.dex */
public interface BarcodeScanner extends Detector<List<x21>>, hpd {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void close();

    @NonNull
    nkm<List<x21>> e0(@NonNull r7a r7aVar);
}
