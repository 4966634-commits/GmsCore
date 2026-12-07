package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class zzdcw implements zzdco {
    private final RoomDatabase zza;
    private final EntityInsertAdapter zzb = new zzdcp(this);

    public zzdcw(@NonNull RoomDatabase roomDatabase) {
        this.zza = roomDatabase;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdco
    public final Object zza(final zzdcn zzdcnVar, Continuation continuation) {
        zzdcnVar.getClass();
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdcv
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzg(zzdcnVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdco
    public final Object zzb(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdcr
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("DELETE FROM EsimProfileCache Where peer_id == ?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.step();
                    return Unit.INSTANCE;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdco
    public final Object zzc(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdcq
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * FROM EsimProfileCache Where peer_id == ?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "iccid");
                    int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "carrier_id");
                    int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "carrier_name");
                    int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mcc_mnc");
                    int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "enabled");
                    int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "downloadStatus");
                    int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "peer_id");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList.add(new zzdcn(sQLiteStatementPrepare.getText(columnIndexOrThrow), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2), sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.getText(columnIndexOrThrow4), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)) != 0, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), sQLiteStatementPrepare.getText(columnIndexOrThrow7)));
                    }
                    return arrayList;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdco
    public final Object zzd(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdcs
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("DELETE FROM EsimProfileCache WHERE iccid == ?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.step();
                    return Unit.INSTANCE;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdco
    public final Object zze(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdct
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("UPDATE EsimProfileCache SET enabled = 1 WHERE iccid == ?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.step();
                    return Unit.INSTANCE;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdco
    public final Object zzf(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdcu
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("UPDATE EsimProfileCache SET enabled = 0 Where peer_id == ?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.step();
                    return Unit.INSTANCE;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    public final /* synthetic */ Unit zzg(zzdcn zzdcnVar, SQLiteConnection sQLiteConnection) throws Exception {
        this.zzb.insert(sQLiteConnection, (SQLiteConnection) zzdcnVar);
        return Unit.INSTANCE;
    }
}
