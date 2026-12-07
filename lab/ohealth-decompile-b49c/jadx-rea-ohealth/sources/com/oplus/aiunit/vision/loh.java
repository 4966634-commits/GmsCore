package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.oplus.aiunit.vision.i07;
import com.oplus.aiunit.vision.l93;
import com.oplus.aiunit.vision.zhm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@WorkerThread
/* loaded from: classes9.dex */
public class loh implements o07, zhm, f93 {
    public static final hx6 n = hx6.b("proto");
    public final xqh i;
    public final aa3 j;
    public final aa3 k;
    public final p07 l;
    public final v2f<String> m;

    public interface b<T, U> {
        U apply(T t);
    }

    public static class c {
        public final String a;
        public final String b;

        public c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public interface d<T> {
        T a();
    }

    public loh(aa3 aa3Var, aa3 aa3Var2, p07 p07Var, xqh xqhVar, v2f<String> v2fVar) {
        this.i = xqhVar;
        this.j = aa3Var;
        this.k = aa3Var2;
        this.l = p07Var;
        this.m = v2fVar;
    }

    public static /* synthetic */ Object A0(loh lohVar, SQLiteDatabase sQLiteDatabase) {
        lohVar.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + lohVar.j.getTime()).execute();
        return null;
    }

    public static /* synthetic */ l93 B0(final loh lohVar, String str, final Map map, final l93.a aVar, SQLiteDatabase sQLiteDatabase) {
        lohVar.getClass();
        return (l93) Y0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: com.oplus.aiunit.vision.znh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.q0(this.a, map, aVar, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Long C0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ dgn D0(final long j, SQLiteDatabase sQLiteDatabase) {
        return (dgn) Y0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: com.oplus.aiunit.vision.coh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.S(j, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ dgn S(long j, Cursor cursor) {
        cursor.moveToNext();
        return dgn.c().c(cursor.getLong(0)).b(j).a();
    }

    public static byte[] S0(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public static /* synthetic */ List T(loh lohVar, eun eunVar, SQLiteDatabase sQLiteDatabase) {
        List<iee> listQ0 = lohVar.Q0(sQLiteDatabase, eunVar, lohVar.l.d());
        for (Priority priority : Priority.values()) {
            if (priority != eunVar.d()) {
                int iD = lohVar.l.d() - listQ0.size();
                if (iD <= 0) {
                    break;
                }
                listQ0.addAll(lohVar.Q0(sQLiteDatabase, eunVar.f(priority), iD));
            }
        }
        return lohVar.P0(listQ0, lohVar.R0(sQLiteDatabase, listQ0));
    }

    public static /* synthetic */ List W(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(eun.a().b(cursor.getString(1)).d(xxe.b(cursor.getInt(2))).c(S0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static hx6 W0(@Nullable String str) {
        return str == null ? n : hx6.b(str);
    }

    public static String X0(Iterable<iee> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<iee> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().c());
            if (it.hasNext()) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static /* synthetic */ Object Y(loh lohVar, Cursor cursor) {
        lohVar.getClass();
        while (cursor.moveToNext()) {
            lohVar.C(cursor.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    @VisibleForTesting
    public static <T> T Y0(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ SQLiteDatabase f0(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    public static /* synthetic */ Object g0(loh lohVar, Cursor cursor) {
        lohVar.getClass();
        while (cursor.moveToNext()) {
            lohVar.C(cursor.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object l0(final loh lohVar, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        lohVar.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        Y0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: com.oplus.aiunit.vision.tnh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.Y(this.a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Boolean m0(loh lohVar, eun eunVar, SQLiteDatabase sQLiteDatabase) {
        Long lM0 = lohVar.M0(sQLiteDatabase, eunVar);
        return lM0 == null ? Boolean.FALSE : (Boolean) Y0(lohVar.I0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM0.toString()}), new b() { // from class: com.oplus.aiunit.vision.snh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    public static /* synthetic */ Object n0(long j, eun eunVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{eunVar.b(), String.valueOf(xxe.a(eunVar.d()))}) < 1) {
            contentValues.put("backend_name", eunVar.b());
            contentValues.put("priority", Integer.valueOf(xxe.a(eunVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ byte[] o0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    public static /* synthetic */ List p0(SQLiteDatabase sQLiteDatabase) {
        return (List) Y0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: com.oplus.aiunit.vision.ioh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.W((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ l93 q0(loh lohVar, Map map, l93.a aVar, Cursor cursor) {
        lohVar.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason reasonE0 = lohVar.E0(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(LogEventDropped.c().c(reasonE0).b(j).a());
        }
        lohVar.T0(aVar, map);
        aVar.e(lohVar.L0());
        aVar.d(lohVar.J0());
        aVar.c(lohVar.m.get());
        return aVar.b();
    }

    public static /* synthetic */ Long s0(loh lohVar, i07 i07Var, eun eunVar, SQLiteDatabase sQLiteDatabase) {
        if (lohVar.O0()) {
            lohVar.C(1L, LogEventDropped.Reason.CACHE_FULL, i07Var.j());
            return -1L;
        }
        long jG0 = lohVar.G0(sQLiteDatabase, eunVar);
        int iE = lohVar.l.e();
        byte[] bArrA = i07Var.e().a();
        boolean z = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jG0));
        contentValues.put("transport_name", i07Var.j());
        contentValues.put("timestamp_ms", Long.valueOf(i07Var.f()));
        contentValues.put("uptime_ms", Long.valueOf(i07Var.k()));
        contentValues.put("payload_encoding", i07Var.e().b().a());
        contentValues.put("code", i07Var.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put("payload", z ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            int iCeil = (int) Math.ceil(bArrA.length / iE);
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i - 1) * iE, Math.min(i * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : i07Var.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    public static /* synthetic */ Object t0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Long u0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ Object v0(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ Object w0(String str, LogEventDropped.Reason reason, long j, SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (((Boolean) Y0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new b() { // from class: com.oplus.aiunit.vision.xnh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(reason.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    public static /* synthetic */ Object x0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ Integer y0(final loh lohVar, long j, SQLiteDatabase sQLiteDatabase) {
        lohVar.getClass();
        String[] strArr = {String.valueOf(j)};
        Y0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: com.oplus.aiunit.vision.qnh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.g0(this.a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object z0(loh lohVar, List list, eun eunVar, Cursor cursor) {
        lohVar.getClass();
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            i07.a aVarK = i07.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                aVarK.h(new kw6(W0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new kw6(W0(cursor.getString(4)), lohVar.U0(j)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(iee.a(j, eunVar, aVarK.d()));
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.f93
    public l93 B() {
        final l93.a aVarE = l93.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (l93) N0(new b() { // from class: com.oplus.aiunit.vision.rnh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.B0(this.a, str, map, aVarE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.f93
    public void C(final long j, final LogEventDropped.Reason reason, final String str) {
        N0(new b() { // from class: com.oplus.aiunit.vision.pnh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.w0(str, reason, j, (SQLiteDatabase) obj);
            }
        });
    }

    public final LogEventDropped.Reason E0(int i) {
        LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
        if (i == reason.getNumber()) {
            return reason;
        }
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (i == reason2.getNumber()) {
            return reason2;
        }
        LogEventDropped.Reason reason3 = LogEventDropped.Reason.CACHE_FULL;
        if (i == reason3.getNumber()) {
            return reason3;
        }
        LogEventDropped.Reason reason4 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (i == reason4.getNumber()) {
            return reason4;
        }
        LogEventDropped.Reason reason5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (i == reason5.getNumber()) {
            return reason5;
        }
        LogEventDropped.Reason reason6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (i == reason6.getNumber()) {
            return reason6;
        }
        LogEventDropped.Reason reason7 = LogEventDropped.Reason.SERVER_ERROR;
        if (i == reason7.getNumber()) {
            return reason7;
        }
        x2b.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return reason;
    }

    @Override // com.oplus.aiunit.vision.o07
    @Nullable
    public iee F(final eun eunVar, final i07 i07Var) {
        x2b.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", eunVar.d(), i07Var.j(), eunVar.b());
        long jLongValue = ((Long) N0(new b() { // from class: com.oplus.aiunit.vision.lnh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.s0(this.a, i07Var, eunVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return iee.a(jLongValue, eunVar, i07Var);
    }

    public final void F0(final SQLiteDatabase sQLiteDatabase) {
        V0(new d() { // from class: com.oplus.aiunit.vision.knh
            @Override // com.oplus.aiunit.vision.loh.d
            public final Object a() {
                return loh.t0(sQLiteDatabase);
            }
        }, new b() { // from class: com.oplus.aiunit.vision.vnh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.v0((Throwable) obj);
            }
        });
    }

    public final long G0(SQLiteDatabase sQLiteDatabase, eun eunVar) {
        Long lM0 = M0(sQLiteDatabase, eunVar);
        if (lM0 != null) {
            return lM0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", eunVar.b());
        contentValues.put("priority", Integer.valueOf(xxe.a(eunVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (eunVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(eunVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    @VisibleForTesting
    public long H0() {
        return K0() * getPageSize();
    }

    @Override // com.oplus.aiunit.vision.o07
    public void I(Iterable<iee> iterable) {
        if (iterable.iterator().hasNext()) {
            I0().compileStatement("DELETE FROM events WHERE _id in " + X0(iterable)).execute();
        }
    }

    @VisibleForTesting
    public SQLiteDatabase I0() {
        final xqh xqhVar = this.i;
        Objects.requireNonNull(xqhVar);
        return (SQLiteDatabase) V0(new d() { // from class: com.oplus.aiunit.vision.doh
            @Override // com.oplus.aiunit.vision.loh.d
            public final Object a() {
                return xqhVar.getWritableDatabase();
            }
        }, new b() { // from class: com.oplus.aiunit.vision.eoh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.f0((Throwable) obj);
            }
        });
    }

    public final uf8 J0() {
        return uf8.b().b(qfl.c().b(H0()).c(p07.a.f()).a()).a();
    }

    @Override // com.oplus.aiunit.vision.o07
    public Iterable<eun> K() {
        return (Iterable) N0(new b() { // from class: com.oplus.aiunit.vision.foh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.p0((SQLiteDatabase) obj);
            }
        });
    }

    public final long K0() {
        return I0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    @Override // com.oplus.aiunit.vision.o07
    public boolean L(final eun eunVar) {
        return ((Boolean) N0(new b() { // from class: com.oplus.aiunit.vision.mnh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.m0(this.a, eunVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    public final dgn L0() {
        final long time = this.j.getTime();
        return (dgn) N0(new b() { // from class: com.oplus.aiunit.vision.boh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.D0(time, (SQLiteDatabase) obj);
            }
        });
    }

    @Nullable
    public final Long M0(SQLiteDatabase sQLiteDatabase, eun eunVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(eunVar.b(), String.valueOf(xxe.a(eunVar.d()))));
        if (eunVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(eunVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) Y0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: com.oplus.aiunit.vision.wnh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.u0((Cursor) obj);
            }
        });
    }

    @VisibleForTesting
    public <T> T N0(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseI0 = I0();
        sQLiteDatabaseI0.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseI0);
            sQLiteDatabaseI0.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseI0.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.o07
    public long O(eun eunVar) {
        return ((Long) Y0(I0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{eunVar.b(), String.valueOf(xxe.a(eunVar.d()))}), new b() { // from class: com.oplus.aiunit.vision.goh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.C0((Cursor) obj);
            }
        })).longValue();
    }

    public final boolean O0() {
        return K0() * getPageSize() >= this.l.f();
    }

    public final List<iee> P0(List<iee> list, Map<Long, Set<c>> map) {
        ListIterator<iee> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            iee next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                i07.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.a, cVar.b);
                }
                listIterator.set(iee.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    public final List<iee> Q0(SQLiteDatabase sQLiteDatabase, final eun eunVar, int i) {
        final ArrayList arrayList = new ArrayList();
        Long lM0 = M0(sQLiteDatabase, eunVar);
        if (lM0 == null) {
            return arrayList;
        }
        Y0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lM0.toString()}, null, null, null, String.valueOf(i)), new b() { // from class: com.oplus.aiunit.vision.unh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.z0(this.a, arrayList, eunVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    public final Map<Long, Set<c>> R0(SQLiteDatabase sQLiteDatabase, List<iee> list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).c());
            if (i < list.size() - 1) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
        }
        sb.append(')');
        Y0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: com.oplus.aiunit.vision.ynh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.x0(map, (Cursor) obj);
            }
        });
        return map;
    }

    public final void T0(l93.a aVar, Map<String, List<LogEventDropped>> map) {
        for (Map.Entry<String, List<LogEventDropped>> entry : map.entrySet()) {
            aVar.a(o1b.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    public final byte[] U0(long j) {
        return (byte[]) Y0(I0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new b() { // from class: com.oplus.aiunit.vision.aoh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.o0((Cursor) obj);
            }
        });
    }

    public final <T> T V0(d<T> dVar, b<Throwable, T> bVar) {
        long time = this.k.getTime();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.k.getTime() >= this.l.b() + time) {
                    return bVar.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o07
    public void Z(Iterable<iee> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + X0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            N0(new b() { // from class: com.oplus.aiunit.vision.joh
                @Override // com.oplus.aiunit.vision.loh.b
                public final Object apply(Object obj) {
                    return loh.l0(this.a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.o07
    public int cleanUp() {
        final long time = this.j.getTime() - this.l.c();
        return ((Integer) N0(new b() { // from class: com.oplus.aiunit.vision.hoh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.y0(this.a, time, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.i.close();
    }

    public final long getPageSize() {
        return I0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    @Override // com.oplus.aiunit.vision.f93
    public void h() {
        N0(new b() { // from class: com.oplus.aiunit.vision.onh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.A0(this.a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o07
    public void k0(final eun eunVar, final long j) {
        N0(new b() { // from class: com.oplus.aiunit.vision.nnh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.n0(j, eunVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.zhm
    public <T> T v(zhm.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseI0 = I0();
        F0(sQLiteDatabaseI0);
        try {
            T tExecute = aVar.execute();
            sQLiteDatabaseI0.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseI0.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.o07
    public Iterable<iee> w(final eun eunVar) {
        return (Iterable) N0(new b() { // from class: com.oplus.aiunit.vision.koh
            @Override // com.oplus.aiunit.vision.loh.b
            public final Object apply(Object obj) {
                return loh.T(this.a, eunVar, (SQLiteDatabase) obj);
            }
        });
    }
}
