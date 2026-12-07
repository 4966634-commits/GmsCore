package com.heytap.health.watch.records.db;

import android.content.Context;
import android.database.SQLException;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.yig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Database(entities = {RecordFileDbBean.class}, exportSchema = false, version = 2)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/records/db/RecordFileDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lcom/oplus/aiunit/vision/yig;", "g", "()Lcom/oplus/aiunit/vision/yig;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class RecordFileDatabase extends RoomDatabase {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Migration h;

    @NotNull
    public static final RecordFileDatabase i;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watch/records/db/RecordFileDatabase$a;", "", "<init>", "()V", "Lcom/heytap/health/watch/records/db/RecordFileDatabase;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watch/records/db/RecordFileDatabase;", "", "DATABASE_NAME", "Ljava/lang/String;", "Landroidx/room/migration/Migration;", "MIGRATION_1_2", "Landroidx/room/migration/Migration;", "INSTANCE", "Lcom/heytap/health/watch/records/db/RecordFileDatabase;", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.records.db.RecordFileDatabase$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RecordFileDatabase a() {
            return RecordFileDatabase.i;
        }

        public Companion() {
        }
    }

    static {
        Migration migration = new Migration() { // from class: com.heytap.health.watch.records.db.RecordFileDatabase$Companion$MIGRATION_1_2$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) throws SQLException {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("alter table RecordFileDbBean add uri TEXT");
            }
        };
        h = migration;
        Context applicationContext = jf8.a().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        i = (RecordFileDatabase) Room.databaseBuilder(applicationContext, RecordFileDatabase.class, "record_sound_file.db").addMigrations(migration).fallbackToDestructiveMigration().build();
    }

    @Nullable
    public abstract yig g();
}
