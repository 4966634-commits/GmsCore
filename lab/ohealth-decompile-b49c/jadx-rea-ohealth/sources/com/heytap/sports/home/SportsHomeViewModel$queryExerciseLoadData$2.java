package com.heytap.sports.home;

import androidx.camera.video.AudioStats;
import com.heytap.databaseengine.model.exerciseload.ExerciseLoad;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.sports.home.compose.SportsHomeExerciseLoad;
import com.oplus.aiunit.vision.dyj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.p1l;
import com.oplus.aiunit.vision.z45;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$queryExerciseLoadData$2", f = "SportsHomeViewModel.kt", i = {2, 2, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {509, 510, 524, 532, 552, 559, 603}, m = "invokeSuspend", n = {"boundDeviceList", "hasSupportedDevice", "boundDeviceList", "hasSupportedDevice", "boundDeviceList", "intDateFormat", "date2Days", "leftDays", "firstDays", "hasSupportedDevice", "dayMillis", "nearestDays", "startTimeIn7Days", "firstIn7Days", "maxLeftDays", "endTime", "boundDeviceList", "intDateFormat", "date2Days", "leftDays", "firstDays", "hasSupportedDevice", "dayMillis", "nearestDays", "startTimeIn7Days", "firstIn7Days", "maxLeftDays", "endTime", "boundDeviceList", "intDateFormat", "date2Days", "leftDays", "firstDays", "data14DaysList", "dataIn7Days", "lastDateTime", "newState", "hasSupportedDevice", "dayMillis", "nearestDays", "startTimeIn7Days", "firstIn7Days", "maxLeftDays", "endTime", "firstDayIn7Days", "acwr", "state"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "I$1", "J$1", "I$2", "I$3", "J$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "I$1", "J$1", "I$2", "I$3", "J$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "J$0", "I$1", "J$1", "I$2", "I$3", "J$2", "I$4", "D$0", "I$5"})
@SourceDebugExtension({"SMAP\nSportsHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$queryExerciseLoadData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,716:1\n774#2:717\n865#2,2:718\n1761#2,3:720\n1617#2,9:723\n1869#2:732\n1870#2:734\n1626#2:735\n1#3:733\n*S KotlinDebug\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$queryExerciseLoadData$2\n*L\n564#1:717\n564#1:718,2\n578#1:720,3\n593#1:723,9\n593#1:732\n593#1:734\n593#1:735\n593#1:733\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsHomeViewModel$queryExerciseLoadData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    double D$0;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ SportsHomeViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$queryExerciseLoadData$2$1", f = "SportsHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.home.SportsHomeViewModel$queryExerciseLoadData$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SportsHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SportsHomeViewModel sportsHomeViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sportsHomeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.F().setValue(new SportsHomeExerciseLoad(0, null, null, 7, null));
            this.this$0.y0().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$queryExerciseLoadData$2$2", f = "SportsHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.home.SportsHomeViewModel$queryExerciseLoadData$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SportsHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SportsHomeViewModel sportsHomeViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = sportsHomeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.F().setValue(new SportsHomeExerciseLoad(-1, null, null, 6, null));
            this.this$0.y0().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$queryExerciseLoadData$2$4", f = "SportsHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.home.SportsHomeViewModel$queryExerciseLoadData$2$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SportsHomeExerciseLoad $newState;
        int label;
        final /* synthetic */ SportsHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(SportsHomeViewModel sportsHomeViewModel, SportsHomeExerciseLoad sportsHomeExerciseLoad, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = sportsHomeViewModel;
            this.$newState = sportsHomeExerciseLoad;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.this$0, this.$newState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.F().setValue(this.$newState);
            this.this$0.y0().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeViewModel$queryExerciseLoadData$2(SportsHomeViewModel sportsHomeViewModel, Continuation<? super SportsHomeViewModel$queryExerciseLoadData$2> continuation) {
        super(2, continuation);
        this.this$0 = sportsHomeViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invokeSuspend$lambda$0(SimpleDateFormat simpleDateFormat, long j, int i) throws ParseException {
        Date date = simpleDateFormat.parse(String.valueOf(i));
        return (int) ((date != null ? date.getTime() : 0L) / j);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsHomeViewModel$queryExerciseLoadData$2(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x016b, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r1, r42) == r9) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0193, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r1, r42) == r9) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ff A[PHI: r0
  0x00ff: PHI (r0v6 java.lang.Object) = (r0v5 java.lang.Object), (r0v26 java.lang.Object) binds: [B:17:0x00fc, B:11:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03a2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        Object objQ0;
        int i;
        int i2;
        long j;
        Object objK;
        int i3;
        long j2;
        List<UserDeviceInfo> list;
        Ref.IntRef intRef;
        int i4;
        SimpleDateFormat simpleDateFormat;
        Function1 function1;
        Ref.IntRef intRef2;
        int i5;
        int i6;
        Object obj2;
        long j3;
        ExerciseLoad exerciseLoad;
        long j4;
        int i7;
        long j5;
        Object objL;
        Object obj3;
        List<UserDeviceInfo> list2;
        Object obj4;
        SimpleDateFormat simpleDateFormat2;
        long j6;
        int i8;
        Ref.IntRef intRef3;
        int i9;
        Function1 function12;
        long j7;
        long j8;
        double d;
        double acuteFatigueLoad;
        int i10;
        MainCoroutineDispatcher main;
        AnonymousClass4 anonymousClass4;
        Object obj5;
        SimpleDateFormat simpleDateFormat3;
        Ref.IntRef intRef4;
        Pair pair;
        Date date;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) != coroutine_suspended) {
                    SportsHomeViewModel sportsHomeViewModel = this.this$0;
                    this.label = 2;
                    objQ0 = sportsHomeViewModel.Q0(this);
                    if (objQ0 != coroutine_suspended) {
                        if (!((Boolean) objQ0).booleanValue()) {
                            return Unit.INSTANCE;
                        }
                        List<UserDeviceInfo> boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
                        int size = boundDeviceInfos.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= size) {
                                i = 0;
                            } else if (boundDeviceInfos.get(i11).isSecondary() || !dyj.a(boundDeviceInfos.get(i11).getMac()).Z0()) {
                                i11++;
                            } else {
                                i = 1;
                            }
                        }
                        i2 = 1;
                        if (i == 0) {
                            f2b.o("SportsHomeViewModel", "queryExerciseLoadData() interrupt(no supported device)");
                            MainCoroutineDispatcher main2 = Dispatchers.getMain();
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(boundDeviceInfos);
                            this.I$0 = i;
                            this.label = 3;
                            break;
                        } else if (!p1l.a()) {
                            MainCoroutineDispatcher main3 = Dispatchers.getMain();
                            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(boundDeviceInfos);
                            this.I$0 = i;
                            this.label = 4;
                            break;
                        } else {
                            final SimpleDateFormat simpleDateFormat4 = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
                            final long j9 = 86400000;
                            Function1 function13 = new Function1() { // from class: com.heytap.sports.home.a
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return Integer.valueOf(SportsHomeViewModel$queryExerciseLoadData$2.invokeSuspend$lambda$0(simpleDateFormat4, j9, ((Integer) obj6).intValue()));
                                }
                            };
                            LocalDate localDatePlusDays = LocalDate.now().plusDays(1 - 7);
                            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                            long jN = z45.n(localDatePlusDays);
                            int i12 = (int) (jN / 86400000);
                            Ref.IntRef intRef5 = new Ref.IntRef();
                            intRef5.element = 28;
                            LocalDate localDatePlusDays2 = LocalDate.now().plusDays(1L);
                            Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
                            long jN2 = z45.n(localDatePlusDays2) - 1;
                            Ref.IntRef intRef6 = new Ref.IntRef();
                            LocalDate localDateNow = LocalDate.now();
                            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                            intRef6.element = (int) (z45.n(localDateNow) / 86400000);
                            SportsHomeRepository sportsHomeRepository = this.this$0.repository;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(boundDeviceInfos);
                            this.L$1 = simpleDateFormat4;
                            this.L$2 = function13;
                            this.L$3 = intRef5;
                            this.L$4 = intRef6;
                            this.I$0 = i;
                            this.J$0 = 86400000L;
                            this.I$1 = 7;
                            this.J$1 = jN;
                            this.I$2 = i12;
                            this.I$3 = 28;
                            this.J$2 = jN2;
                            this.label = 5;
                            j = jN2;
                            objK = sportsHomeRepository.k(0L, j, 1, this);
                            if (objK != coroutine_suspended) {
                                i3 = i12;
                                j2 = 86400000;
                                list = boundDeviceInfos;
                                intRef = intRef6;
                                i4 = i;
                                simpleDateFormat = simpleDateFormat4;
                                function1 = function13;
                                intRef2 = intRef5;
                                i5 = 28;
                                i6 = 7;
                                obj2 = coroutine_suspended;
                                j3 = jN;
                                exerciseLoad = (ExerciseLoad) CollectionsKt.firstOrNull((List) objK);
                                if (exerciseLoad == null) {
                                    int date2 = exerciseLoad.getDate();
                                    intRef.element = ((Number) function1.invoke(Boxing.boxInt(date2))).intValue();
                                    int iIntValue = ((Number) function1.invoke(Boxing.boxInt(date2))).intValue() + i5;
                                    intRef2.element = iIntValue;
                                    LocalDate localDateNow2 = LocalDate.now();
                                    Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
                                    j4 = j;
                                    intRef2.element = iIntValue - ((int) (z45.n(localDateNow2) / j2));
                                    Unit unit = Unit.INSTANCE;
                                } else {
                                    j4 = j;
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                                this.L$1 = simpleDateFormat;
                                this.L$2 = function1;
                                this.L$3 = intRef2;
                                this.L$4 = intRef;
                                this.I$0 = i4;
                                this.J$0 = j2;
                                this.I$1 = i6;
                                this.J$1 = j3;
                                int i13 = i3;
                                this.I$2 = i13;
                                this.I$3 = i5;
                                int i14 = i4;
                                long j10 = j4;
                                this.J$2 = j10;
                                Ref.IntRef intRef7 = intRef;
                                this.label = 6;
                                i7 = 6;
                                long j11 = j3;
                                SimpleDateFormat simpleDateFormat5 = simpleDateFormat;
                                j5 = j10;
                                objL = SportsHomeRepository.l(this.this$0.repository, j3 - (i6 * j2), j5, 0, this, 4, null);
                                obj3 = obj2;
                                if (objL != obj3) {
                                    return obj3;
                                }
                                list2 = list;
                                obj = objL;
                                obj4 = obj3;
                                simpleDateFormat2 = simpleDateFormat5;
                                j6 = j2;
                                i8 = i14;
                                intRef3 = intRef7;
                                i9 = i13;
                                function12 = function1;
                                j7 = j11;
                                List list3 = (List) obj;
                                List<UserDeviceInfo> list4 = list2;
                                String str = simpleDateFormat2.format(Boxing.boxLong(j7));
                                long j12 = j5;
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                int i15 = Integer.parseInt(str);
                                List<ExerciseLoad> list5 = list3;
                                ArrayList<ExerciseLoad> arrayList = new ArrayList();
                                for (Object obj6 : list5) {
                                    int i16 = i5;
                                    int i17 = i9;
                                    if (((ExerciseLoad) obj6).getDate() >= i15) {
                                        arrayList.add(obj6);
                                    }
                                    i5 = i16;
                                    i9 = i17;
                                }
                                int i18 = i9;
                                int i19 = i5;
                                ExerciseLoad exerciseLoad2 = (ExerciseLoad) CollectionsKt.lastOrNull((List) arrayList);
                                Long lBoxLong = (exerciseLoad2 != null || (date = simpleDateFormat2.parse(String.valueOf(exerciseLoad2.getDate()))) == null) ? null : Boxing.boxLong(date.getTime());
                                if (intRef2.element <= 0) {
                                    acuteFatigueLoad = -1.0d;
                                } else {
                                    ExerciseLoad exerciseLoad3 = (ExerciseLoad) CollectionsKt.lastOrNull((List) arrayList);
                                    if (exerciseLoad3 == null) {
                                        j8 = j7;
                                        d = 0.0d;
                                        if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
                                            i10 = 0;
                                        } else {
                                            if (d < 0.8d) {
                                                if ((list5 instanceof Collection) && list5.isEmpty()) {
                                                    i10 = i2;
                                                } else {
                                                    for (ExerciseLoad exerciseLoad4 : list5) {
                                                        if (exerciseLoad4.getChronicTrainingLoad() != AudioStats.AUDIO_AMPLITUDE_NONE && exerciseLoad4.getAcuteFatigueLoad() / exerciseLoad4.getChronicTrainingLoad() > 1.5d) {
                                                            i10 = 2;
                                                        }
                                                    }
                                                    i10 = i2;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                            i10 = d < 1.0d ? 3 : d < 1.3d ? 4 : d < 1.5d ? 5 : i7;
                                        }
                                        ArrayList arrayList2 = new ArrayList();
                                        for (ExerciseLoad exerciseLoad5 : arrayList) {
                                            ArrayList arrayList3 = arrayList;
                                            int iIntValue2 = ((Number) function12.invoke(Boxing.boxInt(exerciseLoad5.getDate()))).intValue() - i18;
                                            if (((Number) function12.invoke(Boxing.boxInt(exerciseLoad5.getDate()))).intValue() - intRef3.element >= i6) {
                                                simpleDateFormat3 = simpleDateFormat2;
                                                intRef4 = intRef3;
                                                pair = TuplesKt.to(Boxing.boxInt(iIntValue2), Boxing.boxFloat((float) exerciseLoad5.getAcuteFatigueLoad()));
                                            } else {
                                                simpleDateFormat3 = simpleDateFormat2;
                                                intRef4 = intRef3;
                                                pair = null;
                                            }
                                            if (pair != null) {
                                                arrayList2.add(pair);
                                            }
                                            simpleDateFormat2 = simpleDateFormat3;
                                            arrayList = arrayList3;
                                            intRef3 = intRef4;
                                        }
                                        ArrayList arrayList4 = arrayList;
                                        SimpleDateFormat simpleDateFormat6 = simpleDateFormat2;
                                        Ref.IntRef intRef8 = intRef3;
                                        SportsHomeExerciseLoad sportsHomeExerciseLoad = new SportsHomeExerciseLoad(i10, arrayList2, lBoxLong);
                                        main = Dispatchers.getMain();
                                        anonymousClass4 = new AnonymousClass4(this.this$0, sportsHomeExerciseLoad, null);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(list4);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormat6);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(function12);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(intRef2);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(intRef8);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(list3);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(arrayList4);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(lBoxLong);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(sportsHomeExerciseLoad);
                                        this.I$0 = i8;
                                        this.J$0 = j6;
                                        this.I$1 = i6;
                                        this.J$1 = j8;
                                        this.I$2 = i18;
                                        this.I$3 = i19;
                                        this.J$2 = j12;
                                        this.I$4 = i15;
                                        this.D$0 = d;
                                        this.I$5 = i10;
                                        this.label = 7;
                                        obj5 = obj4;
                                        if (BuildersKt.withContext(main, anonymousClass4, this) == obj5) {
                                            return obj5;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    acuteFatigueLoad = exerciseLoad3.getChronicTrainingLoad() == AudioStats.AUDIO_AMPLITUDE_NONE ? 0.0d : exerciseLoad3.getAcuteFatigueLoad() / exerciseLoad3.getChronicTrainingLoad();
                                }
                                double d2 = acuteFatigueLoad;
                                j8 = j7;
                                d = d2;
                                if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
                                }
                                ArrayList arrayList22 = new ArrayList();
                                while (r16.hasNext()) {
                                }
                                ArrayList arrayList42 = arrayList;
                                SimpleDateFormat simpleDateFormat62 = simpleDateFormat2;
                                Ref.IntRef intRef82 = intRef3;
                                SportsHomeExerciseLoad sportsHomeExerciseLoad2 = new SportsHomeExerciseLoad(i10, arrayList22, lBoxLong);
                                main = Dispatchers.getMain();
                                anonymousClass4 = new AnonymousClass4(this.this$0, sportsHomeExerciseLoad2, null);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(list4);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormat62);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(function12);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(intRef2);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(intRef82);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(list3);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(arrayList42);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(lBoxLong);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(sportsHomeExerciseLoad2);
                                this.I$0 = i8;
                                this.J$0 = j6;
                                this.I$1 = i6;
                                this.J$1 = j8;
                                this.I$2 = i18;
                                this.I$3 = i19;
                                this.J$2 = j12;
                                this.I$4 = i15;
                                this.D$0 = d;
                                this.I$5 = i10;
                                this.label = 7;
                                obj5 = obj4;
                                if (BuildersKt.withContext(main, anonymousClass4, this) == obj5) {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(obj);
                SportsHomeViewModel sportsHomeViewModel2 = this.this$0;
                this.label = 2;
                objQ0 = sportsHomeViewModel2.Q0(this);
                if (objQ0 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                ResultKt.throwOnFailure(obj);
                objQ0 = obj;
                if (!((Boolean) objQ0).booleanValue()) {
                }
                break;
            case 3:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 5:
                long j13 = this.J$2;
                int i20 = this.I$3;
                int i21 = this.I$2;
                long j14 = this.J$1;
                int i22 = this.I$1;
                long j15 = this.J$0;
                int i23 = this.I$0;
                Ref.IntRef intRef9 = (Ref.IntRef) this.L$4;
                intRef2 = (Ref.IntRef) this.L$3;
                Function1 function14 = (Function1) this.L$2;
                SimpleDateFormat simpleDateFormat7 = (SimpleDateFormat) this.L$1;
                List<UserDeviceInfo> list6 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = coroutine_suspended;
                i2 = 1;
                objK = obj;
                list = list6;
                i4 = i23;
                simpleDateFormat = simpleDateFormat7;
                i5 = i20;
                function1 = function14;
                i6 = i22;
                j3 = j14;
                intRef = intRef9;
                j2 = j15;
                i3 = i21;
                j = j13;
                exerciseLoad = (ExerciseLoad) CollectionsKt.firstOrNull((List) objK);
                if (exerciseLoad == null) {
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                this.L$1 = simpleDateFormat;
                this.L$2 = function1;
                this.L$3 = intRef2;
                this.L$4 = intRef;
                this.I$0 = i4;
                this.J$0 = j2;
                this.I$1 = i6;
                this.J$1 = j3;
                int i132 = i3;
                this.I$2 = i132;
                this.I$3 = i5;
                int i142 = i4;
                long j102 = j4;
                this.J$2 = j102;
                Ref.IntRef intRef72 = intRef;
                this.label = 6;
                i7 = 6;
                long j112 = j3;
                SimpleDateFormat simpleDateFormat52 = simpleDateFormat;
                j5 = j102;
                objL = SportsHomeRepository.l(this.this$0.repository, j3 - (i6 * j2), j5, 0, this, 4, null);
                obj3 = obj2;
                if (objL != obj3) {
                }
                break;
            case 6:
                long j16 = this.J$2;
                int i24 = this.I$3;
                int i25 = this.I$2;
                long j17 = this.J$1;
                int i26 = this.I$1;
                long j18 = this.J$0;
                i8 = this.I$0;
                Ref.IntRef intRef10 = (Ref.IntRef) this.L$4;
                Ref.IntRef intRef11 = (Ref.IntRef) this.L$3;
                Function1 function15 = (Function1) this.L$2;
                simpleDateFormat2 = (SimpleDateFormat) this.L$1;
                List<UserDeviceInfo> list7 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj4 = coroutine_suspended;
                intRef3 = intRef10;
                i7 = 6;
                i2 = 1;
                intRef2 = intRef11;
                list2 = list7;
                j6 = j18;
                function12 = function15;
                i6 = i26;
                j7 = j17;
                i5 = i24;
                i9 = i25;
                j5 = j16;
                List list32 = (List) obj;
                List<UserDeviceInfo> list42 = list2;
                String str2 = simpleDateFormat2.format(Boxing.boxLong(j7));
                long j122 = j5;
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                int i152 = Integer.parseInt(str2);
                List<ExerciseLoad> list52 = list32;
                ArrayList<ExerciseLoad> arrayList5 = new ArrayList();
                while (r28.hasNext()) {
                }
                int i182 = i9;
                int i192 = i5;
                ExerciseLoad exerciseLoad22 = (ExerciseLoad) CollectionsKt.lastOrNull((List) arrayList5);
                if (exerciseLoad22 != null) {
                    if (intRef2.element <= 0) {
                    }
                    double d22 = acuteFatigueLoad;
                    j8 = j7;
                    d = d22;
                    if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
                    }
                    ArrayList arrayList222 = new ArrayList();
                    while (r16.hasNext()) {
                    }
                    ArrayList arrayList422 = arrayList5;
                    SimpleDateFormat simpleDateFormat622 = simpleDateFormat2;
                    Ref.IntRef intRef822 = intRef3;
                    SportsHomeExerciseLoad sportsHomeExerciseLoad22 = new SportsHomeExerciseLoad(i10, arrayList222, lBoxLong);
                    main = Dispatchers.getMain();
                    anonymousClass4 = new AnonymousClass4(this.this$0, sportsHomeExerciseLoad22, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(list42);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormat622);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(function12);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(intRef2);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(intRef822);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(list32);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(arrayList422);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(lBoxLong);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(sportsHomeExerciseLoad22);
                    this.I$0 = i8;
                    this.J$0 = j6;
                    this.I$1 = i6;
                    this.J$1 = j8;
                    this.I$2 = i182;
                    this.I$3 = i192;
                    this.J$2 = j122;
                    this.I$4 = i152;
                    this.D$0 = d;
                    this.I$5 = i10;
                    this.label = 7;
                    obj5 = obj4;
                    if (BuildersKt.withContext(main, anonymousClass4, this) == obj5) {
                    }
                    break;
                }
                return Unit.INSTANCE;
            case 7:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsHomeViewModel$queryExerciseLoadData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
