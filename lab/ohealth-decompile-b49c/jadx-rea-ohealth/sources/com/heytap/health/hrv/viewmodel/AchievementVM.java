package com.heytap.health.hrv.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.hrv.model.AchievementRepository;
import com.heytap.health.hrv.service.SkipDay;
import com.heytap.health.hrv.viewmodel.AchievementVM;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gm8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.mr;
import com.oplus.aiunit.vision.z35;
import com.platform.account.webview.constant.Constants;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 d2\u00020\u0001:\u0001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J6\u0010\u0010\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0014\u001a\u00020\f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u0003J\u001f\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u000f2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010*\u001a\n '*\u0004\u0018\u00010&0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u00101\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R*\u00104\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R,\u00106\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00180+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010-R\"\u00108\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\f0\f0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010-R0\u0010>\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\u00040\u00040+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010-\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R=\u0010C\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020@ '*\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020@\u0018\u00010?0?0+8\u0006¢\u0006\f\n\u0004\bA\u0010-\u001a\u0004\bB\u0010;R%\u0010H\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020E\u0018\u00010D0+8\u0006¢\u0006\f\n\u0004\bF\u0010-\u001a\u0004\bG\u0010;R\u001b\u0010M\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001d\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070]8F¢\u0006\u0006\u001a\u0004\b^\u0010_R)\u0010b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00180]8F¢\u0006\u0006\u001a\u0004\ba\u0010_R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0]8F¢\u0006\u0006\u001a\u0004\bc\u0010_¨\u0006f"}, d2 = {"Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Ljava/time/LocalDate;", "U", "()Ljava/time/LocalDate;", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "stats", "", "generation", "", "historyReady", "forceNotifyUi", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/util/List;JZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prev", Constants.JS_VIP_NEXT_BTN_PRESS, "L", "(Ljava/util/List;Ljava/util/List;)Z", UserInfo.SEX_FEMALE, "()Ljava/util/List;", "", "G", "()Ljava/util/Map;", "K", "focusDate", "H", "(Ljava/time/LocalDate;Z)V", "dbDataList", ExifInterface.LONGITUDE_WEST, "(Ljava/util/List;)V", "Lcom/heytap/health/hrv/model/AchievementRepository;", "j", "Lcom/heytap/health/hrv/model/AchievementRepository;", "mRepo", "", "kotlin.jvm.PlatformType", "k", "Ljava/lang/String;", "mSsoid", "Landroidx/lifecycle/MutableLiveData;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", "_dayStatList", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/List;", "dayStatCache", "n", "Ljava/util/Map;", "mapByDateCache", "o", "_mapByDate", TtmlNode.TAG_P, "_historyReady", "q", "Q", "()Landroidx/lifecycle/MutableLiveData;", "setMonthSelectData", "(Landroidx/lifecycle/MutableLiveData;)V", "monthSelectData", "Lkotlin/Pair;", "", "r", "R", "monthStars", "", "Lcom/heytap/health/hrv/service/SkipDay;", CmcdData.STREAMING_FORMAT_SS, "S", "skipDayNum", "t", "Lkotlin/Lazy;", "M", "()Lcom/heytap/health/hrv/model/AchievementRepository;", "achievementRepository", "Lcom/oplus/aiunit/vision/mr;", "u", ExifInterface.GPS_DIRECTION_TRUE, "()Lcom/oplus/aiunit/vision/mr;", "transform", "Lkotlinx/coroutines/Job;", "v", "Lkotlinx/coroutines/Job;", "fetchJob", "w", "J", "fetchGeneration", "x", "Z", "forceNotifyFetchInFlight", "Landroidx/lifecycle/LiveData;", "N", "()Landroidx/lifecycle/LiveData;", "dayStatList", "P", "mapByDate", UserInfo.SEX_OTHER, "y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchievementVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,370:1\n1491#2:371\n1516#2,3:372\n1519#2,3:382\n295#2,2:385\n382#3,7:375\n46#4,4:387\n*S KotlinDebug\n*F\n+ 1 AchievementVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementVM\n*L\n253#1:371\n253#1:372,3\n253#1:382,3\n301#1:385,2\n253#1:375,7\n320#1:387,4\n*E\n"})
/* loaded from: classes10.dex */
public final class AchievementVM extends BaseViewModel {
    public static final int z = 8;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public volatile List<PhysicalMentalAchievement> dayStatCache;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public volatile Map<LocalDate, ? extends List<PhysicalMentalAchievement>> mapByDateCache;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Job fetchJob;

