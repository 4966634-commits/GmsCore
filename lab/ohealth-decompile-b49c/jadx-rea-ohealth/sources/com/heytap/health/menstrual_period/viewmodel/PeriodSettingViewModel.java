package com.heytap.health.menstrual_period.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.heytap.health.menstrual_period.viewmodel.PeriodSettingViewModel;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.r0c;
import com.oplus.aiunit.vision.u1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R#\u0010'\u001a\n #*\u0004\u0018\u00010\"0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010&R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,¨\u00063"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/PeriodSettingViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "D", "", "days", "G", "(I)V", UserInfo.SEX_FEMALE, "", "v", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "()Z", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "t", "()Lcom/heytap/databaseengine/option/DataDeleteOption;", "Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "z", "()Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", "cycleNetRepository", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/menstrual/data/CycleSetting;", "j", "Landroidx/lifecycle/MutableLiveData;", "_cycleSettingLiveData", "Lcom/heytap/health/menstrual/inter/MenstrualService;", "k", "Lcom/heytap/health/menstrual/inter/MenstrualService;", NotificationCompat.CATEGORY_SERVICE, "", "kotlin.jvm.PlatformType", CmcdData.STREAM_TYPE_LIVE, "B", "()Ljava/lang/String;", "ssoid", "Landroidx/lifecycle/LiveData;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/lifecycle/LiveData;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroidx/lifecycle/LiveData;", "periodDay", "n", "y", "cycleDays", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PeriodSettingViewModel extends ViewModel {
    public static final int p = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleNetRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fde
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PeriodSettingViewModel.x();
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<CycleSetting> _cycleSettingLiveData;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MenstrualService service;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy ssoid;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Integer> periodDay;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Integer> cycleDays;

    public PeriodSettingViewModel() {
        MutableLiveData<CycleSetting> mutableLiveData = new MutableLiveData<>();
        this._cycleSettingLiveData = mutableLiveData;
        Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.menstrual.inter.MenstrualService");
        this.service = (MenstrualService) objNavigation;
        this.ssoid = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gde
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PeriodSettingViewModel.E();
            }
        });
        this.periodDay = Transformations.map(mutableLiveData, new Function1() { // from class: com.oplus.aiunit.vision.hde
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(PeriodSettingViewModel.C((CycleSetting) obj));
            }
        });
        this.cycleDays = Transformations.map(mutableLiveData, new Function1() { // from class: com.oplus.aiunit.vision.ide
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(PeriodSettingViewModel.w((CycleSetting) obj));
            }
        });
    }

    private final String B() {
        return (String) this.ssoid.getValue();
    }

    public static final int C(CycleSetting cycleSetting) {
        int periodDays;
        if (cycleSetting == null || (periodDays = cycleSetting.getPeriodDays()) <= 0) {
            return 5;
        }
        return periodDays;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String E() {
        return bm.a().getSsoid();
    }

    public static final int w(CycleSetting cycleSetting) {
        int cycleDays;
        if (cycleSetting == null || (cycleDays = cycleSetting.getCycleDays()) <= 0) {
            return 28;
        }
        return cycleDays;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CycleNetRepository x() {
        return new CycleNetRepository();
    }

    private final CycleNetRepository z() {
        return (CycleNetRepository) this.cycleNetRepository.getValue();
    }

    @NotNull
    public final LiveData<Integer> A() {
        return this.periodDay;
    }

    public final void D() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), null, null, new PeriodSettingViewModel$queryData$1(this, null), 3, null);
    }

    public final void F(int days) {
        f2b.o("PeriodSettingViewModel", "updateCycleDays:" + days);
        MutableLiveData<CycleSetting> mutableLiveData = this._cycleSettingLiveData;
        CycleSetting value = mutableLiveData.getValue();
        Intrinsics.checkNotNull(value);
        mutableLiveData.setValue(CycleSetting.copy$default(value, 0, days, 0L, 0L, 0L, 29, null));
    }

    public final void G(int days) {
        f2b.o("PeriodSettingViewModel", "updatePeriodDays days:" + days);
        MutableLiveData<CycleSetting> mutableLiveData = this._cycleSettingLiveData;
        CycleSetting value = mutableLiveData.getValue();
        Intrinsics.checkNotNull(value);
        mutableLiveData.setValue(CycleSetting.copy$default(value, days, 0, 0L, 0L, 0L, 30, null));
    }

    public final DataDeleteOption t() {
        DataDeleteOption dataDeleteOption = new DataDeleteOption();
        dataDeleteOption.setDataTable(1061);
        dataDeleteOption.setSsoid(bm.a().getSsoid());
        return dataDeleteOption;
    }

    public final boolean u() {
        f2b.o("PeriodSettingViewModel", "checkIfModified");
        CycleSetting value = this._cycleSettingLiveData.getValue();
        boolean z = false;
        if (value == null) {
            return false;
        }
        int periodDays = value.getPeriodDays();
        fl4.Companion companion = fl4.INSTANCE;
        boolean z2 = true;
        if (periodDays != companion.m()) {
            f2b.o("PeriodSettingViewModel", "update periodDays:" + value.getPeriodDays());
            r0c.o0(value.getPeriodDays(), B());
            z = true;
        }
        if (value.getCycleDays() != companion.l()) {
            f2b.o("PeriodSettingViewModel", "update cycleDays:" + value.getCycleDays());
            r0c.Y(value.getCycleDays(), B());
        } else {
            z2 = z;
        }
        if (z2) {
            f2b.o("PeriodSettingViewModel", "checkIfModified setting changed");
            r0c.q0(System.currentTimeMillis(), B());
            companion.d();
            z().p(companion.q());
            this.service.b4().postValue(TuplesKt.to(Integer.valueOf(companion.s()), Integer.valueOf(companion.r())));
            new CycleDeviceApi().g0();
        }
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(@NotNull Continuation<? super Boolean> continuation) {
        PeriodSettingViewModel$clearPeriodDataWithCoroutine$1 periodSettingViewModel$clearPeriodDataWithCoroutine$1;
        if (continuation instanceof PeriodSettingViewModel$clearPeriodDataWithCoroutine$1) {
            periodSettingViewModel$clearPeriodDataWithCoroutine$1 = (PeriodSettingViewModel$clearPeriodDataWithCoroutine$1) continuation;
            int i = periodSettingViewModel$clearPeriodDataWithCoroutine$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                periodSettingViewModel$clearPeriodDataWithCoroutine$1.label = i - Integer.MIN_VALUE;
            } else {
                periodSettingViewModel$clearPeriodDataWithCoroutine$1 = new PeriodSettingViewModel$clearPeriodDataWithCoroutine$1(this, continuation);
            }
        }
        Object objC = periodSettingViewModel$clearPeriodDataWithCoroutine$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = periodSettingViewModel$clearPeriodDataWithCoroutine$1.label;
        boolean z = false;
        boolean z2 = true;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objC);
                ocd<CommonBackBean> ocdVarDeleteSportHealthData = SportHealthDataAPI.getInstance().deleteSportHealthData(t());
                Intrinsics.checkNotNullExpressionValue(ocdVarDeleteSportHealthData, "deleteSportHealthData(...)");
                periodSettingViewModel$clearPeriodDataWithCoroutine$1.label = 1;
                objC = qeh.c(ocdVarDeleteSportHealthData, periodSettingViewModel$clearPeriodDataWithCoroutine$1);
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
            if (commonBackBean.getErrorCode() != 0) {
                z2 = false;
            }
            f2b.o("PeriodSettingViewModel", "clearPeriodDataWithCoroutine isSuccess=" + z2 + " errorCode=" + commonBackBean.getErrorCode());
            z = z2;
        } catch (Exception e) {
            f2b.g("PeriodSettingViewModel", "clearPeriodDataWithCoroutine error:" + e.getMessage());
        }
        return Boxing.boxBoolean(z);
    }

    @NotNull
    public final LiveData<Integer> y() {
        return this.cycleDays;
    }
}
