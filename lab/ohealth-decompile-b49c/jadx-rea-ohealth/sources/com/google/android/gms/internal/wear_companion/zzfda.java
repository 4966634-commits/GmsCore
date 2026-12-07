package com.google.android.gms.internal.wear_companion;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
final class zzfda extends Handler {
    final /* synthetic */ zzfdb zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfda(zzfdb zzfdbVar, Looper looper) {
        super(looper);
        this.zza = zzfdbVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        zzfdb zzfdbVar = this.zza;
        zzfdx zzfdxVar = (zzfdx) zzfdbVar.zzf.get(Integer.valueOf(message.what));
        if (zzfdxVar != null) {
            zzfdbVar.zzg.compareAndSet(true, false);
            OdsaLog.d("UIMCallbackResponse : " + message.obj.getClass().getSimpleName() + " Result : " + ((zzfdz) message.obj).zzf().name() + " ResultCode : " + ((zzfdz) message.obj).zzg());
            if (((zzfdz) message.obj).zzh() != null) {
                OdsaLog.d("ApiName : " + ((zzfdz) message.obj).zzh().zzb() + " ErrCode : " + ((zzfdz) message.obj).zzh().zzc() + " ErrString : " + ((zzfdz) message.obj).zzh().zzd());
            }
            zzfdxVar.zza((zzfdz) message.obj);
        }
    }
}
