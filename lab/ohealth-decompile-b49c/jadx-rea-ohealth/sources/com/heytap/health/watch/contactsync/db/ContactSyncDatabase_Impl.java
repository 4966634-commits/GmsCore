package com.heytap.health.watch.contactsync.db;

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
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.health.watch.contactsync.db.ContactSyncDatabase_Impl;
import com.heytap.health.watch.contactsync.db.dao.BlockedLiteDao_Impl;
import com.heytap.health.watch.contactsync.db.dao.CallsLiteDao_Impl;
import com.heytap.health.watch.contactsync.db.dao.ContactLiteDao_Impl;
import com.heytap.health.watch.contactsync.db.dao.SelectContactLiteDao_Impl;
import com.oplus.aiunit.vision.a24;
import com.oplus.aiunit.vision.azh;
import com.oplus.aiunit.vision.io1;
import com.oplus.aiunit.vision.pp2;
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
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00190%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001c0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010'R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010'¨\u0006."}, d2 = {"Lcom/heytap/health/watch/contactsync/db/ContactSyncDatabase_Impl;", "Lcom/heytap/health/watch/contactsync/db/ContactSyncDatabase;", "<init>", "()V", "Landroidx/room/RoomOpenDelegate;", "createOpenDelegate", "()Landroidx/room/RoomOpenDelegate;", "Landroidx/room/InvalidationTracker;", "createInvalidationTracker", "()Landroidx/room/InvalidationTracker;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Landroidx/room/migration/AutoMigrationSpec;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Landroidx/room/migration/Migration;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/a24;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/a24;", "Lcom/oplus/aiunit/vision/pp2;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/pp2;", "Lcom/oplus/aiunit/vision/io1;", "g", "()Lcom/oplus/aiunit/vision/io1;", "Lcom/oplus/aiunit/vision/azh;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/oplus/aiunit/vision/azh;", "Lkotlin/Lazy;", "j", "Lkotlin/Lazy;", "_contactLiteDao", "k", "_callsLiteDao", "_blockedLiteDao", CmcdData.OBJECT_TYPE_MANIFEST, "_selectContactLiteDao", "contactsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ContactSyncDatabase_Impl extends ContactSyncDatabase {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy<a24> _contactLiteDao = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.l34
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContactSyncDatabase_Impl.t(this.i);
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy<pp2> _callsLiteDao = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m34
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContactSyncDatabase_Impl.s(this.i);
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy<io1> _blockedLiteDao = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n34
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContactSyncDatabase_Impl.r(this.i);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy<azh> _selectContactLiteDao = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.o34
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContactSyncDatabase_Impl.u(this.i);
        }
    });

    public static final BlockedLiteDao_Impl r(ContactSyncDatabase_Impl contactSyncDatabase_Impl) {
        return new BlockedLiteDao_Impl(contactSyncDatabase_Impl);
    }

    public static final CallsLiteDao_Impl s(ContactSyncDatabase_Impl contactSyncDatabase_Impl) {
        return new CallsLiteDao_Impl(contactSyncDatabase_Impl);
    }

    public static final ContactLiteDao_Impl t(ContactSyncDatabase_Impl contactSyncDatabase_Impl) {
        return new ContactLiteDao_Impl(contactSyncDatabase_Impl);
    }

    public static final SelectContactLiteDao_Impl u(ContactSyncDatabase_Impl contactSyncDatabase_Impl) {
        return new SelectContactLiteDao_Impl(contactSyncDatabase_Impl);
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "contact_lite", "calls_lite", "blocked_lite", "selectcontact_lite");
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
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "contact_lite", "calls_lite", "blocked_lite", "selectcontact_lite");
    }

    @Override // com.heytap.health.watch.contactsync.db.ContactSyncDatabase
    @Nullable
    public io1 g() {
        return this._blockedLiteDao.getValue();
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
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(a24.class), ContactLiteDao_Impl.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(pp2.class), CallsLiteDao_Impl.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(io1.class), BlockedLiteDao_Impl.INSTANCE.a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(azh.class), SelectContactLiteDao_Impl.INSTANCE.a());
        return linkedHashMap;
    }

    @Override // com.heytap.health.watch.contactsync.db.ContactSyncDatabase
    @Nullable
    public pp2 h() {
        return this._callsLiteDao.getValue();
    }

    @Override // com.heytap.health.watch.contactsync.db.ContactSyncDatabase
    @Nullable
    public a24 i() {
        return this._contactLiteDao.getValue();
    }

    @Override // com.heytap.health.watch.contactsync.db.ContactSyncDatabase
    @Nullable
    public azh l() {
        return this._selectContactLiteDao.getValue();
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public RoomOpenDelegate createOpenDelegate() {
        return new RoomOpenDelegate() { // from class: com.heytap.health.watch.contactsync.db.ContactSyncDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(1, "d5e2b0f5fafead34b77e100b4d831ab1", "13cc7bd269abf6dcc195b837bb23b88c");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection connection) throws Exception {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `contact_lite` (`mac_address` TEXT NOT NULL, `contact_id` INTEGER NOT NULL, `contact_last_updated_timestamp` INTEGER NOT NULL, `contact_last_md5` TEXT, `status` INTEGER NOT NULL, `status_modify_time` INTEGER NOT NULL, PRIMARY KEY(`mac_address`, `contact_id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `calls_lite` (`mac_address` TEXT NOT NULL, `calls_id` INTEGER NOT NULL, `number` TEXT, `date` INTEGER NOT NULL, `last_modified` INTEGER NOT NULL, `status` INTEGER NOT NULL, `status_modify_time` INTEGER NOT NULL, PRIMARY KEY(`mac_address`, `calls_id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `blocked_lite` (`mac_address` TEXT NOT NULL, `blocked_id` INTEGER NOT NULL, `status` INTEGER NOT NULL, `original_number` TEXT, `status_modify_time` INTEGER NOT NULL, PRIMARY KEY(`mac_address`, `blocked_id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `selectcontact_lite` (`mac_address` TEXT NOT NULL, `contact_id` INTEGER NOT NULL, `name` TEXT, `sort` INTEGER NOT NULL, PRIMARY KEY(`mac_address`, `contact_id`))");
                SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd5e2b0f5fafead34b77e100b4d831ab1')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection connection) throws Exception {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `contact_lite`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `calls_lite`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `blocked_lite`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `selectcontact_lite`");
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
                linkedHashMap.put(ProtocolEventManager.Event.MAC_ADDRESS, new TableInfo.Column(ProtocolEventManager.Event.MAC_ADDRESS, "TEXT", true, 1, null, 1));
                linkedHashMap.put("contact_id", new TableInfo.Column("contact_id", "INTEGER", true, 2, null, 1));
                linkedHashMap.put("contact_last_updated_timestamp", new TableInfo.Column("contact_last_updated_timestamp", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("contact_last_md5", new TableInfo.Column("contact_last_md5", "TEXT", false, 0, null, 1));
                linkedHashMap.put("status", new TableInfo.Column("status", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("status_modify_time", new TableInfo.Column("status_modify_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("contact_lite", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                TableInfo.Companion companion = TableInfo.INSTANCE;
                TableInfo tableInfo2 = companion.read(connection, "contact_lite");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenDelegate.ValidationResult(false, "contact_lite(com.heytap.health.watch.contactsync.db.table.DbContactLite).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(ProtocolEventManager.Event.MAC_ADDRESS, new TableInfo.Column(ProtocolEventManager.Event.MAC_ADDRESS, "TEXT", true, 1, null, 1));
                linkedHashMap2.put("calls_id", new TableInfo.Column("calls_id", "INTEGER", true, 2, null, 1));
                linkedHashMap2.put("number", new TableInfo.Column("number", "TEXT", false, 0, null, 1));
                linkedHashMap2.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("last_modified", new TableInfo.Column("last_modified", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("status", new TableInfo.Column("status", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("status_modify_time", new TableInfo.Column("status_modify_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("calls_lite", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo4 = companion.read(connection, "calls_lite");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenDelegate.ValidationResult(false, "calls_lite(com.heytap.health.watch.contactsync.db.table.DbCallsLite).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put(ProtocolEventManager.Event.MAC_ADDRESS, new TableInfo.Column(ProtocolEventManager.Event.MAC_ADDRESS, "TEXT", true, 1, null, 1));
                linkedHashMap3.put("blocked_id", new TableInfo.Column("blocked_id", "INTEGER", true, 2, null, 1));
                linkedHashMap3.put("status", new TableInfo.Column("status", "INTEGER", true, 0, null, 1));
                linkedHashMap3.put("original_number", new TableInfo.Column("original_number", "TEXT", false, 0, null, 1));
                linkedHashMap3.put("status_modify_time", new TableInfo.Column("status_modify_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("blocked_lite", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo6 = companion.read(connection, "blocked_lite");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenDelegate.ValidationResult(false, "blocked_lite(com.heytap.health.watch.contactsync.db.table.DbBlockedLite).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put(ProtocolEventManager.Event.MAC_ADDRESS, new TableInfo.Column(ProtocolEventManager.Event.MAC_ADDRESS, "TEXT", true, 1, null, 1));
                linkedHashMap4.put("contact_id", new TableInfo.Column("contact_id", "INTEGER", true, 2, null, 1));
                linkedHashMap4.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
                linkedHashMap4.put(DBIndicatorStat.SORT, new TableInfo.Column(DBIndicatorStat.SORT, "INTEGER", true, 0, null, 1));
                TableInfo tableInfo7 = new TableInfo("selectcontact_lite", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo8 = companion.read(connection, "selectcontact_lite");
                if (tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenDelegate.ValidationResult(true, null);
                }
                return new RoomOpenDelegate.ValidationResult(false, "selectcontact_lite(com.heytap.health.watch.contactsync.db.table.DBSelectContactLite).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
            }
        };
    }
}
