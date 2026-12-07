package com.heytap.health.watch.contactsync.db.dao;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.health.watch.contactsync.db.dao.SelectContactLiteDao_Impl;
import com.oplus.aiunit.vision.azh;
import com.oplus.aiunit.vision.bn4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\r2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0017\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u0016\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/heytap/health/watch/contactsync/db/dao/SelectContactLiteDao_Impl;", "Lcom/oplus/aiunit/vision/azh;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "", "Lcom/oplus/aiunit/vision/bn4;", "list", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "dbSelectContactLites", "", "v", "(Ljava/util/List;)I", "", "macAddress", "query", "(Ljava/lang/String;)Ljava/util/List;", "", "", "id", "w", "(Ljava/lang/String;[Ljava/lang/Long;)I", "x", "(Ljava/lang/String;)I", "Landroidx/room/RoomDatabase;", "Landroidx/room/EntityInsertAdapter;", "b", "Landroidx/room/EntityInsertAdapter;", "__insertAdapterOfDBSelectContactLite", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "c", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__updateAdapterOfDBSelectContactLite", "d", "contactsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class SelectContactLiteDao_Impl implements azh {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RoomDatabase __db;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EntityInsertAdapter<bn4> __insertAdapterOfDBSelectContactLite;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<bn4> __updateAdapterOfDBSelectContactLite;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/contactsync/db/dao/SelectContactLiteDao_Impl$a;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "contactsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.contactsync.db.dao.SelectContactLiteDao_Impl$a, reason: from kotlin metadata */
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

    public SelectContactLiteDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfDBSelectContactLite = new EntityInsertAdapter<bn4>() { // from class: com.heytap.health.watch.contactsync.db.dao.SelectContactLiteDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, bn4 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strB = entity.b();
                Intrinsics.checkNotNullExpressionValue(strB, "getMacAddress(...)");
                statement.mo4747bindText(1, strB);
                statement.mo4745bindLong(2, entity.a());
                String strC = entity.c();
                if (strC == null) {
                    statement.mo4746bindNull(3);
                } else {
                    statement.mo4747bindText(3, strC);
                }
                statement.mo4745bindLong(4, entity.d());
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT OR REPLACE INTO `selectcontact_lite` (`mac_address`,`contact_id`,`name`,`sort`) VALUES (?,?,?,?)";
            }
        };
        this.__updateAdapterOfDBSelectContactLite = new EntityDeleteOrUpdateAdapter<bn4>() { // from class: com.heytap.health.watch.contactsync.db.dao.SelectContactLiteDao_Impl.2
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, bn4 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String strB = entity.b();
                Intrinsics.checkNotNullExpressionValue(strB, "getMacAddress(...)");
                statement.mo4747bindText(1, strB);
                statement.mo4745bindLong(2, entity.a());
                String strC = entity.c();
                if (strC == null) {
                    statement.mo4746bindNull(3);
                } else {
                    statement.mo4747bindText(3, strC);
                }
                statement.mo4745bindLong(4, entity.d());
                String strB2 = entity.b();
                Intrinsics.checkNotNullExpressionValue(strB2, "getMacAddress(...)");
                statement.mo4747bindText(5, strB2);
                statement.mo4745bindLong(6, entity.a());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "UPDATE OR ABORT `selectcontact_lite` SET `mac_address` = ?,`contact_id` = ?,`name` = ?,`sort` = ? WHERE `mac_address` = ? AND `contact_id` = ?";
            }
        };
    }

    public static final int g(String str, String str2, SQLiteConnection _connection) {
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

    public static final int h(String str, String str2, Long[] lArr, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i = 2;
            if (lArr == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = ArrayIteratorKt.iterator(lArr);
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    if (l == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i, l.longValue());
                    }
                    i++;
                }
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

    public static final Unit i(SelectContactLiteDao_Impl selectContactLiteDao_Impl, List list, SQLiteConnection _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        selectContactLiteDao_Impl.__insertAdapterOfDBSelectContactLite.insert(_connection, list);
        return Unit.INSTANCE;
    }

    public static final List j(String str, String str2, SQLiteConnection _connection) {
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.SORT);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                bn4 bn4Var = new bn4(sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                bn4Var.e(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                bn4Var.f((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                arrayList.add(bn4Var);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final int k(SelectContactLiteDao_Impl selectContactLiteDao_Impl, List list, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return selectContactLiteDao_Impl.__updateAdapterOfDBSelectContactLite.handleMultiple(_connection, list);
    }

    @Override // com.oplus.aiunit.vision.azh
    public void a(@Nullable final List<bn4> list) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.dzh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelectContactLiteDao_Impl.i(this.i, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.azh
    @Nullable
    public List<bn4> query(@Nullable final String macAddress) {
        final String str = "select * from selectcontact_lite where mac_address =? order by sort ASC";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bzh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelectContactLiteDao_Impl.j(str, macAddress, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.azh
    public int v(@Nullable final List<bn4> dbSelectContactLites) {
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ezh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(SelectContactLiteDao_Impl.k(this.i, dbSelectContactLites, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.azh
    public int w(@Nullable final String macAddress, @Nullable final Long[] id) {
        StringBuilder sb = new StringBuilder();
        sb.append("delete from selectcontact_lite where mac_address = ");
        sb.append("?");
        sb.append(" and contact_id in (");
        StringUtil.appendPlaceholders(sb, id == null ? 1 : id.length);
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.fzh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(SelectContactLiteDao_Impl.h(string, macAddress, id, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.azh
    public int x(@Nullable final String macAddress) {
        final String str = "delete from selectcontact_lite where mac_address = ?";
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.czh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(SelectContactLiteDao_Impl.g(str, macAddress, (SQLiteConnection) obj));
            }
        })).intValue();
    }
}
