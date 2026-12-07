package com.heytap.health.watch.contactsync.db.dao;

import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import com.heytap.health.watch.contactsync.db.dao.ContactLiteDao_Impl;
import com.oplus.aiunit.vision.a24;
import com.oplus.aiunit.vision.a75;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\u00182\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001d\u001a\u00020\u00182\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00182\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/watch/contactsync/db/dao/ContactLiteDao_Impl;", "Lcom/oplus/aiunit/vision/a24;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "", "Lcom/oplus/aiunit/vision/a75;", "list", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "", "macAddress", "query", "(Ljava/lang/String;)Ljava/util/List;", "", "contactId", "f", "(Ljava/lang/String;J)Lcom/oplus/aiunit/vision/a75;", "Landroidx/lifecycle/LiveData;", "", "d", "(Ljava/lang/String;)Landroidx/lifecycle/LiveData;", "", "status", "syncTime", "b", "(Ljava/lang/String;IJ)I", "e", "c", "(Ljava/lang/String;)I", "Landroidx/room/RoomDatabase;", "Landroidx/room/EntityInsertAdapter;", "Landroidx/room/EntityInsertAdapter;", "__insertAdapterOfDbContactLite", "contactsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContactLiteDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactLiteDao_Impl.kt\ncom/heytap/health/watch/contactsync/db/dao/ContactLiteDao_Impl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n1#2:266\n*E\n"})
/* loaded from: classes2.dex */
public final class ContactLiteDao_Impl implements a24 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RoomDatabase __db;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EntityInsertAdapter<a75> __insertAdapterOfDbContactLite;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/contactsync/db/dao/ContactLiteDao_Impl$a;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "contactsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.contactsync.db.dao.ContactLiteDao_Impl$a, reason: from kotlin metadata */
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

    public ContactLiteDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfDbContactLite = new EntityInsertAdapter<a75>() { // from class: com.heytap.health.watch.contactsync.db.dao.ContactLiteDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, a75 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strF = entity.f();
                Intrinsics.checkNotNullExpressionValue(strF, "getMacAddress(...)");
                statement.mo4747bindText(1, strF);
                statement.mo4745bindLong(2, entity.c());
                statement.mo4745bindLong(3, entity.e());
                String strD = entity.d();
                if (strD == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, strD);
                }
                statement.mo4745bindLong(5, entity.getStatus());
                statement.mo4745bindLong(6, entity.g());
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT OR REPLACE INTO `contact_lite` (`mac_address`,`contact_id`,`contact_last_updated_timestamp`,`contact_last_md5`,`status`,`status_modify_time`) VALUES (?,?,?,?,?,?)";
            }
        };
    }

    public static final int n(String str, String str2, SQLiteConnection _connection) {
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

    public static final int o(String str, String str2, int i, long j, SQLiteConnection _connection) {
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

    public static final Unit p(ContactLiteDao_Impl contactLiteDao_Impl, List list, SQLiteConnection _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        contactLiteDao_Impl.__insertAdapterOfDbContactLite.insert(_connection, list);
        return Unit.INSTANCE;
    }

    public static final Boolean q(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        boolean z = true;
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            Boolean boolValueOf = null;
            if (sQLiteStatementPrepare.step()) {
                Integer numValueOf = sQLiteStatementPrepare.isNull(0) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(0));
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
            }
            sQLiteStatementPrepare.close();
            return boolValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final List r(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "contact_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "contact_last_updated_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "contact_last_md5");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "status");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "status_modify_time");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                a75 a75Var = new a75(sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                a75Var.i(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                a75Var.h(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                a75Var.a((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                a75Var.b(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                arrayList.add(a75Var);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final a75 s(String str, String str2, long j, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "contact_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "contact_last_updated_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "contact_last_md5");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "status");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "status_modify_time");
            a75 a75Var = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                a75 a75Var2 = new a75(sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                a75Var2.i(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                a75Var2.h(text);
                a75Var2.a((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                a75Var2.b(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                a75Var = a75Var2;
            }
            sQLiteStatementPrepare.close();
            return a75Var;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final int t(String str, int i, String str2, long j, SQLiteConnection _connection) {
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

    @Override // com.oplus.aiunit.vision.a24
    public void a(@Nullable final List<a75> list) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.e24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactLiteDao_Impl.p(this.i, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a24
    public int b(@Nullable final String macAddress, final int status, final long syncTime) {
        final String str = "update contact_lite set status = ? where mac_address = ? and status_modify_time = ?";
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.h24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(ContactLiteDao_Impl.t(str, status, macAddress, syncTime, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.a24
    public int c(@Nullable final String macAddress) {
        final String str = "delete from contact_lite where mac_address = ?";
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.b24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(ContactLiteDao_Impl.n(str, macAddress, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.a24
    @Nullable
    public LiveData<Boolean> d(@Nullable final String macAddress) {
        final String str = "select count(*) = 0 from contact_lite where mac_address =? and status <> 0";
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"contact_lite"}, false, new Function1() { // from class: com.oplus.aiunit.vision.d24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactLiteDao_Impl.q(str, macAddress, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a24
    public int e(@Nullable final String macAddress, final int status, final long syncTime) {
        final String str = "delete from contact_lite where mac_address = ? and status = ? and status_modify_time = ?";
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.c24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(ContactLiteDao_Impl.o(str, macAddress, status, syncTime, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.a24
    @Nullable
    public a75 f(@Nullable final String macAddress, final long contactId) {
        final String str = "select * from contact_lite where mac_address =? and contact_id=?";
        return (a75) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.f24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactLiteDao_Impl.s(str, macAddress, contactId, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a24
    @Nullable
    public List<a75> query(@Nullable final String macAddress) {
        final String str = "select * from contact_lite where mac_address =? order by contact_id asc";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.g24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactLiteDao_Impl.r(str, macAddress, (SQLiteConnection) obj);
            }
        });
    }
}
