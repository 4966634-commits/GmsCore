package com.heytap.health.watch.notification.impl.whitelist;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.heytap.health.watch.notification.impl.whitelist.NotificationRoomDao_Impl;
import com.oplus.aiunit.vision.NotificationRoomBeanStatus;
import com.oplus.aiunit.vision.rzc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&¨\u0006*"}, d2 = {"Lcom/heytap/health/watch/notification/impl/whitelist/NotificationRoomDao_Impl;", "Lcom/oplus/aiunit/vision/rzc;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "Lcom/heytap/health/watch/notification/NotificationRoomBean;", "user", "", "g", "(Lcom/heytap/health/watch/notification/NotificationRoomBean;)J", "", "users", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "", "e", "(Lcom/heytap/health/watch/notification/NotificationRoomBean;)I", "j", "(Ljava/util/List;)I", "Lcom/oplus/aiunit/vision/qzc;", "f", "(Lcom/oplus/aiunit/vision/qzc;)I", "", "b", "", "packageName", "query", "(Ljava/lang/String;)Lcom/heytap/health/watch/notification/NotificationRoomBean;", "pks", "c", "d", "()Ljava/util/List;", "Landroidx/room/RoomDatabase;", "Landroidx/room/EntityInsertAdapter;", "Landroidx/room/EntityInsertAdapter;", "__insertAdapterOfNotificationRoomBean", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__deleteAdapterOfNotificationRoomBean", "__updateAdapterOfNotificationRoomBeanStatusAsNotificationRoomBean", "__updateAdapterOfNotificationRoomBean", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationRoomDao_Impl implements rzc {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RoomDatabase __db;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EntityInsertAdapter<NotificationRoomBean> __insertAdapterOfNotificationRoomBean;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<NotificationRoomBean> __deleteAdapterOfNotificationRoomBean;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<NotificationRoomBeanStatus> __updateAdapterOfNotificationRoomBeanStatusAsNotificationRoomBean;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<NotificationRoomBean> __updateAdapterOfNotificationRoomBean;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/notification/impl/whitelist/NotificationRoomDao_Impl$a;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.whitelist.NotificationRoomDao_Impl$a, reason: from kotlin metadata */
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

    public NotificationRoomDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfNotificationRoomBean = new EntityInsertAdapter<NotificationRoomBean>() { // from class: com.heytap.health.watch.notification.impl.whitelist.NotificationRoomDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, NotificationRoomBean entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4747bindText(1, entity.getPackageName());
                String appName = entity.getAppName();
                if (appName == null) {
                    statement.mo4746bindNull(2);
                } else {
                    statement.mo4747bindText(2, appName);
                }
                statement.mo4745bindLong(3, entity.getViewType());
                String appNamePy = entity.getAppNamePy();
                if (appNamePy == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, appNamePy);
                }
                statement.mo4745bindLong(5, entity.getIsOpen() ? 1L : 0L);
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT OR REPLACE INTO `notification_packages` (`packageName`,`appName`,`viewType`,`appNamePy`,`isOpen`) VALUES (?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfNotificationRoomBean = new EntityDeleteOrUpdateAdapter<NotificationRoomBean>() { // from class: com.heytap.health.watch.notification.impl.whitelist.NotificationRoomDao_Impl.2
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, NotificationRoomBean entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4747bindText(1, entity.getPackageName());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "DELETE FROM `notification_packages` WHERE `packageName` = ?";
            }
        };
        this.__updateAdapterOfNotificationRoomBeanStatusAsNotificationRoomBean = new EntityDeleteOrUpdateAdapter<NotificationRoomBeanStatus>() { // from class: com.heytap.health.watch.notification.impl.whitelist.NotificationRoomDao_Impl.3
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, NotificationRoomBeanStatus entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4747bindText(1, entity.getPackageName());
                statement.mo4745bindLong(2, entity.getIsOpen() ? 1L : 0L);
                statement.mo4747bindText(3, entity.getPackageName());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "UPDATE OR REPLACE `notification_packages` SET `packageName` = ?,`isOpen` = ? WHERE `packageName` = ?";
            }
        };
        this.__updateAdapterOfNotificationRoomBean = new EntityDeleteOrUpdateAdapter<NotificationRoomBean>() { // from class: com.heytap.health.watch.notification.impl.whitelist.NotificationRoomDao_Impl.4
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, NotificationRoomBean entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4747bindText(1, entity.getPackageName());
                String appName = entity.getAppName();
                if (appName == null) {
                    statement.mo4746bindNull(2);
                } else {
                    statement.mo4747bindText(2, appName);
                }
                statement.mo4745bindLong(3, entity.getViewType());
                String appNamePy = entity.getAppNamePy();
                if (appNamePy == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, appNamePy);
                }
                statement.mo4745bindLong(5, entity.getIsOpen() ? 1L : 0L);
                statement.mo4747bindText(6, entity.getPackageName());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "UPDATE OR REPLACE `notification_packages` SET `packageName` = ?,`appName` = ?,`viewType` = ?,`appNamePy` = ?,`isOpen` = ? WHERE `packageName` = ?";
            }
        };
    }

    public static final int r(NotificationRoomDao_Impl notificationRoomDao_Impl, NotificationRoomBean notificationRoomBean, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return notificationRoomDao_Impl.__deleteAdapterOfNotificationRoomBean.handle(_connection, notificationRoomBean);
    }

    public static final int s(NotificationRoomDao_Impl notificationRoomDao_Impl, List list, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return notificationRoomDao_Impl.__deleteAdapterOfNotificationRoomBean.handleMultiple(_connection, list);
    }

    public static final long t(NotificationRoomDao_Impl notificationRoomDao_Impl, NotificationRoomBean notificationRoomBean, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return notificationRoomDao_Impl.__insertAdapterOfNotificationRoomBean.insertAndReturnId(_connection, notificationRoomBean);
    }

    public static final List u(NotificationRoomDao_Impl notificationRoomDao_Impl, List list, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return notificationRoomDao_Impl.__insertAdapterOfNotificationRoomBean.insertAndReturnIdsList(_connection, list);
    }

    public static final NotificationRoomBean v(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4747bindText(1, str2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "packageName");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "appName");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "viewType");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "appNamePy");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isOpen");
            NotificationRoomBean notificationRoomBean = null;
            if (sQLiteStatementPrepare.step()) {
                notificationRoomBean = new NotificationRoomBean(sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)) != 0);
            }
            return notificationRoomBean;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static final List w(String str, List list, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                sQLiteStatementPrepare.mo4747bindText(i, (String) it.next());
                i++;
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "packageName");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "appName");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "viewType");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "appNamePy");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isOpen");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new NotificationRoomBean(sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)) != 0));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final List x(String str, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "packageName");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "appName");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "viewType");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "appNamePy");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isOpen");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new NotificationRoomBean(sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)) != 0));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static final int y(NotificationRoomDao_Impl notificationRoomDao_Impl, NotificationRoomBeanStatus notificationRoomBeanStatus, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return notificationRoomDao_Impl.__updateAdapterOfNotificationRoomBeanStatusAsNotificationRoomBean.handle(_connection, notificationRoomBeanStatus);
    }

    public static final int z(NotificationRoomDao_Impl notificationRoomDao_Impl, List list, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return notificationRoomDao_Impl.__updateAdapterOfNotificationRoomBean.handleMultiple(_connection, list);
    }

    @Override // com.oplus.aiunit.vision.rzc
    @NotNull
    public List<Long> a(@NotNull final List<NotificationRoomBean> users) {
        Intrinsics.checkNotNullParameter(users, "users");
        return (List) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.xzc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationRoomDao_Impl.u(this.i, users, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.rzc
    public int b(@NotNull final List<NotificationRoomBean> users) {
        Intrinsics.checkNotNullParameter(users, "users");
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.a0d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(NotificationRoomDao_Impl.z(this.i, users, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.rzc
    @Nullable
    public List<NotificationRoomBean> c(@NotNull final List<String> pks) {
        Intrinsics.checkNotNullParameter(pks, "pks");
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM notification_packages where packageName in (");
        StringUtil.appendPlaceholders(sb, pks.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zzc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationRoomDao_Impl.w(string, pks, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.rzc
    @NotNull
    public List<NotificationRoomBean> d() {
        final String str = "SELECT * FROM notification_packages ORDER BY viewType DESC , isOpen DESC , appNamePy ASC ";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wzc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationRoomDao_Impl.x(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.rzc
    public int e(@NotNull final NotificationRoomBean user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.yzc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(NotificationRoomDao_Impl.r(this.i, user, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.rzc
    public int f(@NotNull final NotificationRoomBeanStatus user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.vzc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(NotificationRoomDao_Impl.y(this.i, user, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.rzc
    public long g(@NotNull final NotificationRoomBean user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.szc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(NotificationRoomDao_Impl.t(this.i, user, (SQLiteConnection) obj));
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.rzc
    public int j(@NotNull final List<NotificationRoomBean> user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.uzc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(NotificationRoomDao_Impl.s(this.i, user, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.rzc
    @Nullable
    public NotificationRoomBean query(@NotNull final String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        final String str = "SELECT * FROM notification_packages where packageName = ?";
        return (NotificationRoomBean) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tzc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationRoomDao_Impl.v(str, packageName, (SQLiteConnection) obj);
            }
        });
    }
}
