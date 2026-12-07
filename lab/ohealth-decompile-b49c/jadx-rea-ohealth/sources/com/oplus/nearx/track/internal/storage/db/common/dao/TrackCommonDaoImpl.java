package com.oplus.nearx.track.internal.storage.db.common.dao;

import android.content.ContentValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.baselib.database.ITapDatabase;
import com.heytap.baselib.database.TapDatabase;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.fpn;
import com.oplus.aiunit.vision.s5f;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/common/dao/TrackCommonDaoImpl;", "Lcom/oplus/aiunit/vision/fpn;", "Lcom/heytap/baselib/database/TapDatabase;", "database", "<init>", "(Lcom/heytap/baselib/database/TapDatabase;)V", "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "appConfig", "", "c", "(Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;)V", "d", "", "appId", "e", "(J)Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppIds;", "appIds", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppIds;)V", "", "b", "()[Ljava/lang/Long;", "Ljava/lang/Object;", "Ljava/lang/Object;", "lock", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Lazy;", "f", "()Ljava/util/concurrent/CopyOnWriteArraySet;", "appIdsCache", "Lcom/heytap/baselib/database/TapDatabase;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackCommonDaoImpl implements fpn {
    public static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackCommonDaoImpl.class), "appIdsCache", "getAppIdsCache()Ljava/util/concurrent/CopyOnWriteArraySet;"))};

    /* renamed from: a, reason: from kotlin metadata */
    public final Object lock;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy appIdsCache;

    /* renamed from: c, reason: from kotlin metadata */
    public final TapDatabase database;

    public TrackCommonDaoImpl(@NotNull TapDatabase database) {
        Intrinsics.checkParameterIsNotNull(database, "database");
        this.database = database;
        this.lock = new Object();
        this.appIdsCache = LazyKt.lazy(new Function0<CopyOnWriteArraySet<Long>>() { // from class: com.oplus.nearx.track.internal.storage.db.common.dao.TrackCommonDaoImpl$appIdsCache$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CopyOnWriteArraySet<Long> invoke() {
                return new CopyOnWriteArraySet<>();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fpn
    public void a(@NotNull AppIds appIds) {
        Intrinsics.checkParameterIsNotNull(appIds, "appIds");
        synchronized (this.lock) {
            try {
                if (this.database.a(new s5f(false, null, "app_id=" + appIds.getAppId(), null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null), AppIds.class) != null) {
                    TapDatabase tapDatabase = this.database;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
                    tapDatabase.c(contentValues, "app_id=" + appIds.getAppId(), AppIds.class);
                } else {
                    TapDatabase tapDatabase2 = this.database;
                    appIds.setCreateTime(System.currentTimeMillis());
                    appIds.setUpdateTime(appIds.getCreateTime());
                    tapDatabase2.e(CollectionsKt.listOf(appIds), ITapDatabase.InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT);
                }
                f().add(Long.valueOf(appIds.getAppId()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.fpn
    @Nullable
    public Long[] b() {
        T t;
        if (!f().isEmpty()) {
            Object[] array = f().toArray(new Long[0]);
            if (array != null) {
                return (Long[]) array;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.lock) {
            try {
                List listA = this.database.a(new s5f(false, null, null, null, null, null, null, null, 255, null), AppIds.class);
                if (listA != null) {
                    List list = listA;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Long.valueOf(((AppIds) it.next()).getAppId()));
                    }
                    Object[] array2 = arrayList.toArray(new Long[0]);
                    if (array2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    t = (Long[]) array2;
                } else {
                    t = 0;
                }
                objectRef.element = t;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (Long[]) t;
    }

    @Override // com.oplus.aiunit.vision.fpn
    public void c(@NotNull AppConfig appConfig) {
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        synchronized (this.lock) {
            try {
                if (this.database.a(new s5f(false, null, "app_id=" + appConfig.getAppId(), null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null), AppConfig.class) != null) {
                    TapDatabase tapDatabase = this.database;
                    ContentValues contentValues = new ContentValues();
                    if (!StringsKt.isBlank(appConfig.getCustomHead())) {
                        contentValues.put(AppConfig.CUSTOM_HEAD, appConfig.getCustomHead());
                    }
                    contentValues.put(AppConfig.CHANNEL, appConfig.getChannel());
                    tapDatabase.c(contentValues, "app_id=" + appConfig.getAppId(), AppConfig.class);
                } else {
                    this.database.e(CollectionsKt.listOf(appConfig), ITapDatabase.InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fpn
    public void d(@NotNull AppConfig appConfig) {
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        synchronized (this.lock) {
            try {
                if (this.database.a(new s5f(false, null, "app_id=" + appConfig.getAppId(), null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null), AppConfig.class) != null) {
                    TapDatabase tapDatabase = this.database;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(AppConfig.CUSTOM_HEAD, appConfig.getCustomHead());
                    tapDatabase.c(contentValues, "app_id=" + appConfig.getAppId(), AppConfig.class);
                } else {
                    this.database.e(CollectionsKt.listOf(appConfig), ITapDatabase.InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fpn
    @Nullable
    public AppConfig e(long appId) {
        AppConfig appConfig;
        synchronized (this.lock) {
            try {
                List listA = this.database.a(new s5f(false, null, "app_id=" + appId, null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null), AppConfig.class);
                appConfig = null;
                if (listA != null && !listA.isEmpty()) {
                    appConfig = (AppConfig) listA.get(0);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return appConfig;
    }

    public final CopyOnWriteArraySet<Long> f() {
        Lazy lazy = this.appIdsCache;
        KProperty kProperty = d[0];
        return (CopyOnWriteArraySet) lazy.getValue();
    }
}
