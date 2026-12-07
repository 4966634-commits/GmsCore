package com.heytap.health.watch.notification.impl.whitelist;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteStatement;
import com.heytap.health.watch.notification.NotificationCloudStatusBean;
import com.oplus.aiunit.vision.uwc;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watch/notification/impl/whitelist/NotificationCloudStatusDao_Impl;", "Lcom/oplus/aiunit/vision/uwc;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/room/RoomDatabase;", "Landroidx/room/EntityInsertAdapter;", "Lcom/heytap/health/watch/notification/NotificationCloudStatusBean;", "b", "Landroidx/room/EntityInsertAdapter;", "__insertAdapterOfNotificationCloudStatusBean", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "c", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__deleteAdapterOfNotificationCloudStatusBean", "d", "__updateAdapterOfNotificationCloudStatusBean", "e", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationCloudStatusDao_Impl implements uwc {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RoomDatabase __db;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EntityInsertAdapter<NotificationCloudStatusBean> __insertAdapterOfNotificationCloudStatusBean;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<NotificationCloudStatusBean> __deleteAdapterOfNotificationCloudStatusBean;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<NotificationCloudStatusBean> __updateAdapterOfNotificationCloudStatusBean;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/notification/impl/whitelist/NotificationCloudStatusDao_Impl$a;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.whitelist.NotificationCloudStatusDao_Impl$a, reason: from kotlin metadata */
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

    public NotificationCloudStatusDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfNotificationCloudStatusBean = new EntityInsertAdapter<NotificationCloudStatusBean>() { // from class: com.heytap.health.watch.notification.impl.whitelist.NotificationCloudStatusDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, NotificationCloudStatusBean entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4747bindText(1, entity.getDevices());
                statement.mo4745bindLong(2, entity.getStatus() ? 1L : 0L);
                statement.mo4745bindLong(3, entity.getSetPassword() ? 1L : 0L);
                String secret = entity.getSecret();
                if (secret == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, secret);
                }
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT OR REPLACE INTO `cloud_status` (`devices`,`status`,`setPassword`,`secret`) VALUES (?,?,?,?)";
            }
        };
        this.__deleteAdapterOfNotificationCloudStatusBean = new EntityDeleteOrUpdateAdapter<NotificationCloudStatusBean>() { // from class: com.heytap.health.watch.notification.impl.whitelist.NotificationCloudStatusDao_Impl.2
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, NotificationCloudStatusBean entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4747bindText(1, entity.getDevices());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "DELETE FROM `cloud_status` WHERE `devices` = ?";
            }
        };
        this.__updateAdapterOfNotificationCloudStatusBean = new EntityDeleteOrUpdateAdapter<NotificationCloudStatusBean>() { // from class: com.heytap.health.watch.notification.impl.whitelist.NotificationCloudStatusDao_Impl.3
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, NotificationCloudStatusBean entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4747bindText(1, entity.getDevices());
                statement.mo4745bindLong(2, entity.getStatus() ? 1L : 0L);
                statement.mo4745bindLong(3, entity.getSetPassword() ? 1L : 0L);
                String secret = entity.getSecret();
                if (secret == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, secret);
                }
                statement.mo4747bindText(5, entity.getDevices());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "UPDATE OR REPLACE `cloud_status` SET `devices` = ?,`status` = ?,`setPassword` = ?,`secret` = ? WHERE `devices` = ?";
            }
        };
    }
}
