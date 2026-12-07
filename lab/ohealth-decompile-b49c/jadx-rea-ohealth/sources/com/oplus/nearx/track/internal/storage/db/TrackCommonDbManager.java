package com.oplus.nearx.track.internal.storage.db;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.baselib.database.TapDatabase;
import com.oplus.aiunit.vision.fpn;
import com.oplus.aiunit.vision.gpn;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.vi6;
import com.oplus.aiunit.vision.z65;
import com.oplus.nearx.track.internal.storage.db.TrackCommonDbManager;
import com.oplus.nearx.track.internal.storage.db.common.dao.TrackCommonDaoImpl;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.ProcessUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0018"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/TrackCommonDbManager;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/fpn;", "e", "()Lcom/oplus/aiunit/vision/fpn;", "Landroid/content/Context;", "b", "Lkotlin/Lazy;", "g", "()Landroid/content/Context;", "context", "", "c", "Ljava/lang/String;", "dbName", "Lcom/heytap/baselib/database/TapDatabase;", "d", "f", "()Lcom/heytap/baselib/database/TapDatabase;", "commonDatabase", "commonDao", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackCommonDbManager {

    /* renamed from: c, reason: from kotlin metadata */
    public static final String dbName;

    /* renamed from: d, reason: from kotlin metadata */
    public static final Lazy commonDatabase;

    /* renamed from: e, reason: from kotlin metadata */
    public static final Lazy commonDao;
    public static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackCommonDbManager.class), "context", "getContext()Landroid/content/Context;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackCommonDbManager.class), "commonDatabase", "getCommonDatabase()Lcom/heytap/baselib/database/TapDatabase;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackCommonDbManager.class), "commonDao", "getCommonDao()Lcom/oplus/nearx/track/internal/storage/db/common/dao/TrackCommonDao;"))};
    public static final TrackCommonDbManager f = new TrackCommonDbManager();

    /* renamed from: b, reason: from kotlin metadata */
    public static final Lazy context = LazyKt.lazy(new Function0<Context>() { // from class: com.oplus.nearx.track.internal.storage.db.TrackCommonDbManager$context$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Context invoke() {
            return pf8.m.c();
        }
    });

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/TrackCommonDbManager$a;", "Lcom/oplus/aiunit/vision/vi6;", "<init>", "()V", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "", "oldVersion", "newVersion", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class a extends vi6 {
        @Override // com.oplus.aiunit.vision.vi6
        public void a(@Nullable SupportSQLiteDatabase db, int oldVersion, int newVersion) {
            Logger.b(upn.b(), "TrackCommonDbManager", "downgrade database from version " + oldVersion + " to " + newVersion, null, null, 12, null);
        }
    }

    static {
        String str;
        ProcessUtil processUtil = ProcessUtil.d;
        if (processUtil.g() || !pf8.m.e()) {
            str = "track_sqlite_common";
        } else {
            str = "track_sqlite_common_" + processUtil.b();
        }
        dbName = str;
        commonDatabase = LazyKt.lazy(new Function0<TapDatabase>() { // from class: com.oplus.nearx.track.internal.storage.db.TrackCommonDbManager$commonDatabase$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TapDatabase invoke() {
                TapDatabase tapDatabase = new TapDatabase(TrackCommonDbManager.f.g(), new z65(TrackCommonDbManager.dbName, 1, new Class[]{AppConfig.class, AppIds.class}, new TrackCommonDbManager.a()));
                Logger loggerB = upn.b();
                StringBuilder sb = new StringBuilder();
                sb.append("tapDatabase create in threadId=");
                Thread threadCurrentThread = Thread.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getId());
                Logger.b(loggerB, "TrackCommonDbManager", sb.toString(), null, null, 12, null);
                return tapDatabase;
            }
        });
        commonDao = LazyKt.lazy(new Function0<fpn>() { // from class: com.oplus.nearx.track.internal.storage.db.TrackCommonDbManager$commonDao$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fpn invoke() {
                return pf8.m.e() ? new TrackCommonDaoImpl(TrackCommonDbManager.f.f()) : new gpn(TrackCommonDbManager.f.g());
            }
        });
    }

    public final fpn d() {
        Lazy lazy = commonDao;
        KProperty kProperty = a[2];
        return (fpn) lazy.getValue();
    }

    @NotNull
    public final fpn e() {
        return d();
    }

    public final TapDatabase f() {
        Lazy lazy = commonDatabase;
        KProperty kProperty = a[1];
        return (TapDatabase) lazy.getValue();
    }

    public final Context g() {
        Lazy lazy = context;
        KProperty kProperty = a[0];
        return (Context) lazy.getValue();
    }
}
