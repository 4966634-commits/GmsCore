package com.oplus.nearx.track.internal.storage.db.app.balance.dao;

import android.content.ContentValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.baselib.database.ITapDatabase;
import com.heytap.baselib.database.TapDatabase;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.ap9;
import com.oplus.aiunit.vision.ar9;
import com.oplus.aiunit.vision.f11;
import com.oplus.aiunit.vision.s5f;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.common.ntp.NtpHelper;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u001f\u0010\u001b\u001a\u00020\f2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/app/balance/dao/BalanceEventDaoImpl;", "Lcom/oplus/aiunit/vision/f11;", "", "appId", "Lcom/heytap/baselib/database/TapDatabase;", "database", "<init>", "(JLcom/heytap/baselib/database/TapDatabase;)V", "eventTime", "createNum", "", "uploadType", "", "b", "(JJI)V", "uploadNum", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceCompleteness;", "g", "()Ljava/util/List;", "Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceRealtimeCompleteness;", "d", "Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceHashCompleteness;", "f", "Lcom/oplus/aiunit/vision/ap9;", "dataList", "e", "(Ljava/util/List;)V", "c", "()V", "J", "Lcom/heytap/baselib/database/TapDatabase;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class BalanceEventDaoImpl implements f11 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: b, reason: from kotlin metadata */
    public final TapDatabase database;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/nearx/track/internal/storage/db/app/balance/dao/BalanceEventDaoImpl$b", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements ar9 {
        public final /* synthetic */ long b;
        public final /* synthetic */ int c;
        public final /* synthetic */ long d;

        public b(long j, int i, long j2) {
            this.b = j;
            this.c = i;
            this.d = j2;
        }

        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            Object objM4889constructorimpl;
            Intrinsics.checkParameterIsNotNull(db, "db");
            try {
                Result.Companion companion = Result.INSTANCE;
                s5f s5fVar = new s5f(false, null, "event_time=" + this.b + " AND sequence_id=0", null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null);
                int i = this.c;
                UploadType uploadType = UploadType.REALTIME;
                List listA = db.a(s5fVar, i == uploadType.getUploadType() ? BalanceRealtimeCompleteness.class : i == UploadType.HASH.getUploadType() ? BalanceHashCompleteness.class : BalanceCompleteness.class);
                if (listA == null || listA.isEmpty()) {
                    int i2 = this.c;
                    db.e(CollectionsKt.listOf(i2 == uploadType.getUploadType() ? new BalanceRealtimeCompleteness(0L, this.b, this.d, 0L, null, 25, null) : i2 == UploadType.HASH.getUploadType() ? new BalanceHashCompleteness(0L, this.b, this.d, 0L, null, 25, null) : new BalanceCompleteness(0L, this.b, this.d, 0L, null, 25, null)), ITapDatabase.InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT);
                    Logger.b(upn.b(), "TrackBalance", "appId=[" + BalanceEventDaoImpl.this.appId + "] uploadType=" + this.c + " insert [eventTime:" + this.b + ", createNum:" + this.d + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                } else {
                    int i3 = this.c;
                    if (i3 == uploadType.getUploadType()) {
                        db.d("UPDATE balance_realtime_completeness SET create_num=create_num+" + this.d + " WHERE event_time=" + this.b + " AND sequence_id=0");
                    } else if (i3 == UploadType.HASH.getUploadType()) {
                        db.d("UPDATE balance_hash_completeness SET create_num=create_num+" + this.d + " WHERE event_time=" + this.b + " AND sequence_id=0");
                    } else {
                        db.d("UPDATE balance_completeness SET create_num=create_num+" + this.d + " WHERE event_time=" + this.b + " AND sequence_id=0");
                    }
                    Logger.b(upn.b(), "TrackBalance", "appId=[" + BalanceEventDaoImpl.this.appId + "] uploadType=" + this.c + " update [eventTime:" + this.b + ", createNum:" + this.d + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl == null) {
                return true;
            }
            Logger.d(upn.b(), "TrackBalance", "appId=[" + BalanceEventDaoImpl.this.appId + "] uploadType=" + this.c + " insertCreateCompletenessBeanList exception:" + thM4892exceptionOrNullimpl, null, null, 12, null);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/nearx/track/internal/storage/db/app/balance/dao/BalanceEventDaoImpl$c", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class c implements ar9 {
        public final /* synthetic */ long b;
        public final /* synthetic */ int c;
        public final /* synthetic */ long d;

        public c(long j, int i, long j2) {
            this.b = j;
            this.c = i;
            this.d = j2;
        }

        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            Object objM4889constructorimpl;
            Intrinsics.checkParameterIsNotNull(db, "db");
            try {
                Result.Companion companion = Result.INSTANCE;
                s5f s5fVar = new s5f(false, null, "event_time=" + this.b + " AND sequence_id=0", null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null);
                int i = this.c;
                UploadType uploadType = UploadType.REALTIME;
                List listA = db.a(s5fVar, i == uploadType.getUploadType() ? BalanceRealtimeCompleteness.class : i == UploadType.HASH.getUploadType() ? BalanceHashCompleteness.class : BalanceCompleteness.class);
                if (listA == null || listA.isEmpty()) {
                    int i2 = this.c;
                    db.e(CollectionsKt.listOf(i2 == uploadType.getUploadType() ? new BalanceRealtimeCompleteness(0L, this.b, 0L, this.d, null, 21, null) : i2 == UploadType.HASH.getUploadType() ? new BalanceHashCompleteness(0L, this.b, 0L, this.d, null, 21, null) : new BalanceCompleteness(0L, this.b, 0L, this.d, null, 21, null)), ITapDatabase.InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT);
                    Logger.b(upn.b(), "TrackBalance", "appId=[" + BalanceEventDaoImpl.this.appId + "] uploadType=" + this.c + " insert [eventTime:" + this.b + ", uploadNum:" + this.d + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                } else {
                    int i3 = this.c;
                    if (i3 == uploadType.getUploadType()) {
                        db.d("UPDATE balance_realtime_completeness SET upload_num=upload_num+" + this.d + " WHERE event_time=" + this.b + " AND sequence_id=0");
                    } else if (i3 == UploadType.HASH.getUploadType()) {
                        db.d("UPDATE balance_hash_completeness SET upload_num=upload_num+" + this.d + " WHERE event_time=" + this.b + " AND sequence_id=0");
                    } else {
                        db.d("UPDATE balance_completeness SET upload_num=upload_num+" + this.d + " WHERE event_time=" + this.b + " AND sequence_id=0");
                    }
                    Logger.b(upn.b(), "TrackBalance", "appId=[" + BalanceEventDaoImpl.this.appId + "] uploadType=" + this.c + " update [eventTime:" + this.b + ", uploadNum:" + this.d + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl == null) {
                return true;
            }
            Logger.d(upn.b(), "TrackBalance", "appId=[" + BalanceEventDaoImpl.this.appId + "] uploadType=" + this.c + " insertUploadCompletenessBeanList exception:" + thM4892exceptionOrNullimpl, null, null, 12, null);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/nearx/track/internal/storage/db/app/balance/dao/BalanceEventDaoImpl$d", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class d implements ar9 {
        public final /* synthetic */ Ref.ObjectRef a;

        public d(Ref.ObjectRef objectRef) {
            this.a = objectRef;
        }

        /* JADX WARN: Type inference failed for: r13v1, types: [T, java.util.List] */
        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            Intrinsics.checkParameterIsNotNull(db, "db");
            List<BalanceCompleteness> listA = db.a(new s5f(false, null, "sequence_id=0 OR sequence_id IS NULL", null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null), BalanceCompleteness.class);
            if (listA != null) {
                for (BalanceCompleteness balanceCompleteness : listA) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("sequence_id", UUID.randomUUID().toString());
                    db.c(contentValues, "event_time=" + balanceCompleteness.getEventTime() + " AND (sequence_id=0 OR sequence_id IS NULL)", BalanceCompleteness.class);
                }
            }
            this.a.element = db.a(new s5f(false, null, "sequence_id!=0 AND sequence_id IS NOT NULL", null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null), BalanceCompleteness.class);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/nearx/track/internal/storage/db/app/balance/dao/BalanceEventDaoImpl$e", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class e implements ar9 {
        public final /* synthetic */ Ref.ObjectRef a;

        public e(Ref.ObjectRef objectRef) {
            this.a = objectRef;
        }

        /* JADX WARN: Type inference failed for: r13v1, types: [T, java.util.List] */
        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            Intrinsics.checkParameterIsNotNull(db, "db");
            List<BalanceHashCompleteness> listA = db.a(new s5f(false, null, "sequence_id=0 OR sequence_id IS NULL", null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null), BalanceHashCompleteness.class);
            if (listA != null) {
                for (BalanceHashCompleteness balanceHashCompleteness : listA) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("sequence_id", UUID.randomUUID().toString());
                    db.c(contentValues, "event_time=" + balanceHashCompleteness.getEventTime() + " AND (sequence_id=0 OR sequence_id IS NULL)", BalanceHashCompleteness.class);
                }
            }
            this.a.element = db.a(new s5f(false, null, "sequence_id!=0 AND sequence_id IS NOT NULL", null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null), BalanceHashCompleteness.class);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/nearx/track/internal/storage/db/app/balance/dao/BalanceEventDaoImpl$f", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class f implements ar9 {
        public final /* synthetic */ Ref.ObjectRef a;

        public f(Ref.ObjectRef objectRef) {
            this.a = objectRef;
        }

        /* JADX WARN: Type inference failed for: r13v1, types: [T, java.util.List] */
        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            Intrinsics.checkParameterIsNotNull(db, "db");
            List<BalanceRealtimeCompleteness> listA = db.a(new s5f(false, null, "sequence_id=0 OR sequence_id IS NULL", null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null), BalanceRealtimeCompleteness.class);
            if (listA != null) {
                for (BalanceRealtimeCompleteness balanceRealtimeCompleteness : listA) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("sequence_id", UUID.randomUUID().toString());
                    db.c(contentValues, "event_time=" + balanceRealtimeCompleteness.getEventTime() + " AND (sequence_id=0 OR sequence_id IS NULL)", BalanceRealtimeCompleteness.class);
                }
            }
            this.a.element = db.a(new s5f(false, null, "sequence_id!=0 AND sequence_id IS NOT NULL", null, null, null, null, null, Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, null), BalanceRealtimeCompleteness.class);
            return true;
        }
    }

    public BalanceEventDaoImpl(long j, @NotNull TapDatabase database) {
        Intrinsics.checkParameterIsNotNull(database, "database");
        this.appId = j;
        this.database = database;
    }

    @Override // com.oplus.aiunit.vision.f11
    public void a(long eventTime, long uploadNum, int uploadType) {
        this.database.i(new c(eventTime, uploadType, uploadNum));
    }

    @Override // com.oplus.aiunit.vision.f11
    public void b(long eventTime, long createNum, int uploadType) {
        this.database.i(new b(eventTime, uploadType, createNum));
    }

    @Override // com.oplus.aiunit.vision.f11
    public void c() {
        NtpHelper.e.h(new Function2<Long, Integer, Unit>() { // from class: com.oplus.nearx.track.internal.storage.db.app.balance.dao.BalanceEventDaoImpl$cleanOverdueBalance$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
                invoke(l.longValue(), num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j, int i) {
                Object objM4889constructorimpl;
                Logger.b(upn.b(), "TrackBalance", "appId=[" + this.this$0.appId + "] start clean overdue balance data...", null, null, 12, null);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    TapDatabase tapDatabase = this.this$0.database;
                    StringBuilder sb = new StringBuilder();
                    sb.append("DELETE FROM balance_completeness WHERE event_time<");
                    long j2 = j - 604800000;
                    sb.append(j2);
                    tapDatabase.d(sb.toString());
                    this.this$0.database.d("DELETE FROM balance_realtime_completeness WHERE event_time<" + j2);
                    this.this$0.database.d("DELETE FROM balance_hash_completeness WHERE event_time<" + j2);
                    Logger.b(upn.b(), "TrackBalance", "appId=[" + this.this$0.appId + "] clean overdue balance data success", null, null, 12, null);
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    Logger.d(upn.b(), "TrackBalance", "appId=[" + this.this$0.appId + "] clean overdue balance data exception:" + thM4892exceptionOrNullimpl, null, null, 12, null);
                }
            }
        });
    }

    @Override // com.oplus.aiunit.vision.f11
    @Nullable
    public List<BalanceRealtimeCompleteness> d() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        this.database.i(new f(objectRef));
        return (List) objectRef.element;
    }

    @Override // com.oplus.aiunit.vision.f11
    public void e(@Nullable List<? extends ap9> dataList) {
        Object objM4889constructorimpl;
        if (dataList != null) {
            for (ap9 ap9Var : dataList) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(this.database.b("event_time=" + ap9Var.getEventTime() + " AND sequence_id='" + ap9Var.getSequenceId() + '\'', ap9Var.getClass())));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    Logger.d(upn.b(), "TrackBalance", "appId=[" + this.appId + "] remove exception:" + thM4892exceptionOrNullimpl, null, null, 12, null);
                }
            }
        }
        Logger.b(upn.b(), "TrackBalance", "appId=[" + this.appId + "] remove success", null, null, 12, null);
    }

    @Override // com.oplus.aiunit.vision.f11
    @Nullable
    public List<BalanceHashCompleteness> f() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        this.database.i(new e(objectRef));
        return (List) objectRef.element;
    }

    @Override // com.oplus.aiunit.vision.f11
    @Nullable
    public List<BalanceCompleteness> g() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        this.database.i(new d(objectRef));
        return (List) objectRef.element;
    }
}
