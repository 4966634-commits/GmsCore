package com.heytap.sports.record.load;

import android.content.Context;
import android.content.res.Resources;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.databaseengine.model.exerciseload.ExerciseLoad;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.sports.record.list.helper.DataHelper;
import com.heytap.sports.record.load.ExerciseLoadViewModel;
import com.heytap.sports.record.load.cards.a;
import com.heytap.sports.record.load.cards.d;
import com.heytap.sports.record.load.cards.e;
import com.oplus.aiunit.vision.dyj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 I2\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u00107\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u000104040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00102R'\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011088FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u001b\u001a\u0004\b:\u0010;R'\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u0011088FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u001b\u001a\u0004\b?\u0010;R!\u0010D\u001a\b\u0012\u0004\u0012\u00020A088FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u001b\u001a\u0004\bC\u0010;R!\u0010H\u001a\b\u0012\u0004\u0012\u00020E088FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\u001b\u001a\u0004\bG\u0010;¨\u0006K"}, d2 = {"Lcom/heytap/sports/record/load/ExerciseLoadViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "startTime", "endTime", "", "Ljava/time/LocalDate;", "N", "(JJ)Ljava/util/Set;", "", UserInfo.SEX_OTHER, "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "S", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/exerciseload/ExerciseLoad;", "list", "lastWeekData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(JLjava/util/List;Ljava/util/List;)V", "C", "(Ljava/util/List;)V", "Lcom/heytap/sports/record/load/ExerciseLoadRepository;", "j", "Lkotlin/Lazy;", "K", "()Lcom/heytap/sports/record/load/ExerciseLoadRepository;", "repository", "Lcom/heytap/sports/record/load/ExerciseLoadPage;", "k", "Lcom/heytap/sports/record/load/ExerciseLoadPage;", "getPage", "()Lcom/heytap/sports/record/load/ExerciseLoadPage;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/heytap/sports/record/load/ExerciseLoadPage;)V", "page", "Landroidx/lifecycle/MutableLiveData;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", "H", "()Landroidx/lifecycle/MutableLiveData;", "minStartTimeLiveData", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/Long;", "minStartTime", "", "n", "Ljava/util/List;", "extensionArr", "", "kotlin.jvm.PlatformType", "o", "unsupportedDevices", "Landroidx/compose/runtime/MutableState;", TtmlNode.TAG_P, "G", "()Landroidx/compose/runtime/MutableState;", "exerciseLoadState", "Lcom/heytap/sports/record/load/cards/a$b;", "q", "I", "recordState", "Lcom/heytap/sports/record/load/cards/d$b;", "r", "M", "weekEvaluateState", "Lcom/heytap/sports/record/load/cards/e$a;", CmcdData.STREAMING_FORMAT_SS, "L", "summaryState", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadViewModel.kt\ncom/heytap/sports/record/load/ExerciseLoadViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n774#2:398\n865#2,2:399\n1869#2:401\n1870#2:403\n1869#2,2:404\n1#3:402\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadViewModel.kt\ncom/heytap/sports/record/load/ExerciseLoadViewModel\n*L\n163#1:398\n163#1:399,2\n179#1:401\n179#1:403\n352#1:404,2\n*E\n"})
/* loaded from: classes7.dex */
public final class ExerciseLoadViewModel extends BaseViewModel {
    public static final int u = 8;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Long minStartTime;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.b77
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadViewModel.U();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public ExerciseLoadPage page = ExerciseLoadPage.WEEK;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Long> minStartTimeLiveData = new MutableLiveData<>(null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> extensionArr = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3});

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final List<String> unsupportedDevices = CollectionsKt.listOf((Object[]) new String[]{"Phone", "mobile", "merge", "", "Manual", "THIRD", "Watch", "Band", "WATCH_GT", "WATCH2", "BAND2", "REALME_GT", "WATCH3", "BANDHSB", "WATCH3SE", "WATCH3PRO", "WATCH4", "WATCH_STAR", "WATCH_BAGEL", "WATCH_STAR_RIVER", o56.a, o56.i});

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy exerciseLoadState = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.c77
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadViewModel.F();
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy recordState = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.d77
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadViewModel.T();
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy weekEvaluateState = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.e77
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadViewModel.X();
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy summaryState = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.f77
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadViewModel.W();
        }
    });

    public static final boolean B(List tmpList) {
        Intrinsics.checkNotNullParameter(tmpList, "tmpList");
        int size = tmpList.size();
        for (int i = 0; i < size; i++) {
            if (((ExerciseLoad) tmpList.get(i)).getChronicTrainingLoad() != AudioStats.AUDIO_AMPLITUDE_NONE && ((ExerciseLoad) tmpList.get(i)).getAcuteFatigueLoad() / ((ExerciseLoad) tmpList.get(i)).getChronicTrainingLoad() > 1.5d) {
                return true;
            }
        }
        return false;
    }

    public static final Long D(DateTimeFormatter dateTimeFormatter, int i) {
        LocalDateTime localDateTimeAtStartOfDay;
        try {
            localDateTimeAtStartOfDay = LocalDate.parse(String.valueOf(i), dateTimeFormatter).atStartOfDay();
        } catch (Exception e) {
            f2b.o("ExerciseLoadViewModel", String.valueOf(e.getMessage()));
            localDateTimeAtStartOfDay = null;
        }
        if (localDateTimeAtStartOfDay != null) {
            return Long.valueOf(z45.y(localDateTimeAtStartOfDay));
        }
        return null;
    }

    public static final Integer E(DateTimeFormatter dateTimeFormatter, long j) {
        try {
            String str = z45.u(j).format(dateTimeFormatter);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return Integer.valueOf(Integer.parseInt(str));
        } catch (Exception e) {
            f2b.o("ExerciseLoadViewModel", String.valueOf(e.getMessage()));
            return null;
        }
    }

    public static final MutableState F() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
    public static final Unit Q(Ref.ObjectRef objectRef, Pair pair, Object valueObj, double d, String format) {
        Intrinsics.checkNotNullParameter(valueObj, "valueObj");
        Intrinsics.checkNotNullParameter(format, "format");
        Object first = pair.getFirst();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(format, Arrays.copyOf(new Object[]{valueObj}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ?? r1 = String.format("%1$s ｜ %2$s", Arrays.copyOf(new Object[]{first, str}, 2));
        Intrinsics.checkNotNullExpressionValue(r1, "format(...)");
        objectRef.element = r1;
        return Unit.INSTANCE;
    }

    public static final boolean R(ExerciseLoadViewModel exerciseLoadViewModel, String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    if (exerciseLoadViewModel.extensionArr.contains(Integer.valueOf(Integer.parseInt(str)))) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static final MutableState T() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
    }

    public static final ExerciseLoadRepository U() {
        return new ExerciseLoadRepository();
    }

    public static final MutableState W() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new e.UIData(0, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, 511, null), null, 2, null);
    }

    public static final MutableState X() {
        int i = 0;
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new d.UIData(i, i, 3, null), null, 2, null);
    }

    public final void A(long startTime, List<ExerciseLoad> list, List<ExerciseLoad> lastWeekData) {
        int i;
        long jN;
        Long l = this.minStartTime;
        int iCoerceAtLeast = 28;
        if (l != null) {
            LocalDate localDateT = z45.t(System.currentTimeMillis());
            LocalDate localDateK = z45.k(localDateT);
            Intrinsics.checkNotNullExpressionValue(localDateK, "mondayOfWeek(...)");
            if (z45.n(localDateK) == startTime) {
                jN = z45.n(localDateT);
            } else {
                LocalDate localDatePlusDays = z45.t(startTime).plusDays(6L);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                jN = z45.n(localDatePlusDays);
            }
            iCoerceAtLeast = 28 - RangesKt.coerceAtLeast((int) ((jN - l.longValue()) / 86400000), 0);
        }
        if (iCoerceAtLeast > 0) {
            M().setValue(new d.UIData(0, iCoerceAtLeast));
            return;
        }
        ExerciseLoad exerciseLoad = (ExerciseLoad) CollectionsKt.lastOrNull((List) list);
        double acuteFatigueLoad = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (exerciseLoad != null && exerciseLoad.getChronicTrainingLoad() != AudioStats.AUDIO_AMPLITUDE_NONE) {
            acuteFatigueLoad = exerciseLoad.getAcuteFatigueLoad() / exerciseLoad.getChronicTrainingLoad();
        }
        if (acuteFatigueLoad < 0.8d) {
            Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.g77
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ExerciseLoadViewModel.B((List) obj));
                }
            };
            i = (((Boolean) function1.invoke(list)).booleanValue() || ((Boolean) function1.invoke(lastWeekData)).booleanValue()) ? 2 : 1;
        } else {
            i = acuteFatigueLoad < 1.0d ? 3 : acuteFatigueLoad < 1.3d ? 4 : acuteFatigueLoad < 1.5d ? 5 : 6;
        }
        M().setValue(new d.UIData(i, iCoerceAtLeast));
    }

    public final void C(List<ExerciseLoad> list) {
        final DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd", Locale.CHINA);
        Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.h77
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExerciseLoadViewModel.D(dateTimeFormatterOfPattern, ((Integer) obj).intValue());
            }
        };
        Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.i77
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExerciseLoadViewModel.E(dateTimeFormatterOfPattern, ((Long) obj).longValue());
            }
        };
        Long l = this.minStartTime;
        Integer num = (Integer) function12.invoke(Long.valueOf((l != null ? l.longValue() : System.currentTimeMillis()) + 604800000));
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        Long l2 = this.minStartTime;
        Integer num2 = (Integer) function12.invoke(Long.valueOf((l2 != null ? l2.longValue() : System.currentTimeMillis()) + 2419200000L));
        int iIntValue2 = num2 != null ? num2.intValue() : Integer.MAX_VALUE;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        double acuteFatigueLoad = 0.0d;
        double chronicTrainingLoad = 0.0d;
        long jLongValue = 0;
        long jLongValue2 = 0;
        long jLongValue3 = 0;
        double chronicTrainingLoad2 = Double.MAX_VALUE;
        for (ExerciseLoad exerciseLoad : list) {
            if (exerciseLoad.getDate() >= iIntValue) {
                double reasonableRangeLow = exerciseLoad.getReasonableRangeLow();
                double reasonableRangeHigh = exerciseLoad.getReasonableRangeHigh();
                double acuteFatigueLoad2 = exerciseLoad.getAcuteFatigueLoad();
                if (reasonableRangeLow <= acuteFatigueLoad2 && acuteFatigueLoad2 <= reasonableRangeHigh) {
                    i++;
                } else if (exerciseLoad.getAcuteFatigueLoad() > exerciseLoad.getReasonableRangeHigh()) {
                    i2++;
                } else {
                    i3++;
                }
                if (acuteFatigueLoad < exerciseLoad.getAcuteFatigueLoad()) {
                    Long l3 = (Long) function1.invoke(Integer.valueOf(exerciseLoad.getDate()));
                    jLongValue = l3 != null ? l3.longValue() : 0L;
                    acuteFatigueLoad = exerciseLoad.getAcuteFatigueLoad();
                }
                if (exerciseLoad.getDate() >= iIntValue2) {
                    if (chronicTrainingLoad < exerciseLoad.getChronicTrainingLoad()) {
                        Long l4 = (Long) function1.invoke(Integer.valueOf(exerciseLoad.getDate()));
                        jLongValue2 = l4 != null ? l4.longValue() : 0L;
                        chronicTrainingLoad = exerciseLoad.getChronicTrainingLoad();
                    }
                    if (chronicTrainingLoad2 > exerciseLoad.getChronicTrainingLoad()) {
                        Long l5 = (Long) function1.invoke(Integer.valueOf(exerciseLoad.getDate()));
                        jLongValue3 = l5 != null ? l5.longValue() : 0L;
                        chronicTrainingLoad2 = exerciseLoad.getChronicTrainingLoad();
                    }
                }
            }
        }
        MutableState<e.UIData> mutableStateL = L();
        if (chronicTrainingLoad2 == Double.MAX_VALUE) {
            chronicTrainingLoad2 = 0.0d;
        }
        mutableStateL.setValue(new e.UIData(i, i2, i3, acuteFatigueLoad, jLongValue, chronicTrainingLoad, jLongValue2, chronicTrainingLoad2, jLongValue3));
    }

    @NotNull
    public final MutableState<List<ExerciseLoad>> G() {
        return (MutableState) this.exerciseLoadState.getValue();
    }

    @NotNull
    public final MutableLiveData<Long> H() {
        return this.minStartTimeLiveData;
    }

    @NotNull
    public final MutableState<List<a.UIData>> I() {
        return (MutableState) this.recordState.getValue();
    }

    public final ExerciseLoadRepository K() {
        return (ExerciseLoadRepository) this.repository.getValue();
    }

    @NotNull
    public final MutableState<e.UIData> L() {
        return (MutableState) this.summaryState.getValue();
    }

    @NotNull
    public final MutableState<d.UIData> M() {
        return (MutableState) this.weekEvaluateState.getValue();
    }

    @NotNull
    public final Set<LocalDate> N(long startTime, long endTime) {
        f2b.o("ExerciseLoadViewModel", "loadDataForCalendar() page=" + this.page + " time(" + startTime + "->" + endTime + ")");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LocalDate localDateT = z45.t(startTime);
        LocalDate localDateT2 = z45.t(endTime);
        Long l = this.minStartTime;
        LocalDate localDateT3 = l != null ? z45.t(l.longValue()) : null;
        while (!localDateT.isAfter(localDateT2)) {
            if (localDateT3 != null && localDateT3.isAfter(localDateT)) {
                linkedHashSet.add(localDateT);
            }
            localDateT = localDateT.plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDateT, "plusDays(...)");
        }
        return linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.List] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O(long j, long j2, @NotNull Continuation<? super Unit> continuation) throws NumberFormatException {
        ExerciseLoadViewModel$loadExerciseLoads$1 exerciseLoadViewModel$loadExerciseLoads$1;
        ArrayList arrayList;
        Object obj;
        int i;
        String str;
        DefaultConstructorMarker defaultConstructorMarker;
        Object obj2;
        long j3;
        List<ExerciseLoad> list;
        List<ExerciseLoad> list2;
        long j4;
        ArrayList arrayList2;
        long j5;
        List<ExerciseLoad> list3;
        String str2;
        int i2;
        long j6;
        ExerciseLoadViewModel$loadExerciseLoads$1 exerciseLoadViewModel$loadExerciseLoads$12;
        Object obj3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        int i4;
        int size;
        int i5;
        long j7;
        int i6;
        List<ExerciseLoad> list4;
        ExerciseLoadViewModel exerciseLoadViewModel;
        List<ExerciseLoad> list5;
        long j8 = j;
        long j9 = j2;
        if (continuation instanceof ExerciseLoadViewModel$loadExerciseLoads$1) {
            exerciseLoadViewModel$loadExerciseLoads$1 = (ExerciseLoadViewModel$loadExerciseLoads$1) continuation;
            int i7 = exerciseLoadViewModel$loadExerciseLoads$1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                exerciseLoadViewModel$loadExerciseLoads$1.label = i7 - Integer.MIN_VALUE;
            } else {
                exerciseLoadViewModel$loadExerciseLoads$1 = new ExerciseLoadViewModel$loadExerciseLoads$1(this, continuation);
            }
        }
        ExerciseLoadViewModel$loadExerciseLoads$1 exerciseLoadViewModel$loadExerciseLoads$13 = exerciseLoadViewModel$loadExerciseLoads$1;
        Object obj4 = exerciseLoadViewModel$loadExerciseLoads$13.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = exerciseLoadViewModel$loadExerciseLoads$13.label;
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj4);
            f2b.o("ExerciseLoadViewModel", "loadExerciseLoads() page=" + this.page + " time(" + j8 + "->" + j9 + ")");
            long jCoerceAtMost = RangesKt.coerceAtMost(j9, System.currentTimeMillis());
            if (this.page == ExerciseLoadPage.WEEK) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i9 = (j8 > jCurrentTimeMillis || jCurrentTimeMillis > jCoerceAtMost) ? 0 : 1;
                arrayList = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (i9 != 0) {
                    LocalDate localDateT = z45.t(j8);
                    Locale locale = Locale.CHINA;
                    str2 = "ExerciseLoadViewModel";
                    String str3 = localDateT.format(DateTimeFormatter.ofPattern("yyyyMMdd", locale));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    int i10 = Integer.parseInt(str3);
                    long j10 = 7;
                    int i11 = i9;
                    LocalDate localDatePlusDays = LocalDate.now().plusDays(1 - j10);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                    long jN = z45.n(localDatePlusDays);
                    String str4 = z45.t(jN).format(DateTimeFormatter.ofPattern("yyyyMMdd", locale));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    i2 = Integer.parseInt(str4);
                    exerciseLoadViewModel$loadExerciseLoads$13.L$0 = arrayList;
                    exerciseLoadViewModel$loadExerciseLoads$13.L$1 = arrayList5;
                    exerciseLoadViewModel$loadExerciseLoads$13.L$2 = arrayList6;
                    exerciseLoadViewModel$loadExerciseLoads$13.J$0 = j8;
                    exerciseLoadViewModel$loadExerciseLoads$13.J$1 = j9;
                    exerciseLoadViewModel$loadExerciseLoads$13.J$2 = jCoerceAtMost;
                    exerciseLoadViewModel$loadExerciseLoads$13.I$0 = i11;
                    exerciseLoadViewModel$loadExerciseLoads$13.I$1 = i10;
                    exerciseLoadViewModel$loadExerciseLoads$13.I$2 = 7;
                    exerciseLoadViewModel$loadExerciseLoads$13.J$3 = 86400000L;
                    exerciseLoadViewModel$loadExerciseLoads$13.J$4 = jN;
                    exerciseLoadViewModel$loadExerciseLoads$13.I$3 = i2;
                    exerciseLoadViewModel$loadExerciseLoads$13.label = 1;
                    Object objC = ExerciseLoadRepository.c(K(), jN - (j10 * 86400000), jCoerceAtMost, 0, exerciseLoadViewModel$loadExerciseLoads$13, 4, null);
                    j6 = jCoerceAtMost;
                    exerciseLoadViewModel$loadExerciseLoads$12 = exerciseLoadViewModel$loadExerciseLoads$13;
                    obj = coroutine_suspended;
                    if (objC != obj) {
                        obj3 = objC;
                        arrayList3 = arrayList6;
                        arrayList4 = arrayList5;
                        i3 = i11;
                        i4 = i10;
                        List list6 = (List) obj3;
                        size = list6.size();
                        long j11 = j8;
                        while (i5 < size) {
                        }
                        j7 = j11;
                        i6 = i3;
                        list3 = arrayList3;
                        list = arrayList;
                        defaultConstructorMarker = null;
                        list4 = arrayList4;
                        exerciseLoadViewModel$loadExerciseLoads$13 = exerciseLoadViewModel$loadExerciseLoads$12;
                        str = str2;
                    }
                } else {
                    int i12 = i9;
                    obj = coroutine_suspended;
                    ExerciseLoadRepository exerciseLoadRepositoryK = K();
                    exerciseLoadViewModel$loadExerciseLoads$13.L$0 = arrayList;
                    exerciseLoadViewModel$loadExerciseLoads$13.L$1 = arrayList5;
                    exerciseLoadViewModel$loadExerciseLoads$13.L$2 = arrayList6;
                    exerciseLoadViewModel$loadExerciseLoads$13.L$3 = arrayList6;
                    exerciseLoadViewModel$loadExerciseLoads$13.J$0 = j8;
                    exerciseLoadViewModel$loadExerciseLoads$13.J$1 = j9;
                    exerciseLoadViewModel$loadExerciseLoads$13.J$2 = jCoerceAtMost;
                    exerciseLoadViewModel$loadExerciseLoads$13.I$0 = i12;
                    exerciseLoadViewModel$loadExerciseLoads$13.label = 2;
                    i = i12;
                    exerciseLoadViewModel$loadExerciseLoads$13 = exerciseLoadViewModel$loadExerciseLoads$13;
                    str = "ExerciseLoadViewModel";
                    defaultConstructorMarker = null;
                    Object objC2 = ExerciseLoadRepository.c(exerciseLoadRepositoryK, j8, jCoerceAtMost, 0, exerciseLoadViewModel$loadExerciseLoads$13, 4, null);
                    if (objC2 != obj) {
                        obj2 = objC2;
                        j3 = j9;
                        list = arrayList;
                        list2 = arrayList5;
                        j4 = j;
                        arrayList2 = arrayList6;
                        j5 = jCoerceAtMost;
                        list3 = arrayList2;
                        Boxing.boxBoolean(arrayList2.addAll((Collection) obj2));
                        j7 = j4;
                        list4 = list2;
                        j6 = j5;
                        j9 = j3;
                        i6 = i;
                    }
                }
                return obj;
            }
            exerciseLoadViewModel.G().setValue(CollectionsKt.toMutableList((Collection) list3));
            if (exerciseLoadViewModel.page != ExerciseLoadPage.WEEK) {
            }
            return Unit.INSTANCE;
        }
        if (i8 == 1) {
            int i13 = exerciseLoadViewModel$loadExerciseLoads$13.I$3;
            int i14 = exerciseLoadViewModel$loadExerciseLoads$13.I$1;
            int i15 = exerciseLoadViewModel$loadExerciseLoads$13.I$0;
            long j12 = exerciseLoadViewModel$loadExerciseLoads$13.J$2;
            long j13 = exerciseLoadViewModel$loadExerciseLoads$13.J$1;
            long j14 = exerciseLoadViewModel$loadExerciseLoads$13.J$0;
            ?? r11 = (List) exerciseLoadViewModel$loadExerciseLoads$13.L$2;
            ?? r6 = (List) exerciseLoadViewModel$loadExerciseLoads$13.L$1;
            obj3 = obj4;
            ?? r1 = (List) exerciseLoadViewModel$loadExerciseLoads$13.L$0;
            ResultKt.throwOnFailure(obj3);
            str2 = "ExerciseLoadViewModel";
            arrayList3 = r11;
            arrayList = r1;
            j9 = j13;
            j6 = j12;
            i2 = i13;
            i4 = i14;
            j8 = j14;
            obj = coroutine_suspended;
            exerciseLoadViewModel$loadExerciseLoads$12 = exerciseLoadViewModel$loadExerciseLoads$13;
            arrayList4 = r6;
            i3 = i15;
            List list62 = (List) obj3;
            size = list62.size();
            long j112 = j8;
            for (i5 = 0; i5 < size; i5++) {
                if (((ExerciseLoad) list62.get(i5)).getDate() >= i4) {
                    arrayList3.add(list62.get(i5));
                }
                if (((ExerciseLoad) list62.get(i5)).getDate() >= i2) {
                    arrayList4.add(list62.get(i5));
                } else {
                    arrayList.add(list62.get(i5));
                }
            }
            j7 = j112;
            i6 = i3;
            list3 = arrayList3;
            list = arrayList;
            defaultConstructorMarker = null;
            list4 = arrayList4;
            exerciseLoadViewModel$loadExerciseLoads$13 = exerciseLoadViewModel$loadExerciseLoads$12;
            str = str2;
        } else {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i6 = exerciseLoadViewModel$loadExerciseLoads$13.I$0;
                j7 = exerciseLoadViewModel$loadExerciseLoads$13.J$0;
                list3 = (List) exerciseLoadViewModel$loadExerciseLoads$13.L$2;
                list4 = (List) exerciseLoadViewModel$loadExerciseLoads$13.L$1;
                list5 = (List) exerciseLoadViewModel$loadExerciseLoads$13.L$0;
                ResultKt.throwOnFailure(obj4);
                exerciseLoadViewModel = this;
                defaultConstructorMarker = null;
                list = list5;
                exerciseLoadViewModel.G().setValue(CollectionsKt.toMutableList((Collection) list3));
                if (exerciseLoadViewModel.page != ExerciseLoadPage.WEEK) {
                    exerciseLoadViewModel.C(list3);
                } else if (i6 != 0) {
                    exerciseLoadViewModel.A(j7, list4, list);
                } else {
                    exerciseLoadViewModel.M().setValue(new d.UIData(-1, 0, 2, defaultConstructorMarker));
                }
                return Unit.INSTANCE;
            }
            int i16 = exerciseLoadViewModel$loadExerciseLoads$13.I$0;
            long j15 = exerciseLoadViewModel$loadExerciseLoads$13.J$2;
            long j16 = exerciseLoadViewModel$loadExerciseLoads$13.J$1;
            j4 = exerciseLoadViewModel$loadExerciseLoads$13.J$0;
            ?? r3 = (List) exerciseLoadViewModel$loadExerciseLoads$13.L$3;
            list3 = (List) exerciseLoadViewModel$loadExerciseLoads$13.L$2;
            list2 = (List) exerciseLoadViewModel$loadExerciseLoads$13.L$1;
            list = (List) exerciseLoadViewModel$loadExerciseLoads$13.L$0;
            ResultKt.throwOnFailure(obj4);
            i = i16;
            str = "ExerciseLoadViewModel";
            j5 = j15;
            defaultConstructorMarker = null;
            obj2 = obj4;
            j3 = j16;
            obj = coroutine_suspended;
            arrayList2 = r3;
            Boxing.boxBoolean(arrayList2.addAll((Collection) obj2));
            j7 = j4;
            list4 = list2;
            j6 = j5;
            j9 = j3;
            i6 = i;
        }
        f2b.c(str, "loadExerciseLoads dataInD7D1List:\n" + list4 + " dataInD14D8List：\n" + list + " thisPageData:\n" + list3);
        exerciseLoadViewModel = this;
        if (exerciseLoadViewModel.minStartTime == null) {
            exerciseLoadViewModel$loadExerciseLoads$13.L$0 = list;
            exerciseLoadViewModel$loadExerciseLoads$13.L$1 = list4;
            exerciseLoadViewModel$loadExerciseLoads$13.L$2 = list3;
            exerciseLoadViewModel$loadExerciseLoads$13.L$3 = defaultConstructorMarker;
            exerciseLoadViewModel$loadExerciseLoads$13.J$0 = j7;
            exerciseLoadViewModel$loadExerciseLoads$13.J$1 = j9;
            exerciseLoadViewModel$loadExerciseLoads$13.J$2 = j6;
            exerciseLoadViewModel$loadExerciseLoads$13.I$0 = i6;
            exerciseLoadViewModel$loadExerciseLoads$13.label = 3;
            if (exerciseLoadViewModel.S(exerciseLoadViewModel$loadExerciseLoads$13) != obj) {
                list5 = list;
                list = list5;
            }
            return obj;
        }
        exerciseLoadViewModel.G().setValue(CollectionsKt.toMutableList((Collection) list3));
        if (exerciseLoadViewModel.page != ExerciseLoadPage.WEEK) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0390  */
    /* JADX WARN: Type inference failed for: r13v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v58, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x02ec -> B:75:0x02fb). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object P(long j, long j2, @NotNull Continuation<? super Unit> continuation) throws Resources.NotFoundException {
        ExerciseLoadViewModel$loadSportRecords$1 exerciseLoadViewModel$loadSportRecords$1;
        StringBuilder sb;
        long j3;
        Function1 function1;
        Object obj;
        MutableState<List<a.UIData>> mutableState;
        long j4;
        ArrayList arrayList;
        Context contextA;
        List<a.UIData> arrayList2;
        long j5;
        Iterator it;
        ExerciseLoadViewModel$loadSportRecords$1 exerciseLoadViewModel$loadSportRecords$12;
        long j6;
        int i;
        int i2;
        MutableState<List<a.UIData>> mutableState2;
        Object obj2;
        MutableState<List<a.UIData>> mutableState3;
        Integer numIsThirdpartySports;
        Integer numIsThirdpartySports2;
        Integer numIsThirdpartySports3;
        Object obj3;
        int iDoubleValue;
        List<a.UIData> list;
        int i3;
        int i4;
        Integer algoResult;
        if (continuation instanceof ExerciseLoadViewModel$loadSportRecords$1) {
            exerciseLoadViewModel$loadSportRecords$1 = (ExerciseLoadViewModel$loadSportRecords$1) continuation;
            int i5 = exerciseLoadViewModel$loadSportRecords$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                exerciseLoadViewModel$loadSportRecords$1.label = i5 - Integer.MIN_VALUE;
            } else {
                exerciseLoadViewModel$loadSportRecords$1 = new ExerciseLoadViewModel$loadSportRecords$1(this, continuation);
            }
        }
        ExerciseLoadViewModel$loadSportRecords$1 exerciseLoadViewModel$loadSportRecords$13 = exerciseLoadViewModel$loadSportRecords$1;
        Object obj4 = exerciseLoadViewModel$loadSportRecords$13.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = exerciseLoadViewModel$loadSportRecords$13.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj4);
            sb = new StringBuilder("loadSportRecords in " + z45.t(j) + "\n");
            Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.z67
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return Boolean.valueOf(ExerciseLoadViewModel.R(this.i, (String) obj5));
                }
            };
            MutableState<List<a.UIData>> mutableStateI = I();
            ExerciseLoadRepository exerciseLoadRepositoryK = K();
            exerciseLoadViewModel$loadSportRecords$13.L$0 = sb;
            exerciseLoadViewModel$loadSportRecords$13.L$1 = function12;
            exerciseLoadViewModel$loadSportRecords$13.L$2 = mutableStateI;
            exerciseLoadViewModel$loadSportRecords$13.J$0 = j;
            exerciseLoadViewModel$loadSportRecords$13.J$1 = j2;
            exerciseLoadViewModel$loadSportRecords$13.label = 1;
            Object objD = exerciseLoadRepositoryK.d(j, j2, exerciseLoadViewModel$loadSportRecords$13);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
            j3 = j;
            function1 = function12;
            obj = objD;
            mutableState = mutableStateI;
            j4 = j2;
        } else if (i6 == 1) {
            obj = obj4;
            j4 = exerciseLoadViewModel$loadSportRecords$13.J$1;
            j3 = exerciseLoadViewModel$loadSportRecords$13.J$0;
            mutableState = (MutableState) exerciseLoadViewModel$loadSportRecords$13.L$2;
            function1 = (Function1) exerciseLoadViewModel$loadSportRecords$13.L$1;
            sb = (StringBuilder) exerciseLoadViewModel$loadSportRecords$13.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i7 = exerciseLoadViewModel$loadSportRecords$13.I$1;
            int i8 = exerciseLoadViewModel$loadSportRecords$13.I$0;
            long j7 = exerciseLoadViewModel$loadSportRecords$13.J$1;
            long j8 = exerciseLoadViewModel$loadSportRecords$13.J$0;
            MutableState<List<a.UIData>> mutableState4 = (MutableState) exerciseLoadViewModel$loadSportRecords$13.L$12;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) exerciseLoadViewModel$loadSportRecords$13.L$10;
            Ref.IntRef intRef = (Ref.IntRef) exerciseLoadViewModel$loadSportRecords$13.L$9;
            TrackMetadataStat trackMetadataStat = (TrackMetadataStat) exerciseLoadViewModel$loadSportRecords$13.L$8;
            Iterator it2 = (Iterator) exerciseLoadViewModel$loadSportRecords$13.L$6;
            Object obj5 = (Iterable) exerciseLoadViewModel$loadSportRecords$13.L$5;
            List<a.UIData> list2 = (List) exerciseLoadViewModel$loadSportRecords$13.L$4;
            Context context = (Context) exerciseLoadViewModel$loadSportRecords$13.L$3;
            ?? r1 = (List) exerciseLoadViewModel$loadSportRecords$13.L$2;
            Function1 function13 = (Function1) exerciseLoadViewModel$loadSportRecords$13.L$1;
            StringBuilder sb2 = (StringBuilder) exerciseLoadViewModel$loadSportRecords$13.L$0;
            ResultKt.throwOnFailure(obj4);
            Ref.IntRef intRef2 = intRef;
            Object objA = obj4;
            Iterator it3 = it2;
            Object obj6 = coroutine_suspended;
            int i9 = i7;
            ExerciseLoadViewModel$loadSportRecords$1 exerciseLoadViewModel$loadSportRecords$14 = exerciseLoadViewModel$loadSportRecords$13;
            TrackMetadataStat trackMetadataStat2 = trackMetadataStat;
            List<a.UIData> list3 = list2;
            contextA = context;
            StringBuilder sb3 = sb2;
            mutableState2 = mutableState4;
            int i10 = i8;
            long j9 = j7;
            j6 = j8;
            Object obj7 = obj5;
            ArrayList arrayList3 = r1;
            List list4 = (List) objA;
            ExerciseIntensity exerciseIntensity = list4 == null ? (ExerciseIntensity) CollectionsKt.firstOrNull(list4) : null;
            if (exerciseIntensity == null) {
                Double value = exerciseIntensity.getValue();
                if (value != null) {
                    obj3 = obj6;
                    obj2 = obj7;
                    iDoubleValue = (int) (value.doubleValue() / 100);
                } else {
                    obj3 = obj6;
                    obj2 = obj7;
                    iDoubleValue = -1;
                }
                if (iDoubleValue != 0 || ((algoResult = exerciseIntensity.getAlgoResult()) != null && algoResult.intValue() == 1)) {
                    Double value2 = exerciseIntensity.getValue();
                    if (value2 != null) {
                        double dDoubleValue = value2.doubleValue();
                        list = list3;
                        i3 = (int) (dDoubleValue / 100);
                    }
                }
                list = list3;
                i4 = -1;
                list.add(new a.UIData(trackMetadataStat2.getClientDataId(), trackMetadataStat2.getStartTimestamp(), trackMetadataStat2.getEndTimestamp(), trackMetadataStat2.getSportMode(), trackMetadataStat2.getDeviceUniqueId(), (String) objectRef.element, intRef2.element, i4));
                arrayList2 = list;
                i2 = i10;
                sb = sb3;
                arrayList = arrayList3;
                j5 = j9;
                it = it3;
                function1 = function13;
                exerciseLoadViewModel$loadSportRecords$12 = exerciseLoadViewModel$loadSportRecords$14;
                coroutine_suspended = obj3;
                i = i9;
                if (!it.hasNext()) {
                    mutableState2.setValue(arrayList2);
                    return Unit.INSTANCE;
                }
                Object next = it.next();
                TrackMetadataStat trackMetadataStat3 = (TrackMetadataStat) next;
                StringBuilder sb4 = sb;
                Ref.IntRef intRef3 = new Ref.IntRef();
                ArrayList arrayList4 = arrayList;
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                Object obj8 = coroutine_suspended;
                DataHelper dataHelper = DataHelper.a;
                Intrinsics.checkNotNull(contextA);
                int i11 = i2;
                final Pair<String, Integer> pairG = dataHelper.g(contextA, trackMetadataStat3);
                long j10 = j5;
                objectRef2.element = pairG.getFirst();
                intRef3.element = pairG.getSecond().intValue();
                dataHelper.j(contextA, false, trackMetadataStat3, new Function3() { // from class: com.oplus.aiunit.vision.a77
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj9, Object obj10, Object obj11) {
                        return ExerciseLoadViewModel.Q(objectRef2, pairG, obj9, ((Double) obj10).doubleValue(), (String) obj11);
                    }
                });
                RunExtra runExtra = (RunExtra) GsonUtil.a(trackMetadataStat3.getRunExtra(), RunExtra.class);
                int i12 = ((runExtra != null && (numIsThirdpartySports3 = runExtra.isThirdpartySports()) != null && numIsThirdpartySports3.intValue() == 1) || ((Boolean) function1.invoke(trackMetadataStat3.getExtension())).booleanValue()) ? 1 : 0;
                ExerciseLoadRepository exerciseLoadRepositoryK2 = K();
                long startTimestamp = trackMetadataStat3.getStartTimestamp();
                long endTimestamp = trackMetadataStat3.getEndTimestamp();
                String deviceUniqueId = i12 != 0 ? "third:party:record:intensity" : trackMetadataStat3.getDeviceUniqueId();
                exerciseLoadViewModel$loadSportRecords$12.L$0 = SpillingKt.nullOutSpilledVariable(sb4);
                exerciseLoadViewModel$loadSportRecords$12.L$1 = function1;
                exerciseLoadViewModel$loadSportRecords$12.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                exerciseLoadViewModel$loadSportRecords$12.L$3 = contextA;
                exerciseLoadViewModel$loadSportRecords$12.L$4 = arrayList2;
                exerciseLoadViewModel$loadSportRecords$12.L$5 = SpillingKt.nullOutSpilledVariable(obj2);
                exerciseLoadViewModel$loadSportRecords$12.L$6 = it;
                exerciseLoadViewModel$loadSportRecords$12.L$7 = SpillingKt.nullOutSpilledVariable(next);
                exerciseLoadViewModel$loadSportRecords$12.L$8 = trackMetadataStat3;
                exerciseLoadViewModel$loadSportRecords$12.L$9 = intRef3;
                exerciseLoadViewModel$loadSportRecords$12.L$10 = objectRef2;
                exerciseLoadViewModel$loadSportRecords$12.L$11 = SpillingKt.nullOutSpilledVariable(runExtra);
                exerciseLoadViewModel$loadSportRecords$12.L$12 = mutableState2;
                exerciseLoadViewModel$loadSportRecords$12.J$0 = j6;
                exerciseLoadViewModel$loadSportRecords$12.J$1 = j10;
                exerciseLoadViewModel$loadSportRecords$12.I$0 = i11;
                trackMetadataStat2 = trackMetadataStat3;
                int i13 = i;
                exerciseLoadViewModel$loadSportRecords$12.I$1 = i13;
                i9 = i13;
                exerciseLoadViewModel$loadSportRecords$12.I$2 = 0;
                exerciseLoadViewModel$loadSportRecords$12.I$3 = i12;
                exerciseLoadViewModel$loadSportRecords$12.label = 2;
                exerciseLoadViewModel$loadSportRecords$14 = exerciseLoadViewModel$loadSportRecords$12;
                objA = exerciseLoadRepositoryK2.a(startTimestamp, endTimestamp, deviceUniqueId, exerciseLoadViewModel$loadSportRecords$14);
                obj6 = obj8;
                if (objA == obj6) {
                    return obj6;
                }
                function13 = function1;
                it3 = it;
                i10 = i11;
                j9 = j10;
                list3 = arrayList2;
                intRef2 = intRef3;
                objectRef = objectRef2;
                sb3 = sb4;
                arrayList3 = arrayList4;
                obj7 = obj2;
                List list42 = (List) objA;
                if (list42 == null) {
                }
                if (exerciseIntensity == null) {
                    i3 = -2;
                    obj3 = obj6;
                    obj2 = obj7;
                    list = list3;
                }
            }
            i4 = i3;
            list.add(new a.UIData(trackMetadataStat2.getClientDataId(), trackMetadataStat2.getStartTimestamp(), trackMetadataStat2.getEndTimestamp(), trackMetadataStat2.getSportMode(), trackMetadataStat2.getDeviceUniqueId(), (String) objectRef.element, intRef2.element, i4));
            arrayList2 = list;
            i2 = i10;
            sb = sb3;
            arrayList = arrayList3;
            j5 = j9;
            it = it3;
            function1 = function13;
            exerciseLoadViewModel$loadSportRecords$12 = exerciseLoadViewModel$loadSportRecords$14;
            coroutine_suspended = obj3;
            i = i9;
            if (!it.hasNext()) {
            }
        }
        List list5 = (List) obj;
        arrayList = new ArrayList();
        for (Object obj9 : list5) {
            TrackMetadataStat trackMetadataStat4 = (TrackMetadataStat) obj9;
            RunExtra runExtra2 = (RunExtra) GsonUtil.a(trackMetadataStat4.getRunExtra(), RunExtra.class);
            if (runExtra2 != null) {
                mutableState3 = mutableState;
                numIsThirdpartySports = runExtra2.isThirdpartySports();
            } else {
                mutableState3 = mutableState;
                numIsThirdpartySports = null;
            }
            long j11 = j4;
            long j12 = j3;
            sb.append(numIsThirdpartySports + "/" + trackMetadataStat4.getExtension() + "/" + trackMetadataStat4.getDeviceCategory());
            if (((runExtra2 == null || (numIsThirdpartySports2 = runExtra2.isThirdpartySports()) == null || numIsThirdpartySports2.intValue() != 1) && !((Boolean) function1.invoke(trackMetadataStat4.getExtension())).booleanValue()) ? dyj.a(trackMetadataStat4.getDeviceUniqueId()).Z0() : !this.unsupportedDevices.contains(trackMetadataStat4.getDeviceCategory())) {
                arrayList.add(obj9);
            }
            mutableState = mutableState3;
            j4 = j11;
            j3 = j12;
        }
        MutableState<List<a.UIData>> mutableState5 = mutableState;
        long j13 = j4;
        f2b.o("ExerciseLoadViewModel", "srcList(" + list5.size() + ") desc(" + arrayList.size() + ")");
        f2b.c("ExerciseLoadViewModel", sb.toString());
        contextA = jf8.a();
        arrayList2 = new ArrayList();
        j5 = j13;
        it = arrayList.iterator();
        exerciseLoadViewModel$loadSportRecords$12 = exerciseLoadViewModel$loadSportRecords$13;
        j6 = j3;
        i = 0;
        i2 = 0;
        mutableState2 = mutableState5;
        obj2 = arrayList;
        if (!it.hasNext()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object S(Continuation<? super Unit> continuation) {
        ExerciseLoadViewModel$queryFirstExerciseLoad$1 exerciseLoadViewModel$queryFirstExerciseLoad$1;
        Long lBoxLong;
        LocalDateTime localDateTimeAtStartOfDay;
        if (continuation instanceof ExerciseLoadViewModel$queryFirstExerciseLoad$1) {
            exerciseLoadViewModel$queryFirstExerciseLoad$1 = (ExerciseLoadViewModel$queryFirstExerciseLoad$1) continuation;
            int i = exerciseLoadViewModel$queryFirstExerciseLoad$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                exerciseLoadViewModel$queryFirstExerciseLoad$1.label = i - Integer.MIN_VALUE;
            } else {
                exerciseLoadViewModel$queryFirstExerciseLoad$1 = new ExerciseLoadViewModel$queryFirstExerciseLoad$1(this, continuation);
            }
        }
        ExerciseLoadViewModel$queryFirstExerciseLoad$1 exerciseLoadViewModel$queryFirstExerciseLoad$12 = exerciseLoadViewModel$queryFirstExerciseLoad$1;
        Object objB = exerciseLoadViewModel$queryFirstExerciseLoad$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = exerciseLoadViewModel$queryFirstExerciseLoad$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            f2b.o("ExerciseLoadViewModel", "queryFirstExerciseLoad");
            ExerciseLoadRepository exerciseLoadRepositoryK = K();
            long jCurrentTimeMillis = System.currentTimeMillis();
            exerciseLoadViewModel$queryFirstExerciseLoad$12.label = 1;
            objB = exerciseLoadRepositoryK.b(0L, jCurrentTimeMillis, 1, exerciseLoadViewModel$queryFirstExerciseLoad$12);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        ExerciseLoad exerciseLoad = (ExerciseLoad) CollectionsKt.getOrNull((List) objB, 0);
        if (exerciseLoad != null) {
            try {
                localDateTimeAtStartOfDay = LocalDate.parse(String.valueOf(exerciseLoad.getDate()), DateTimeFormatter.ofPattern("yyyyMMdd", Locale.CHINA)).atStartOfDay();
            } catch (Exception unused) {
                localDateTimeAtStartOfDay = null;
            }
            lBoxLong = localDateTimeAtStartOfDay != null ? Boxing.boxLong(z45.y(localDateTimeAtStartOfDay)) : null;
        }
        this.minStartTime = lBoxLong;
        this.minStartTimeLiveData.postValue(lBoxLong);
        Integer numBoxInt = exerciseLoad != null ? Boxing.boxInt(exerciseLoad.getDate()) : null;
        f2b.o("ExerciseLoadViewModel", "queryFirstExerciseLoad firstData:" + numBoxInt + " " + this.minStartTime);
        return Unit.INSTANCE;
    }

    public final void V(@NotNull ExerciseLoadPage exerciseLoadPage) {
        Intrinsics.checkNotNullParameter(exerciseLoadPage, "<set-?>");
        this.page = exerciseLoadPage;
    }
}
