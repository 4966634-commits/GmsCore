package com.google.android.gms.internal.wear_companion;

import android.text.TextUtils;
import android.util.Log;
import java.util.Calendar;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Deprecated(message = "To be removed when the new API is launched")
/* loaded from: classes3.dex */
public final class zzdrw implements zzdrn {
    private final zzdrq zza;
    private final zzbji zzb;

    public zzdrw(zzdrq telephonyInterface, zzbji dataClientWriter) {
        Intrinsics.checkNotNullParameter(telephonyInterface, "telephonyInterface");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        this.zza = telephonyInterface;
        this.zzb = dataClientWriter;
    }

    public static /* synthetic */ Object zzc(zzdrw zzdrwVar, String str, Continuation continuation) {
        String str2 = zzdrx.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked("createIncomingCall, incomingNumber: ".concat(str), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        zzgs zzgsVarZzb = zzgt.zzb();
        zzgsVarZzb.zzc(Calendar.getInstance().getTimeInMillis());
        zzgsVarZzb.zzg(true);
        zzgsVarZzb.zzd(true);
        zzgsVarZzb.zzb("start_call");
        if (TextUtils.isEmpty(str)) {
            String str3 = zzdrx.zza;
            if (Log.isLoggable(str3, 4)) {
                StringBuilder sb = new StringBuilder(str.length() + 27);
                sb.append("Phone number ");
                sb.append(str);
                sb.append(" is not valid.");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
            if (!TextUtils.isEmpty(str)) {
                zzgsVarZzb.zzf(str);
            }
        } else {
            zzgsVarZzb.zze(str);
        }
        byte[] bArrZza = zzgsVarZzb.zza().zza();
        zzbji zzbjiVar = zzdrwVar.zzb;
        Intrinsics.checkNotNull(bArrZza);
        Object objZzb = zzbji.zzb(zzbjiVar, "/incomingcall/incoming_call", bArrZza, null, false, continuation, 12, null);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Unit.INSTANCE;
    }

    public static /* synthetic */ Object zzd(zzdrw zzdrwVar, Continuation continuation) {
        String str = zzdrx.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("deleteIncomingCall", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        Object objZzd = zzdrwVar.zzb.zzd(new zzbjf().zzd("/incomingcall/incoming_call"), continuation);
        return objZzd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzd : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdrn
    public final Object zza(String str, Continuation continuation) {
        throw null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdrn
    public final Object zzb(Continuation continuation) {
        throw null;
    }
}
