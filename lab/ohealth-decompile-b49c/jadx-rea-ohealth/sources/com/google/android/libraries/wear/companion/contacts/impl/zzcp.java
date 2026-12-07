package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbhg;
import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcre;
import com.google.android.gms.internal.wear_companion.zzja;
import com.google.android.gms.internal.wear_companion.zzjg;
import com.google.android.gms.internal.wear_companion.zzjh;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzcp implements zzcre {
    private final zzbji zza;
    private final String zzb;
    private final String zzc;
    private final zzbhg zzd;

    public zzcp(zzbhg clock, zzbji dataClientWriter) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        this.zzd = clock;
        this.zza = dataClientWriter;
        this.zzb = "ContactsNodeMigrationHandler";
        String strZzb = zzbne.zzb("ContactsNodeMigration");
        zzbni.zzb(strZzb);
        this.zzc = strZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcre
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcre
    public final boolean zzb(String nodeId, String path) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(path, "path");
        return StringsKt.startsWith$default(path, "/contacts3/", false, 2, (Object) null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcre
    public final Object zzc(String str, List list, Continuation continuation) {
        String str2 = this.zzc;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked("onNodeMigrated received. Will send node migration done request to watch.", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        zzbji zzbjiVar = this.zza;
        zzja zzjaVarZza = zzjh.zza();
        zzjaVarZza.zzd(zzjg.zzd);
        zzjaVarZza.zza(Instant.now().toEpochMilli());
        byte[] bArrZzah = ((zzjh) zzjaVarZza.zzR()).zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        Object objZzb = zzbji.zzb(zzbjiVar, "/contacts3/node_migration_done", bArrZzah, null, false, continuation, 12, null);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Unit.INSTANCE;
    }
}
