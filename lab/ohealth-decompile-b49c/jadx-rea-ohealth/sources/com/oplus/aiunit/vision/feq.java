package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

@SuppressLint({"HandlerLeak"})
/* loaded from: classes3.dex */
public final class feq extends xfq {
    public final Context b;
    public final /* synthetic */ com.google.android.gms.common.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public feq(com.google.android.gms.common.a aVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        Objects.requireNonNull(aVar);
        this.c = aVar;
        this.b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Resources.NotFoundException {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        com.google.android.gms.common.a aVar = this.c;
        Context context = this.b;
        int iG = aVar.g(context);
        if (aVar.j(iG)) {
            aVar.o(context, iG);
        }
    }
}
