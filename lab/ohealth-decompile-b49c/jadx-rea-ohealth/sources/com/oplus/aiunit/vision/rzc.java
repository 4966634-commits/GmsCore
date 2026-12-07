package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.health.watch.notification.NotificationRoomBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\tH'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H'¢\u0006\u0004\b\u0013\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u0014H'¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00152\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\tH'¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u0004H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H'¢\u0006\u0004\b\u001c\u0010\u0019¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/rzc;", "", "", "packageName", "Lcom/heytap/health/watch/notification/NotificationRoomBean;", "query", "(Ljava/lang/String;)Lcom/heytap/health/watch/notification/NotificationRoomBean;", "", "pks", "", "c", "(Ljava/util/List;)Ljava/util/List;", "d", "()Ljava/util/List;", "user", "", "g", "(Lcom/heytap/health/watch/notification/NotificationRoomBean;)J", "users", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/qzc;", "", "f", "(Lcom/oplus/aiunit/vision/qzc;)I", "b", "(Ljava/util/List;)I", "e", "(Lcom/heytap/health/watch/notification/NotificationRoomBean;)I", "j", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface rzc {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<NotificationRoomBean> users);

    @Update(entity = NotificationRoomBean.class, onConflict = 1)
    int b(@NotNull List<NotificationRoomBean> users);

    @Query("SELECT * FROM notification_packages where packageName in (:pks)")
    @Nullable
    List<NotificationRoomBean> c(@NotNull List<String> pks);

    @Query("SELECT * FROM notification_packages ORDER BY viewType DESC , isOpen DESC , appNamePy ASC ")
    @NotNull
    List<NotificationRoomBean> d();

    @Delete
    int e(@NotNull NotificationRoomBean user);

    @Update(entity = NotificationRoomBean.class, onConflict = 1)
    int f(@NotNull NotificationRoomBeanStatus user);

    @Insert(onConflict = 1)
    long g(@NotNull NotificationRoomBean user);

    @Delete
    int j(@NotNull List<NotificationRoomBean> user);

    @Query("SELECT * FROM notification_packages where packageName = :packageName")
    @Nullable
    NotificationRoomBean query(@NotNull String packageName);
}
