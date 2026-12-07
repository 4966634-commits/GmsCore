package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.session.MediaSessionService;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.device_data_sync.data_sync.SportRecordFileImportResult;
import com.heytap.sports.cast.manager.SportCastRecordCoordinator;
import com.heytap.sports.cast.manager.k;
import com.heytap.sports.cast.util.SportCastTimeoutJob;
import com.heytap.sports.cast.watch.protocol.StatsRecordAssembleError;
import com.oplus.aiunit.vision.AssembledSportRecord;
import com.oplus.aiunit.vision.SportCastEndLifecycleState;
import com.oplus.aiunit.vision.SportCastEndStateResult;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.c2k;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.e2k;
import com.oplus.aiunit.vision.e5k;
import com.oplus.aiunit.vision.j2k;
import com.oplus.aiunit.vision.m5a;
import com.oplus.aiunit.vision.mf5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.z1k;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 D2\u00020\u0001:\u0001HBK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\u00162\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0016¢\u0006\u0004\b,\u0010(J\r\u0010-\u001a\u00020\u0016¢\u0006\u0004\b-\u0010(J\r\u0010.\u001a\u00020\u0016¢\u0006\u0004\b.\u0010(J\r\u0010/\u001a\u00020\u000f¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00162\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u001bH\u0000¢\u0006\u0004\b7\u0010+J\u000f\u00108\u001a\u00020\u0016H\u0002¢\u0006\u0004\b8\u0010(J\u000f\u00109\u001a\u00020\u0016H\u0002¢\u0006\u0004\b9\u0010(J\u001f\u0010:\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b:\u0010\"J\u0017\u0010;\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u00020\u00162\b\b\u0002\u0010=\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0016H\u0002¢\u0006\u0004\b@\u0010(J#\u0010B\u001a\u00020\u00162\u0006\u0010 \u001a\u00020A2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0016H\u0002¢\u0006\u0004\bD\u0010(J\u000f\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR$\u00104\u001a\u0002032\u0006\u0010V\u001a\u0002038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010\\R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010`R\u0014\u0010d\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010cR\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010c¨\u0006f"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastRecordCoordinator;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/oplus/aiunit/vision/j2k;", "repository", "Lcom/oplus/aiunit/vision/e2k;", "recordSurface", "Lcom/oplus/aiunit/vision/z1k;", "callback", "Lcom/heytap/sports/cast/manager/m;", "reducer", "Lcom/oplus/aiunit/vision/c2k;", "logger", "Lkotlin/Function0;", "", "canPostPromotedViewRecord", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/oplus/aiunit/vision/j2k;Lcom/oplus/aiunit/vision/e2k;Lcom/oplus/aiunit/vision/z1k;Lcom/heytap/sports/cast/manager/m;Lcom/oplus/aiunit/vision/c2k;Lkotlin/jvm/functions/Function0;)V", "Lcom/oplus/aiunit/vision/o3p;", "lastDisplayData", "skipWaitingNotification", "", "q", "(Lcom/oplus/aiunit/vision/o3p;Z)V", "Lcom/oplus/aiunit/vision/wn0;", "record", "", "deviceMac", "x", "(Lcom/oplus/aiunit/vision/wn0;Ljava/lang/String;)V", "Lcom/heytap/health/device_data_sync/data_sync/SportRecordFileImportResult;", "result", TtmlNode.TAG_P, "(Lcom/heytap/health/device_data_sync/data_sync/SportRecordFileImportResult;Lcom/oplus/aiunit/vision/wn0;)V", "Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", StravaActivity.ERROR, "w", "(Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;)V", "v", "()V", "recordId", "B", "(Ljava/lang/String;)V", "D", "C", CmcdData.STREAM_TYPE_LIVE, CmcdData.STREAMING_FORMAT_SS, "()Z", "t", "()Ljava/lang/String;", "Lcom/heytap/sports/cast/manager/SportCastEndState;", "endState", "H", "(Lcom/heytap/sports/cast/manager/SportCastEndState;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "u", ExifInterface.LONGITUDE_EAST, "z", "k", "(Lcom/heytap/health/device_data_sync/data_sync/SportRecordFileImportResult;)V", "fallbackOnEmpty", UserInfo.SEX_FEMALE, "(Z)V", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/r0k;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/r0k;Ljava/lang/String;)V", "n", "Lcom/oplus/aiunit/vision/q0k;", "o", "()Lcom/oplus/aiunit/vision/q0k;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineScope;", "b", "Lcom/oplus/aiunit/vision/j2k;", "c", "Lcom/oplus/aiunit/vision/e2k;", "d", "Lcom/oplus/aiunit/vision/z1k;", "e", "Lcom/heytap/sports/cast/manager/m;", "f", "Lcom/oplus/aiunit/vision/c2k;", "g", "Lkotlin/jvm/functions/Function0;", "value", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/sports/cast/manager/SportCastEndState;", "r", "()Lcom/heytap/sports/cast/manager/SportCastEndState;", "Lio/reactivex/rxjava3/disposables/a;", "Lio/reactivex/rxjava3/disposables/a;", "latestRecordQueryDisposable", "j", "Lcom/oplus/aiunit/vision/o3p;", "Ljava/lang/String;", "lastReadyRecordId", "Lcom/heytap/sports/cast/util/SportCastTimeoutJob;", "Lcom/heytap/sports/cast/util/SportCastTimeoutJob;", "endWaitingTimeout", "viewRecordDowngradeTimeout", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastRecordCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastRecordCoordinator.kt\ncom/heytap/sports/cast/manager/SportCastRecordCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,404:1\n1#2:405\n1869#3,2:406\n*S KotlinDebug\n*F\n+ 1 SportCastRecordCoordinator.kt\ncom/heytap/sports/cast/manager/SportCastRecordCoordinator\n*L\n354#1:406,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportCastRecordCoordinator {
    public static final int o = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final j2k repository;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final e2k recordSurface;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final z1k callback;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final m reducer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final c2k logger;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> canPostPromotedViewRecord;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public SportCastEndState endState;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a latestRecordQueryDisposable;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public WatchSportDisplayData lastDisplayData;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public String lastReadyRecordId;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final SportCastTimeoutJob endWaitingTimeout;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final SportCastTimeoutJob viewRecordDowngradeTimeout;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ boolean j;

        public b(boolean z) {
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends TrackMetadataStat> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            if (SportCastRecordCoordinator.this.getEndState() != SportCastEndState.WAITING_RECORD) {
                return;
            }
            TrackMetadataStat trackMetadataStat = (TrackMetadataStat) CollectionsKt.firstOrNull((List) list);
            String clientDataId = trackMetadataStat != null ? trackMetadataStat.getClientDataId() : null;
            if (clientDataId != null && clientDataId.length() != 0) {
                SportCastRecordCoordinator.this.A(clientDataId);
                return;
            }
            SportCastRecordCoordinator.this.logger.info("queryLatestRecordAfterEnd: no record id");
            if (this.j) {
                SportCastRecordCoordinator.this.m();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ boolean j;

        public c(boolean z) {
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            SportCastRecordCoordinator.this.logger.error("queryLatestRecordAfterEnd error: " + error.getMessage());
            if (this.j && SportCastRecordCoordinator.this.getEndState() == SportCastEndState.WAITING_RECORD) {
                SportCastRecordCoordinator.this.m();
            }
        }
    }

    public SportCastRecordCoordinator(@NotNull CoroutineScope scope, @NotNull j2k repository, @NotNull e2k recordSurface, @NotNull z1k callback, @NotNull m reducer, @NotNull c2k logger, @NotNull Function0<Boolean> canPostPromotedViewRecord) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(recordSurface, "recordSurface");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(canPostPromotedViewRecord, "canPostPromotedViewRecord");
        this.scope = scope;
        this.repository = repository;
        this.recordSurface = recordSurface;
        this.callback = callback;
        this.reducer = reducer;
        this.logger = logger;
        this.canPostPromotedViewRecord = canPostPromotedViewRecord;
        this.endState = SportCastEndState.NONE;
        this.endWaitingTimeout = new SportCastTimeoutJob(scope);
        this.viewRecordDowngradeTimeout = new SportCastTimeoutJob(scope);
    }

    public static /* synthetic */ void G(SportCastRecordCoordinator sportCastRecordCoordinator, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        sportCastRecordCoordinator.F(z);
    }

    public static final boolean c() {
        return e5k.a.a();
    }

    public static /* synthetic */ void j(SportCastRecordCoordinator sportCastRecordCoordinator, SportCastEndStateResult sportCastEndStateResult, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        sportCastRecordCoordinator.i(sportCastEndStateResult, str);
    }

    public static final void y(SportCastRecordCoordinator sportCastRecordCoordinator, AssembledSportRecord assembledSportRecord, SportRecordFileImportResult sportRecordFileImportResult) {
        Intrinsics.checkNotNull(sportRecordFileImportResult);
        sportCastRecordCoordinator.p(sportRecordFileImportResult, assembledSportRecord);
    }

    public final void A(@NotNull String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        this.lastReadyRecordId = recordId;
        SportCastEndStateResult sportCastEndStateResultE = this.reducer.e(o(), this.canPostPromotedViewRecord.invoke().booleanValue());
        i(sportCastEndStateResultE, recordId);
        if (sportCastEndStateResultE.a().isEmpty()) {
            return;
        }
        this.callback.a(recordId);
    }

    public final void B(@Nullable String recordId) {
        String str;
        if (recordId != null && recordId.length() != 0 && (str = this.lastReadyRecordId) != null && str.length() != 0 && !Intrinsics.areEqual(recordId, this.lastReadyRecordId)) {
            this.logger.info("ignore ACTION_RECORD_READY_CLICKED: recordId=" + recordId + " != lastReadyRecordId=" + this.lastReadyRecordId);
            return;
        }
        this.logger.info("received ACTION_RECORD_READY_CLICKED: endState=" + this.endState + ", recordId=" + recordId + ", lastReady=" + this.lastReadyRecordId + ", dismiss end-state surface");
        SportCastEndState sportCastEndState = this.endState;
        if (sportCastEndState != SportCastEndState.NONE) {
            l();
        }
        if (sportCastEndState == SportCastEndState.RECORD_READY_NORMAL || sportCastEndState == SportCastEndState.WAITING_RECORD) {
            this.recordSurface.b();
        } else {
            this.recordSurface.a();
        }
    }

    public final void C() {
        if (this.endState != SportCastEndState.WAITING_RECORD) {
            return;
        }
        this.logger.info("received TODAY_RECORD_REFRESH while waiting end record");
        G(this, false, 1, null);
    }

    public final void D() {
        SportCastEndState sportCastEndState = this.endState;
        if (sportCastEndState == SportCastEndState.RECORD_READY || sportCastEndState == SportCastEndState.RECORD_READY_NORMAL) {
            this.viewRecordDowngradeTimeout.b();
            this.logger.info("onUserDismissedNotification: cancelled view-record downgrade timeout, endState=" + this.endState);
        }
    }

    public final void E() {
        SportCastEndStateResult sportCastEndStateResultF = this.reducer.f(o());
        j(this, sportCastEndStateResultF, null, 2, null);
        if (sportCastEndStateResultF.a().isEmpty()) {
            return;
        }
        this.logger.info("view-record 10min downgrade to normal notification");
    }

    public final void F(boolean fallbackOnEmpty) {
        io.reactivex.rxjava3.disposables.a aVar = this.latestRecordQueryDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.latestRecordQueryDisposable = this.repository.a().b(new b(fallbackOnEmpty), new c(fallbackOnEmpty));
    }

    public final void H(@NotNull SportCastEndState endState) {
        Intrinsics.checkNotNullParameter(endState, "endState");
        this.endState = endState;
    }

    public final void i(SportCastEndStateResult result, String recordId) {
        this.endState = result.getState().getEndState();
        for (k kVar : result.a()) {
            if (Intrinsics.areEqual(kVar, k.b.a)) {
                n();
            } else if (Intrinsics.areEqual(kVar, k.e.a)) {
                this.recordSurface.c(this.lastDisplayData);
            } else if (Intrinsics.areEqual(kVar, k.d.a)) {
                this.recordSurface.d();
            } else if (Intrinsics.areEqual(kVar, k.h.a)) {
                this.recordSurface.f(this.lastDisplayData);
                this.callback.d();
            } else if (Intrinsics.areEqual(kVar, k.g.a)) {
                this.endWaitingTimeout.c(10000L, new SportCastRecordCoordinator$apply$1$1(this));
            } else {
                String str = "";
                if (Intrinsics.areEqual(kVar, k.i.a)) {
                    e2k e2kVar = this.recordSurface;
                    WatchSportDisplayData watchSportDisplayData = this.lastDisplayData;
                    if (recordId == null) {
                        String str2 = this.lastReadyRecordId;
                        if (str2 != null) {
                            str = str2;
                        }
                    } else {
                        str = recordId;
                    }
                    e2kVar.g(watchSportDisplayData, str);
                } else if (Intrinsics.areEqual(kVar, k.f.a)) {
                    this.viewRecordDowngradeTimeout.c(MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS, new SportCastRecordCoordinator$apply$1$2(this));
                } else if (Intrinsics.areEqual(kVar, k.c.a)) {
                    e2k e2kVar2 = this.recordSurface;
                    WatchSportDisplayData watchSportDisplayData2 = this.lastDisplayData;
                    if (recordId == null) {
                        String str3 = this.lastReadyRecordId;
                        if (str3 != null) {
                            str = str3;
                        }
                    } else {
                        str = recordId;
                    }
                    e2kVar2.e(watchSportDisplayData2, str);
                } else {
                    if (!Intrinsics.areEqual(kVar, k.a.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.recordSurface.b();
                }
            }
        }
    }

    public final void k(SportRecordFileImportResult result) {
        WatchSportDisplayData watchSportDisplayDataA;
        WatchSportDisplayData watchSportDisplayData = this.lastDisplayData;
        if (watchSportDisplayData == null || (watchSportDisplayDataA = m5a.a.a(watchSportDisplayData, result)) == null) {
            return;
        }
        this.lastDisplayData = watchSportDisplayDataA;
        this.logger.info("[1.9] imported stat applied: distance=" + watchSportDisplayDataA.getDistance() + "km, duration=" + watchSportDisplayDataA.getDuration() + ", calories=" + watchSportDisplayDataA.getCalories());
    }

    public final void l() {
        j(this, this.reducer.a(o()), null, 2, null);
    }

    public final void m() {
        l();
        this.recordSurface.b();
        this.callback.c();
    }

    public final void n() {
        this.endWaitingTimeout.b();
        this.viewRecordDowngradeTimeout.b();
        io.reactivex.rxjava3.disposables.a aVar = this.latestRecordQueryDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.latestRecordQueryDisposable = null;
        this.callback.b();
    }

    public final SportCastEndLifecycleState o() {
        return new SportCastEndLifecycleState(this.endState);
    }

    public final void p(@NotNull SportRecordFileImportResult result, @NotNull AssembledSportRecord record) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(record, "record");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new SportCastRecordCoordinator$dispatchRecordImportResult$1(this, result, record, null), 1, null);
    }

    public final void q(@Nullable WatchSportDisplayData lastDisplayData, boolean skipWaitingNotification) {
        this.lastDisplayData = lastDisplayData;
        j(this, this.reducer.c(o(), skipWaitingNotification), null, 2, null);
        this.logger.info("enterEndWaiting: skipNotification=" + skipWaitingNotification + ", timeout=10000ms");
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final SportCastEndState getEndState() {
        return this.endState;
    }

    public final boolean s() {
        return this.endState != SportCastEndState.NONE;
    }

    @Nullable
    public final String t() {
        String str = this.lastReadyRecordId;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final void u() {
        SportCastEndStateResult sportCastEndStateResultG = this.reducer.g(o());
        j(this, sportCastEndStateResultG, null, 2, null);
        if (sportCastEndStateResultG.a().isEmpty()) {
            return;
        }
        this.logger.info("end waiting timeout, dismissing end-state notification");
    }

    public final void v() {
        j(this, this.reducer.d(o()), null, 2, null);
    }

    public final void w(@Nullable StatsRecordAssembleError error) {
        this.logger.a("[1.9] sport record chunk failed: error=" + error);
        F(true);
    }

    public final void x(@NotNull final AssembledSportRecord record, @NotNull String deviceMac) {
        Object objNavigation;
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        this.logger.info("[1.9] onSportRecordFileReady: file=" + record.getFile().getName() + ", size=" + record.getFileSize() + ", crc16=" + record.getCrc16());
        try {
            objNavigation = u1.c().a("/wsport/sporthealth/DataSyncServiceImpl").navigation();
        } catch (Exception e) {
            this.logger.error("[1.9] get IDataSyncService failed: " + e.getMessage());
        }
        IDataSyncService iDataSyncService = objNavigation instanceof IDataSyncService ? (IDataSyncService) objNavigation : null;
        if (iDataSyncService == null) {
            w(null);
        } else {
            iDataSyncService.d1(record.getFile().getAbsolutePath(), deviceMac, new ci3() { // from class: com.oplus.aiunit.vision.b2k
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    SportCastRecordCoordinator.y(this.a, record, (SportRecordFileImportResult) obj);
                }
            });
        }
    }

    public final void z(SportRecordFileImportResult result, AssembledSportRecord record) {
        String clientDataId;
        this.logger.info("[1.9] importSportRecordFile result=" + result);
        if (!result.isSuccess() || (clientDataId = result.getClientDataId()) == null || clientDataId.length() == 0) {
            F(true);
            return;
        }
        record.getFile().delete();
        k(result);
        String clientDataId2 = result.getClientDataId();
        Intrinsics.checkNotNullExpressionValue(clientDataId2, "getClientDataId(...)");
        A(clientDataId2);
    }

    public /* synthetic */ SportCastRecordCoordinator(CoroutineScope coroutineScope, j2k j2kVar, e2k e2kVar, z1k z1kVar, m mVar, c2k c2kVar, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, j2kVar, e2kVar, z1kVar, (i & 16) != 0 ? new m() : mVar, (i & 32) != 0 ? mf5.a : c2kVar, (i & 64) != 0 ? new Function0() { // from class: com.oplus.aiunit.vision.a2k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SportCastRecordCoordinator.c());
            }
        } : function0);
    }
}
