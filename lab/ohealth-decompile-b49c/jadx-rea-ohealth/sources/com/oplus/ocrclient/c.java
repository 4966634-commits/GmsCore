package com.oplus.ocrclient;

/* loaded from: classes12.dex */
public class c implements Runnable {
    public final /* synthetic */ int i;
    public final /* synthetic */ String j;
    public final /* synthetic */ OcrClient k;

    public c(OcrClient ocrClient, int i, String str) {
        this.k = ocrClient;
        this.i = i;
        this.j = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.k.getClass();
    }
}
