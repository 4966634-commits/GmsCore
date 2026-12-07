package com.google.android.libraries.wear.companion.watchfaces.database;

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
public final class zzy implements zzp {
    private final RoomDatabase zza;
    private final EntityInsertAdapter zzb = new zzq(this);

    public zzy(@NonNull RoomDatabase roomDatabase) {
        this.zza = roomDatabase;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zzp
    public final Object zza(final zzo zzoVar, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzx
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzh(zzoVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zzp
    public final Object zzb(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzr
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * from WatchFacePhotosMetadata WHERE node_id=?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "node_id");
                    int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "favorite_id");
                    int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "photo_id");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList.add(new zzo(sQLiteStatementPrepare.getText(columnIndexOrThrow), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2), sQLiteStatementPrepare.getText(columnIndexOrThrow3)));
                    }
                    return arrayList;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zzp
    public final Object zzc(final String str, final int i, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzs
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * from WatchFacePhotosMetadata WHERE node_id=? and favorite_id=?");
                int i2 = i;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.mo4745bindLong(2, i2);
                    int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "node_id");
                    int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "favorite_id");
                    int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "photo_id");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        arrayList.add(new zzo(sQLiteStatementPrepare.getText(columnIndexOrThrow), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2), sQLiteStatementPrepare.getText(columnIndexOrThrow3)));
                    }
                    return arrayList;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zzp
    public final Object zzd(final String str, final int i, final String str2, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzt
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                Boolean boolValueOf;
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT EXISTS(SELECT * FROM WatchFacePhotosMetadata WHERE node_id=? and favorite_id=? and photo_id=?)");
                String str3 = str2;
                int i2 = i;
                boolean z = true;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.mo4745bindLong(2, i2);
                    sQLiteStatementPrepare.mo4747bindText(3, str3);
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

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zzp
    public final Object zze(final String str, final int i, final String str2, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzu
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("DELETE from WatchFacePhotosMetadata WHERE node_id=? and favorite_id=? and photo_id=?");
                String str3 = str2;
                int i2 = i;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.mo4745bindLong(2, i2);
                    sQLiteStatementPrepare.mo4747bindText(3, str3);
                    sQLiteStatementPrepare.step();
                    return Unit.INSTANCE;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zzp
    public final Object zzf(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzv
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("DELETE from WatchFacePhotosMetadata WHERE node_id=?");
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

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zzp
    public final Object zzg(final String str, final int i, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzw
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("DELETE from WatchFacePhotosMetadata WHERE node_id=? and favorite_id=?");
                int i2 = i;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.mo4745bindLong(2, i2);
                    sQLiteStatementPrepare.step();
                    return Unit.INSTANCE;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    public final /* synthetic */ Unit zzh(zzo zzoVar, SQLiteConnection sQLiteConnection) throws Exception {
        this.zzb.insert(sQLiteConnection, (SQLiteConnection) zzoVar);
        return Unit.INSTANCE;
    }
}
