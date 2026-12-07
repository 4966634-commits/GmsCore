package com.oplus.ocrclient;

import com.oplus.ocrclient.OcrClient;

/* loaded from: classes12.dex */
public class a implements Runnable {
    public final /* synthetic */ int i;
    public final /* synthetic */ String j;
    public final /* synthetic */ OcrClient k;

    public a(OcrClient ocrClient, int i, String str) {
        this.k = ocrClient;
        this.i = i;
        this.j = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        OcrClient.k kVar = this.k.b;
        if (kVar != null) {
            kVar.onError(this.i, this.j);
        }
    }
}
