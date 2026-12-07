package com.google.android.gms.pay;

import android.app.PendingIntent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.oplus.aiunit.vision.nkm;

/* loaded from: classes3.dex */
public interface PayClient extends d<a.d.InterfaceC0199d> {

    public enum ProductName {
        GOOGLE_PAY,
        GOOGLE_WALLET
    }

    @NonNull
    nkm<PendingIntent> e(@NonNull String str, int i);

    @Nullable
    ProductName getProductName();
}
