package com.oplus.nearx.track.internal.record;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.mn1;
import com.oplus.aiunit.vision.mpn;
import com.oplus.aiunit.vision.mx9;
import com.oplus.aiunit.vision.n07;
import com.oplus.aiunit.vision.nv9;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.ppn;
import com.oplus.aiunit.vision.uj3;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.vrn;
import com.oplus.aiunit.vision.wl1;
import com.oplus.aiunit.vision.y;
import com.oplus.aiunit.vision.yrn;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.balance.BalanceEvent;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.common.content.ContextManager;
import com.oplus.nearx.track.internal.common.ntp.NtpHelper;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventRealTime;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi;
import com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.TrackParseUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u009c\u0001\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2u\u0010\u001b\u001aq\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001a¢\u0006\u0004\b \u0010\u001fJ\u008e\u0001\u0010!\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00102u\u0010\u001b\u001aq\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u000fH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010'J%\u0010+\u001a\u00020\u001a2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020%0(2\u0006\u0010*\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010,Jy\u0010/\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00102`\u0010\u001b\u001a\\\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0-H\u0002¢\u0006\u0004\b/\u00100R\u001c\u00105\u001a\n 2*\u0004\u0018\u000101018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00107\u001a\n 2*\u0004\u0018\u000101018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010=¨\u0006>"}, d2 = {"Lcom/oplus/nearx/track/internal/record/TrackRecordManager;", "", "", "appId", "Lcom/oplus/aiunit/vision/mpn;", "trackEventDao", "Lcom/oplus/aiunit/vision/nv9;", "remoteConfigManager", "<init>", "(JLcom/oplus/aiunit/vision/mpn;Lcom/oplus/aiunit/vision/nv9;)V", "", "eventGroup", "eventId", "Lorg/json/JSONObject;", "properties", "Lkotlin/Function5;", "Lcom/oplus/nearx/track/internal/record/TrackBean;", "Lkotlin/ParameterName;", "name", "trackBean", "", DataCollection.COUNT, "", "isTrackSuccess", "isRealtimeEvent", "errorCode", "", "callBack", "g", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/jvm/functions/Function5;)V", "j", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "f", "(Lcom/oplus/nearx/track/internal/record/TrackBean;Lkotlin/jvm/functions/Function5;)V", "d", "(Lcom/oplus/nearx/track/internal/record/TrackBean;)Lcom/oplus/nearx/track/internal/record/TrackBean;", "Lcom/oplus/aiunit/vision/mx9;", "c", "(Lcom/oplus/nearx/track/internal/record/TrackBean;)Lcom/oplus/aiunit/vision/mx9;", "", "dataList", "uploadType", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;I)V", "Lkotlin/Function4;", "insertSuccess", "e", "(Lcom/oplus/nearx/track/internal/record/TrackBean;Lkotlin/jvm/functions/Function4;)V", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/ExecutorService;", "executorTrack", "b", "executorTrackRealTime", "Lcom/oplus/aiunit/vision/vrn;", "Lcom/oplus/aiunit/vision/vrn;", "trackToDccHelper", "J", "Lcom/oplus/aiunit/vision/mpn;", "Lcom/oplus/aiunit/vision/nv9;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackRecordManager {

    /* renamed from: a, reason: from kotlin metadata */
    public final ExecutorService executorTrack;

    /* renamed from: b, reason: from kotlin metadata */
    public final ExecutorService executorTrackRealTime;

    /* renamed from: c, reason: from kotlin metadata */
    public vrn trackToDccHelper;

    /* renamed from: d, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: e, reason: from kotlin metadata */
    public final mpn trackEventDao;

    /* renamed from: f, reason: from kotlin metadata */
    public final nv9 remoteConfigManager;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "newThread"}, k = 3, mv = {1, 1, 16})
    public static final class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "track_timing_task_" + TrackRecordManager.this.appId);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "newThread"}, k = 3, mv = {1, 1, 16})
    public static final class b implements ThreadFactory {
        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "track_realTime_task_" + TrackRecordManager.this.appId);
        }
    }

    public TrackRecordManager(long j, @NotNull mpn trackEventDao, @NotNull nv9 remoteConfigManager) {
        Intrinsics.checkParameterIsNotNull(trackEventDao, "trackEventDao");
        Intrinsics.checkParameterIsNotNull(remoteConfigManager, "remoteConfigManager");
        this.appId = j;
        this.trackEventDao = trackEventDao;
        this.remoteConfigManager = remoteConfigManager;
        this.executorTrack = Executors.newSingleThreadExecutor(new a());
        this.executorTrackRealTime = Executors.newSingleThreadExecutor(new b());
    }

    public final mx9 c(TrackBean trackBean) {
        boolean z = trackBean.getEvent_net_type().getLevel() == EventNetType.NET_TYPE_ALL_NET.getLevel();
        int upload_type = trackBean.getUpload_type();
        int data_type = trackBean.getData_type();
        JSONObject jSONObjectC = TrackParseUtil.b.c(trackBean, this.appId);
        wl1 wl1VarO = TrackApi.INSTANCE.h(this.appId).getRemoteConfigManager().o(trackBean.getEvent_group(), trackBean.getEvent_id());
        Logger.b(upn.b(), "TrackRecord", "appId=[" + this.appId + "] event_group: " + trackBean.getEvent_group() + ", event_id: " + trackBean.getEvent_id() + " bitMapConfig= " + wl1VarO, null, null, 12, null);
        if (wl1VarO.b()) {
            if (this.trackToDccHelper == null) {
                this.trackToDccHelper = new vrn(pf8.m.c());
            }
            vrn vrnVar = this.trackToDccHelper;
            if (vrnVar != null) {
                vrnVar.a(jSONObjectC, wl1VarO.a());
            }
        }
        Logger.b(upn.b(), "TrackRecord", "appId=[" + this.appId + "] uploadType[" + upload_type + "], track event unencrypted data=[" + ppn.a.d(jSONObjectC) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        y yVar = y.c;
        String string = jSONObjectC.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "dataJson.toString()");
        String strD = yVar.d(string, ContextManager.b.b(this.appId).k());
        if (strD != null) {
            return upload_type == UploadType.REALTIME.getUploadType() ? new TrackEventRealTime(0L, strD, trackBean.getEvent_time(), 0, false, 0, 1, data_type, trackBean.getEvent_cache_status(), 56, null) : upload_type == UploadType.HASH.getUploadType() ? z ? new TrackEventHashAllNet(0L, strD, trackBean.getEvent_time(), 0, false, 0, 1, data_type, trackBean.getEvent_cache_status(), 56, null) : new TrackEventHashWifi(0L, strD, trackBean.getEvent_time(), 0, false, 0, 1, data_type, trackBean.getEvent_cache_status(), 56, null) : z ? new TrackEventAllNet(0L, strD, trackBean.getEvent_time(), 0, false, 0, 1, data_type, trackBean.getEvent_cache_status(), 56, null) : new TrackEventWifi(0L, strD, trackBean.getEvent_time(), 0, false, 0, 1, data_type, trackBean.getEvent_cache_status(), 56, null);
        }
        Logger.l(upn.b(), "TrackRecord", "appId=[" + this.appId + "], result=[success:false, msg:\"event encrypt failed\"], data=[" + jSONObjectC + ".toString()]", null, null, 12, null);
        return null;
    }

    public final TrackBean d(TrackBean trackBean) {
        if (mn1.b.a(trackBean, this.appId) != null) {
            return n07.a.c(trackBean, this.appId);
        }
        Logger.l(upn.b(), "TrackRecord", "appId=[" + this.appId + "], result=[success:false, msg:\"event is filtered by the blacklist\"], data=[" + trackBean + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        return null;
    }

    public final void e(TrackBean trackBean, Function4<? super Integer, ? super Boolean, ? super Boolean, ? super Integer, Unit> callBack) {
        boolean zIs_realtime = trackBean.is_realtime();
        int upload_type = trackBean.getUpload_type();
        int data_type = trackBean.getData_type();
        mx9 mx9VarC = c(trackBean);
        if (mx9VarC == null) {
            callBack.invoke(0, Boolean.valueOf(zIs_realtime), Boolean.FALSE, Integer.valueOf(ErrorInfo.ENV_ERROR_NO_HOST));
            return;
        }
        int iE = this.trackEventDao.e(CollectionsKt.mutableListOf(mx9VarC));
        boolean z = iE != -1;
        if (z) {
            boolean z2 = data_type == DataType.TECH.getDataType();
            if (z && mx9VarC.getEventCacheStatus() == 1 && !z2) {
                h(CollectionsKt.mutableListOf(mx9VarC), upload_type);
            }
            callBack.invoke(Integer.valueOf(TrackApi.INSTANCE.h(this.appId).t().a().a(this.appId, data_type, upload_type, iE)), Boolean.valueOf(zIs_realtime), Boolean.valueOf(z), 200);
            return;
        }
        Logger.l(upn.b(), "TrackRecord", "appId=[" + this.appId + "], result=[success:false, msg:\"event save database failed\"], data=[" + trackBean + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        callBack.invoke(Integer.valueOf(iE), Boolean.valueOf(zIs_realtime), Boolean.valueOf(z), -200);
    }

    public final void f(TrackBean trackBean, final Function5<? super TrackBean, ? super Integer, ? super Boolean, ? super Boolean, ? super Integer, Unit> callBack) {
        Logger.l(upn.b(), "TrackEvent", "appId=[" + this.appId + "], data=[" + trackBean + "]]", null, null, 12, null);
        final TrackBean trackBeanD = d(trackBean);
        if (trackBeanD != null) {
            e(trackBeanD, new Function4<Integer, Boolean, Boolean, Integer, Unit>() { // from class: com.oplus.nearx.track.internal.record.TrackRecordManager$track$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool, Boolean bool2, Integer num2) {
                    invoke(num.intValue(), bool.booleanValue(), bool2.booleanValue(), num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i, boolean z, boolean z2, int i2) {
                    callBack.invoke(trackBeanD, Integer.valueOf(i), Boolean.valueOf(z2), Boolean.valueOf(z), Integer.valueOf(i2));
                }
            });
        } else {
            Boolean bool = Boolean.FALSE;
            callBack.invoke(trackBean, 0, bool, bool, -100);
        }
    }

    public final void g(@NotNull final String eventGroup, @NotNull final String eventId, @NotNull final JSONObject properties, @NotNull final Function5<? super TrackBean, ? super Integer, ? super Boolean, ? super Boolean, ? super Integer, Unit> callBack) {
        Intrinsics.checkParameterIsNotNull(eventGroup, "eventGroup");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(properties, "properties");
        Intrinsics.checkParameterIsNotNull(callBack, "callBack");
        Runnable runnable = new Runnable() { // from class: com.oplus.nearx.track.internal.record.TrackRecordManager$track$runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                String strE;
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = 0L;
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 1;
                boolean isFirstRequestEventRule = pf8.m.e() ? TrackApi.INSTANCE.h(this.i.appId).getIsFirstRequestEventRule() : SharePreferenceHelper.i(this.i.appId).getBoolean("is_first_request_event_rule", true);
                try {
                    strE = upn.e(properties);
                } catch (Exception e) {
                    Logger.d(upn.b(), "TrackExt", e.toString(), null, null, 12, null);
                    strE = "{}";
                }
                String str = strE;
                NtpHelper.e.h(new Function2<Long, Integer, Unit>() { // from class: com.oplus.nearx.track.internal.record.TrackRecordManager$track$runnable$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
                        invoke(l.longValue(), num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(long j, int i) {
                        longRef.element = j;
                        intRef.element = i;
                    }
                });
                this.i.f(new TrackBean(eventGroup, eventId, longRef.element, str, intRef.element, null, null, null, null, 0L, 0, false, 0, 0, null, isFirstRequestEventRule ? 1 : 0, 32736, null), callBack);
            }
        };
        if (n07.a.b(this.appId, eventGroup, eventId)) {
            this.executorTrackRealTime.execute(runnable);
        } else {
            this.executorTrack.execute(runnable);
        }
    }

    public final void h(List<? extends mx9> dataList, int uploadType) {
        if (this.remoteConfigManager.b()) {
            BalanceEvent balanceEventD = BalanceEvent.INSTANCE.d();
            balanceEventD.h(uploadType);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = dataList.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((mx9) it.next()).getEventTime()));
            }
            balanceEventD.f(arrayList);
            TrackApi.INSTANCE.h(this.appId).v().i(balanceEventD);
        }
    }

    public final void i() {
        List<mx9> listC;
        if (uj3.d.c()) {
            Logger.b(upn.b(), "TrackRecord", "appId=" + this.appId + ", updateEventCacheStatusWhenEventRuleError should not run on main thread!", null, null, 12, null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        do {
            listC = this.trackEventDao.c(j, 100, 0, TrackEventRealTime.class);
            List<mx9> list = listC;
            if (list == null || list.isEmpty()) {
                Logger.b(upn.b(), "TrackRecord", "appId=" + this.appId + ", updateEventCacheStatusWhenEventRuleError queryEvent return empty data", null, null, 12, null);
                break;
            }
            int iE = ppn.a.e(TrackEventRealTime.class);
            System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listC.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((mx9) it.next()).get_id()));
            }
            int iA = this.trackEventDao.a(arrayList, 1, DataType.BIZ.getDataType(), TrackEventRealTime.class);
            Logger.b(upn.b(), "TrackRecord", "appId=" + this.appId + ", trackEventDao updateEventCacheStatusWhenEventRuleError event size=[" + listC.size() + "], really updateSize=[" + iA + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            h(listC, iE);
            j = ((mx9) CollectionsKt.last((List) listC)).get_id() + 1;
        } while (listC.size() >= 100);
        nx9 nx9VarY = TrackApi.INSTANCE.h(this.appId).y();
        if (nx9VarY == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.upload.TrackUploadManager");
        }
        ((yrn) nx9VarY).getRealTimeWorker().b();
        Logger.b(upn.b(), "TrackRecord", "appId=" + this.appId + ", updateEventCacheStatusWhenEventRuleError consume times=[" + (System.currentTimeMillis() - jCurrentTimeMillis) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
    }

    public final void j() {
        List<mx9> listC;
        Class<TrackEventRealTime> cls;
        if (uj3.d.c()) {
            Logger.b(upn.b(), "TrackRecord", "appId=" + this.appId + ", updateEventCacheStatusWhenEventRuleSuccess should not run on main thread!", null, null, 12, null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        do {
            listC = this.trackEventDao.c(j, 100, 0, TrackEventRealTime.class);
            List<mx9> list = listC;
            if (list != null && !list.isEmpty()) {
                Class<TrackEventRealTime> cls2 = TrackEventRealTime.class;
                int iE = ppn.a.e(cls2);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listC) {
                    n07 n07Var = n07.a;
                    Class<TrackEventRealTime> cls3 = cls2;
                    long j2 = this.appId;
                    Integer numValueOf = Integer.valueOf(n07Var.a(j2, TrackParseUtil.b.b(j2, (mx9) obj)));
                    Object arrayList = linkedHashMap.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList);
                    }
                    ((List) arrayList).add(obj);
                    cls2 = cls3;
                }
                Class<TrackEventRealTime> cls4 = cls2;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((Number) entry.getKey()).intValue() == 1) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = ((Iterable) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Long.valueOf(((mx9) it.next()).get_id()));
                        }
                        cls = cls4;
                        int iA = this.trackEventDao.a(arrayList2, 1, DataType.BIZ.getDataType(), cls);
                        Logger.b(upn.b(), "TrackRecord", "appId=" + this.appId + ", trackEventDao updateEventCacheStatusWhenEventRuleSuccess event size=[" + ((List) entry.getValue()).size() + "], really updateSize=[" + iA + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                        h((List) entry.getValue(), iE);
                    } else {
                        cls = cls4;
                        if (((Number) entry.getKey()).intValue() == -1) {
                            int iB = this.trackEventDao.b((List) entry.getValue());
                            Logger.b(upn.b(), "TrackRecord", "appId=" + this.appId + ", trackEventDao removeEvent event size=[" + ((List) entry.getValue()).size() + "], really removeSize=[" + iB + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                        }
                    }
                    cls4 = cls;
                }
                Logger.b(upn.b(), "TrackRecord", "updateEventCacheStatusWhenEventRuleSuccess consume times=[" + (System.currentTimeMillis() - jCurrentTimeMillis2) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                j = ((mx9) CollectionsKt.last((List) listC)).get_id() + 1;
                if (listC == null) {
                    break;
                }
            } else {
                Logger.b(upn.b(), "TrackRecord", "appId=" + this.appId + ", updateEventCacheStatusWhenEventRuleSuccess queryEvent return empty data", null, null, 12, null);
                break;
            }
        } while (listC.size() >= 100);
        nx9 nx9VarY = TrackApi.INSTANCE.h(this.appId).y();
        if (nx9VarY == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.upload.TrackUploadManager");
        }
        ((yrn) nx9VarY).getRealTimeWorker().b();
        Logger.b(upn.b(), "TrackRecord", "appId=" + this.appId + ", updateEventCacheStatus consume times=[" + (System.currentTimeMillis() - jCurrentTimeMillis) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
    }
}
