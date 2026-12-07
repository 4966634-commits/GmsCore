package com.heytap.health.watch.notification.impl.whitelist;

import android.content.Context;
import android.database.SQLException;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.health.watch.notification.NotificationCloudStatusBean;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.rzc;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Database(entities = {NotificationRoomBean.class, NotificationCloudStatusBean.class}, exportSchema = false, version = 3)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/notification/impl/whitelist/NotificationRoom;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lcom/oplus/aiunit/vision/rzc;", "g", "()Lcom/oplus/aiunit/vision/rzc;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class NotificationRoom extends RoomDatabase {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Migration h;

    @NotNull
    public static final Migration i;

    @NotNull
    public static final NotificationRoom j;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watch/notification/impl/whitelist/NotificationRoom$a;", "", "<init>", "()V", "Lcom/heytap/health/watch/notification/impl/whitelist/NotificationRoom;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watch/notification/impl/whitelist/NotificationRoom;", "", "TAG", "Ljava/lang/String;", "Landroidx/room/migration/Migration;", "MIGRATION_1_2", "Landroidx/room/migration/Migration;", "MIGRATION_2_3", "DB_INSTANCE", "Lcom/heytap/health/watch/notification/impl/whitelist/NotificationRoom;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.whitelist.NotificationRoom$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NotificationRoom a() {
            return NotificationRoom.j;
        }

        public Companion() {
        }
    }

    static {
        Migration migration = new Migration() { // from class: com.heytap.health.watch.notification.impl.whitelist.NotificationRoom$Companion$MIGRATION_1_2$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) throws SQLException {
                Intrinsics.checkNotNullParameter(database, "database");
                f2b.o("NTF_NotificationRoom", "migrate: 1->2 start");
                database.execSQL("UPDATE 'notification_packages' SET viewType=1000 WHERE packageName='main_switch'");
                database.execSQL("UPDATE 'notification_packages' SET viewType=990 WHERE packageName='wrist_off_push'");
                database.execSQL("UPDATE 'notification_packages' SET viewType=980 WHERE packageName='screen_on_push'");
                database.execSQL("UPDATE 'notification_packages' SET viewType=970 WHERE packageName='light_up'");
                database.execSQL("UPDATE 'notification_packages' SET viewType=960 WHERE packageName='breeno'");
                database.execSQL("UPDATE 'notification_packages' SET viewType=950 WHERE packageName='flashback'");
                database.execSQL("INSERT INTO 'notification_packages' VALUES ('cloud_msg',null,995,null,false)");
                f2b.o("NTF_NotificationRoom", "migrate: 1->2 end");
            }
        };
        h = migration;
        Migration migration2 = new Migration() { // from class: com.heytap.health.watch.notification.impl.whitelist.NotificationRoom$Companion$MIGRATION_2_3$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) throws SQLException {
                Intrinsics.checkNotNullParameter(database, "database");
                f2b.o("NTF_NotificationRoom", "migrate: 2->3 start");
                database.execSQL("CREATE TABLE IF NOT EXISTS 'cloud_status'  ('devices' TEXT PRIMARY KEY NOT NULL ,'status' INTEGER NOT NULL,'setPassword' INTEGER NOT NULL, 'secret' TEXT)");
                f2b.o("NTF_NotificationRoom", "migrate: 2->3 end");
            }
        };
        i = migration2;
        Context applicationContext = jf8.a().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        j = (NotificationRoom) Room.databaseBuilder(applicationContext, NotificationRoom.class, "notification-new.db").addMigrations(migration).addMigrations(migration2).fallbackToDestructiveMigration().build();
    }

    @NotNull
    public abstract rzc g();
}
