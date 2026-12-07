package com.heytap.sports.record.watchjump;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.band.cities.CityBean;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.watchjump.WatchSportAutoJumpHelper;
import com.oplus.aiunit.vision.AutoJumpRecord;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.o6b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.ryk;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import java.util.List;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0003J\u001d\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010)2\u0006\u0010%\u001a\u00020\u001cH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001cH\u0002¢\u0006\u0004\b/\u00100R\u0016\u00103\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/heytap/sports/record/watchjump/WatchSportAutoJumpHelper;", "", "<init>", "()V", "", "q", "Landroid/content/Intent;", "intent", "", "j", "(Landroid/content/Intent;)Z", "Landroid/app/Activity;", "activity", "u", "(Landroid/app/Activity;Landroid/content/Intent;)V", "v", "", "startTimestamp", "endTimestamp", "o", "(JJ)V", CityBean.FLAG, "k", "(Z)V", "Landroid/content/Context;", "context", "n", "(Landroid/content/Context;)V", "", "recordId", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Z", "g", "()Ljava/lang/String;", TtmlNode.END, CmcdData.OBJECT_TYPE_MANIFEST, "(J)Z", "ssoid", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "r", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ew0;", "record", "t", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/ew0;)V", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ew0;", TtmlNode.TAG_P, "(Ljava/lang/String;)Ljava/lang/String;", "b", "Z", "isRouterActivityLaunch", "Lcom/google/gson/Gson;", "c", "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/google/gson/Gson;", "gson", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "d", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchSportAutoJumpHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchSportAutoJumpHelper.kt\ncom/heytap/sports/record/watchjump/WatchSportAutoJumpHelper\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,244:1\n46#2,4:245\n*S KotlinDebug\n*F\n+ 1 WatchSportAutoJumpHelper.kt\ncom/heytap/sports/record/watchjump/WatchSportAutoJumpHelper\n*L\n50#1:245,4\n*E\n"})
/* loaded from: classes7.dex */
public final class WatchSportAutoJumpHelper {

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean isRouterActivityLaunch;

