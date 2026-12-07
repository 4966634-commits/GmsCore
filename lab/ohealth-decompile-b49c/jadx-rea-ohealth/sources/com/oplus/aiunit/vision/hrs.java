package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.pay.PayClient;
import com.google.android.gms.pay.zzz;
import com.oplus.aiunit.vision.hrs;
import com.oplus.aiunit.vision.kzs;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
public final class hrs extends com.google.android.gms.common.api.b implements PayClient {
    public hrs(@NonNull Context context) {
        super(context, (com.google.android.gms.common.api.a<a.d.c>) zae.f, a.d.J, b.a.c);
    }

    @Override // com.google.android.gms.pay.PayClient
    public final nkm<PendingIntent> e(String str, int i) {
        e5t e5tVar = new e5t();
        e5tVar.a(i);
        e5tVar.b(str);
        final zzz zzzVarC = e5tVar.c();
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.internal.pay.a
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                hrs hrsVar = this.a;
                ((zzg) ((kzs) obj).getService()).zzd(zzzVarC, new zzn(hrsVar, (nlm) obj2));
            }
        }).d(zwr.g0).c(false).e(7319).a());
    }

    @Override // com.google.android.gms.pay.PayClient
    public final PayClient.ProductName getProductName() {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfoResolveActivity = getApplicationContext().getPackageManager().resolveActivity(new Intent("com.google.android.gms.pay.brand.WALLET").setPackage("com.google.android.gms"), 65536);
        return (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null || !activityInfo.exported) ? PayClient.ProductName.GOOGLE_PAY : PayClient.ProductName.GOOGLE_WALLET;
    }
}
