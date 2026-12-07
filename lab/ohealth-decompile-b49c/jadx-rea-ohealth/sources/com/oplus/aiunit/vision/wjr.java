package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzno;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class wjr extends nlr {
    public final sjr c;
    public boolean d;

    public wjr(bur burVar) {
        super(burVar);
        this.c = new sjr(this, zza(), "google_app_measurement_local.db");
    }

    @VisibleForTesting
    private final boolean G() {
        return zza().getDatabasePath("google_app_measurement_local.db").exists();
    }

    public static long w(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return -1L;
            }
            long j = cursorQuery.getLong(0);
            cursorQuery.close();
            return j;
        } finally {
        }
    }

    public final boolean A(zzbf zzbfVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzbfVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return y(0, bArrMarshall);
        }
        zzj().D().a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    public final boolean B(zzno zznoVar) {
        Parcel parcelObtain = Parcel.obtain();
        zznoVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return y(1, bArrMarshall);
        }
        zzj().D().a("User property too long for local database. Sending directly to service");
        return false;
    }

    @WorkerThread
    public final void C() {
        int iDelete;
        i();
        try {
            SQLiteDatabase sQLiteDatabaseF = F();
            if (sQLiteDatabaseF == null || (iDelete = sQLiteDatabaseF.delete("messages", null, null)) <= 0) {
                return;
            }
            zzj().F().b("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e) {
            zzj().B().b("Error resetting local analytics data. error", e);
        }
    }

    @WorkerThread
    public final boolean D() {
        return y(3, new byte[0]);
    }

    @WorkerThread
    public final boolean E() {
        i();
        if (this.d || !G()) {
            return false;
        }
        int i = 5;
        for (int i2 = 0; i2 < 5; i2++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseF = F();
                    if (sQLiteDatabaseF == null) {
                        this.d = true;
                        if (sQLiteDatabaseF != null) {
                            sQLiteDatabaseF.close();
                        }
                        return false;
                    }
                    sQLiteDatabaseF.beginTransaction();
                    sQLiteDatabaseF.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                    sQLiteDatabaseF.setTransactionSuccessful();
                    sQLiteDatabaseF.endTransaction();
                    sQLiteDatabaseF.close();
                    return true;
                } catch (SQLiteFullException e) {
                    zzj().B().b("Error deleting app launch break from local database", e);
                    this.d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep(i);
                i += 20;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteException e2) {
                if (0 != 0) {
                    try {
                        if (sQLiteDatabase.inTransaction()) {
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                        throw th;
                    }
                }
                zzj().B().b("Error deleting app launch break from local database", e2);
                this.d = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        zzj().G().a("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    @VisibleForTesting
    @WorkerThread
    public final SQLiteDatabase F() throws SQLiteException {
        if (this.d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.d = true;
        return null;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ lns f() {
        return super.f();
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ chq j() {
        return super.j();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.c k() {
        return super.k();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ wjr l() {
        return super.l();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.h m() {
        return super.m();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ ras n() {
        return super.n();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ xcs o() {
        return super.o();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ wis p() {
        return super.p();
    }

    @Override // com.oplus.aiunit.vision.nlr
    public final boolean v() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<AbstractSafeParcelable> x(int i) throws Throwable {
        SQLiteDatabase sQLiteDatabaseF;
        Cursor cursorQuery;
        String str;
        String[] strArr;
        Parcel parcelObtain;
        zzno zznoVarCreateFromParcel;
        zzac zzacVarCreateFromParcel;
        i();
        Cursor cursor = null;
        if (this.d) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (G()) {
            int i2 = 5;
            for (int i3 = 0; i3 < 5; i3++) {
                try {
                    sQLiteDatabaseF = F();
                    if (sQLiteDatabaseF == null) {
                        this.d = true;
                        if (sQLiteDatabaseF != null) {
                            sQLiteDatabaseF.close();
                        }
                        return null;
                    }
                    try {
                        sQLiteDatabaseF.beginTransaction();
                        long jW = w(sQLiteDatabaseF);
                        long j = -1;
                        if (jW != -1) {
                            strArr = new String[]{String.valueOf(jW)};
                            str = "rowid<?";
                        } else {
                            str = null;
                            strArr = null;
                        }
                        cursorQuery = sQLiteDatabaseF.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                        while (cursorQuery.moveToNext()) {
                            try {
                                j = cursorQuery.getLong(0);
                                int i4 = cursorQuery.getInt(1);
                                byte[] blob = cursorQuery.getBlob(2);
                                if (i4 == 0) {
                                    parcelObtain = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                            parcelObtain.setDataPosition(0);
                                            zzbf zzbfVarCreateFromParcel = zzbf.CREATOR.createFromParcel(parcelObtain);
                                            if (zzbfVarCreateFromParcel != null) {
                                                arrayList.add(zzbfVarCreateFromParcel);
                                            }
                                        } catch (SafeParcelReader.ParseException unused) {
                                            zzj().B().a("Failed to load event from local database");
                                            parcelObtain.recycle();
                                        }
                                    } finally {
                                    }
                                } else if (i4 == 1) {
                                    parcelObtain = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                            parcelObtain.setDataPosition(0);
                                            zznoVarCreateFromParcel = zzno.CREATOR.createFromParcel(parcelObtain);
                                        } catch (SafeParcelReader.ParseException unused2) {
                                            zzj().B().a("Failed to load user property from local database");
                                            parcelObtain.recycle();
                                            zznoVarCreateFromParcel = null;
                                        }
                                        if (zznoVarCreateFromParcel != null) {
                                            arrayList.add(zznoVarCreateFromParcel);
                                        }
                                    } finally {
                                    }
                                } else if (i4 == 2) {
                                    parcelObtain = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                            parcelObtain.setDataPosition(0);
                                            zzacVarCreateFromParcel = zzac.CREATOR.createFromParcel(parcelObtain);
                                        } catch (SafeParcelReader.ParseException unused3) {
                                            zzj().B().a("Failed to load conditional user property from local database");
                                            parcelObtain.recycle();
                                            zzacVarCreateFromParcel = null;
                                        }
                                        if (zzacVarCreateFromParcel != null) {
                                            arrayList.add(zzacVarCreateFromParcel);
                                        }
                                    } finally {
                                    }
                                } else if (i4 == 3) {
                                    zzj().G().a("Skipping app launch break");
                                } else {
                                    zzj().B().a("Unknown record type in local database");
                                }
                            } catch (SQLiteDatabaseLockedException unused4) {
                                SystemClock.sleep(i2);
                                i2 += 20;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseF != null) {
                                    sQLiteDatabaseF.close();
                                }
                            } catch (SQLiteFullException e) {
                                e = e;
                                zzj().B().b("Error reading entries from local database", e);
                                this.d = true;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseF != null) {
                                    sQLiteDatabaseF.close();
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                if (sQLiteDatabaseF != null) {
                                    try {
                                        if (sQLiteDatabaseF.inTransaction()) {
                                            sQLiteDatabaseF.endTransaction();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseF != null) {
                                            sQLiteDatabaseF.close();
                                        }
                                        throw th;
                                    }
                                }
                                zzj().B().b("Error reading entries from local database", e);
                                this.d = true;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseF != null) {
                                    sQLiteDatabaseF.close();
                                }
                            }
                        }
                        if (sQLiteDatabaseF.delete("messages", "rowid <= ?", new String[]{Long.toString(j)}) < arrayList.size()) {
                            zzj().B().a("Fewer entries removed from local database than expected");
                        }
                        sQLiteDatabaseF.setTransactionSuccessful();
                        sQLiteDatabaseF.endTransaction();
                        cursorQuery.close();
                        sQLiteDatabaseF.close();
                    } catch (SQLiteDatabaseLockedException unused5) {
                        cursorQuery = null;
                    } catch (SQLiteFullException e3) {
                        e = e3;
                        cursorQuery = null;
                    } catch (SQLiteException e4) {
                        e = e4;
                        cursorQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor != null) {
                        }
                        if (sQLiteDatabaseF != null) {
                        }
                        throw th;
                    }
                } catch (SQLiteDatabaseLockedException unused6) {
                    sQLiteDatabaseF = null;
                    cursorQuery = null;
                } catch (SQLiteFullException e5) {
                    e = e5;
                    sQLiteDatabaseF = null;
                    cursorQuery = null;
                } catch (SQLiteException e6) {
                    e = e6;
                    sQLiteDatabaseF = null;
                    cursorQuery = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabaseF = null;
                }
            }
            zzj().G().a("Failed to read events from database in reasonable time");
            return null;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015b  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y(int i, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseF;
        boolean z;
        boolean z2;
        ?? RawQuery;
        boolean z3;
        Object obj;
        boolean z4;
        Object obj2;
        boolean z5;
        boolean z6;
        i();
        ?? r2 = 0;
        if (this.d) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put("entry", bArr);
        int i2 = 0;
        int i3 = 5;
        for (int i4 = 5; i2 < i4; i4 = 5) {
            Cursor cursor = null;
            cursor = null;
            cursor = null;
            cursor = null;
            cursor = null;
            Cursor cursor2 = null;
            Cursor cursor3 = null;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseF = F();
            } catch (SQLiteDatabaseLockedException unused) {
                z = r2;
                sQLiteDatabaseF = null;
            } catch (SQLiteFullException e) {
                e = e;
                z = r2;
                sQLiteDatabaseF = null;
            } catch (SQLiteException e2) {
                e = e2;
                z = r2;
                z2 = true;
                RawQuery = 0;
            } catch (Throwable th) {
                th = th;
                sQLiteDatabaseF = null;
            }
            if (sQLiteDatabaseF != null) {
                try {
                    try {
                        sQLiteDatabaseF.beginTransaction();
                        RawQuery = sQLiteDatabaseF.rawQuery("select count(1) from messages", null);
                        if (RawQuery != 0) {
                            try {
                                try {
                                    try {
                                        long j = RawQuery.moveToFirst() ? RawQuery.getLong(r2) : 0L;
                                        if (j >= SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) {
                                            try {
                                                zzj().B().a("Data loss, local db full");
                                                long j2 = 100001 - j;
                                                long jDelete = sQLiteDatabaseF.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                                if (jDelete != j2) {
                                                    z5 = r2;
                                                    try {
                                                        try {
                                                            z2 = true;
                                                        } catch (SQLiteDatabaseLockedException unused2) {
                                                            cursor2 = RawQuery;
                                                            z = z5;
                                                            SystemClock.sleep(i3);
                                                            i3 += 20;
                                                            if (cursor2 != null) {
                                                                cursor2.close();
                                                            }
                                                            if (sQLiteDatabaseF == null) {
                                                                sQLiteDatabaseF.close();
                                                            }
                                                            i2++;
                                                            r2 = z;
                                                        }
                                                        try {
                                                            zzj().B().d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                                            z5 = z5;
                                                        } catch (SQLiteFullException e3) {
                                                            e = e3;
                                                            z6 = z5;
                                                            cursor3 = RawQuery;
                                                            z = z6;
                                                            zzj().B().b("Error writing entry; local database full", e);
                                                            this.d = true;
                                                            if (cursor3 != null) {
                                                            }
                                                            if (sQLiteDatabaseF == null) {
                                                            }
                                                            i2++;
                                                            r2 = z;
                                                        } catch (SQLiteException e4) {
                                                            e = e4;
                                                            obj2 = RawQuery;
                                                            z4 = z5;
                                                            sQLiteDatabase = sQLiteDatabaseF;
                                                            RawQuery = obj2;
                                                            z = z4;
                                                            if (sQLiteDatabase != null) {
                                                            }
                                                            zzj().B().b("Error writing entry to local database", e);
                                                            this.d = z2;
                                                            if (RawQuery != 0) {
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                            }
                                                            i2++;
                                                            r2 = z;
                                                        }
                                                    } catch (SQLiteFullException e5) {
                                                        e = e5;
                                                        z6 = z5;
                                                        cursor3 = RawQuery;
                                                        z = z6;
                                                        zzj().B().b("Error writing entry; local database full", e);
                                                        this.d = true;
                                                        if (cursor3 != null) {
                                                        }
                                                        if (sQLiteDatabaseF == null) {
                                                        }
                                                        i2++;
                                                        r2 = z;
                                                    } catch (SQLiteException e6) {
                                                        e = e6;
                                                        obj = RawQuery;
                                                        z3 = z5;
                                                        z2 = true;
                                                        obj2 = obj;
                                                        z4 = z3;
                                                        sQLiteDatabase = sQLiteDatabaseF;
                                                        RawQuery = obj2;
                                                        z = z4;
                                                        if (sQLiteDatabase != null) {
                                                        }
                                                        zzj().B().b("Error writing entry to local database", e);
                                                        this.d = z2;
                                                        if (RawQuery != 0) {
                                                        }
                                                        if (sQLiteDatabase != null) {
                                                        }
                                                        i2++;
                                                        r2 = z;
                                                    }
                                                } else {
                                                    z5 = r2;
                                                    z2 = true;
                                                }
                                            } catch (SQLiteFullException e7) {
                                                e = e7;
                                                z5 = r2;
                                            }
                                        }
                                        sQLiteDatabaseF.insertOrThrow("messages", null, contentValues);
                                        sQLiteDatabaseF.setTransactionSuccessful();
                                        sQLiteDatabaseF.endTransaction();
                                        if (RawQuery != 0) {
                                            RawQuery.close();
                                        }
                                        sQLiteDatabaseF.close();
                                        return z2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursor = RawQuery;
                                        if (cursor != null) {
                                        }
                                        if (sQLiteDatabaseF != null) {
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteFullException e8) {
                                    e = e8;
                                    z6 = r2;
                                    cursor3 = RawQuery;
                                    z = z6;
                                    zzj().B().b("Error writing entry; local database full", e);
                                    this.d = true;
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    if (sQLiteDatabaseF == null) {
                                        sQLiteDatabaseF.close();
                                    }
                                    i2++;
                                    r2 = z;
                                }
                            } catch (SQLiteDatabaseLockedException unused3) {
                                z5 = r2;
                                cursor2 = RawQuery;
                                z = z5;
                                SystemClock.sleep(i3);
                                i3 += 20;
                                if (cursor2 != null) {
                                }
                                if (sQLiteDatabaseF == null) {
                                }
                                i2++;
                                r2 = z;
                            } catch (SQLiteException e9) {
                                e = e9;
                                z3 = r2;
                                obj = RawQuery;
                                z2 = true;
                                obj2 = obj;
                                z4 = z3;
                                sQLiteDatabase = sQLiteDatabaseF;
                                RawQuery = obj2;
                                z = z4;
                                if (sQLiteDatabase != null) {
                                }
                                zzj().B().b("Error writing entry to local database", e);
                                this.d = z2;
                                if (RawQuery != 0) {
                                }
                                if (sQLiteDatabase != null) {
                                }
                                i2++;
                                r2 = z;
                            }
                        }
                    } catch (SQLiteDatabaseLockedException unused4) {
                        z = r2;
                    }
                } catch (SQLiteFullException e10) {
                    e = e10;
                    z = r2;
                } catch (SQLiteException e11) {
                    e = e11;
                    z4 = r2;
                    z2 = true;
                    obj2 = null;
                }
                if (cursor != null) {
                    cursor.close();
                }
                if (sQLiteDatabaseF != null) {
                    sQLiteDatabaseF.close();
                }
                throw th;
            }
            try {
                try {
                    this.d = true;
                    if (sQLiteDatabaseF != null) {
                        sQLiteDatabaseF.close();
                    }
                    return r2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (SQLiteFullException e12) {
                e = e12;
                z = r2;
                zzj().B().b("Error writing entry; local database full", e);
                this.d = true;
                if (cursor3 != null) {
                }
                if (sQLiteDatabaseF == null) {
                }
                i2++;
                r2 = z;
            } catch (SQLiteException e13) {
                e = e13;
                z3 = r2;
                obj = null;
                z2 = true;
                obj2 = obj;
                z4 = z3;
                sQLiteDatabase = sQLiteDatabaseF;
                RawQuery = obj2;
                z = z4;
                if (sQLiteDatabase != null) {
                }
                zzj().B().b("Error writing entry to local database", e);
                this.d = z2;
                if (RawQuery != 0) {
                }
                if (sQLiteDatabase != null) {
                }
                i2++;
                r2 = z;
            }
            if (sQLiteDatabase != null) {
                try {
                    if (sQLiteDatabase.inTransaction()) {
                        sQLiteDatabase.endTransaction();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteDatabaseF = sQLiteDatabase;
                    cursor = RawQuery;
                    if (cursor != null) {
                    }
                    if (sQLiteDatabaseF != null) {
                    }
                    throw th;
                }
            }
            zzj().B().b("Error writing entry to local database", e);
            this.d = z2;
            if (RawQuery != 0) {
                RawQuery.close();
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
            }
            i2++;
            r2 = z;
        }
        boolean z7 = r2;
        zzj().F().a("Failed to write entry to local database");
        return z7;
    }

    public final boolean z(zzac zzacVar) {
        f();
        byte[] bArrL0 = lns.l0(zzacVar);
        if (bArrL0.length <= 131072) {
            return y(2, bArrL0);
        }
        zzj().D().a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ y93 zzb() {
        return super.zzb();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ bkq zzd() {
        return super.zzd();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ nkr zzj() {
        return super.zzj();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ ntr zzl() {
        return super.zzl();
    }
}
