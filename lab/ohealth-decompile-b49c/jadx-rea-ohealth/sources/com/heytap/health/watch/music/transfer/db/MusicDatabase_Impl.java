package com.heytap.health.watch.music.transfer.db;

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
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.music.transfer.db.MusicDatabase_Impl;
import com.oplus.aiunit.vision.jmc;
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

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/watch/music/transfer/db/MusicDatabase_Impl;", "Lcom/heytap/health/watch/music/transfer/db/MusicDatabase;", "<init>", "()V", "Landroidx/room/RoomOpenDelegate;", "createOpenDelegate", "()Landroidx/room/RoomOpenDelegate;", "Landroidx/room/InvalidationTracker;", "createInvalidationTracker", "()Landroidx/room/InvalidationTracker;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Landroidx/room/migration/AutoMigrationSpec;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Landroidx/room/migration/Migration;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/jmc;", "g", "()Lcom/oplus/aiunit/vision/jmc;", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "_musicDao", "music_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class MusicDatabase_Impl extends MusicDatabase {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy<jmc> _musicDao = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pmc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MusicDatabase_Impl.i(this.i);
        }
    });

    public static final MusicDao_Impl i(MusicDatabase_Impl musicDatabase_Impl) {
        return new MusicDao_Impl(musicDatabase_Impl);
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "music_record");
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
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "music_record");
    }

    @Override // com.heytap.health.watch.music.transfer.db.MusicDatabase
    @Nullable
    public jmc g() {
        return this._musicDao.getValue();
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
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(jmc.class), MusicDao_Impl.INSTANCE.a());
        return linkedHashMap;
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public RoomOpenDelegate createOpenDelegate() {
        return new RoomOpenDelegate() { // from class: com.heytap.health.watch.music.transfer.db.MusicDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(1, "f633a57caacccaf3bded574b0a5aa908", "0b546fa7f8c89e71619a71fb361c8518");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection connection) throws Exception {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `music_record` (`index` INTEGER NOT NULL, `mac_address` TEXT NOT NULL DEFAULT '', `_id` INTEGER NOT NULL, `title` TEXT DEFAULT '', `limit_title` TEXT NOT NULL DEFAULT '', `artist` TEXT DEFAULT '', `album` TEXT DEFAULT '', `path` TEXT DEFAULT '', `size` INTEGER NOT NULL, `filename` TEXT DEFAULT '', `limit_filename` TEXT NOT NULL DEFAULT '', `folder` TEXT DEFAULT '', PRIMARY KEY(`mac_address`, `index`))");
                SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f633a57caacccaf3bded574b0a5aa908')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection connection) throws Exception {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `music_record`");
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
                linkedHashMap.put("index", new TableInfo.Column("index", "INTEGER", true, 2, null, 1));
                linkedHashMap.put(ProtocolEventManager.Event.MAC_ADDRESS, new TableInfo.Column(ProtocolEventManager.Event.MAC_ADDRESS, "TEXT", true, 1, "''", 1));
                linkedHashMap.put("_id", new TableInfo.Column("_id", "INTEGER", true, 0, null, 1));
                linkedHashMap.put(DBHealthReviewPlan.TITLE, new TableInfo.Column(DBHealthReviewPlan.TITLE, "TEXT", false, 0, "''", 1));
                linkedHashMap.put("limit_title", new TableInfo.Column("limit_title", "TEXT", true, 0, "''", 1));
                linkedHashMap.put("artist", new TableInfo.Column("artist", "TEXT", false, 0, "''", 1));
                linkedHashMap.put("album", new TableInfo.Column("album", "TEXT", false, 0, "''", 1));
                linkedHashMap.put("path", new TableInfo.Column("path", "TEXT", false, 0, "''", 1));
                linkedHashMap.put("size", new TableInfo.Column("size", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("filename", new TableInfo.Column("filename", "TEXT", false, 0, "''", 1));
                linkedHashMap.put("limit_filename", new TableInfo.Column("limit_filename", "TEXT", true, 0, "''", 1));
                linkedHashMap.put("folder", new TableInfo.Column("folder", "TEXT", false, 0, "''", 1));
                TableInfo tableInfo = new TableInfo("music_record", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo2 = TableInfo.INSTANCE.read(connection, "music_record");
                if (tableInfo.equals(tableInfo2)) {
                    return new RoomOpenDelegate.ValidationResult(true, null);
                }
                return new RoomOpenDelegate.ValidationResult(false, "music_record(com.heytap.health.watch.music.transfer.bean.MusicInfoBean).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
        };
    }
}
