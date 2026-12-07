package com.heytap.health.menstrual_period.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual.data.MenstrualCyclePredictiveBean;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.heytap.health.menstrual_period.notify.MenstrualNotification;
import com.heytap.health.menstrual_period.receiver.CycleUpdateReceiver;
import com.heytap.health.menstrual_period.service.MenstrualServiceImpl;
import com.heytap.health.menstrual_period.viewmodel.CycleRepository;
import com.heytap.health.menstrual_period.viewmodel.CycleSettingViewModel;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.PhaseDaysResult;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jln;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nj4;
import com.oplus.aiunit.vision.r0c;
import com.oplus.aiunit.vision.ttb;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zzd;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/menstrual/MenstrualService")
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 h2\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0096@¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J!\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000e0\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010\u0019J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003J \u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0096@¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b.\u0010\rJ\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u00020/H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00042\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010\u0003J\u0017\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u0017H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010\u0003J\u000f\u0010A\u001a\u00020\u0017H\u0016¢\u0006\u0004\bA\u0010\u0019J\u000f\u0010B\u001a\u00020(H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0017H\u0016¢\u0006\u0004\bD\u0010\u0019J\u0019\u0010G\u001a\u00020\u00042\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR-\u0010U\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000e0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010K\u001a\u0004\bT\u0010\u001fR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010K\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010K\u001a\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010f¨\u0006j"}, d2 = {"Lcom/heytap/health/menstrual_period/service/MenstrualServiceImpl;", "Lcom/heytap/health/menstrual/inter/MenstrualService;", "<init>", "()V", "", "u4", "x4", "Landroid/content/Context;", "context", "Landroid/content/BroadcastReceiver;", "O2", "(Landroid/content/Context;)Landroid/content/BroadcastReceiver;", "e1", "(Landroid/content/Context;)V", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/xh4;", "", "z2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", ExifInterface.LONGITUDE_WEST, "S", "()I", "", "N1", "()Z", "t4", "T1", "a3", "Landroidx/lifecycle/MutableLiveData;", "b4", "()Landroidx/lifecycle/MutableLiveData;", "Ljava/time/LocalDate;", "date", "cycleList", "", "Z2", "(Ljava/time/LocalDate;Ljava/util/List;)Ljava/lang/String;", UserInfo.SEX_FEMALE, "i1", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/see;", "G0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "init", "Lcom/heytap/health/menstrual/data/CycleSetting;", "U1", "()Lcom/heytap/health/menstrual/data/CycleSetting;", "cycleSetting", "s2", "(Lcom/heytap/health/menstrual/data/CycleSetting;)V", "Lcom/heytap/health/menstrual/data/MenstrualCyclePredictiveBean;", "listData", "m1", "(Lcom/heytap/health/menstrual/data/MenstrualCyclePredictiveBean;)V", "i0", "noOvulation", "U3", "(Z)V", "predictDays", "G2", "(I)V", "t0", "l2", "r", "()J", "g", "Landroid/os/Bundle;", "bundle", "w", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "q4", "()Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", "cycleDeviceApi", "Lcom/heytap/health/menstrual_period/receiver/CycleUpdateReceiver;", "j", "Lcom/heytap/health/menstrual_period/receiver/CycleUpdateReceiver;", "cycleUpdateReceiver", "k", "s4", "cycleSettingLiveData", "Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", CmcdData.STREAM_TYPE_LIVE, "r4", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", "cycleRepository", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", CmcdData.OBJECT_TYPE_MANIFEST, "p4", "()Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "cycleDataHandler", "", "n", "Ljava/lang/Object;", "queryCycleSettingLock", "Lkotlinx/coroutines/Job;", "o", "Lkotlinx/coroutines/Job;", "queryCycleSettingJob", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualServiceImpl.kt\ncom/heytap/health/menstrual_period/service/MenstrualServiceImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,544:1\n1#2:545\n774#3:546\n865#3,2:547\n1869#3:553\n1869#3,2:554\n1870#3:556\n46#4,4:549\n*S KotlinDebug\n*F\n+ 1 MenstrualServiceImpl.kt\ncom/heytap/health/menstrual_period/service/MenstrualServiceImpl\n*L\n99#1:546\n99#1:547,2\n299#1:553\n306#1:554,2\n299#1:556\n205#1:549,4\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualServiceImpl implements MenstrualService {
    public static final int q = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public CycleUpdateReceiver cycleUpdateReceiver;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Job queryCycleSettingJob;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDeviceApi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.l0c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualServiceImpl.m4();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleSettingLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m0c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualServiceImpl.o4();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n0c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualServiceImpl.n4();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.o0c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualServiceImpl.l4();
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Object queryCycleSettingLock = new Object();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CycleDataHandler l4() {
        return new CycleDataHandler();
    }

    public static final CycleDeviceApi m4() {
        return new CycleDeviceApi();
    }

    public static final CycleRepository n4() {
        return new CycleRepository();
    }

    public static final MutableLiveData o4() {
        fl4.Companion companion = fl4.INSTANCE;
        return new MutableLiveData(TuplesKt.to(Integer.valueOf(companion.s()), Integer.valueOf(companion.r())));
    }

    private final CycleDataHandler p4() {
        return (CycleDataHandler) this.cycleDataHandler.getValue();
    }

    private final CycleDeviceApi q4() {
        return (CycleDeviceApi) this.cycleDeviceApi.getValue();
    }

    private final CycleRepository r4() {
        return (CycleRepository) this.cycleRepository.getValue();
    }

    public static final void v4(final MenstrualServiceImpl menstrualServiceImpl) {
        lo4.devicePrimary.nodeApi.c().observeForever(new b(new Function1() { // from class: com.oplus.aiunit.vision.q0c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualServiceImpl.w4(this.i, (OobeStatusBean) obj);
            }
        }));
    }

    public static final Unit w4(MenstrualServiceImpl menstrualServiceImpl, OobeStatusBean statusBean) {
        Intrinsics.checkNotNullParameter(statusBean, "statusBean");
        f2b.o("MenstrualServiceImpl", "On device connect state changed=" + statusBean);
        if (statusBean.isOobeFinish()) {
            menstrualServiceImpl.x4();
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public boolean F() {
        return r0c.F();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // com.heytap.health.menstrual.inter.MenstrualService
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object G0(long j, long j2, @NotNull Continuation<? super PhaseDaysResult> continuation) {
        MenstrualServiceImpl$calculatePhaseDays$1 menstrualServiceImpl$calculatePhaseDays$1;
        MenstrualServiceImpl menstrualServiceImpl;
        Iterator it;
        long j3 = j;
        long j4 = j2;
        if (continuation instanceof MenstrualServiceImpl$calculatePhaseDays$1) {
            menstrualServiceImpl$calculatePhaseDays$1 = (MenstrualServiceImpl$calculatePhaseDays$1) continuation;
            int i = menstrualServiceImpl$calculatePhaseDays$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                menstrualServiceImpl$calculatePhaseDays$1.label = i - Integer.MIN_VALUE;
                menstrualServiceImpl = this;
            } else {
                menstrualServiceImpl = this;
                menstrualServiceImpl$calculatePhaseDays$1 = new MenstrualServiceImpl$calculatePhaseDays$1(menstrualServiceImpl, continuation);
            }
        }
        Object objD = menstrualServiceImpl$calculatePhaseDays$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = menstrualServiceImpl$calculatePhaseDays$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            f2b.o("MenstrualServiceImpl", "calculatePhaseDays startTime=" + j3 + ", endTime=" + j4);
            fl4.Companion companion = fl4.INSTANCE;
            int iR = companion.r();
            int iS = companion.s();
            CycleRepository cycleRepositoryR4 = menstrualServiceImpl.r4();
            menstrualServiceImpl$calculatePhaseDays$1.J$0 = j3;
            menstrualServiceImpl$calculatePhaseDays$1.J$1 = j4;
            menstrualServiceImpl$calculatePhaseDays$1.I$0 = iR;
            menstrualServiceImpl$calculatePhaseDays$1.I$1 = iS;
            menstrualServiceImpl$calculatePhaseDays$1.label = 1;
            objD = cycleRepositoryR4.D(iR, iS, menstrualServiceImpl$calculatePhaseDays$1);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j5 = menstrualServiceImpl$calculatePhaseDays$1.J$1;
            long j6 = menstrualServiceImpl$calculatePhaseDays$1.J$0;
            ResultKt.throwOnFailure(objD);
            j4 = j5;
            j3 = j6;
        }
        List<Cycle> listC0 = menstrualServiceImpl.p4().c0((List) objD);
        LocalDate localDateT = z45.t(j3);
        LocalDate localDateT2 = z45.t(j4);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = listC0.iterator();
        while (it2.hasNext()) {
            Cycle cycle = (Cycle) it2.next();
            LocalDate localDateT3 = z45.t(cycle.getStartDate());
            LocalDate localDateT4 = z45.t(cycle.getEndDate());
            if (localDateT3.isBefore(localDateT2.plusDays(1L)) && localDateT4.isAfter(localDateT.minusDays(1L))) {
                for (Period period : cycle.e()) {
                    LocalDate localDateT5 = z45.t(period.getStartDate());
                    LocalDate localDateT6 = z45.t(period.getEndDate());
                    if (localDateT5.isBefore(localDateT)) {
                        localDateT5 = localDateT;
                    }
                    if (localDateT6.isAfter(localDateT2)) {
                        localDateT6 = localDateT2;
                    }
                    if (!localDateT5.isAfter(localDateT6)) {
                        while (!localDateT5.isAfter(localDateT6)) {
                            arrayList.add(Boxing.boxInt(z45.s(localDateT5)));
                            localDateT5 = localDateT5.plusDays(1L);
                            Intrinsics.checkNotNullExpressionValue(localDateT5, "plusDays(...)");
                            it2 = it2;
                        }
                    }
                    it2 = it2;
                }
                it = it2;
                zzd ovulation = cycle.getOvulation();
                if (ovulation != null) {
                    LocalDate localDateT7 = z45.t(ovulation.getStartDate());
                    LocalDate localDateT8 = z45.t(ovulation.getEndDate());
                    LocalDate localDatePlusDays = localDateT7.isBefore(localDateT) ? localDateT : localDateT7;
                    LocalDate localDate = localDateT8.isAfter(localDateT2) ? localDateT2 : localDateT8;
                    if (!localDatePlusDays.isAfter(localDate)) {
                        while (!localDatePlusDays.isAfter(localDate)) {
                            arrayList3.add(Boxing.boxInt(z45.s(localDatePlusDays)));
                            localDatePlusDays = localDatePlusDays.plusDays(1L);
                            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                            cycle = cycle;
                        }
                    }
                    Period period2 = (Period) CollectionsKt.lastOrNull((List) cycle.e());
                    LocalDate localDateT9 = period2 != null ? z45.t(period2.getEndDate()) : null;
                    if (localDateT9 != null && localDateT9.isBefore(localDateT7)) {
                        LocalDate localDatePlusDays2 = localDateT9.plusDays(1L);
                        LocalDate localDateMinusDays = localDateT7.minusDays(1L);
                        if (localDatePlusDays2.isBefore(localDateT)) {
                            localDatePlusDays2 = localDateT;
                        }
                        if (localDateMinusDays.isAfter(localDateT2)) {
                            localDateMinusDays = localDateT2;
                        }
                        if (!localDatePlusDays2.isAfter(localDateMinusDays)) {
                            while (!localDatePlusDays2.isAfter(localDateMinusDays)) {
                                Intrinsics.checkNotNull(localDatePlusDays2);
                                arrayList2.add(Boxing.boxInt(z45.s(localDatePlusDays2)));
                                localDatePlusDays2 = localDatePlusDays2.plusDays(1L);
                            }
                        }
                    }
                    if (localDateT8.isBefore(localDateT4)) {
                        LocalDate localDatePlusDays3 = localDateT8.plusDays(1L);
                        if (localDatePlusDays3.isBefore(localDateT)) {
                            localDatePlusDays3 = localDateT;
                        }
                        if (localDateT4.isAfter(localDateT2)) {
                            localDateT4 = localDateT2;
                        }
                        if (!localDatePlusDays3.isAfter(localDateT4)) {
                            while (!localDatePlusDays3.isAfter(localDateT4)) {
                                Intrinsics.checkNotNull(localDatePlusDays3);
                                arrayList4.add(Boxing.boxInt(z45.s(localDatePlusDays3)));
                                localDatePlusDays3 = localDatePlusDays3.plusDays(1L);
                            }
                        }
                    }
                } else {
                    Period period3 = (Period) CollectionsKt.lastOrNull((List) cycle.e());
                    LocalDate localDateT10 = period3 != null ? z45.t(period3.getEndDate()) : null;
                    if (localDateT10 != null && localDateT10.isBefore(localDateT4)) {
                        LocalDate localDatePlusDays4 = localDateT10.plusDays(1L);
                        if (localDatePlusDays4.isBefore(localDateT)) {
                            localDatePlusDays4 = localDateT;
                        }
                        if (localDateT4.isAfter(localDateT2)) {
                            localDateT4 = localDateT2;
                        }
                        if (!localDatePlusDays4.isAfter(localDateT4)) {
                            while (!localDatePlusDays4.isAfter(localDateT4)) {
                                Intrinsics.checkNotNull(localDatePlusDays4);
                                arrayList2.add(Boxing.boxInt(z45.s(localDatePlusDays4)));
                                localDatePlusDays4 = localDatePlusDays4.plusDays(1L);
                            }
                        }
                    }
                }
            } else {
                it = it2;
            }
            it2 = it;
        }
        f2b.o("MenstrualServiceImpl", "calculatePhaseDays result: periodDays=" + arrayList.size() + ", follicularDays=" + arrayList2.size() + ", ovulationDays=" + arrayList3.size() + ", lutealDays=" + arrayList4.size());
        return new PhaseDaysResult(arrayList, arrayList2, arrayList3, arrayList4);
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void G2(int predictDays) {
        new MenstrualNotification().k(predictDays);
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public boolean N1() {
        return fl4.Companion.u(fl4.INSTANCE, null, 1, null);
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    @Nullable
    public BroadcastReceiver O2(@Nullable Context context) {
        f2b.o("MenstrualServiceImpl", "initReceiver");
        CycleUpdateReceiver cycleUpdateReceiverA = CycleUpdateReceiver.INSTANCE.a(context);
        this.cycleUpdateReceiver = cycleUpdateReceiverA;
        return cycleUpdateReceiverA;
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public int S() {
        return fl4.INSTANCE.k();
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void T1() {
        f2b.o("MenstrualServiceImpl", "onMainActivityCreate");
        x4();
        u4();
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    @NotNull
    public CycleSetting U1() {
        return fl4.INSTANCE.o();
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void U3(boolean noOvulation) {
        r0c.i0(noOvulation);
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    @Nullable
    public Object W(@NotNull Continuation<? super List<Cycle>> continuation) {
        fl4.Companion companion = fl4.INSTANCE;
        return r4().D(companion.r(), companion.s(), continuation);
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    @NotNull
    public String Z2(@NotNull LocalDate date, @NotNull List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        return new nj4().d(date, cycleList, false);
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void a3() {
        f2b.o("MenstrualServiceImpl", "onPullRefresh");
        x4();
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    @NotNull
    public MutableLiveData<Pair<Integer, Integer>> b4() {
        return s4();
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void e1(@Nullable Context context) {
        f2b.o("MenstrualServiceImpl", "unRegisterReceiver");
        CycleUpdateReceiver.INSTANCE.b(context, this.cycleUpdateReceiver);
        this.cycleUpdateReceiver = null;
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public boolean g() {
        return !CycleNetRepository.INSTANCE.a(r0c.z()) || ttb.a(lo4.managerApi.getCurrActiveMac()).g();
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void i0() {
        f2b.o("MenstrualServiceImpl", "clearMenstrualCyclePredictiveData");
        fl4.INSTANCE.D(0, 0);
        r0c.m0("");
        r0c.i0(false);
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void i1() {
        f2b.o("MenstrualServiceImpl", "queryCycleSetting, caller:" + jln.a());
        synchronized (this.queryCycleSettingLock) {
            Job job = this.queryCycleSettingJob;
            if (job != null && job.isActive()) {
                f2b.o("MenstrualServiceImpl", "queryCycleSetting skip, already running");
            } else {
                this.queryCycleSettingJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("cycleSetting")), null, null, new MenstrualServiceImpl$queryCycleSetting$1$1(this, null), 3, null);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public boolean l2() {
        if (r() <= 0) {
            return false;
        }
        return r0c.g(lo4.managerApi.getCurrActiveMac());
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void m1(@NotNull MenstrualCyclePredictiveBean listData) {
        Intrinsics.checkNotNullParameter(listData, "listData");
        fl4.Companion companion = fl4.INSTANCE;
        if (companion.a(listData.getModifiedTime())) {
            companion.D(listData.getAlgorCycleDays(), listData.getAlgorPeriodDays());
            String strE = GsonUtil.e(listData);
            r0c.m0(strE);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), null, null, new MenstrualServiceImpl$updateMenstrualCyclePredictiveData$1(strE, null), 3, null);
            return;
        }
        f2b.o("MenstrualServiceImpl", "updateMenstrualCyclePredictiveData skip, modifiedTime=" + listData.getModifiedTime() + " <= clearDataTimestamp=" + r());
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public long r() {
        String ssoid = bm.a().getSsoid();
        return hnh.m("delete_user_data_by_scene").r("MENSTRUAL_CYCLE_DELETE_TIME:" + ssoid, 0L);
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void s2(@NotNull CycleSetting cycleSetting) {
        Intrinsics.checkNotNullParameter(cycleSetting, "cycleSetting");
        fl4.Companion companion = fl4.INSTANCE;
        if (companion.a(cycleSetting.getModifiedTime())) {
            companion.E(cycleSetting);
            return;
        }
        f2b.o("MenstrualServiceImpl", "updateSettingLocalValues skip, modifiedTime=" + cycleSetting.getModifiedTime() + " <= clearDataTimestamp=" + r());
    }

    public final MutableLiveData<Pair<Integer, Integer>> s4() {
        return (MutableLiveData) this.cycleSettingLiveData.getValue();
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void t0() {
        q4().c0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object t4(@NotNull Continuation<? super Boolean> continuation) {
        MenstrualServiceImpl$hasSetting$1 menstrualServiceImpl$hasSetting$1;
        CycleSetting cycleSetting;
        if (continuation instanceof MenstrualServiceImpl$hasSetting$1) {
            menstrualServiceImpl$hasSetting$1 = (MenstrualServiceImpl$hasSetting$1) continuation;
            int i = menstrualServiceImpl$hasSetting$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                menstrualServiceImpl$hasSetting$1.label = i - Integer.MIN_VALUE;
            } else {
                menstrualServiceImpl$hasSetting$1 = new MenstrualServiceImpl$hasSetting$1(this, continuation);
            }
        }
        Object objK = menstrualServiceImpl$hasSetting$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = menstrualServiceImpl$hasSetting$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objK);
            fl4.Companion companion = fl4.INSTANCE;
            CycleSetting cycleSettingQ = companion.q();
            if (companion.t(cycleSettingQ)) {
                f2b.o("MenstrualServiceImpl", "local setting is valid");
                return Boxing.boxBoolean(true);
            }
            CycleNetRepository cycleNetRepository = new CycleNetRepository();
            menstrualServiceImpl$hasSetting$1.L$0 = cycleSettingQ;
            menstrualServiceImpl$hasSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(cycleNetRepository);
            menstrualServiceImpl$hasSetting$1.label = 1;
            objK = cycleNetRepository.k(menstrualServiceImpl$hasSetting$1);
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
            cycleSetting = cycleSettingQ;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cycleSetting = (CycleSetting) menstrualServiceImpl$hasSetting$1.L$0;
            ResultKt.throwOnFailure(objK);
        }
        CycleSetting cycleSetting2 = (CycleSetting) objK;
        f2b.o("MenstrualServiceImpl", "net setting:" + cycleSetting2 + ", localSetting:" + cycleSetting);
        return cycleSetting2 == null ? Boxing.boxBoolean(false) : Boxing.boxBoolean(fl4.Companion.u(fl4.INSTANCE, null, 1, null));
    }

    public final void u4() {
        f2b.o("MenstrualServiceImpl", "initDeviceStateListener");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.p0c
            @Override // java.lang.Runnable
            public final void run() {
                MenstrualServiceImpl.v4(this.i);
            }
        });
    }

    @Override // com.heytap.health.menstrual.inter.MenstrualService
    public void w(@Nullable Bundle bundle) {
        String str = g() ? "/menstrual_period/MenstrualDetailActivity" : "/menstrual_period/MenstrualDetailActivityV2";
        f2b.o("MenstrualServiceImpl", "dpLinkJump jumpPage:" + str);
        Postcard postcardWith = u1.c().a(str).with(bundle);
        postcardWith.withFlags(872415232);
        postcardWith.navigation(jf8.a());
    }

    public final void x4() {
        f2b.o("MenstrualServiceImpl", "syncAllData");
        q4().l0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
    
        if (r10 == r11) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.menstrual.inter.MenstrualService
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object z2(@NotNull Continuation<? super Pair<Cycle, Integer>> continuation) {
        MenstrualServiceImpl$queryCurDayReCycle$1 menstrualServiceImpl$queryCurDayReCycle$1;
        CycleNetRepository cycleNetRepository;
        CycleRepository cycleRepository;
        if (continuation instanceof MenstrualServiceImpl$queryCurDayReCycle$1) {
            menstrualServiceImpl$queryCurDayReCycle$1 = (MenstrualServiceImpl$queryCurDayReCycle$1) continuation;
            int i = menstrualServiceImpl$queryCurDayReCycle$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                menstrualServiceImpl$queryCurDayReCycle$1.label = i - Integer.MIN_VALUE;
            } else {
                menstrualServiceImpl$queryCurDayReCycle$1 = new MenstrualServiceImpl$queryCurDayReCycle$1(this, continuation);
            }
        }
        Object objD = menstrualServiceImpl$queryCurDayReCycle$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = menstrualServiceImpl$queryCurDayReCycle$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            f2b.o("MenstrualServiceImpl", "queryCurDayReCycle");
            CycleRepository cycleRepository2 = new CycleRepository();
            cycleNetRepository = new CycleNetRepository();
            menstrualServiceImpl$queryCurDayReCycle$1.L$0 = cycleRepository2;
            menstrualServiceImpl$queryCurDayReCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(cycleNetRepository);
            menstrualServiceImpl$queryCurDayReCycle$1.label = 1;
            Object objK = cycleNetRepository.k(menstrualServiceImpl$queryCurDayReCycle$1);
            if (objK != coroutine_suspended) {
                cycleRepository = cycleRepository2;
                objD = objK;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
            List<Cycle> list = (List) objD;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Cycle cycle = (Cycle) obj;
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                if (y45.n(localDateNow, z45.t(cycle.getStartDate()), z45.t(cycle.getEndDate()))) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return TuplesKt.to(null, Boxing.boxInt(0));
            }
            Object objFirst = CollectionsKt.first((List<? extends Object>) arrayList);
            CycleDataHandler cycleDataHandler = new CycleDataHandler();
            LocalDate localDateNow2 = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
            return TuplesKt.to(objFirst, Boxing.boxInt(cycleDataHandler.w(list, localDateNow2)));
        }
        cycleNetRepository = (CycleNetRepository) menstrualServiceImpl$queryCurDayReCycle$1.L$1;
        cycleRepository = (CycleRepository) menstrualServiceImpl$queryCurDayReCycle$1.L$0;
        ResultKt.throwOnFailure(objD);
        CycleSetting cycleSetting = (CycleSetting) objD;
        int periodDays = 5;
        if (cycleSetting != null) {
            int cycleDays = cycleSetting.getCycleDays();
            CycleSettingViewModel.ValueType valueType = CycleSettingViewModel.ValueType.FORGET;
            cycleDays = cycleDays != valueType.getValue() ? cycleSetting.getCycleDays() : 28;
            if (cycleSetting.getPeriodDays() != valueType.getValue()) {
                periodDays = cycleSetting.getPeriodDays();
            }
        }
        fl4.INSTANCE.r();
        menstrualServiceImpl$queryCurDayReCycle$1.L$0 = SpillingKt.nullOutSpilledVariable(cycleRepository);
        menstrualServiceImpl$queryCurDayReCycle$1.L$1 = SpillingKt.nullOutSpilledVariable(cycleNetRepository);
        menstrualServiceImpl$queryCurDayReCycle$1.L$2 = SpillingKt.nullOutSpilledVariable(cycleSetting);
        menstrualServiceImpl$queryCurDayReCycle$1.I$0 = periodDays;
        menstrualServiceImpl$queryCurDayReCycle$1.I$1 = cycleDays;
        menstrualServiceImpl$queryCurDayReCycle$1.label = 2;
        objD = cycleRepository.D(cycleDays, periodDays, menstrualServiceImpl$queryCurDayReCycle$1);
    }
}
