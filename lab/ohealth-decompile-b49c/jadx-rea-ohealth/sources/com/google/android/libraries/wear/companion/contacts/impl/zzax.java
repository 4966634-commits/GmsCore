package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbhg;
import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zzcxw;
import com.google.android.gms.internal.wear_companion.zzcxx;
import com.google.android.gms.internal.wear_companion.zzcxy;
import com.google.android.gms.internal.wear_companion.zzil;
import com.google.android.gms.internal.wear_companion.zzim;
import com.google.android.gms.internal.wear_companion.zzja;
import com.google.android.gms.internal.wear_companion.zzjd;
import com.google.android.gms.internal.wear_companion.zzjg;
import com.google.android.gms.internal.wear_companion.zzjh;
import com.google.android.gms.internal.wear_companion.zzjoj;
import com.google.android.gms.internal.wear_companion.zzjom;
import com.google.android.gms.internal.wear_companion.zzjop;
import java.time.Instant;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzax implements zzcxy {
    public static final zzav zza = new zzav(null);
    private static final String zze;
    private final zzbji zzb;
    private final zzcxw zzc;
    private final zzcxx zzd;
    private final zzbhg zzf;

    static {
        String strZzb = zzbne.zzb("ContactsSyncReqSender");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzax(zzbji dataClientWriter, zzbhg clock, zzcxw contactDatabaseReader, zzcxx contactsRepository) {
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(contactDatabaseReader, "contactDatabaseReader");
        Intrinsics.checkNotNullParameter(contactsRepository, "contactsRepository");
        this.zzb = dataClientWriter;
        this.zzf = clock;
        this.zzc = contactDatabaseReader;
        this.zzd = contactsRepository;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxy
    public final Object zza(Continuation continuation) {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Start sending periodic sync start request.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbji zzbjiVar = this.zzb;
        zzja zzjaVarZza = zzjh.zza();
        zzjaVarZza.zza(Instant.now().toEpochMilli());
        zzjaVarZza.zze(zzjd.zzc);
        zzjaVarZza.zzc(zzjop.SYNC_FULL_V2);
        Unit unit = Unit.INSTANCE;
        byte[] bArrZzah = ((zzjh) zzjaVarZza.zzR()).zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        Object objZzb = zzbji.zzb(zzbjiVar, "/contacts3/contacts_full_sync_request", bArrZzah, null, false, continuation, 12, null);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x01c2, code lost:
    
        if (com.google.android.gms.internal.wear_companion.zzbji.zzb(r4, r10, r6, null, false, r9, 12, null) != r3) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(zzcxb zzcxbVar, Continuation continuation) {
        zzaw zzawVar;
        zzja zzjaVarZza;
        String str;
        zzcxb zzcxbVar2;
        zzbji zzbjiVar;
        zzja zzjaVar;
        zzil zzilVarZza;
        String strZzb;
        zzbji zzbjiVar2;
        zzja zzjaVar2;
        String str2;
        zzil zzilVar;
        if (continuation instanceof zzaw) {
            zzawVar = (zzaw) continuation;
            int i = zzawVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzawVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzawVar = new zzaw(this, continuation);
            }
        }
        zzaw zzawVar2 = zzawVar;
        Object obj = zzawVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzawVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str3 = zze;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it = StringsKt.chunked("Start sending periodic sync finish request.", 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str3, it.next());
                }
            }
            zzbji zzbjiVar3 = this.zzb;
            zzjaVarZza = zzjh.zza();
            zzjaVarZza.zzd(zzcxbVar.zzb() == zzjom.SYNC_UPGRADE_FULL ? zzcxbVar.zzf() == zzjop.SYNC_FULL_V2 ? zzjg.zzf : zzjg.zzc : zzcxbVar.zzf() == zzjop.SYNC_FULL_V2 ? zzjg.zze : zzjg.zzb);
            zzjaVarZza.zza(Instant.now().toEpochMilli());
            zzjoj zzjojVarZzd = zzcxbVar.zzd();
            zzjoj zzjojVar = zzjoj.SYNC_STATUS_SUCCESS;
            zzjaVarZza.zze(zzjojVarZzd == zzjojVar ? zzjd.zzd : zzjd.zze);
            str = "/contacts3/contacts_full_sync_request";
            if (zzcxbVar.zzd() == zzjojVar) {
                zzcxw zzcxwVar = this.zzc;
                zzilVarZza = zzim.zza();
                zzilVarZza.zza(zzcxwVar.zzf());
                zzilVarZza.zzb(zzcxwVar.zzg());
                strZzb = zzck.zza.zzb(zzcxbVar);
                zzcxx zzcxxVar = this.zzd;
                zzawVar2.zze = zzcxbVar;
                zzawVar2.zzf = zzjaVarZza;
                zzawVar2.zzg = zzjaVarZza;
                zzawVar2.zzh = zzilVarZza;
                zzawVar2.zzi = zzilVarZza;
                zzawVar2.zzj = zzjaVarZza;
                zzawVar2.zzk = strZzb;
                zzawVar2.zza = zzbjiVar3;
                zzawVar2.zzl = "/contacts3/contacts_full_sync_request";
                zzawVar2.zzd = 1;
                Object objZze = zzcxxVar.zze(strZzb, zzawVar2);
                if (objZze != coroutine_suspended) {
                    zzcxbVar2 = zzcxbVar;
                    zzbjiVar2 = zzbjiVar3;
                    zzjaVar2 = zzjaVarZza;
                    zzjaVar = zzjaVar2;
                    obj = objZze;
                    str2 = "/contacts3/contacts_full_sync_request";
                    zzilVar = zzilVarZza;
                }
                return coroutine_suspended;
            }
            zzcxbVar2 = zzcxbVar;
            zzbjiVar = zzbjiVar3;
            zzjaVar = zzjaVarZza;
            zzjaVarZza.zzc(zzcxbVar2.zzf());
            Unit unit = Unit.INSTANCE;
            byte[] bArrZzah = ((zzjh) zzjaVar.zzR()).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzawVar2.zze = null;
            zzawVar2.zzf = null;
            zzawVar2.zzg = null;
            zzawVar2.zzh = null;
            zzawVar2.zzi = null;
            zzawVar2.zzj = null;
            zzawVar2.zzk = null;
            zzawVar2.zza = null;
            zzawVar2.zzl = null;
            zzawVar2.zzd = 2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            str2 = zzawVar2.zzl;
            zzbjiVar2 = (zzbji) zzawVar2.zza;
            strZzb = zzawVar2.zzk;
            zzjaVarZza = zzawVar2.zzj;
            zzilVarZza = zzawVar2.zzi;
            zzilVar = zzawVar2.zzh;
            zzjaVar2 = zzawVar2.zzg;
            zzjaVar = zzawVar2.zzf;
            zzcxbVar2 = zzawVar2.zze;
            ResultKt.throwOnFailure(obj);
        }
        Integer num = (Integer) obj;
        if (num != null) {
            zzilVarZza.zzc(num.intValue());
        } else {
            String str4 = zze;
            if (Log.isLoggable(str4, 5)) {
                String strName = zzcxbVar2.zzb().name();
                StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 63 + String.valueOf(strZzb).length() + 1);
                sb.append("Failed to fetch raw contacts count for sync type: ");
                sb.append(strName);
                sb.append(" from prefix ");
                sb.append(strZzb);
                sb.append(".");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str4, it2.next());
                }
            }
        }
        zzjaVarZza.zzb((zzim) zzilVar.zzR());
        str = str2;
        zzbjiVar = zzbjiVar2;
        zzjaVarZza = zzjaVar2;
        zzjaVarZza.zzc(zzcxbVar2.zzf());
        Unit unit2 = Unit.INSTANCE;
        byte[] bArrZzah2 = ((zzjh) zzjaVar.zzR()).zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah2, "toByteArray(...)");
        zzawVar2.zze = null;
        zzawVar2.zzf = null;
        zzawVar2.zzg = null;
        zzawVar2.zzh = null;
        zzawVar2.zzi = null;
        zzawVar2.zzj = null;
        zzawVar2.zzk = null;
        zzawVar2.zza = null;
        zzawVar2.zzl = null;
        zzawVar2.zzd = 2;
    }
}
