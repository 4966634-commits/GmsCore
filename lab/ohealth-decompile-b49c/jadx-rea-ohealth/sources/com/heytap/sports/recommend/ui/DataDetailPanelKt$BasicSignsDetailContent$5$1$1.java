package com.heytap.sports.recommend.ui;

import androidx.compose.runtime.MutableState;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.ui.DataDetailPanelKt$BasicSignsDetailContent$5$1$1", f = "DataDetailPanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class DataDetailPanelKt$BasicSignsDetailContent$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $hasSingleMenstrual;
    final /* synthetic */ MutableState<String> $sex$delegate;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public final /* synthetic */ MutableState<String> i;

        public a(MutableState<String> mutableState) {
            this.i = mutableState;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.UserInfo>");
                List list = (List) obj;
                if (list.isEmpty()) {
                    return;
                }
                UserInfo userInfo = (UserInfo) list.get(0);
                MutableState<String> mutableState = this.i;
                String sex = userInfo.getSex();
                Intrinsics.checkNotNullExpressionValue(sex, "getSex(...)");
                DataDetailPanelKt.L(mutableState, sex);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataDetailPanelKt$BasicSignsDetailContent$5$1$1(boolean z, MutableState<String> mutableState, Continuation<? super DataDetailPanelKt$BasicSignsDetailContent$5$1$1> continuation) {
        super(2, continuation);
        this.$hasSingleMenstrual = z;
        this.$sex$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataDetailPanelKt$BasicSignsDetailContent$5$1$1(this.$hasSingleMenstrual, this.$sex$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DataDetailPanelKt.L(this.$sex$delegate, "M");
        if (this.$hasSingleMenstrual) {
            return Unit.INSTANCE;
        }
        SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).E(new a(this.$sex$delegate)).c();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DataDetailPanelKt$BasicSignsDetailContent$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
