package com.oplus.ocrclient;

import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.OcrResult;

/* loaded from: classes12.dex */
public class b implements Runnable {
    public final /* synthetic */ OcrResult i;
    public final /* synthetic */ OcrClient j;

    public b(OcrClient ocrClient, OcrResult ocrResult) {
        this.j = ocrClient;
        this.i = ocrResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        OcrClient.k kVar = this.j.b;
        if (kVar != null) {
            kVar.onResult(this.i);
        }
    }
}
