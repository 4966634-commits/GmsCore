package com.heytap.health.sunshine.viewmodel;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserPreference;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$getSunshineDuration$2", f = "SimpleSunshineDurationViewModel.kt", i = {0}, l = {53}, m = "invokeSuspend", n = {"ssoid"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nSimpleSunshineDurationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleSunshineDurationViewModel.kt\ncom/heytap/health/sunshine/viewmodel/SimpleSunshineDurationViewModel$getSunshineDuration$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1#2:202\n*E\n"})
/* loaded from: classes11.dex */
public final class SimpleSunshineDurationViewModel$getSunshineDuration$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ SimpleSunshineDurationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleSunshineDurationViewModel$getSunshineDuration$2(SimpleSunshineDurationViewModel simpleSunshineDurationViewModel, Continuation<? super SimpleSunshineDurationViewModel$getSunshineDuration$2> continuation) {
        super(2, continuation);
        this.this$0 = simpleSunshineDurationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleSunshineDurationViewModel$getSunshineDuration$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iCoerceIn;
        CommonBackBean commonBackBean;
        String value;
        Integer intOrNull;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String ssoid = bm.a().getSsoid();
                if (ssoid != null && ssoid.length() != 0) {
                    ocd<CommonBackBean> userPreferenceNew = SportHealthDataAPI.getInstance().getUserPreferenceNew(ssoid, this.this$0.SUNSHINE_DURATION_KEY, "", true);
                    Intrinsics.checkNotNullExpressionValue(userPreferenceNew, "getUserPreferenceNew(...)");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(ssoid);
                    this.label = 1;
                    obj = qeh.c(userPreferenceNew, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxInt(this.this$0.DEFAULT_SUNSHINE_DURATION);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
            commonBackBean = (CommonBackBean) obj;
        } catch (Exception e) {
            f2b.d(this.this$0.TAG, "getSunshineDuration failed: " + e.getMessage(), e);
            iCoerceIn = this.this$0.DEFAULT_SUNSHINE_DURATION;
        }
        if (commonBackBean.getErrorCode() != 0) {
            return Boxing.boxInt(this.this$0.DEFAULT_SUNSHINE_DURATION);
        }
        Object obj2 = commonBackBean.getObj();
        UserPreference userPreference = null;
        List list = obj2 instanceof List ? (List) obj2 : null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                UserPreference userPreference2 = next instanceof UserPreference ? (UserPreference) next : null;
                if (userPreference2 != null) {
                    userPreference = userPreference2;
                    break;
                }
            }
        }
        int iIntValue = (userPreference == null || (value = userPreference.getValue()) == null || (intOrNull = StringsKt.toIntOrNull(value)) == null) ? this.this$0.DEFAULT_SUNSHINE_DURATION : intOrNull.intValue();
        iCoerceIn = RangesKt.coerceIn(iIntValue, 10, 120);
        f2b.c(this.this$0.TAG, "getSunshineDuration result=" + iCoerceIn);
        return Boxing.boxInt(iCoerceIn);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((SimpleSunshineDurationViewModel$getSunshineDuration$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
