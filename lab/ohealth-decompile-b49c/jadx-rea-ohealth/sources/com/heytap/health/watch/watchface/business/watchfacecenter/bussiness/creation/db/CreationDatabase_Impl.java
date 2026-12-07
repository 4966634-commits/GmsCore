package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db;

import androidx.compose.runtime.internal.StabilityInferred;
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
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase_Impl;
import com.oplus.aiunit.vision.db4;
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

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/db/CreationDatabase_Impl;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/db/CreationDatabase;", "<init>", "()V", "Landroidx/room/RoomOpenDelegate;", "createOpenDelegate", "()Landroidx/room/RoomOpenDelegate;", "Landroidx/room/InvalidationTracker;", "createInvalidationTracker", "()Landroidx/room/InvalidationTracker;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Landroidx/room/migration/AutoMigrationSpec;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Landroidx/room/migration/Migration;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/db4;", "f", "()Lcom/oplus/aiunit/vision/db4;", "Lkotlin/Lazy;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "_creationDao", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CreationDatabase_Impl extends CreationDatabase {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy<db4> _creationDao = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yb4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CreationDatabase_Impl.k(this.i);
        }
    });

    public static final CreationDao_Impl k(CreationDatabase_Impl creationDatabase_Impl) {
        return new CreationDao_Impl(creationDatabase_Impl);
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "CreationRecord");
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
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "CreationRecord");
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase
    @Nullable
    public db4 f() {
        return this._creationDao.getValue();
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
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(db4.class), CreationDao_Impl.INSTANCE.a());
        return linkedHashMap;
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public RoomOpenDelegate createOpenDelegate() {
        return new RoomOpenDelegate() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(4, "80790c967c0b78b8d2a9299de66f76e2", "591f02eb2ddcc1c78cf194ca5d98251f");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection connection) throws Exception {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `CreationRecord` (`mac_address` TEXT NOT NULL DEFAULT '', `unique_flag` TEXT NOT NULL DEFAULT '', `zip_file` TEXT NOT NULL DEFAULT '', `preview` TEXT, `originImg` TEXT, `isCurrent` INTEGER NOT NULL, `position` INTEGER NOT NULL, `type` INTEGER NOT NULL, `remark` TEXT, `isDelete` INTEGER NOT NULL, `packageName` TEXT, `isLinkageTemplate` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`unique_flag`, `mac_address`))");
                SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '80790c967c0b78b8d2a9299de66f76e2')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection connection) throws Exception {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `CreationRecord`");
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
                linkedHashMap.put(ProtocolEventManager.Event.MAC_ADDRESS, new TableInfo.Column(ProtocolEventManager.Event.MAC_ADDRESS, "TEXT", true, 2, "''", 1));
                linkedHashMap.put("unique_flag", new TableInfo.Column("unique_flag", "TEXT", true, 1, "''", 1));
                linkedHashMap.put("zip_file", new TableInfo.Column("zip_file", "TEXT", true, 0, "''", 1));
                linkedHashMap.put("preview", new TableInfo.Column("preview", "TEXT", false, 0, null, 1));
                linkedHashMap.put("originImg", new TableInfo.Column("originImg", "TEXT", false, 0, null, 1));
                linkedHashMap.put("isCurrent", new TableInfo.Column("isCurrent", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("position", new TableInfo.Column("position", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("remark", new TableInfo.Column("remark", "TEXT", false, 0, null, 1));
                linkedHashMap.put("isDelete", new TableInfo.Column("isDelete", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("packageName", new TableInfo.Column("packageName", "TEXT", false, 0, null, 1));
                linkedHashMap.put("isLinkageTemplate", new TableInfo.Column("isLinkageTemplate", "INTEGER", true, 0, "0", 1));
                TableInfo tableInfo = new TableInfo("CreationRecord", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo2 = TableInfo.INSTANCE.read(connection, "CreationRecord");
                if (tableInfo.equals(tableInfo2)) {
                    return new RoomOpenDelegate.ValidationResult(true, null);
                }
                return new RoomOpenDelegate.ValidationResult(false, "CreationRecord(com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationRecord).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
        };
    }
}
