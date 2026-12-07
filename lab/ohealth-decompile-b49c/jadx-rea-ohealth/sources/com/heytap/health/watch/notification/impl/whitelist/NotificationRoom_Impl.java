package com.heytap.health.watch.notification.impl.whitelist;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.InvalidationTracker;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.heytap.health.watch.notification.impl.whitelist.NotificationRoom_Impl;
import com.oplus.aiunit.vision.rzc;
import com.oplus.aiunit.vision.uwc;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001e¨\u0006#"}, d2 = {"Lcom/heytap/health/watch/notification/impl/whitelist/NotificationRoom_Impl;", "Lcom/heytap/health/watch/notification/impl/whitelist/NotificationRoom;", "<init>", "()V", "Landroidx/room/RoomOpenDelegate;", "createOpenDelegate", "()Landroidx/room/RoomOpenDelegate;", "Landroidx/room/InvalidationTracker;", "createInvalidationTracker", "()Landroidx/room/InvalidationTracker;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Landroidx/room/migration/AutoMigrationSpec;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Landroidx/room/migration/Migration;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/rzc;", "g", "()Lcom/oplus/aiunit/vision/rzc;", "Lkotlin/Lazy;", "k", "Lkotlin/Lazy;", "_notificationRoomDao", "Lcom/oplus/aiunit/vision/uwc;", CmcdData.STREAM_TYPE_LIVE, "_notificationCloudStatusDao", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationRoom_Impl extends NotificationRoom {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy<rzc> _notificationRoomDao = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.b0d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationRoom_Impl.k(this.i);
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy<uwc> _notificationCloudStatusDao = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.c0d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationRoom_Impl.j(this.i);
        }
    });

    public static final NotificationCloudStatusDao_Impl j(NotificationRoom_Impl notificationRoom_Impl) {
        return new NotificationCloudStatusDao_Impl(notificationRoom_Impl);
    }

    public static final NotificationRoomDao_Impl k(NotificationRoom_Impl notificationRoom_Impl) {
        return new NotificationRoomDao_Impl(notificationRoom_Impl);
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "notification_packages", "cloud_status");
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public List<Migration> createAutoMigrations(@NotNull Map<KClass<? extends AutoMigrationSpec>, ? extends AutoMigrationSpec> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "notification_packages", "cloud_status");
    }

    @Override // com.heytap.health.watch.notification.impl.whitelist.NotificationRoom
    @NotNull
    public rzc g() {
        return this._notificationRoomDao.getValue();
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public Set<KClass<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(rzc.class), NotificationRoomDao_Impl.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(uwc.class), NotificationCloudStatusDao_Impl.INSTANCE.a());
        return linkedHashMap;
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public RoomOpenDelegate createOpenDelegate() {
        return new RoomOpenDelegate() { // from class: com.heytap.health.watch.notification.impl.whitelist.NotificationRoom_Impl$createOpenDelegate$_openDelegate$1
            {
                super(3, "8621de8f9da7420420d99e324cec6c34", "d39a7c594e3961fbb8578626f5721d91");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection connection) throws Exception {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `notification_packages` (`packageName` TEXT NOT NULL, `appName` TEXT, `viewType` INTEGER NOT NULL, `appNamePy` TEXT, `isOpen` INTEGER NOT NULL, PRIMARY KEY(`packageName`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `cloud_status` (`devices` TEXT NOT NULL, `status` INTEGER NOT NULL, `setPassword` INTEGER NOT NULL, `secret` TEXT, PRIMARY KEY(`devices`))");
                SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8621de8f9da7420420d99e324cec6c34')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection connection) throws Exception {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `notification_packages`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `cloud_status`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onCreate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onOpen(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                this.a.internalInitInvalidationTracker(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPostMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPreMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                DBUtil.dropFtsSyncTriggers(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public RoomOpenDelegate.ValidationResult onValidateSchema(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("packageName", new TableInfo.Column("packageName", "TEXT", true, 1, null, 1));
                linkedHashMap.put("appName", new TableInfo.Column("appName", "TEXT", false, 0, null, 1));
                linkedHashMap.put("viewType", new TableInfo.Column("viewType", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("appNamePy", new TableInfo.Column("appNamePy", "TEXT", false, 0, null, 1));
                linkedHashMap.put("isOpen", new TableInfo.Column("isOpen", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("notification_packages", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                TableInfo.Companion companion = TableInfo.INSTANCE;
                TableInfo tableInfo2 = companion.read(connection, "notification_packages");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenDelegate.ValidationResult(false, "notification_packages(com.heytap.health.watch.notification.NotificationRoomBean).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("devices", new TableInfo.Column("devices", "TEXT", true, 1, null, 1));
                linkedHashMap2.put("status", new TableInfo.Column("status", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("setPassword", new TableInfo.Column("setPassword", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("secret", new TableInfo.Column("secret", "TEXT", false, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("cloud_status", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo4 = companion.read(connection, "cloud_status");
                if (tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenDelegate.ValidationResult(true, null);
                }
                return new RoomOpenDelegate.ValidationResult(false, "cloud_status(com.heytap.health.watch.notification.NotificationCloudStatusBean).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
            }
        };
    }
}
