package com.heytap.health.homev4.cards.health_setting;

import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.vision.pm0;
import com.oplus.aiunit.vision.vz8;
import java.util.Collections;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.health_setting.HealthSettingCardVM$getAllSettingCardData$1", f = "HealthSettingCardVM.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HealthSettingCardVM$getAllSettingCardData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ pm0 $archivesSettingBean;
    final /* synthetic */ Comparator<vz8> $comparator;
    int label;
    final /* synthetic */ HealthSettingCardVM this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.homev4.cards.health_setting.HealthSettingCardVM$getAllSettingCardData$1$1", f = "HealthSettingCardVM.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.homev4.cards.health_setting.HealthSettingCardVM$getAllSettingCardData$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        final /* synthetic */ AppCompatActivity $activity;
        final /* synthetic */ pm0 $archivesSettingBean;
        int label;
        final /* synthetic */ HealthSettingCardVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HealthSettingCardVM healthSettingCardVM, AppCompatActivity appCompatActivity, pm0 pm0Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = healthSettingCardVM;
            this.$activity = appCompatActivity;
            this.$archivesSettingBean = pm0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$activity, this.$archivesSettingBean, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            HealthSettingCardVM healthSettingCardVM = this.this$0;
            AppCompatActivity appCompatActivity = this.$activity;
            pm0 pm0Var = this.$archivesSettingBean;
            this.label = 1;
            Object objF = healthSettingCardVM.f(appCompatActivity, pm0Var, this);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthSettingCardVM$getAllSettingCardData$1(HealthSettingCardVM healthSettingCardVM, Comparator<vz8> comparator, AppCompatActivity appCompatActivity, pm0 pm0Var, Continuation<? super HealthSettingCardVM$getAllSettingCardData$1> continuation) {
        super(2, continuation);
        this.this$0 = healthSettingCardVM;
        this.$comparator = comparator;
        this.$activity = appCompatActivity;
        this.$archivesSettingBean = pm0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HealthSettingCardVM$getAllSettingCardData$1(this.this$0, this.$comparator, this.$activity, this.$archivesSettingBean, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$activity, this.$archivesSettingBean, null);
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
        Collections.sort(this.this$0.cardData, this.$comparator);
        this.this$0.i().postValue(this.this$0.cardData);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HealthSettingCardVM$getAllSettingCardData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
