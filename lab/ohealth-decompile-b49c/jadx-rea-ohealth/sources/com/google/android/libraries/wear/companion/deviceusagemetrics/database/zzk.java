package com.google.android.libraries.wear.companion.deviceusagemetrics.database;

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

/* loaded from: classes4.dex */
public final class zzk implements zza {
    private final RoomDatabase zza;
    private final EntityInsertAdapter zzb = new zzb(this);
    private final EntityInsertAdapter zzc = new zzc(this);

    public zzk(@NonNull RoomDatabase roomDatabase) {
        this.zza = roomDatabase;
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza
    public final Object zza(final zzn zznVar, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzj
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzh(zznVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza
    public final Object zzb(final zzo zzoVar, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzd
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzi(zzoVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza
    public final Object zzc(final String str, final String str2, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.libraries.wear.companion.deviceusagemetrics.database.zze
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * FROM DeviceUsageMetricsMetadata WHERE node_id = ? and type = ?");
                String str3 = str2;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.mo4747bindText(2, str3);
                    return sQLiteStatementPrepare.step() ? new zzn(sQLiteStatementPrepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "node_id")), sQLiteStatementPrepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type")), sQLiteStatementPrepare.getLong(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_sync_timestamp")), sQLiteStatementPrepare.getLong(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_synced_bucket"))) : null;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza
    public final Object zzd(final String str, final long j, final long j2, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzf
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * FROM OnOffBodyMetricsEntry WHERE node_id = ? and bucket_start_timestamp >= ? and bucket_start_timestamp <=  ?");
                long j3 = j2;
                long j4 = j;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.mo4745bindLong(2, j4);
                    sQLiteStatementPrepare.mo4745bindLong(3, j3);
                    int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "node_id");
                    int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bucket_start_timestamp");
                    int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "on_duration");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList.add(new zzo(sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.getLong(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)));
                    }
                    return arrayList;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza
    public final Object zze(final String str, final long j, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzg
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                Boolean boolValueOf;
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT EXISTS(SELECT * FROM OnOffBodyMetricsEntry WHERE node_id = ? and  bucket_start_timestamp = ?)");
                long j2 = j;
                boolean z = true;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.mo4745bindLong(2, j2);
                    if (sQLiteStatementPrepare.step()) {
                        if (((int) sQLiteStatementPrepare.getLong(0)) == 0) {
                            z = false;
                        }
                        boolValueOf = Boolean.valueOf(z);
                    } else {
                        boolValueOf = Boolean.FALSE;
                    }
                    sQLiteStatementPrepare.close();
                    return boolValueOf;
                } catch (Throwable th) {
                    sQLiteStatementPrepare.close();
                    throw th;
                }
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza
    public final Object zzf(final String str, final long j, final int i, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzh
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("UPDATE OnOffBodyMetricsEntry SET on_duration = on_duration + ? WHERE node_id = ? and bucket_start_timestamp = ?");
                long j2 = j;
                String str2 = str;
                try {
                    sQLiteStatementPrepare.mo4745bindLong(1, i);
                    sQLiteStatementPrepare.mo4747bindText(2, str2);
                    sQLiteStatementPrepare.mo4745bindLong(3, j2);
                    sQLiteStatementPrepare.step();
                    return Unit.INSTANCE;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.database.zza
    public final Object zzg(final long j, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.libraries.wear.companion.deviceusagemetrics.database.zzi
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("DELETE from OnOffBodyMetricsEntry WHERE bucket_start_timestamp <= ?");
                try {
                    sQLiteStatementPrepare.mo4745bindLong(1, j);
                    sQLiteStatementPrepare.step();
                    return Unit.INSTANCE;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    public final /* synthetic */ Unit zzh(zzn zznVar, SQLiteConnection sQLiteConnection) throws Exception {
        this.zzb.insert(sQLiteConnection, (SQLiteConnection) zznVar);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ Unit zzi(zzo zzoVar, SQLiteConnection sQLiteConnection) throws Exception {
        this.zzc.insert(sQLiteConnection, (SQLiteConnection) zzoVar);
        return Unit.INSTANCE;
    }
}
