package com.oplus.ocrclient;

import com.oplus.aiunit.vision.d2b;
import com.oplus.ocrservice.DetResult;

/* loaded from: classes12.dex */
public class f implements Runnable {
    public final /* synthetic */ DetResult i;
    public final /* synthetic */ OcrClient j;

    public f(OcrClient ocrClient, DetResult detResult) {
        this.j = ocrClient;
        this.i = detResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.j.getClass();
        d2b.f("OcrClient", "dispatchDetResult listener is null");
    }
}
