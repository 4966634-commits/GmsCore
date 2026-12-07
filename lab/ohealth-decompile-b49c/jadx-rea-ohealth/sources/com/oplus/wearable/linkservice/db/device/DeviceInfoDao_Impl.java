package com.oplus.wearable.linkservice.db.device;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.oplus.aiunit.vision.aw5;
import com.oplus.aiunit.vision.sx5;
import com.oplus.wearable.linkservice.db.device.DeviceInfoDao_Impl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/oplus/wearable/linkservice/db/device/DeviceInfoDao_Impl;", "Lcom/oplus/aiunit/vision/aw5;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "Lcom/oplus/aiunit/vision/sx5;", "info", "", "c", "(Lcom/oplus/aiunit/vision/sx5;)J", "", "nodeId", "d", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/sx5;", "", "b", "()Ljava/util/List;", "", "delete", "(Ljava/lang/String;)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/room/RoomDatabase;", "Landroidx/room/EntityInsertAdapter;", "Landroidx/room/EntityInsertAdapter;", "__insertAdapterOfDeviceInfoT", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__deleteAdapterOfDeviceInfoT", "__updateAdapterOfDeviceInfoT", "e", "wearableservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class DeviceInfoDao_Impl implements aw5 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RoomDatabase __db;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EntityInsertAdapter<sx5> __insertAdapterOfDeviceInfoT;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<sx5> __deleteAdapterOfDeviceInfoT;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<sx5> __updateAdapterOfDeviceInfoT;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/wearable/linkservice/db/device/DeviceInfoDao_Impl$a;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "wearableservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.wearable.linkservice.db.device.DeviceInfoDao_Impl$a, reason: from kotlin metadata */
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

    public DeviceInfoDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfDeviceInfoT = new EntityInsertAdapter<sx5>() { // from class: com.oplus.wearable.linkservice.db.device.DeviceInfoDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, sx5 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4745bindLong(1, entity.b());
                String strE = entity.e();
                if (strE == null) {
                    statement.mo4746bindNull(2);
                } else {
                    statement.mo4747bindText(2, strE);
                }
                statement.mo4745bindLong(3, entity.f());
                String strC = entity.c();
                if (strC == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, strC);
                }
                statement.mo4745bindLong(5, entity.d());
                String strG = entity.g();
                if (strG == null) {
                    statement.mo4746bindNull(6);
                } else {
                    statement.mo4747bindText(6, strG);
                }
                statement.mo4745bindLong(7, entity.h());
                String strA = entity.a();
                if (strA == null) {
                    statement.mo4746bindNull(8);
                } else {
                    statement.mo4747bindText(8, strA);
                }
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT OR REPLACE INTO `device_info` (`_id`,`node_id`,`product_type`,`main_mac`,`main_type`,`stub_mac`,`stub_type`,`encrypt_key`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfDeviceInfoT = new EntityDeleteOrUpdateAdapter<sx5>() { // from class: com.oplus.wearable.linkservice.db.device.DeviceInfoDao_Impl.2
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, sx5 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4745bindLong(1, entity.b());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "DELETE FROM `device_info` WHERE `_id` = ?";
            }
        };
        this.__updateAdapterOfDeviceInfoT = new EntityDeleteOrUpdateAdapter<sx5>() { // from class: com.oplus.wearable.linkservice.db.device.DeviceInfoDao_Impl.3
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, sx5 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4745bindLong(1, entity.b());
                String strE = entity.e();
                if (strE == null) {
                    statement.mo4746bindNull(2);
                } else {
                    statement.mo4747bindText(2, strE);
                }
                statement.mo4745bindLong(3, entity.f());
                String strC = entity.c();
                if (strC == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, strC);
                }
                statement.mo4745bindLong(5, entity.d());
                String strG = entity.g();
                if (strG == null) {
                    statement.mo4746bindNull(6);
                } else {
                    statement.mo4747bindText(6, strG);
                }
                statement.mo4745bindLong(7, entity.h());
                String strA = entity.a();
                if (strA == null) {
                    statement.mo4746bindNull(8);
                } else {
                    statement.mo4747bindText(8, strA);
                }
                statement.mo4745bindLong(9, entity.b());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "UPDATE OR ABORT `device_info` SET `_id` = ?,`node_id` = ?,`product_type` = ?,`main_mac` = ?,`main_type` = ?,`stub_mac` = ?,`stub_type` = ?,`encrypt_key` = ? WHERE `_id` = ?";
            }
        };
    }

    public static final int h(String str, String str2, SQLiteConnection _connection) {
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

    public static final long i(DeviceInfoDao_Impl deviceInfoDao_Impl, sx5 sx5Var, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return deviceInfoDao_Impl.__insertAdapterOfDeviceInfoT.insertAndReturnId(_connection, sx5Var);
    }

    public static final List j(String str, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "node_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "product_type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "main_mac");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "main_type");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stub_mac");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stub_type");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "encrypt_key");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                sx5 sx5Var = new sx5();
                sx5Var.j((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                sx5Var.m(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                sx5Var.n((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                sx5Var.k(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                sx5Var.l((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                sx5Var.o(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                sx5Var.p((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                }
                sx5Var.i(text);
                arrayList.add(sx5Var);
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static final sx5 k(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "node_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "product_type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "main_mac");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "main_type");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stub_mac");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stub_type");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "encrypt_key");
            sx5 sx5Var = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                sx5 sx5Var2 = new sx5();
                sx5Var2.j((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                sx5Var2.m(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                sx5Var2.n((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                sx5Var2.k(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                sx5Var2.l((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                sx5Var2.o(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                sx5Var2.p((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                }
                sx5Var2.i(text);
                sx5Var = sx5Var2;
            }
            sQLiteStatementPrepare.close();
            return sx5Var;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.aw5
    @Nullable
    public List<sx5> b() {
        final String str = "SELECT * FROM device_info";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.cw5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceInfoDao_Impl.j(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aw5
    public long c(@Nullable final sx5 info) {
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.hw5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(DeviceInfoDao_Impl.i(this.i, info, (SQLiteConnection) obj));
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.aw5
    @Nullable
    public sx5 d(@Nullable final String nodeId) {
        final String str = "SELECT * FROM device_info WHERE NODE_ID=?";
        return (sx5) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gw5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceInfoDao_Impl.k(str, nodeId, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aw5
    public int delete(@Nullable final String nodeId) {
        final String str = "DELETE FROM device_info WHERE NODE_ID=?";
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ew5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(DeviceInfoDao_Impl.h(str, nodeId, (SQLiteConnection) obj));
            }
        })).intValue();
    }
}
