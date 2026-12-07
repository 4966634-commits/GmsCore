package com.oplus.nearx.track.internal.storage.db;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.baselib.database.TapDatabase;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.b2b;
import com.oplus.aiunit.vision.f11;
import com.oplus.aiunit.vision.g11;
import com.oplus.aiunit.vision.mpn;
import com.oplus.aiunit.vision.npn;
import com.oplus.aiunit.vision.opn;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.vi6;
import com.oplus.aiunit.vision.z65;
import com.oplus.nearx.track.internal.storage.db.app.balance.dao.BalanceEventDaoImpl;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventRealTime;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.ProcessUtil;
import java.io.File;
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

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 $2\u00020\u0001:\u0002\r\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010!\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b \u0010\bR\u001b\u0010\"\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001d\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/TrackDbManager;", "", "", "appId", "<init>", "(J)V", "Lcom/oplus/aiunit/vision/mpn;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/mpn;", "Lcom/oplus/aiunit/vision/f11;", "e", "()Lcom/oplus/aiunit/vision/f11;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "enableUploadProcess", "", "b", "Lkotlin/Lazy;", "g", "()Ljava/lang/String;", "dbName", "Lcom/heytap/baselib/database/TapDatabase;", "c", "Lcom/heytap/baselib/database/TapDatabase;", "f", "()Lcom/heytap/baselib/database/TapDatabase;", "database", "Ljava/io/File;", "d", "Ljava/io/File;", "databaseFile", CmcdData.STREAMING_FORMAT_HLS, "trackDataDao", "balanceDataDao", "J", "j", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackDbManager {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean enableUploadProcess;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy dbName;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TapDatabase database;

    /* renamed from: d, reason: from kotlin metadata */
    public final File databaseFile;

    /* renamed from: e, reason: from kotlin metadata */
    public final Lazy trackDataDao;

    /* renamed from: f, reason: from kotlin metadata */
    public final Lazy balanceDataDao;

    /* renamed from: g, reason: from kotlin metadata */
    public final long appId;
    public static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackDbManager.class), "dbName", "getDbName()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackDbManager.class), "trackDataDao", "getTrackDataDao()Lcom/oplus/nearx/track/internal/storage/db/app/track/dao/TrackEventDao;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackDbManager.class), "balanceDataDao", "getBalanceDataDao()Lcom/oplus/nearx/track/internal/storage/db/app/balance/dao/BalanceEventDao;"))};

    @NotNull
    public static final Class<? extends Object>[] i = {TrackEventAllNet.class, TrackEventWifi.class, TrackEventRealTime.class, TrackEventHashWifi.class, TrackEventHashAllNet.class, BalanceCompleteness.class, BalanceRealtimeCompleteness.class, BalanceHashCompleteness.class};

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/TrackDbManager$a;", "Lcom/oplus/aiunit/vision/vi6;", "<init>", "(Lcom/oplus/nearx/track/internal/storage/db/TrackDbManager;)V", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "", "oldVersion", "newVersion", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public final class a extends vi6 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.vi6
        public void a(@Nullable SupportSQLiteDatabase db, int oldVersion, int newVersion) {
            Logger.b(upn.b(), "TrackDbManager", "downgrade database from version " + oldVersion + " to " + newVersion, null, null, 12, null);
        }
    }

    public TrackDbManager(long j) {
        this.appId = j;
        pf8 pf8Var = pf8.m;
        this.enableUploadProcess = pf8Var.e();
        this.dbName = LazyKt.lazy(new Function0<String>() { // from class: com.oplus.nearx.track.internal.storage.db.TrackDbManager$dbName$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                b2b b2bVar = b2b.b;
                StringBuilder sb = new StringBuilder();
                sb.append("dbName: ");
                ProcessUtil processUtil = ProcessUtil.d;
                sb.append(processUtil.g());
                sb.append(Consistents.SPLIT_DOS);
                sb.append(this.this$0.enableUploadProcess);
                b2b.c(b2bVar, "TrackDbManager", sb.toString(), null, new Object[0], 4, null);
                if (processUtil.g() || !this.this$0.enableUploadProcess) {
                    return "track_sqlite_" + this.this$0.appId;
                }
                return "track_sqlite_" + processUtil.b() + '_' + this.this$0.appId;
            }
        });
        TapDatabase tapDatabase = new TapDatabase(pf8Var.c(), new z65(g(), 5, i, new a()));
        Logger loggerB = upn.b();
        StringBuilder sb = new StringBuilder();
        sb.append("tapDatabase create in threadId=");
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getId());
        Logger.b(loggerB, "TrackDbManager", sb.toString(), null, null, 12, null);
        tapDatabase.getMDbHelper().setWriteAheadLoggingEnabled(false);
        this.database = tapDatabase;
        File databasePath = pf8Var.c().getDatabasePath(g());
        Intrinsics.checkExpressionValueIsNotNull(databasePath, "GlobalConfigHelper.context.getDatabasePath(dbName)");
        this.databaseFile = databasePath;
        this.trackDataDao = LazyKt.lazy(new Function0<mpn>() { // from class: com.oplus.nearx.track.internal.storage.db.TrackDbManager$trackDataDao$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final mpn invoke() {
                Logger.b(upn.b(), "TrackDbManager", "appId=" + this.this$0.appId + ",  trackDataDao isMainProcess=" + ProcessUtil.d.g(), null, null, 12, null);
                return this.this$0.enableUploadProcess ? new npn(this.this$0.appId, this.this$0.getDatabase(), this.this$0.databaseFile) : new opn(this.this$0.appId, pf8.m.c());
            }
        });
        this.balanceDataDao = LazyKt.lazy(new Function0<f11>() { // from class: com.oplus.nearx.track.internal.storage.db.TrackDbManager$balanceDataDao$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final f11 invoke() {
                Logger.b(upn.b(), "TrackDbManager", "appId=" + this.this$0.appId + ", balanceDataDao isMainProcess=" + ProcessUtil.d.g(), null, null, 12, null);
                return this.this$0.enableUploadProcess ? new BalanceEventDaoImpl(this.this$0.appId, this.this$0.getDatabase()) : new g11(this.this$0.appId, pf8.m.c());
            }
        });
    }

    public final f11 d() {
        Lazy lazy = this.balanceDataDao;
        KProperty kProperty = h[2];
        return (f11) lazy.getValue();
    }

    @NotNull
    public final f11 e() {
        return d();
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TapDatabase getDatabase() {
        return this.database;
    }

    public final String g() {
        Lazy lazy = this.dbName;
        KProperty kProperty = h[0];
        return (String) lazy.getValue();
    }

    public final mpn h() {
        Lazy lazy = this.trackDataDao;
        KProperty kProperty = h[1];
        return (mpn) lazy.getValue();
    }

    @NotNull
    public final mpn i() {
        return h();
    }
}
