package com.heytap.health.hrv.ui.achievement;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.hrv.constant.HrvConstant;
import com.heytap.health.hrv.viewmodel.AchievementVM;
import com.oplus.aiunit.vision.f2b;
import java.time.YearMonth;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.ui.achievement.AchMonthDetailFragmentV2$countAchievementAsync$1", f = "AchMonthDetailFragmentV2.kt", i = {0, 0, 0}, l = {307}, m = "invokeSuspend", n = {"validDatas", "perfectCount", "goodCount"}, s = {"L$0", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nAchMonthDetailFragmentV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchMonthDetailFragmentV2.kt\ncom/heytap/health/hrv/ui/achievement/AchMonthDetailFragmentV2$countAchievementAsync$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,392:1\n1788#2,4:393\n*S KotlinDebug\n*F\n+ 1 AchMonthDetailFragmentV2.kt\ncom/heytap/health/hrv/ui/achievement/AchMonthDetailFragmentV2$countAchievementAsync$1\n*L\n304#1:393,4\n*E\n"})
/* loaded from: classes10.dex */
public final class AchMonthDetailFragmentV2$countAchievementAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<PhysicalMentalAchievement> $achList;
    final /* synthetic */ int $currentDate;
    final /* synthetic */ int $endDate;
    final /* synthetic */ int $hour;
    final /* synthetic */ int $startDate;
    final /* synthetic */ YearMonth $targetMonth;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ AchMonthDetailFragmentV2 this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.hrv.ui.achievement.AchMonthDetailFragmentV2$countAchievementAsync$1$1", f = "AchMonthDetailFragmentV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.hrv.ui.achievement.AchMonthDetailFragmentV2$countAchievementAsync$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $goodCount;
        final /* synthetic */ int $perfectCount;
        final /* synthetic */ YearMonth $targetMonth;
        int label;
        final /* synthetic */ AchMonthDetailFragmentV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AchMonthDetailFragmentV2 achMonthDetailFragmentV2, YearMonth yearMonth, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = achMonthDetailFragmentV2;
            this.$targetMonth = yearMonth;
            this.$goodCount = i;
            this.$perfectCount = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$targetMonth, this.$goodCount, this.$perfectCount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.isAdded() || !Intrinsics.areEqual(YearMonth.from(this.this$0.mLocalDate), this.$targetMonth)) {
                return Unit.INSTANCE;
            }
            AchievementVM achievementVM = this.this$0.mViewModel;
            if (achievementVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                achievementVM = null;
            }
            achievementVM.R().setValue(new Pair<>(Boxing.boxInt(this.$goodCount), Boxing.boxInt(this.$perfectCount)));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchMonthDetailFragmentV2$countAchievementAsync$1(List<PhysicalMentalAchievement> list, int i, int i2, int i3, int i4, AchMonthDetailFragmentV2 achMonthDetailFragmentV2, YearMonth yearMonth, Continuation<? super AchMonthDetailFragmentV2$countAchievementAsync$1> continuation) {
        super(2, continuation);
        this.$achList = list;
        this.$startDate = i;
        this.$endDate = i2;
        this.$currentDate = i3;
        this.$hour = i4;
        this.this$0 = achMonthDetailFragmentV2;
        this.$targetMonth = yearMonth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(int i, int i2, PhysicalMentalAchievement physicalMentalAchievement) {
        int date = physicalMentalAchievement.getDate();
        return i <= date && date <= i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$1(PhysicalMentalAchievement physicalMentalAchievement) {
        return physicalMentalAchievement.getLevel() == HrvConstant.AchievementLevel.PERFECT.getValue() || physicalMentalAchievement.getLevel() == HrvConstant.AchievementLevel.GOOD.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$2(int i, int i2, PhysicalMentalAchievement physicalMentalAchievement) {
        return physicalMentalAchievement.getDate() != i || i2 >= 22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$3(PhysicalMentalAchievement physicalMentalAchievement) {
        return physicalMentalAchievement.getLevel() == HrvConstant.AchievementLevel.PERFECT.getValue();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchMonthDetailFragmentV2$countAchievementAsync$1(this.$achList, this.$startDate, this.$endDate, this.$currentDate, this.$hour, this.this$0, this.$targetMonth, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Sequence sequenceAsSequence = CollectionsKt.asSequence(this.$achList);
            final int i2 = this.$startDate;
            final int i3 = this.$endDate;
            Sequence sequenceFilter = SequencesKt.filter(SequencesKt.filter(sequenceAsSequence, new Function1() { // from class: com.heytap.health.hrv.ui.achievement.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(AchMonthDetailFragmentV2$countAchievementAsync$1.invokeSuspend$lambda$0(i2, i3, (PhysicalMentalAchievement) obj2));
                }
            }), new Function1() { // from class: com.heytap.health.hrv.ui.achievement.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(AchMonthDetailFragmentV2$countAchievementAsync$1.invokeSuspend$lambda$1((PhysicalMentalAchievement) obj2));
                }
            });
            final int i4 = this.$currentDate;
            final int i5 = this.$hour;
            List list = SequencesKt.toList(SequencesKt.map(SequencesKt.filter(sequenceFilter, new Function1() { // from class: com.heytap.health.hrv.ui.achievement.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(AchMonthDetailFragmentV2$countAchievementAsync$1.invokeSuspend$lambda$2(i4, i5, (PhysicalMentalAchievement) obj2));
                }
            }), new Function1() { // from class: com.heytap.health.hrv.ui.achievement.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(AchMonthDetailFragmentV2$countAchievementAsync$1.invokeSuspend$lambda$3((PhysicalMentalAchievement) obj2));
                }
            }));
            List list2 = list;
            int i6 = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((Boolean) it.next()).booleanValue() && (i6 = i6 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int i7 = i6;
            int size = list.size() - i7;
            f2b.o("AchMonthDetailFragmentV2", "countAchievement: size=" + list.size() + " perfect=" + i7 + " good=" + size);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$targetMonth, size, i7, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.I$0 = i7;
            this.I$1 = size;
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchMonthDetailFragmentV2$countAchievementAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
