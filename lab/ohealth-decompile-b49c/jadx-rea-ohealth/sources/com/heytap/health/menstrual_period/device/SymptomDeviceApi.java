package com.heytap.health.menstrual_period.device;

import android.util.Base64;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.menstrual.data.SentSymptomDataInfo;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.device.SymptomDeviceApi;
import com.heytap.health.menstrual_period.device.a;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.heytap.health.menstrual_period.viewmodel.CycleRepository;
import com.heytap.health.menstrual_period.viewmodel.SymptomRepository;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$LastSyncTime;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBack;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomData;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomPerDay;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomRequest;
import com.heytap.health.protocol.workout.WorkoutProto$ErrorCode;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.ak4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.kjc;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.r0c;
import com.oplus.aiunit.vision.ttb;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.z45;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 D2\u00020\u0001:\u0002/1B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J \u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J6\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u001fH\u0082@¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\"H\u0002¢\u0006\u0004\b#\u0010$J8\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\"2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020%2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020%0\u0018H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/heytap/health/menstrual_period/device/SymptomDeviceApi;", "", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "symptomRepository", "Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", "cycleRepository", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "cycleDataHandler", "<init>", "(Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;)V", "", "sendToDevice", "", UserInfo.SEX_FEMALE, "(Z)V", ExifInterface.LONGITUDE_EAST, "()V", "B", "", IDeviceEvent.FLAG_MAC, "", "lastSyncTime", "C", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$SymptomPerDay;", "symptomPatchList", "thisSyncTime", "isLast", "D", "(Ljava/lang/String;Ljava/util/List;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/menstrual_period/device/SymptomDeviceApi$b;", "z", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/pp0;", "v", "()Lcom/oplus/aiunit/vision/pp0;", "", "curRequestIndex", "packageId", "r", "(Ljava/lang/String;JIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "valueList", "G", "(Ljava/util/List;)I", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "b", "Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", "c", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "d", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", "e", "Lkotlin/Lazy;", "y", "()Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", "cycleNetRepository", "Lcom/heytap/health/menstrual_period/device/a;", "f", "getDevicePrinter", "()Lcom/heytap/health/menstrual_period/device/a;", "devicePrinter", "g", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSymptomDeviceApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomDeviceApi.kt\ncom/heytap/health/menstrual_period/device/SymptomDeviceApi\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,359:1\n46#2,4:360\n774#3:364\n865#3,2:365\n1869#3,2:367\n*S KotlinDebug\n*F\n+ 1 SymptomDeviceApi.kt\ncom/heytap/health/menstrual_period/device/SymptomDeviceApi\n*L\n80#1:360,4\n341#1:364\n341#1:365,2\n341#1:367,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SymptomDeviceApi {
    public static final int h = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SymptomRepository symptomRepository;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CycleRepository cycleRepository;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CycleDataHandler cycleDataHandler;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleNetRepository;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy devicePrinter;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/menstrual_period/device/SymptomDeviceApi$b;", "", "", "startDate", "endDate", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final long startDate;

        /* renamed from: b, reason: from kotlin metadata */
        public final long endDate;

        public b(long j, long j2) {
            this.startDate = j;
            this.endDate = j2;
        }

        /* renamed from: a, reason: from getter */
        public final long getEndDate() {
            return this.endDate;
        }

        /* renamed from: b, reason: from getter */
        public final long getStartDate() {
            return this.startDate;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return this.startDate == bVar.startDate && this.endDate == bVar.endDate;
        }

        public int hashCode() {
            return (Long.hashCode(this.startDate) * 31) + Long.hashCode(this.endDate);
        }

        @NotNull
        public String toString() {
            return "SymptomRangeDate:(startDate=" + y45.A(this.startDate, null, 1, null) + ", endDate=" + y45.A(this.endDate, null, 1, null) + ")";
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 SymptomDeviceApi.kt\ncom/heytap/health/menstrual_period/device/SymptomDeviceApi\n*L\n1#1,48:1\n81#2,2:49\n*E\n"})
    public static final class c extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public c(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.o("SymptomDeviceApi", "SymptomDeviceApi error:" + exception.getMessage());
        }
    }

    public SymptomDeviceApi(@NotNull SymptomRepository symptomRepository, @NotNull CycleRepository cycleRepository, @NotNull CycleDataHandler cycleDataHandler) {
        Intrinsics.checkNotNullParameter(symptomRepository, "symptomRepository");
        Intrinsics.checkNotNullParameter(cycleRepository, "cycleRepository");
        Intrinsics.checkNotNullParameter(cycleDataHandler, "cycleDataHandler");
        this.symptomRepository = symptomRepository;
        this.cycleRepository = cycleRepository;
        this.cycleDataHandler = cycleDataHandler;
        this.exceptionHandler = new c(CoroutineExceptionHandler.INSTANCE);
        this.cycleNetRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bzl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SymptomDeviceApi.p();
            }
        });
        this.devicePrinter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.czl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SymptomDeviceApi.q();
            }
        });
    }

    public static final CycleNetRepository p() {
        return new CycleNetRepository();
    }

    public static final a q() {
        return new a();
    }

    public static final Unit t(final int i, long j, long j2, final SymptomDeviceApi symptomDeviceApi, final String str, final Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (i > 9) {
            Result.Companion companion = Result.INSTANCE;
            block.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.FALSE)));
            return Unit.INSTANCE;
        }
        jz0.n().B(new MessageEvent(5, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, MenstrualCycle$SymptomRequest.newBuilder().setSyncTime(ak4.a(j) + 1).setPackageId((int) j2).build().toByteArray()), new kjc() { // from class: com.oplus.aiunit.vision.dzl
            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a aVar) {
                SymptomDeviceApi.u(block, symptomDeviceApi, str, i, aVar);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void u(Function1 function1, SymptomDeviceApi symptomDeviceApi, String str, int i, kjc.a result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!result.d()) {
            f2b.o("SymptomDeviceApi", "fetchSymptomSyncTime device fail " + result.b());
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.FALSE)));
            return;
        }
        byte[] data = result.c().getData();
        if (data != null) {
            if (!(data.length == 0)) {
                try {
                    MenstrualCycle$SymptomBack from = MenstrualCycle$SymptomBack.parseFrom(data);
                    Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
                    List<MenstrualCycle$SymptomPerDay> symptomPerDayList = from.getSymptomPerDayList();
                    Intrinsics.checkNotNullExpressionValue(symptomPerDayList, "getSymptomPerDayList(...)");
                    f2b.o("SymptomDeviceApi", "fetchDeviceSymptom " + symptomPerDayList.size() + ", hasMore:" + from.getHasMore());
                    if (!symptomPerDayList.isEmpty()) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), symptomDeviceApi.exceptionHandler, null, new SymptomDeviceApi$fetchDeviceSymptom$2$1$1(symptomDeviceApi, str, symptomPerDayList, from, i, function1, null), 2, null);
                        return;
                    }
                    f2b.o("SymptomDeviceApi", "fetchDeviceSymptom back symptom is empty");
                    Result.Companion companion2 = Result.INSTANCE;
                    function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.FALSE)));
                    return;
                } catch (Exception unused) {
                    f2b.o("SymptomDeviceApi", "parseFrom MenstrualCycle SymptomBack data fail = " + o1e.b(data));
                    Result.Companion companion3 = Result.INSTANCE;
                    function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.FALSE)));
                    return;
                }
            }
        }
        f2b.o("SymptomDeviceApi", "fetchSymptomSyncTime device fail respMsg.data is null");
        Result.Companion companion4 = Result.INSTANCE;
        function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.FALSE)));
    }

    public static final Unit w(final Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        jz0.n().B(new MessageEvent(5, 128, null), new kjc() { // from class: com.oplus.aiunit.vision.azl
            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a aVar) throws InvalidProtocolBufferException {
                SymptomDeviceApi.x(block, aVar);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void x(Function1 function1, kjc.a result) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(result, "result");
        long jI = r0c.I();
        if (!result.d()) {
            f2b.o("SymptomDeviceApi", "fetchSymptomSyncTime device fail " + result.b());
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Long.valueOf(jI))));
            return;
        }
        MenstrualCycle$LastSyncTime from = MenstrualCycle$LastSyncTime.parseFrom(result.c().getData());
        long jCoerceAtMost = RangesKt.coerceAtMost(ak4.b(from.getLastSyncTime()), jI);
        f2b.o("SymptomDeviceApi", "fetchSymptomSyncTime device:" + ak4.b(from.getLastSyncTime()) + ", appTime:" + jI + " finalRequestTime: " + jCoerceAtMost + Consistents.SPLIT_DOS + z45.u(jCoerceAtMost));
        Result.Companion companion2 = Result.INSTANCE;
        function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Long.valueOf(jCoerceAtMost))));
    }

    public final boolean A() {
        return ttb.a(lo4.managerApi.getCurrActiveMac()).X0();
    }

    public final void B() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new SymptomDeviceApi$notifySymptomChange$1(null), 3, null);
    }

    /* JADX WARN: Path cross not found for [B:77:0x0165, B:56:0x01a0], limit reached: 78 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x027e -> B:15:0x0085). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(String str, long j, Continuation<? super Unit> continuation) throws InvalidProtocolBufferException, DMCallException {
        SymptomDeviceApi$sendDeviceSymptom$1 symptomDeviceApi$sendDeviceSymptom$1;
        String str2;
        long j2;
        Object obj;
        long j3;
        b bVar;
        String str3;
        Object obj2;
        List list;
        b bVar2;
        byte[] bArr;
        String str4;
        SymptomDeviceApi$sendDeviceSymptom$1 symptomDeviceApi$sendDeviceSymptom$12;
        long j4;
        MenstrualCycle$SymptomData menstrualCycle$SymptomData;
        String str5;
        int i;
        List list2;
        int i2;
        int i3;
        String str6;
        long jCurrentTimeMillis;
        int i4;
        int i5;
        int i6;
        if (continuation instanceof SymptomDeviceApi$sendDeviceSymptom$1) {
            symptomDeviceApi$sendDeviceSymptom$1 = (SymptomDeviceApi$sendDeviceSymptom$1) continuation;
            int i7 = symptomDeviceApi$sendDeviceSymptom$1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                symptomDeviceApi$sendDeviceSymptom$1.label = i7 - Integer.MIN_VALUE;
            } else {
                symptomDeviceApi$sendDeviceSymptom$1 = new SymptomDeviceApi$sendDeviceSymptom$1(this, continuation);
            }
        }
        SymptomDeviceApi$sendDeviceSymptom$1 symptomDeviceApi$sendDeviceSymptom$13 = symptomDeviceApi$sendDeviceSymptom$1;
        Object obj3 = symptomDeviceApi$sendDeviceSymptom$13.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = symptomDeviceApi$sendDeviceSymptom$13.label;
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj3);
            f2b.o("SymptomDeviceApi", "sendDeviceSymptom");
            str2 = str;
            symptomDeviceApi$sendDeviceSymptom$13.L$0 = str2;
            j2 = j;
            symptomDeviceApi$sendDeviceSymptom$13.J$0 = j2;
            symptomDeviceApi$sendDeviceSymptom$13.label = 1;
            Object objZ = z(symptomDeviceApi$sendDeviceSymptom$13);
            if (objZ != coroutine_suspended) {
                obj = objZ;
            }
            return coroutine_suspended;
        }
        if (i8 == 1) {
            obj = obj3;
            j2 = symptomDeviceApi$sendDeviceSymptom$13.J$0;
            str2 = (String) symptomDeviceApi$sendDeviceSymptom$13.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i8 == 2) {
            long j5 = symptomDeviceApi$sendDeviceSymptom$13.J$0;
            b bVar3 = (b) symptomDeviceApi$sendDeviceSymptom$13.L$1;
            str3 = (String) symptomDeviceApi$sendDeviceSymptom$13.L$0;
            ResultKt.throwOnFailure(obj3);
            j3 = j5;
            bVar = bVar3;
            obj2 = obj3;
            list = (List) obj2;
            if (!list.isEmpty()) {
                f2b.o("SymptomDeviceApi", "sendDeviceSymptom: no symptom data to send, skip");
                return Unit.INSTANCE;
            }
            MenstrualCycle$SymptomData menstrualCycle$SymptomDataBuild = MenstrualCycle$SymptomData.newBuilder().setHasMore(false).setCurSyncTime(0).addAllSymptom(list).build();
            byte[] byteArray = menstrualCycle$SymptomDataBuild.toByteArray();
            String activeNodeId = lo4.managerApi.getActiveNodeId();
            if (activeNodeId == null) {
                activeNodeId = "";
            }
            String str7 = activeNodeId;
            fl4.Companion companion = fl4.INSTANCE;
            int iR = companion.r();
            int iS = companion.s();
            String strQ = r0c.q();
            Intrinsics.checkNotNull(strQ);
            if (strQ.length() > 0) {
                try {
                    SentSymptomDataInfo sentSymptomDataInfo = (SentSymptomDataInfo) GsonUtil.a(strQ, SentSymptomDataInfo.class);
                    if (sentSymptomDataInfo != null && Arrays.equals(Base64.decode(sentSymptomDataInfo.getSymptomDataBase64(), 0), byteArray) && Intrinsics.areEqual(sentSymptomDataInfo.getMacAddress(), str7) && sentSymptomDataInfo.getCycleDays() == iR && sentSymptomDataInfo.getPeriodDays() == iS) {
                        f2b.o("SymptomDeviceApi", "sendDeviceSymptom: data is the same as last sent (including mac, cycleDays, periodDays), skip send");
                        return Unit.INSTANCE;
                    }
                } catch (Exception e) {
                    String message = e.getMessage();
                    StringBuilder sb = new StringBuilder();
                    bVar2 = bVar;
                    sb.append("sendDeviceSymptom: decode last sent data error: ");
                    sb.append(message);
                    f2b.g("SymptomDeviceApi", sb.toString());
                }
            }
            bVar2 = bVar;
            int size = (list.size() + 9) / 10;
            f2b.o("SymptomDeviceApi", "sendDeviceSymptom need sendTimes:" + size);
            long j6 = j3;
            bArr = byteArray;
            str4 = str7;
            symptomDeviceApi$sendDeviceSymptom$12 = symptomDeviceApi$sendDeviceSymptom$13;
            j4 = j6;
            menstrualCycle$SymptomData = menstrualCycle$SymptomDataBuild;
            str5 = strQ;
            i = size;
            list2 = list;
            i2 = iR;
            i3 = 0;
            str6 = str3;
            jCurrentTimeMillis = System.currentTimeMillis();
            i4 = iS;
            i5 = 0;
            if (i3 < i) {
            }
        } else {
            if (i8 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i9 = symptomDeviceApi$sendDeviceSymptom$13.I$4;
            int i10 = symptomDeviceApi$sendDeviceSymptom$13.I$3;
            jCurrentTimeMillis = symptomDeviceApi$sendDeviceSymptom$13.J$1;
            int i11 = symptomDeviceApi$sendDeviceSymptom$13.I$2;
            int i12 = symptomDeviceApi$sendDeviceSymptom$13.I$1;
            int i13 = symptomDeviceApi$sendDeviceSymptom$13.I$0;
            long j7 = symptomDeviceApi$sendDeviceSymptom$13.J$0;
            String str8 = (String) symptomDeviceApi$sendDeviceSymptom$13.L$6;
            String str9 = (String) symptomDeviceApi$sendDeviceSymptom$13.L$5;
            Object obj4 = obj3;
            byte[] bArr2 = (byte[]) symptomDeviceApi$sendDeviceSymptom$13.L$4;
            menstrualCycle$SymptomData = (MenstrualCycle$SymptomData) symptomDeviceApi$sendDeviceSymptom$13.L$3;
            List list3 = (List) symptomDeviceApi$sendDeviceSymptom$13.L$2;
            b bVar4 = (b) symptomDeviceApi$sendDeviceSymptom$13.L$1;
            String str10 = (String) symptomDeviceApi$sendDeviceSymptom$13.L$0;
            ResultKt.throwOnFailure(obj4);
            i = i11;
            str4 = str9;
            List list4 = list3;
            int i14 = i13;
            String str11 = str8;
            Object obj5 = coroutine_suspended;
            bArr = bArr2;
            String str12 = str10;
            int i15 = i10;
            int i16 = i12;
            symptomDeviceApi$sendDeviceSymptom$12 = symptomDeviceApi$sendDeviceSymptom$13;
            j4 = j7;
            MenstrualCycle$SymptomData menstrualCycle$SymptomData2 = menstrualCycle$SymptomData;
            if (((Boolean) obj4).booleanValue()) {
                f2b.o("SymptomDeviceApi", "sendDeviceSymptom patch send error, break");
                i4 = i16;
                i6 = 1;
                i2 = i14;
                if (i6 == 0) {
                    f2b.o("SymptomDeviceApi", "sendDeviceSymptom save:" + z45.u(jCurrentTimeMillis));
                    r0c.t0(jCurrentTimeMillis);
                    String strEncodeToString = Base64.encodeToString(bArr, 0);
                    Intrinsics.checkNotNull(strEncodeToString);
                    r0c.g0(GsonUtil.e(new SentSymptomDataInfo(strEncodeToString, str4, i2, i4)));
                }
                return Unit.INSTANCE;
            }
            menstrualCycle$SymptomData = menstrualCycle$SymptomData2;
            coroutine_suspended = obj5;
            i4 = i16;
            bVar2 = bVar4;
            str5 = str11;
            list2 = list4;
            i5 = i15;
            i3 = i9 + 1;
            str6 = str12;
            i2 = i14;
            if (i3 < i) {
                i6 = i5;
                if (i6 == 0) {
                }
                return Unit.INSTANCE;
            }
            Object obj6 = coroutine_suspended;
            int i17 = i3 * 10;
            int i18 = i5;
            long j8 = jCurrentTimeMillis;
            int iCoerceAtMost = RangesKt.coerceAtMost(i17 + 10, list2.size());
            f2b.o("SymptomDeviceApi", "sendDeviceSymptom from:" + i17 + ", to:" + iCoerceAtMost);
            List<MenstrualCycle$SymptomPerDay> listSubList = list2.subList(i17, iCoerceAtMost);
            boolean z = i3 == i + (-1);
            symptomDeviceApi$sendDeviceSymptom$12.L$0 = str6;
            String str13 = str6;
            symptomDeviceApi$sendDeviceSymptom$12.L$1 = SpillingKt.nullOutSpilledVariable(bVar2);
            symptomDeviceApi$sendDeviceSymptom$12.L$2 = list2;
            symptomDeviceApi$sendDeviceSymptom$12.L$3 = SpillingKt.nullOutSpilledVariable(menstrualCycle$SymptomData);
            symptomDeviceApi$sendDeviceSymptom$12.L$4 = bArr;
            symptomDeviceApi$sendDeviceSymptom$12.L$5 = str4;
            symptomDeviceApi$sendDeviceSymptom$12.L$6 = SpillingKt.nullOutSpilledVariable(str5);
            symptomDeviceApi$sendDeviceSymptom$12.J$0 = j4;
            symptomDeviceApi$sendDeviceSymptom$12.I$0 = i2;
            symptomDeviceApi$sendDeviceSymptom$12.I$1 = i4;
            symptomDeviceApi$sendDeviceSymptom$12.I$2 = i;
            list4 = list2;
            symptomDeviceApi$sendDeviceSymptom$12.J$1 = j8;
            symptomDeviceApi$sendDeviceSymptom$12.I$3 = i18;
            symptomDeviceApi$sendDeviceSymptom$12.I$4 = i3;
            symptomDeviceApi$sendDeviceSymptom$12.I$5 = i17;
            symptomDeviceApi$sendDeviceSymptom$12.I$6 = iCoerceAtMost;
            symptomDeviceApi$sendDeviceSymptom$12.label = 3;
            i14 = i2;
            jCurrentTimeMillis = j8;
            String str14 = str4;
            boolean z2 = z;
            i16 = i4;
            Object objD = D(str13, listSubList, jCurrentTimeMillis, z2, symptomDeviceApi$sendDeviceSymptom$12);
            obj5 = obj6;
            if (objD == obj5) {
                return obj5;
            }
            bVar4 = bVar2;
            str4 = str14;
            str11 = str5;
            obj4 = objD;
            str12 = str13;
            i9 = i3;
            i15 = i18;
            MenstrualCycle$SymptomData menstrualCycle$SymptomData22 = menstrualCycle$SymptomData;
            if (((Boolean) obj4).booleanValue()) {
            }
        }
        j3 = j2;
        bVar = (b) obj;
        f2b.o("SymptomDeviceApi", "sendDeviceSymptom " + bVar);
        if (bVar == null) {
            return Unit.INSTANCE;
        }
        SymptomRepository symptomRepository = this.symptomRepository;
        long startDate = bVar.getStartDate();
        long endDate = bVar.getEndDate();
        symptomDeviceApi$sendDeviceSymptom$13.L$0 = str2;
        symptomDeviceApi$sendDeviceSymptom$13.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
        symptomDeviceApi$sendDeviceSymptom$13.J$0 = j3;
        symptomDeviceApi$sendDeviceSymptom$13.label = 2;
        Object objL = symptomRepository.l(startDate, endDate, j3, symptomDeviceApi$sendDeviceSymptom$13);
        if (objL != coroutine_suspended) {
            str3 = str2;
            obj2 = objL;
            list = (List) obj2;
            if (!list.isEmpty()) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(String str, List<MenstrualCycle$SymptomPerDay> list, long j, boolean z, Continuation<? super Boolean> continuation) throws InvalidProtocolBufferException, DMCallException {
        SymptomDeviceApi$sendPatchSymptom$1 symptomDeviceApi$sendPatchSymptom$1;
        if (continuation instanceof SymptomDeviceApi$sendPatchSymptom$1) {
            symptomDeviceApi$sendPatchSymptom$1 = (SymptomDeviceApi$sendPatchSymptom$1) continuation;
            int i = symptomDeviceApi$sendPatchSymptom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                symptomDeviceApi$sendPatchSymptom$1.label = i - Integer.MIN_VALUE;
            } else {
                symptomDeviceApi$sendPatchSymptom$1 = new SymptomDeviceApi$sendPatchSymptom$1(this, continuation);
            }
        }
        SymptomDeviceApi$sendPatchSymptom$1 symptomDeviceApi$sendPatchSymptom$12 = symptomDeviceApi$sendPatchSymptom$1;
        Object objB = symptomDeviceApi$sendPatchSymptom$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = symptomDeviceApi$sendPatchSymptom$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            f2b.o("SymptomDeviceApi", "sendPatchSymptom " + list.size() + Consistents.SPLIT_DOS + z45.u(j) + Consistents.SPLIT_DOS + z);
            MenstrualCycle$SymptomData menstrualCycle$SymptomDataBuild = MenstrualCycle$SymptomData.newBuilder().setHasMore(z ^ true).setCurSyncTime(ak4.a(j)).addAllSymptom(list).build();
            MessageEvent messageEvent = new MessageEvent(5, 132, menstrualCycle$SymptomDataBuild.toByteArray());
            a.Companion companion = a.INSTANCE;
            List<MenstrualCycle$SymptomPerDay> symptomList = menstrualCycle$SymptomDataBuild.getSymptomList();
            Intrinsics.checkNotNullExpressionValue(symptomList, "getSymptomList(...)");
            f2b.o("SymptomDeviceApi", "sendPatchSymptom:" + companion.i(symptomList));
            nn4 nn4Var = lo4.devicePrimary.callApi;
            symptomDeviceApi$sendPatchSymptom$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
            symptomDeviceApi$sendPatchSymptom$12.L$1 = SpillingKt.nullOutSpilledVariable(list);
            symptomDeviceApi$sendPatchSymptom$12.L$2 = SpillingKt.nullOutSpilledVariable(menstrualCycle$SymptomDataBuild);
            symptomDeviceApi$sendPatchSymptom$12.L$3 = SpillingKt.nullOutSpilledVariable(messageEvent);
            symptomDeviceApi$sendPatchSymptom$12.J$0 = j;
            symptomDeviceApi$sendPatchSymptom$12.Z$0 = z;
            symptomDeviceApi$sendPatchSymptom$12.label = 1;
            objB = nn4.b(nn4Var, str, messageEvent, null, 0L, 0, symptomDeviceApi$sendPatchSymptom$12, 28, null);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        MessageEvent messageEvent2 = (MessageEvent) objB;
        if (messageEvent2 == null) {
            return Boxing.boxBoolean(false);
        }
        WorkoutProto$ErrorCode from = WorkoutProto$ErrorCode.parseFrom(messageEvent2.getData());
        f2b.o("SymptomDeviceApi", "sendPatchSymptom " + from);
        return Boxing.boxBoolean(from.getCode() == 100000);
    }

    public final void E() {
        f2b.o("SymptomDeviceApi", "sendSelectedSymptomType");
        if (A()) {
            f2b.o("SymptomDeviceApi", "sendSelectedSymptomType");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), this.exceptionHandler, null, new SymptomDeviceApi$sendSelectedSymptomType$1(this, null), 2, null);
        }
    }

    public final void F(boolean sendToDevice) {
        f2b.o("SymptomDeviceApi", "sendToDevice = " + sendToDevice);
        if (A()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), this.exceptionHandler, null, new SymptomDeviceApi$syncSymptom$1(this, sendToDevice, null), 2, null);
        }
    }

    public final int G(List<Integer> valueList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : valueList) {
            if (((Number) obj).intValue() <= 32) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= 1 << (((Number) it.next()).intValue() - 1);
        }
        f2b.o("SymptomDeviceApi", "sendSelectedSymptomType transArrayToInt:" + valueList + Consistents.SPLIT_DOS + iIntValue);
        return iIntValue;
    }

    public final Object r(final String str, final long j, final int i, final long j2, Continuation<? super pp0<Boolean>> continuation) {
        f2b.o("SymptomDeviceApi", "fetchDeviceSymptom curRequestIndex:" + i + ", lastSyncTime: " + j + ", packageId:" + j2);
        return new pp0(new Function1() { // from class: com.oplus.aiunit.vision.zyl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SymptomDeviceApi.t(i, j, j2, this, str, (Function1) obj);
            }
        });
    }

    public final pp0<Long> v() {
        f2b.o("SymptomDeviceApi", "fetchSymptomSyncTime");
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.yyl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SymptomDeviceApi.w((Function1) obj);
            }
        });
    }

    public final CycleNetRepository y() {
        return (CycleNetRepository) this.cycleNetRepository.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(Continuation<? super b> continuation) {
        SymptomDeviceApi$getSymptomRangeDate$1 symptomDeviceApi$getSymptomRangeDate$1;
        if (continuation instanceof SymptomDeviceApi$getSymptomRangeDate$1) {
            symptomDeviceApi$getSymptomRangeDate$1 = (SymptomDeviceApi$getSymptomRangeDate$1) continuation;
            int i = symptomDeviceApi$getSymptomRangeDate$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                symptomDeviceApi$getSymptomRangeDate$1.label = i - Integer.MIN_VALUE;
            } else {
                symptomDeviceApi$getSymptomRangeDate$1 = new SymptomDeviceApi$getSymptomRangeDate$1(this, continuation);
            }
        }
        Object objD = symptomDeviceApi$getSymptomRangeDate$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = symptomDeviceApi$getSymptomRangeDate$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            fl4.Companion companion = fl4.INSTANCE;
            int iR = companion.r();
            int iS = companion.s();
            CycleRepository cycleRepository = this.cycleRepository;
            symptomDeviceApi$getSymptomRangeDate$1.I$0 = iR;
            symptomDeviceApi$getSymptomRangeDate$1.I$1 = iS;
            symptomDeviceApi$getSymptomRangeDate$1.label = 1;
            objD = cycleRepository.D(iR, iS, symptomDeviceApi$getSymptomRangeDate$1);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
        }
        List listTakeLast = CollectionsKt.takeLast(this.cycleDataHandler.b0((List) objD), 2);
        if (listTakeLast.isEmpty()) {
            return null;
        }
        long endDate = ((Cycle) CollectionsKt.last(listTakeLast)).getEndDate();
        LocalDate localDateA = y45.A(((Cycle) CollectionsKt.first(listTakeLast)).getStartDate(), null, 1, null);
        LocalDate localDateR = y45.r(endDate, FitnessProto$FitnessCmdId.CMD_MCU_FALL_DOWN_VALUE);
        Intrinsics.checkNotNullExpressionValue(localDateR, "minusDays(...)");
        Comparable comparableCoerceAtLeast = RangesKt.coerceAtLeast(localDateA, localDateR);
        Intrinsics.checkNotNullExpressionValue(comparableCoerceAtLeast, "coerceAtLeast(...)");
        return new b(y45.E((LocalDate) comparableCoerceAtLeast, null, 1, null), endDate);
    }
}
