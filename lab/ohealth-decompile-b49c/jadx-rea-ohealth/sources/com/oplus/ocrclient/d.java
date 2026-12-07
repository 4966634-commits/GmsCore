package com.oplus.ocrclient;

import com.oplus.ocrservice.ClassifyLabel;

/* loaded from: classes12.dex */
public class d implements Runnable {
    public final /* synthetic */ ClassifyLabel[] i;
    public final /* synthetic */ OcrClient j;

    public d(OcrClient ocrClient, ClassifyLabel[] classifyLabelArr) {
        this.j = ocrClient;
        this.i = classifyLabelArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.j.getClass();
    }
}