    /* renamed from: w, reason: from kotlin metadata */
    public volatile long fetchGeneration;

    /* renamed from: x, reason: from kotlin metadata */
    public volatile boolean forceNotifyFetchInFlight;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final AchievementRepository mRepo = new AchievementRepository();

    /* renamed from: k, reason: from kotlin metadata */
    public final String mSsoid = bm.a().getSsoid();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<PhysicalMentalAchievement>> _dayStatList = new MutableLiveData<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Map<LocalDate, List<PhysicalMentalAchievement>>> _mapByDate = new MutableLiveData<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _historyReady = new MutableLiveData<>(Boolean.FALSE);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<LocalDate> monthSelectData = new MutableLiveData<>(U());

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> monthStars = new MutableLiveData<>(new Pair(0, 0));

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<SkipDay>> skipDayNum = new MutableLiveData<>();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy achievementRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nr
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AchievementVM.E();
        }
    });

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy transform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.or
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AchievementVM.X();
        }
    });

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 AchievementVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementVM\n*L\n1#1,48:1\n321#2,3:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ AchievementVM i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoroutineExceptionHandler.Companion companion, AchievementVM achievementVM) {
            super(companion);
            this.i = achievementVM;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.o("AchievementVM", "queryAchievementSkipDayList Network request error: " + exception);
            this.i.S().postValue(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AchievementRepository E() {
        return new AchievementRepository();
    }

    public static /* synthetic */ void I(AchievementVM achievementVM, LocalDate localDate, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        achievementVM.H(localDate, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AchievementRepository M() {
        return (AchievementRepository) this.achievementRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final mr T() {
        return (mr) this.transform.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mr X() {
        return new mr();
    }

    @Nullable
    public final List<PhysicalMentalAchievement> F() {
        List<PhysicalMentalAchievement> list = this.dayStatCache;
        return list == null ? this._dayStatList.getValue() : list;
    }

    @Nullable
    public final Map<LocalDate, List<PhysicalMentalAchievement>> G() {
        Map map = this.mapByDateCache;
        return map == null ? this._mapByDate.getValue() : map;
    }

    public final void H(@NotNull LocalDate focusDate, boolean forceNotifyUi) {
        Job job;
        Intrinsics.checkNotNullParameter(focusDate, "focusDate");
        if (!forceNotifyUi && this.forceNotifyFetchInFlight && (job = this.fetchJob) != null && job.isActive()) {
            f2b.o("AchievementVM", "skip soft fetchData: forceNotify fetch in flight focusDate:" + focusDate);
            return;
        }
        Job job2 = this.fetchJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.forceNotifyFetchInFlight = forceNotifyUi;
        this.fetchGeneration++;
        long j = this.fetchGeneration;
        boolean zAreEqual = Intrinsics.areEqual(this._historyReady.getValue(), Boolean.TRUE);
        if (!zAreEqual) {
            this._historyReady.setValue(Boolean.FALSE);
        }
        this.fetchJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AchievementVM$fetchData$1(focusDate, j, zAreEqual, forceNotifyUi, this, null), 2, null);
    }

    public final void K() {
        List<PhysicalMentalAchievement> list = this.dayStatCache;
        Map<LocalDate, ? extends List<PhysicalMentalAchievement>> map = this.mapByDateCache;
        if (map != null && this._mapByDate.getValue() != map) {
            this._mapByDate.setValue(map);
        }
        if (list == null || this._dayStatList.getValue() == list) {
            return;
        }
        this._dayStatList.setValue(list);
    }

    public final boolean L(List<PhysicalMentalAchievement> prev, List<PhysicalMentalAchievement> next) {
        Object next2;
        List<PhysicalMentalAchievement> list = prev;
        if (list == null || list.isEmpty()) {
            return true;
        }
        for (PhysicalMentalAchievement physicalMentalAchievement : prev) {
            Iterator<T> it = next.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                if (((PhysicalMentalAchievement) next2).getDate() == physicalMentalAchievement.getDate()) {
                    break;
                }
            }
            PhysicalMentalAchievement physicalMentalAchievement2 = (PhysicalMentalAchievement) next2;
            if (physicalMentalAchievement2 == null || !z35.g(physicalMentalAchievement, physicalMentalAchievement2)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final LiveData<List<PhysicalMentalAchievement>> N() {
        return this._dayStatList;
    }

    @NotNull
    public final LiveData<Boolean> O() {
        return this._historyReady;
    }

    @NotNull
    public final LiveData<Map<LocalDate, List<PhysicalMentalAchievement>>> P() {
        return this._mapByDate;
    }

    @NotNull
    public final MutableLiveData<LocalDate> Q() {
        return this.monthSelectData;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> R() {
        return this.monthStars;
    }

    @NotNull
    public final MutableLiveData<List<SkipDay>> S() {
        return this.skipDayNum;
    }

    public final LocalDate U() {
        LocalDate localDateA = gm8.INSTANCE.a();
        if (localDateA.getDayOfMonth() != 1) {
            return localDateA;
        }
        LocalDate localDatePlusDays = localDateA.plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return localDatePlusDays;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object V(List<PhysicalMentalAchievement> list, long j, boolean z2, boolean z3, Continuation<? super Unit> continuation) {
        AchievementVM$publishStats$1 achievementVM$publishStats$1;
        boolean z4;
        if (continuation instanceof AchievementVM$publishStats$1) {
            achievementVM$publishStats$1 = (AchievementVM$publishStats$1) continuation;
            int i = achievementVM$publishStats$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                achievementVM$publishStats$1.label = i - Integer.MIN_VALUE;
            } else {
                achievementVM$publishStats$1 = new AchievementVM$publishStats$1(this, continuation);
            }
        }
        AchievementVM$publishStats$1 achievementVM$publishStats$12 = achievementVM$publishStats$1;
        Object obj = achievementVM$publishStats$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = achievementVM$publishStats$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.c("AchievementVM", "start post value historyReady:" + z2 + " forceNotifyUi:" + z3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : list) {
                LocalDate localDateG = gm8.INSTANCE.g(h55.a(((PhysicalMentalAchievement) obj2).getDate()));
                Object arrayList = linkedHashMap.get(localDateG);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(localDateG, arrayList);
                }
                ((List) arrayList).add(obj2);
            }
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            AchievementVM$publishStats$2 achievementVM$publishStats$2 = new AchievementVM$publishStats$2(j, this, list, linkedHashMap, z3, z2, null);
            achievementVM$publishStats$12.L$0 = SpillingKt.nullOutSpilledVariable(list);
            achievementVM$publishStats$12.L$1 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            achievementVM$publishStats$12.J$0 = j;
            achievementVM$publishStats$12.Z$0 = z2;
            achievementVM$publishStats$12.Z$1 = z3;
            achievementVM$publishStats$12.label = 1;
            if (BuildersKt.withContext(immediate, achievementVM$publishStats$2, achievementVM$publishStats$12) == coroutine_suspended) {
                return coroutine_suspended;
            }
            z4 = z2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z4 = achievementVM$publishStats$12.Z$0;
            ResultKt.throwOnFailure(obj);
        }
        f2b.c("AchievementVM", "end post value historyReady:" + z4);
        return Unit.INSTANCE;
    }

    public final void W(@Nullable List<PhysicalMentalAchievement> dbDataList) {
        if (dbDataList == null) {
            f2b.o("AchievementVM", "queryAchievementSkipDayList dbDataList is null");
        } else {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO().plus(new b(CoroutineExceptionHandler.INSTANCE, this)), null, new AchievementVM$queryAchievementSkipDayList$2(this, dbDataList, null), 2, null);
        }
    }
}
