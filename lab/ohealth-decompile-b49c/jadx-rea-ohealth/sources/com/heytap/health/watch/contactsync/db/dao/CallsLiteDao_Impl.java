package com.heytap.health.watch.contactsync.db.dao;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import com.heytap.health.watch.contactsync.db.dao.CallsLiteDao_Impl;
import com.oplus.aiunit.vision.pp2;
import com.oplus.aiunit.vision.x65;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watch/contactsync/db/dao/CallsLiteDao_Impl;", "Lcom/oplus/aiunit/vision/pp2;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "", "Lcom/oplus/aiunit/vision/x65;", "list", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "", "macAddress", "query", "(Ljava/lang/String;)Ljava/util/List;", "", "status", "", "syncTime", "b", "(Ljava/lang/String;IJ)I", "d", "c", "(Ljava/lang/String;)I", "Landroidx/room/RoomDatabase;", "Landroidx/room/EntityInsertAdapter;", "Landroidx/room/EntityInsertAdapter;", "__insertAdapterOfDbCallsLite", "contactsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CallsLiteDao_Impl implements pp2 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RoomDatabase __db;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EntityInsertAdapter<x65> __insertAdapterOfDbCallsLite;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/contactsync/db/dao/CallsLiteDao_Impl$a;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "contactsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.contactsync.db.dao.CallsLiteDao_Impl$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        public Companion() {
        }
    }

    public CallsLiteDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfDbCallsLite = new EntityInsertAdapter<x65>() { // from class: com.heytap.health.watch.contactsync.db.dao.CallsLiteDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, x65 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strF = entity.f();
                Intrinsics.checkNotNullExpressionValue(strF, "getMacAddress(...)");
                statement.mo4747bindText(1, strF);
                statement.mo4745bindLong(2, entity.d());
                String strG = entity.g();
                if (strG == null) {
                    statement.mo4746bindNull(3);
                } else {
                    statement.mo4747bindText(3, strG);
                }
                statement.mo4745bindLong(4, entity.c());
                statement.mo4745bindLong(5, entity.e());
                statement.mo4745bindLong(6, entity.getStatus());
                statement.mo4745bindLong(7, entity.h());
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT OR REPLACE INTO `calls_lite` (`mac_address`,`calls_id`,`number`,`date`,`last_modified`,`status`,`status_modify_time`) VALUES (?,?,?,?,?,?,?)";
            }
        };
    }

    public static final int j(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.step();
            int totalChangedRows = SQLiteConnectionUtil.getTotalChangedRows(_connection);
            sQLiteStatementPrepare.close();
            return totalChangedRows;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final int k(String str, String str2, int i, long j, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.step();
            int totalChangedRows = SQLiteConnectionUtil.getTotalChangedRows(_connection);
            sQLiteStatementPrepare.close();
            return totalChangedRows;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final Unit l(CallsLiteDao_Impl callsLiteDao_Impl, List list, SQLiteConnection _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        callsLiteDao_Impl.__insertAdapterOfDbCallsLite.insert(_connection, list);
        return Unit.INSTANCE;
    }

    public static final List m(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "calls_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "number");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_modified");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "status");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "status_modify_time");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                x65 x65Var = new x65(sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                x65Var.k(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                x65Var.i(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                x65Var.j(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                x65Var.a((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                x65Var.b(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                arrayList.add(x65Var);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final int n(String str, int i, String str2, long j, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.step();
            int totalChangedRows = SQLiteConnectionUtil.getTotalChangedRows(_connection);
            sQLiteStatementPrepare.close();
            return totalChangedRows;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.pp2
    public void a(@NotNull final List<x65> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.tp2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallsLiteDao_Impl.l(this.i, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pp2
    public int b(@Nullable final String macAddress, final int status, final long syncTime) {
        final String str = "update calls_lite set status = ? where mac_address = ? and status_modify_time = ?";
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rp2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CallsLiteDao_Impl.n(str, status, macAddress, syncTime, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pp2
    public int c(@Nullable final String macAddress) {
        final String str = "delete from calls_lite where mac_address = ?";
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qp2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CallsLiteDao_Impl.j(str, macAddress, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pp2
    public int d(@Nullable final String macAddress, final int status, final long syncTime) {
        final String str = "delete from calls_lite where mac_address = ? and status = ? and status_modify_time = ?";
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.sp2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CallsLiteDao_Impl.k(str, macAddress, status, syncTime, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pp2
    @Nullable
    public List<x65> query(@Nullable final String macAddress) {
        final String str = "select * from calls_lite where mac_address =? order by date DESC";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.up2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallsLiteDao_Impl.m(str, macAddress, (SQLiteConnection) obj);
            }
        });
    }
}
