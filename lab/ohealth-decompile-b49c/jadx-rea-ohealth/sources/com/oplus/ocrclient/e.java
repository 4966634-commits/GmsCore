package com.oplus.ocrclient;

import com.oplus.aiunit.vision.d2b;
import com.oplus.ocrservice.PaddleResult;

/* loaded from: classes12.dex */
public class e implements Runnable {
    public final /* synthetic */ PaddleResult i;
    public final /* synthetic */ OcrClient j;

    public e(OcrClient ocrClient, PaddleResult paddleResult) {
        this.j = ocrClient;
        this.i = paddleResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.j.getClass();
        d2b.f("OcrClient", "dispatchPaddleResult listener is null");
    }
}