    @NotNull
    public static final WatchSportAutoJumpHelper a = new WatchSportAutoJumpHelper();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy gson = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.l3p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WatchSportAutoJumpHelper.i();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineExceptionHandler exceptionHandler = new a(CoroutineExceptionHandler.INSTANCE);
    public static final int e = 8;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 WatchSportAutoJumpHelper.kt\ncom/heytap/sports/record/watchjump/WatchSportAutoJumpHelper\n*L\n1#1,48:1\n51#2,2:49\n*E\n"})
    public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public a(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("WatchSportAutoJump", "coroutine exception: " + exception);
        }
    }

    public static final Gson i() {
        return new Gson();
    }

    public final String g() {
        String ssoid = bm.a().getSsoid();
        if (ssoid == null || StringsKt.isBlank(ssoid)) {
            return null;
        }
        return ssoid;
    }

    public final Gson h() {
        return (Gson) gson.getValue();
    }

    public final boolean j(@Nullable Intent intent) {
        boolean z = false;
        if (intent == null) {
            return false;
        }
        if ((intent.getFlags() & 1048576) != 0) {
            f2b.o("WatchSportAutoJump", "isColdLaunchFromRecentTaskOrIcon from_Recent");
            return true;
        }
        Activity activityN = bt.j().n();
        if (activityN != null && activityN.isTaskRoot() && Intrinsics.areEqual(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.LAUNCHER") && (intent.getFlags() & 268435456) != 0 && (intent.getFlags() & 2097152) != 0) {
            z = true;
        }
        f2b.o("WatchSportAutoJump", "isColdLaunchFromRecentTaskOrIcon from_Icon=" + z);
        return z;
    }

    public final void k(boolean flag) {
        isRouterActivityLaunch = flag;
    }

    public final boolean l(String recordId) {
        List<Activity> list;
        Stack<Activity> stackM = bt.j().m();
        if (stackM != null && (list = CollectionsKt.toList(stackM)) != null) {
            for (Activity activity : list) {
                if (activity instanceof RecordDetailsActivity) {
                    Intent intent = ((RecordDetailsActivity) activity).getIntent();
                    if (Intrinsics.areEqual(recordId, intent != null ? intent.getStringExtra("EXTRA_KEY_RECORD_SPORT") : null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean m(long end) {
        if (end <= 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - end;
        return 0 <= jCurrentTimeMillis && jCurrentTimeMillis < 7200001;
    }

    public final void n(Context context) {
        String strG = g();
        if (strG == null) {
            f2b.c("WatchSportAutoJump", "tryJump ssoid empty, skip");
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("WatchAutoJmp")), exceptionHandler, null, new WatchSportAutoJumpHelper$launchJump$1(strG, context, null), 2, null);
        }
    }

    public final void o(long startTimestamp, long endTimestamp) {
        AutoJumpRecord autoJumpRecordS;
        String strG = g();
        if (strG == null || (autoJumpRecordS = s(strG)) == null || autoJumpRecordS.getStatus() == 1 || autoJumpRecordS.getStart() != startTimestamp || autoJumpRecordS.getEnd() != endTimestamp) {
            return;
        }
        AutoJumpRecord autoJumpRecordB = AutoJumpRecord.b(autoJumpRecordS, null, 0L, 0L, 0, 1, 15, null);
        t(strG, autoJumpRecordB);
        f2b.o("WatchSportAutoJump", "markViewedIfMatched matched, set status=1: " + autoJumpRecordB);
    }

    public final String p(String ssoid) {
        String strB = o6b.b(ssoid);
        Intrinsics.checkNotNullExpressionValue(strB, "computeMD5(...)");
        return strB;
    }

    public final void q() {
        String strG = g();
        if (strG == null) {
            f2b.c("WatchSportAutoJump", "onSportRecordSynced ssoid empty, skip");
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("WatchAutoJmp")), exceptionHandler, null, new WatchSportAutoJumpHelper$onSportRecordSynced$1(strG, null), 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(String str, Continuation<? super TrackMetadataStat> continuation) {
        WatchSportAutoJumpHelper$queryLatestWatchRecord$1 watchSportAutoJumpHelper$queryLatestWatchRecord$1;
        if (continuation instanceof WatchSportAutoJumpHelper$queryLatestWatchRecord$1) {
            watchSportAutoJumpHelper$queryLatestWatchRecord$1 = (WatchSportAutoJumpHelper$queryLatestWatchRecord$1) continuation;
            int i = watchSportAutoJumpHelper$queryLatestWatchRecord$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                watchSportAutoJumpHelper$queryLatestWatchRecord$1.label = i - Integer.MIN_VALUE;
            } else {
                watchSportAutoJumpHelper$queryLatestWatchRecord$1 = new WatchSportAutoJumpHelper$queryLatestWatchRecord$1(this, continuation);
            }
        }
        Object objC = watchSportAutoJumpHelper$queryLatestWatchRecord$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = watchSportAutoJumpHelper$queryLatestWatchRecord$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(str);
            dataReadOption.setDataTable(1041);
            dataReadOption.setReadSportMode(-2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            dataReadOption.setStartTime(jCurrentTimeMillis - GlobalBean.ACCOUNT_INTERVAL_TIME);
            dataReadOption.setEndTime(jCurrentTimeMillis);
            dataReadOption.setSortOrder(1);
            dataReadOption.setDataReadType("read_record_metadata_by_end_timestamp");
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            watchSportAutoJumpHelper$queryLatestWatchRecord$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            watchSportAutoJumpHelper$queryLatestWatchRecord$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            watchSportAutoJumpHelper$queryLatestWatchRecord$1.J$0 = jCurrentTimeMillis;
            watchSportAutoJumpHelper$queryLatestWatchRecord$1.label = 1;
            objC = qeh.c(sportHealthData, watchSportAutoJumpHelper$queryLatestWatchRecord$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (commonBackBean.getObj() == null) {
            return null;
        }
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            TrackMetadataStat trackMetadataStat = obj2 instanceof TrackMetadataStat ? (TrackMetadataStat) obj2 : null;
            if (trackMetadataStat != null && o56.d(trackMetadataStat.getDeviceCategory())) {
                return trackMetadataStat;
            }
        }
        return null;
    }

    public final AutoJumpRecord s(String ssoid) {
        String strA = ryk.a(p(ssoid), "{\"id\":\"\",\"start\":1783267200000,\"end\":1783267200000,\"sportMode\":2,\"status\":1}");
        try {
            return (AutoJumpRecord) h().fromJson(strA, AutoJumpRecord.class);
        } catch (Exception e2) {
            f2b.g("WatchSportAutoJump", "readSp parse exception: " + e2 + ", json=" + strA);
            return null;
        }
    }

    public final void t(String ssoid, AutoJumpRecord record) {
        ryk.b(h().toJson(record), p(ssoid));
    }

    public final void u(@NotNull Activity activity, @Nullable Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Boolean boolValueOf = intent != null ? Boolean.valueOf(intent.getBooleanExtra("need_jump_record_details", false)) : null;
        f2b.o("WatchSportAutoJump", "tryJumpOnColdStart flag:" + boolValueOf);
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            n(activity);
        }
        if (isRouterActivityLaunch) {
            isRouterActivityLaunch = false;
        }
    }

    public final void v() {
        f2b.o("WatchSportAutoJump", "tryJumpOnForeground router=" + isRouterActivityLaunch);
        if (isRouterActivityLaunch) {
            isRouterActivityLaunch = false;
            return;
        }
        Context contextN = bt.j().n();
        if (contextN == null) {
            contextN = jf8.a();
        }
        Intrinsics.checkNotNull(contextN);
        n(contextN);
    }
}
