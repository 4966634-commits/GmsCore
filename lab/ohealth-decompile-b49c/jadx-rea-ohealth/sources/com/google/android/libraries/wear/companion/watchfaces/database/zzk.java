package com.google.android.libraries.wear.companion.watchfaces.database;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final class zzk implements zza {
    private final RoomDatabase zza;
    private final EntityInsertAdapter zzb = new zzb(this);

    public zzk(@NonNull RoomDatabase roomDatabase) {
        this.zza = roomDatabase;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zza
    public final Object zza(final zzn zznVar, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzj
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzi(zznVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zza
    public final Object zzb(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzc
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * from StyleSchemaEntity WHERE component_name=?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    return sQLiteStatementPrepare.step() ? new zzn(sQLiteStatementPrepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "component_name")), sQLiteStatementPrepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "digest_hash")), sQLiteStatementPrepare.getBlob(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_style_schema"))) : null;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zza
    public final Object zzc(final String str, final String str2, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzd
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * from StyleSchemaEntity WHERE component_name=? and digest_hash=?");
                String str3 = str2;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.mo4747bindText(2, str3);
                    return sQLiteStatementPrepare.step() ? new zzn(sQLiteStatementPrepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "component_name")), sQLiteStatementPrepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "digest_hash")), sQLiteStatementPrepare.getBlob(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_style_schema"))) : null;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zza
    public final Object zzd(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zze
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                Boolean boolValueOf;
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT EXISTS(SELECT * FROM StyleSchemaEntity WHERE component_name=?)");
                boolean z = true;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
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

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zza
    public final Object zze(final String str, final String str2, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzf
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                Boolean boolValueOf;
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT EXISTS(SELECT * FROM StyleSchemaEntity WHERE component_name=? and digest_hash=?)");
                String str3 = str2;
                boolean z = true;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    sQLiteStatementPrepare.mo4747bindText(2, str3);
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

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zza
    public final Object zzf(Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, zzg.zza, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zza
    public final Object zzg(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.libraries.wear.companion.watchfaces.database.zzh
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("DELETE from StyleSchemaEntity WHERE component_name=?");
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

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.zza
    public final Object zzh(Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, zzi.zza, continuation);
    }

    public final /* synthetic */ Unit zzi(zzn zznVar, SQLiteConnection sQLiteConnection) throws Exception {
        this.zzb.insert(sQLiteConnection, (SQLiteConnection) zznVar);
        return Unit.INSTANCE;
    }
}
