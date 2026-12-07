package com.heytap.health.menstrual_period.viewmodel;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.menstrualcycle.MenstrualCycle;
import com.heytap.databaseengine.model.menstrualcycle.Ovulation;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.datahandler.PeriodDataHandler;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.viewmodel.CycleRepository;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$DelCycle;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$Period;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$PeriodV2;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.ak4;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jln;
import com.oplus.aiunit.vision.lr5;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zzd;
import com.platform.account.webview.constant.Constants;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 H2\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J%\u0010\u001a\u001a\u00020\u00192\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J&\u0010%\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000e2\u0006\u0010$\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b%\u0010&J\u001e\u0010'\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000eH\u0086@¢\u0006\u0004\b'\u0010(J(\u0010+\u001a\u00020\u00192\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000e2\u0006\u0010$\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b+\u0010&J(\u0010-\u001a\u00020\u00192\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\u000e2\u0006\u0010$\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b-\u0010&J \u00100\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b0\u0010\rJ&\u00101\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0086@¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000e03¢\u0006\u0004\b4\u00105J\u001e\u00107\u001a\u00020\u000b2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0086@¢\u0006\u0004\b7\u0010(R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010:\u001a\u0004\bE\u0010F¨\u0006I"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", "", "<init>", "()V", "", "periodStartTime", "", "deviceId", "Lcom/heytap/databaseengine/option/DataDeleteOption;", CmcdData.OBJECT_TYPE_MANIFEST, "(JLjava/lang/String;)Lcom/heytap/databaseengine/option/DataDeleteOption;", "", "u", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/menstrualcycle/MenstrualCycle;", "C", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengine/option/DataReadOption;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/databaseengine/option/DataReadOption;", "n", "Lcom/oplus/aiunit/vision/zzd;", "pendingDeletions", "callerTag", "", "v", "(Ljava/util/List;Ljava/lang/String;)V", "", "defaultCycleDays", "defaultPeriodDays", "Lcom/oplus/aiunit/vision/xh4;", "x", "(II)Ljava/util/List;", "Lcom/oplus/aiunit/vision/rbe;", "periodList", IDeviceEvent.FLAG_MAC, "z", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$DelCycle;", "deviceCycleList", "q", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$PeriodV2;", "r", "startDate", "deletePeriodClient", "t", "D", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/pp0;", ExifInterface.LONGITUDE_EAST, "()Lcom/oplus/aiunit/vision/pp0;", "deleteList", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/menstrual_period/datahandler/PeriodDataHandler;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "y", "()Lcom/heytap/health/menstrual_period/datahandler/PeriodDataHandler;", "periodDataHandler", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "b", "w", "()Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "cycleDataHandler", "Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", "c", "getCycleDeviceApi", "()Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", "cycleDeviceApi", "d", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCycleRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleRepository.kt\ncom/heytap/health/menstrual_period/viewmodel/CycleRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,446:1\n1563#2:447\n1634#2,2:448\n1563#2:450\n1634#2,3:451\n1636#2:454\n1869#2:455\n774#2:456\n865#2,2:457\n1870#2:459\n1563#2:460\n1634#2,3:461\n1869#2,2:475\n1669#2,8:477\n351#3,11:464\n*S KotlinDebug\n*F\n+ 1 CycleRepository.kt\ncom/heytap/health/menstrual_period/viewmodel/CycleRepository\n*L\n110#1:447\n110#1:448,2\n112#1:450\n112#1:451,3\n110#1:454\n133#1:455\n134#1:456\n134#1:457,2\n133#1:459\n159#1:460\n159#1:461,3\n378#1:475,2\n426#1:477,8\n283#1:464,11\n*E\n"})
/* loaded from: classes10.dex */
public final class CycleRepository {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy periodDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ek4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleRepository.B();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fk4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleRepository.o();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDeviceApi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gk4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleRepository.p();
        }
    });

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/menstrual_period/viewmodel/CycleRepository$b", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yv0<CommonBackBean> {
        public final /* synthetic */ Continuation<Integer> i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Continuation<? super Integer> continuation) {
            this.i = continuation;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            f2b.g("CycleRepository", "insertDevicePeriodList insert error:" + e.getMessage());
            Continuation<Integer> continuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(0));
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            f2b.o("CycleRepository", "insertDevicePeriodList result:" + result);
            Continuation<Integer> continuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(1));
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/heytap/health/menstrual_period/viewmodel/CycleRepository$c", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "Lio/reactivex/rxjava3/disposables/a;", "d", "onSubscribe", "(Lio/reactivex/rxjava3/disposables/a;)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends yv0<CommonBackBean> {
        public final /* synthetic */ List<zzd> j;
        public final /* synthetic */ int k;
        public final /* synthetic */ int l;
        public final /* synthetic */ CancellableContinuation<List<Cycle>> m;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Function1<Throwable, Unit> {
            public final /* synthetic */ io.reactivex.rxjava3.disposables.a i;

            public a(io.reactivex.rxjava3.disposables.a aVar) {
                this.i = aVar;
            }

            public final void a(Throwable th) {
                this.i.dispose();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                a(th);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<zzd> list, int i, int i2, CancellableContinuation<? super List<Cycle>> cancellableContinuation) {
            this.j = list;
            this.k = i;
            this.l = i2;
            this.m = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            f2b.g("CycleRepository", "suspend queryCycleDataFromDb error:" + e.getMessage());
            this.m.resume((CancellableContinuation<List<Cycle>>) CycleRepository.this.x(this.k, this.l), (Function1<? super Throwable, Unit>) null);
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a d) {
            Intrinsics.checkNotNullParameter(d, "d");
            super.onSubscribe(d);
            this.m.invokeOnCancellation(new a(d));
        }

        @Override // com.oplus.aiunit.vision.yv0
        @SuppressLint({"SetTextI18n"})
        public void next(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            bk4.INSTANCE.b("CycleRepository", "suspend queryCycleDataFromDb result:" + result);
            if (result.getObj() == null) {
                this.m.resume((CancellableContinuation<List<Cycle>>) CycleRepository.this.x(this.k, this.l), (Function1<? super Throwable, Unit>) null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            CycleDataHandler cycleDataHandlerW = CycleRepository.this.w();
            PeriodDataHandler periodDataHandlerY = CycleRepository.this.y();
            Object obj = result.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.menstrualcycle.MenstrualCycle>");
            List<Cycle> listX = cycleDataHandlerW.X(periodDataHandlerY.l((List) obj), this.j, this.k, this.l, arrayList);
            if (!arrayList.isEmpty()) {
                CycleRepository.this.v(arrayList, "suspend queryCycleDataFromDb");
            }
            this.m.resume((CancellableContinuation<List<Cycle>>) listX, (Function1<? super Throwable, Unit>) null);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/menstrual_period/viewmodel/CycleRepository$d", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends yv0<CommonBackBean> {
        public final /* synthetic */ Function1<Result<? extends List<zzd>>, Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super Result<? extends List<zzd>>, Unit> function1) {
            this.j = function1;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            f2b.g("CycleRepository", "queryOvulatioDataFromDb error:" + e.getMessage());
            Function1<Result<? extends List<zzd>>, Unit> function1 = this.j;
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(CollectionsKt.emptyList())));
        }

        @Override // com.oplus.aiunit.vision.yv0
        @SuppressLint({"SetTextI18n"})
        public void next(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.o("CycleRepository", "queryOvulatioDataFromDb result:" + result);
            if (result.getObj() == null) {
                Function1<Result<? extends List<zzd>>, Unit> function1 = this.j;
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(CollectionsKt.emptyList())));
            } else {
                CycleDataHandler cycleDataHandlerW = CycleRepository.this.w();
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.menstrualcycle.Ovulation>");
                this.j.invoke(Result.m4888boximpl(Result.m4889constructorimpl(cycleDataHandlerW.Z((List) obj))));
            }
        }
    }

    public static final PeriodDataHandler B() {
        return new PeriodDataHandler();
    }

    public static final Unit F(CycleRepository cycleRepository, Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SportHealthDataAPI.getInstance().readSportHealthData(cycleRepository.n()).h0(pz8.a()).D0(pz8.a()).subscribe(cycleRepository.new d(block));
        return Unit.INSTANCE;
    }

    public static final CycleDataHandler o() {
        return new CycleDataHandler();
    }

    public static final CycleDeviceApi p() {
        return new CycleDeviceApi();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(@NotNull List<Period> list, @NotNull Continuation<? super Boolean> continuation) throws Throwable {
        CycleRepository$insertPeriodList$1 cycleRepository$insertPeriodList$1;
        if (continuation instanceof CycleRepository$insertPeriodList$1) {
            cycleRepository$insertPeriodList$1 = (CycleRepository$insertPeriodList$1) continuation;
            int i = cycleRepository$insertPeriodList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleRepository$insertPeriodList$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleRepository$insertPeriodList$1 = new CycleRepository$insertPeriodList$1(this, continuation);
            }
        }
        Object objB = cycleRepository$insertPeriodList$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleRepository$insertPeriodList$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            f2b.o("CycleRepository", "insertPeriodList:" + list + ",caller:" + jln.a());
            if (list.isEmpty()) {
                f2b.g("CycleRepository", "insertPeriodList period is null");
                return Boxing.boxBoolean(false);
            }
            List<SportHealthData> listN = PeriodDataHandler.n(y(), list, null, 2, null);
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1061);
            dataInsertOption.setDatas(listN);
            ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
            Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
            cycleRepository$insertPeriodList$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            cycleRepository$insertPeriodList$1.L$1 = SpillingKt.nullOutSpilledVariable(listN);
            cycleRepository$insertPeriodList$1.L$2 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
            cycleRepository$insertPeriodList$1.label = 1;
            objB = qeh.b(ocdVarInsertSportHealthData, cycleRepository$insertPeriodList$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        f2b.o("CycleRepository", "insertPeriodList " + zBooleanValue);
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(Continuation<? super List<MenstrualCycle>> continuation) {
        CycleRepository$queryAllDbPeriod$1 cycleRepository$queryAllDbPeriod$1;
        if (continuation instanceof CycleRepository$queryAllDbPeriod$1) {
            cycleRepository$queryAllDbPeriod$1 = (CycleRepository$queryAllDbPeriod$1) continuation;
            int i = cycleRepository$queryAllDbPeriod$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleRepository$queryAllDbPeriod$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleRepository$queryAllDbPeriod$1 = new CycleRepository$queryAllDbPeriod$1(this, continuation);
            }
        }
        Object objC = cycleRepository$queryAllDbPeriod$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleRepository$queryAllDbPeriod$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            bk4.INSTANCE.b("CycleRepository", "queryCycleDataFromDb:" + jln.a());
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(l());
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            cycleRepository$queryAllDbPeriod$1.label = 1;
            objC = qeh.c(sportHealthData, cycleRepository$queryAllDbPeriod$1);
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
            return CollectionsKt.emptyList();
        }
        Object obj = commonBackBean.getObj();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.menstrualcycle.MenstrualCycle>");
        return (List) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(int i, int i2, @NotNull Continuation<? super List<Cycle>> continuation) {
        CycleRepository$queryCycleDataFromDb$2 cycleRepository$queryCycleDataFromDb$2;
        if (continuation instanceof CycleRepository$queryCycleDataFromDb$2) {
            cycleRepository$queryCycleDataFromDb$2 = (CycleRepository$queryCycleDataFromDb$2) continuation;
            int i3 = cycleRepository$queryCycleDataFromDb$2.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cycleRepository$queryCycleDataFromDb$2.label = i3 - Integer.MIN_VALUE;
            } else {
                cycleRepository$queryCycleDataFromDb$2 = new CycleRepository$queryCycleDataFromDb$2(this, continuation);
            }
        }
        Object objA = cycleRepository$queryCycleDataFromDb$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = cycleRepository$queryCycleDataFromDb$2.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objA);
            bk4.INSTANCE.b("CycleRepository", "suspend queryCycleDataFromDb:" + jln.a());
            pp0<List<zzd>> pp0VarE = E();
            cycleRepository$queryCycleDataFromDb$2.I$0 = i;
            cycleRepository$queryCycleDataFromDb$2.I$1 = i2;
            cycleRepository$queryCycleDataFromDb$2.label = 1;
            objA = pp0VarE.a(cycleRepository$queryCycleDataFromDb$2);
            if (objA != coroutine_suspended) {
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        i2 = cycleRepository$queryCycleDataFromDb$2.I$1;
        i = cycleRepository$queryCycleDataFromDb$2.I$0;
        ResultKt.throwOnFailure(objA);
        int i5 = i;
        int i6 = i2;
        List list = (List) objA;
        cycleRepository$queryCycleDataFromDb$2.L$0 = list;
        cycleRepository$queryCycleDataFromDb$2.I$0 = i5;
        cycleRepository$queryCycleDataFromDb$2.I$1 = i6;
        cycleRepository$queryCycleDataFromDb$2.I$2 = 0;
        cycleRepository$queryCycleDataFromDb$2.label = 2;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(cycleRepository$queryCycleDataFromDb$2), 1);
        cancellableContinuationImpl.initCancellability();
        SportHealthDataAPI.getInstance().readSportHealthData(l()).h0(pz8.a()).D0(pz8.a()).subscribe(new c(list, i5, i6, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cycleRepository$queryCycleDataFromDb$2);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    @NotNull
    public final pp0<List<zzd>> E() {
        f2b.o("CycleRepository", "queryOvulatioDataFromDb");
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.hk4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CycleRepository.F(this.i, (Function1) obj);
            }
        });
    }

    public final DataReadOption l() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(1061);
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_START_TIME);
        dataReadOption.setEndTime(Long.MAX_VALUE);
        dataReadOption.setSortOrder(0);
        return dataReadOption;
    }

    public final DataDeleteOption m(long periodStartTime, String deviceId) {
        DataDeleteOption dataDeleteOption = new DataDeleteOption();
        dataDeleteOption.setDataTable(1061);
        dataDeleteOption.setStartTime(periodStartTime);
        dataDeleteOption.setSsoid(bm.a().getSsoid());
        dataDeleteOption.setDeviceUniqueId(deviceId);
        return dataDeleteOption;
    }

    public final DataReadOption n() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(1082);
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_START_TIME);
        dataReadOption.setEndTime(Long.MAX_VALUE);
        dataReadOption.setSortOrder(0);
        return dataReadOption;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0249, code lost:
    
        if (com.oplus.aiunit.vision.qeh.b(r6, r2) == r3) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(@Nullable List<MenstrualCycle$DelCycle> list, @NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        CycleRepository$deleteDevicePeriods$1 cycleRepository$deleteDevicePeriods$1;
        List<SportHealthData> list2;
        List<MenstrualCycle$DelCycle> list3;
        String str2;
        if (continuation instanceof CycleRepository$deleteDevicePeriods$1) {
            cycleRepository$deleteDevicePeriods$1 = (CycleRepository$deleteDevicePeriods$1) continuation;
            int i = cycleRepository$deleteDevicePeriods$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleRepository$deleteDevicePeriods$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleRepository$deleteDevicePeriods$1 = new CycleRepository$deleteDevicePeriods$1(this, continuation);
            }
        }
        Object obj = cycleRepository$deleteDevicePeriods$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleRepository$deleteDevicePeriods$1.label;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("CycleRepository", "deleteDevicePeriods");
            List<MenstrualCycle$DelCycle> list4 = list;
            if (list4 == null || list4.isEmpty()) {
                f2b.o("CycleRepository", "deleteDevicePeriods is null, do nothing");
                return Unit.INSTANCE;
            }
            List<MenstrualCycle$DelCycle> list5 = list;
            int i4 = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            for (MenstrualCycle$DelCycle menstrualCycle$DelCycle : list5) {
                LocalDate localDateA = y45.A(ak4.b(menstrualCycle$DelCycle.getCycleStartDate()), null, i3, null);
                List<MenstrualCycle$Period> periodList = menstrualCycle$DelCycle.getPeriodList();
                Intrinsics.checkNotNullExpressionValue(periodList, "getPeriodList(...)");
                List<MenstrualCycle$Period> list6 = periodList;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, i4));
                for (MenstrualCycle$Period menstrualCycle$Period : list6) {
                    LocalDate localDatePlusDays = localDateA.plusDays(menstrualCycle$Period.getStartDayOffset());
                    String ssoid = bm.a().getSsoid();
                    Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
                    Intrinsics.checkNotNull(localDatePlusDays);
                    long jE = y45.E(localDatePlusDays, null, i3, null);
                    LocalDate localDatePlusDays2 = localDatePlusDays.plusDays(menstrualCycle$Period.getDurationDays() - 1);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
                    arrayList2.add(new MenstrualCycle(ssoid, jE, y45.E(localDatePlusDays2, null, 1, null), -1, str, lr5.a(str).o3(), ak4.b(menstrualCycle$Period.getPeriodModifiedTime()), 2, 0));
                    i3 = 1;
                }
                arrayList.add(arrayList2);
                i3 = 1;
                i4 = 10;
            }
            List<SportHealthData> listFlatten = CollectionsKt.flatten(arrayList);
            bk4.INSTANCE.b("CycleRepository", "deleteDevicePeriods " + listFlatten);
            cycleRepository$deleteDevicePeriods$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            cycleRepository$deleteDevicePeriods$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            cycleRepository$deleteDevicePeriods$1.L$2 = listFlatten;
            cycleRepository$deleteDevicePeriods$1.label = 1;
            Object objC = C(cycleRepository$deleteDevicePeriods$1);
            if (objC != coroutine_suspended) {
                obj = objC;
                list2 = listFlatten;
                list3 = list;
                str2 = str;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        list2 = (List) cycleRepository$deleteDevicePeriods$1.L$2;
        str2 = (String) cycleRepository$deleteDevicePeriods$1.L$1;
        list3 = (List) cycleRepository$deleteDevicePeriods$1.L$0;
        ResultKt.throwOnFailure(obj);
        List<MenstrualCycle> list7 = (List) obj;
        if (list7.isEmpty()) {
            f2b.g("CycleRepository", "deleteDevicePeriods db has no period, do nothing");
            return Unit.INSTANCE;
        }
        for (MenstrualCycle menstrualCycle : list7) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list2) {
                MenstrualCycle menstrualCycle2 = (MenstrualCycle) obj2;
                if (y45.m(menstrualCycle.getStartTimestamp(), y45.u(menstrualCycle2.getStartTimestamp()), y45.h(menstrualCycle2.getStartTimestamp()))) {
                    arrayList3.add(obj2);
                }
            }
            bk4.INSTANCE.b("CycleRepository", "deleteDevicePeriods matchPeriod: " + arrayList3);
            if (arrayList3.size() == 1) {
                MenstrualCycle menstrualCycle3 = (MenstrualCycle) CollectionsKt.first((List) arrayList3);
                menstrualCycle3.setStartTimestamp(menstrualCycle.getStartTimestamp());
                menstrualCycle3.setEndTimestamp(menstrualCycle.getEndTimestamp());
            } else {
                f2b.g("CycleRepository", "deleteDevicePeriods match periodList wrong, size:" + arrayList3.size());
            }
        }
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1061);
        dataInsertOption.setDatas(list2);
        ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
        Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
        cycleRepository$deleteDevicePeriods$1.L$0 = SpillingKt.nullOutSpilledVariable(list3);
        cycleRepository$deleteDevicePeriods$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        cycleRepository$deleteDevicePeriods$1.L$2 = SpillingKt.nullOutSpilledVariable(list2);
        cycleRepository$deleteDevicePeriods$1.L$3 = SpillingKt.nullOutSpilledVariable(list7);
        cycleRepository$deleteDevicePeriods$1.L$4 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
        cycleRepository$deleteDevicePeriods$1.label = 2;
    }

    @Nullable
    public final Object r(@Nullable List<MenstrualCycle$PeriodV2> list, @NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        f2b.o("CycleRepository", "deleteDevicePeriods");
        List<MenstrualCycle$PeriodV2> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            f2b.o("CycleRepository", "deleteDevicePeriods is null, do nothing");
            return Unit.INSTANCE;
        }
        List<MenstrualCycle$PeriodV2> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (MenstrualCycle$PeriodV2 menstrualCycle$PeriodV2 : list3) {
            String ssoid = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            arrayList.add(new MenstrualCycle(ssoid, ak4.b(menstrualCycle$PeriodV2.getPeriodStartDay()), ak4.b(menstrualCycle$PeriodV2.getPeriodEndDay()), -1, str, lr5.a(str).o3(), ak4.b(menstrualCycle$PeriodV2.getPeriodModifiedTime()), 2, 0));
        }
        bk4.INSTANCE.b("CycleRepository", "deleteDevicePeriods " + arrayList);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1061);
        dataInsertOption.setDatas(arrayList);
        ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
        Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
        Object objB = qeh.b(ocdVarInsertSportHealthData, continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(@NotNull List<zzd> list, @NotNull Continuation<? super Boolean> continuation) throws Throwable {
        CycleRepository$deleteOvulationList$1 cycleRepository$deleteOvulationList$1;
        List list2;
        if (continuation instanceof CycleRepository$deleteOvulationList$1) {
            cycleRepository$deleteOvulationList$1 = (CycleRepository$deleteOvulationList$1) continuation;
            int i = cycleRepository$deleteOvulationList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleRepository$deleteOvulationList$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleRepository$deleteOvulationList$1 = new CycleRepository$deleteOvulationList$1(this, continuation);
            }
        }
        Object obj = cycleRepository$deleteOvulationList$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleRepository$deleteOvulationList$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("CycleRepository", "delete Ovulation data deleteList = " + list.size() + "; data = " + list);
            ArrayList arrayList = new ArrayList();
            for (zzd zzdVar : list) {
                if (zzdVar.getIsDbDate() && zzdVar.getOvulationDay() != null && zzdVar.getPredictedTime() != null) {
                    Ovulation ovulation = new Ovulation();
                    String ssoid = bm.a().getSsoid();
                    Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
                    ovulation.setSsoid(ssoid);
                    ovulation.setDataClient(zzdVar.getDeviceMac());
                    ovulation.setOvulaBeginDate(z45.s(y45.A(zzdVar.getStartDate(), null, 1, null)));
                    ovulation.setOvulaEndDate(z45.s(y45.A(zzdVar.getEndDate(), null, 1, null)));
                    Long ovulationDay = zzdVar.getOvulationDay();
                    Intrinsics.checkNotNull(ovulationDay);
                    ovulation.setOvulaDate(z45.s(y45.A(ovulationDay.longValue(), null, 1, null)));
                    ovulation.setOvulationPreType(zzdVar.getType());
                    Long predictedTime = zzdVar.getPredictedTime();
                    Intrinsics.checkNotNull(predictedTime);
                    ovulation.setOvulaDateAlgorTime(predictedTime.longValue());
                    ovulation.setDisplay(2);
                    ovulation.setSyncStatus(0);
                    arrayList.add(ovulation);
                }
            }
            if (arrayList.isEmpty()) {
                f2b.o("CycleRepository", "delete Ovulation data size = 0");
                return Boxing.boxBoolean(true);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1082);
            dataInsertOption.setDatas(arrayList);
            ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
            Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
            cycleRepository$deleteOvulationList$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            cycleRepository$deleteOvulationList$1.L$1 = arrayList;
            cycleRepository$deleteOvulationList$1.L$2 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
            cycleRepository$deleteOvulationList$1.label = 1;
            Object objB = qeh.b(ocdVarInsertSportHealthData, cycleRepository$deleteOvulationList$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            list2 = arrayList;
            obj = objB;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) cycleRepository$deleteOvulationList$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        f2b.o("CycleRepository", "delete Ovulation data size = " + list2.size() + "; result = " + zBooleanValue);
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(long j, @NotNull String str, @NotNull Continuation<? super Boolean> continuation) throws Throwable {
        CycleRepository$deletePeriodList$1 cycleRepository$deletePeriodList$1;
        if (continuation instanceof CycleRepository$deletePeriodList$1) {
            cycleRepository$deletePeriodList$1 = (CycleRepository$deletePeriodList$1) continuation;
            int i = cycleRepository$deletePeriodList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleRepository$deletePeriodList$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleRepository$deletePeriodList$1 = new CycleRepository$deletePeriodList$1(this, continuation);
            }
        }
        Object objU = cycleRepository$deletePeriodList$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleRepository$deletePeriodList$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objU);
            cycleRepository$deletePeriodList$1.L$0 = str;
            cycleRepository$deletePeriodList$1.J$0 = j;
            cycleRepository$deletePeriodList$1.label = 1;
            objU = u(j, str, cycleRepository$deletePeriodList$1);
            if (objU == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) cycleRepository$deletePeriodList$1.L$0;
            ResultKt.throwOnFailure(objU);
        }
        boolean zBooleanValue = ((Boolean) objU).booleanValue();
        f2b.o("CycleRepository", "deletePeriodList " + str + " " + zBooleanValue);
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(long j, String str, Continuation<? super Boolean> continuation) throws Throwable {
        CycleRepository$deletePeriodWithCoroutine$1 cycleRepository$deletePeriodWithCoroutine$1;
        if (continuation instanceof CycleRepository$deletePeriodWithCoroutine$1) {
            cycleRepository$deletePeriodWithCoroutine$1 = (CycleRepository$deletePeriodWithCoroutine$1) continuation;
            int i = cycleRepository$deletePeriodWithCoroutine$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleRepository$deletePeriodWithCoroutine$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleRepository$deletePeriodWithCoroutine$1 = new CycleRepository$deletePeriodWithCoroutine$1(this, continuation);
            }
        }
        Object objB = cycleRepository$deletePeriodWithCoroutine$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleRepository$deletePeriodWithCoroutine$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            ocd<CommonBackBean> ocdVarDeleteSportHealthData = SportHealthDataAPI.getInstance().deleteSportHealthData(m(j, str));
            Intrinsics.checkNotNullExpressionValue(ocdVarDeleteSportHealthData, "deleteSportHealthData(...)");
            cycleRepository$deletePeriodWithCoroutine$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            cycleRepository$deletePeriodWithCoroutine$1.J$0 = j;
            cycleRepository$deletePeriodWithCoroutine$1.label = 1;
            objB = qeh.b(ocdVarDeleteSportHealthData, cycleRepository$deletePeriodWithCoroutine$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        f2b.o("CycleRepository", "deletePeriodWithCoroutine " + zBooleanValue);
        return Boxing.boxBoolean(zBooleanValue);
    }

    public final void v(List<zzd> pendingDeletions, String callerTag) {
        if (pendingDeletions.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : pendingDeletions) {
            zzd zzdVar = (zzd) obj;
            if (hashSet.add(zzdVar.getDeviceMac() + "_" + zzdVar.getStartDate() + "_" + zzdVar.getEndDate() + "_" + zzdVar.getOvulationDay() + "_" + zzdVar.getType() + "_" + zzdVar.getPredictedTime())) {
                arrayList.add(obj);
            }
        }
        f2b.o("CycleRepository", callerTag + " execute " + arrayList.size() + " pending ovulation deletions (raw=" + pendingDeletions.size() + ")");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new CycleRepository$flushPendingOvulationDeletions$1(this, arrayList, null), 3, null);
    }

    public final CycleDataHandler w() {
        return (CycleDataHandler) this.cycleDataHandler.getValue();
    }

    public final List<Cycle> x(int defaultCycleDays, int defaultPeriodDays) {
        return CycleDataHandler.Y(w(), y().l(CollectionsKt.emptyList()), CollectionsKt.emptyList(), defaultCycleDays, defaultPeriodDays, null, 16, null);
    }

    public final PeriodDataHandler y() {
        return (PeriodDataHandler) this.periodDataHandler.getValue();
    }

    @Nullable
    public final Object z(@NotNull List<Period> list, @NotNull String str, @NotNull Continuation<? super Integer> continuation) throws Throwable {
        bk4.INSTANCE.b("CycleRepository", "insertDevicePeriodList:" + list);
        if (list.isEmpty()) {
            f2b.g("CycleRepository", "insertDevicePeriodList period is null");
            return Boxing.boxInt(1);
        }
        List<SportHealthData> listM = y().m(list, str);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1061);
        dataInsertOption.setDatas(listM);
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).D0(pz8.a()).h0(pz8.a()).subscribe(new b(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
