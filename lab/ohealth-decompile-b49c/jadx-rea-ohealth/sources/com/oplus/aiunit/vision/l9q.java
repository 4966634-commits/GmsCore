package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.IOException;

/* loaded from: classes7.dex */
public class l9q extends Handler {
    public final /* synthetic */ e9q a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9q(e9q e9qVar, Looper looper) {
        super(looper);
        this.a = e9qVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws IOException {
        Object obj;
        e9q e9qVar;
        if (message == null) {
            return;
        }
        int i = message.arg1;
        boolean z = true;
        if (i == 1) {
            e9q e9qVar2 = this.a;
            e9qVar2.i(e9qVar2.o);
            return;
        }
        if (i == 8 && (obj = message.obj) != null && (obj instanceof c5q)) {
            c5q c5qVar = (c5q) obj;
            if (com.lifesense.plugin.ble.b.a.a.Start_SDK == c5qVar.a()) {
                this.a.m(c5qVar);
                return;
            }
            if (com.lifesense.plugin.ble.b.a.a.Start_Service != c5qVar.a()) {
                if (com.lifesense.plugin.ble.b.a.a.Stop_Service == c5qVar.a()) {
                    e9qVar = this.a;
                }
                e9q e9qVar3 = this.a;
                e9qVar3.h(e9qVar3.k, c5qVar.b(this.a.n));
                if (com.lifesense.plugin.ble.b.a.a.Close_Gatt == c5qVar.a() || !this.a.n) {
                }
                e9q e9qVar4 = this.a;
                e9qVar4.h(e9qVar4.k, c5qVar.b(this.a.n));
                return;
            }
            e9q.k(this.a);
            c5qVar.c(this.a.p);
            e9qVar = this.a;
            z = false;
            e9qVar.n = z;
            e9q e9qVar32 = this.a;
            e9qVar32.h(e9qVar32.k, c5qVar.b(this.a.n));
            if (com.lifesense.plugin.ble.b.a.a.Close_Gatt == c5qVar.a()) {
            }
        }
    }
}
