package com.heytap.sports.share.ui;

import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.share.repo.OptionsRepository;
import com.oplus.aiunit.vision.jf4;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.share.ui.SportShareMapFragment$showSportBean$1", f = "SportShareMapFragment.kt", i = {0, 0, 1, 1}, l = {223, 226}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-run-SportShareMapFragment$showSportBean$1$1", "$this$invokeSuspend_u24lambda_u240", "$i$a$-run-SportShareMapFragment$showSportBean$1$1"}, s = {"L$1", "I$0", "L$0", "I$0"})
/* loaded from: classes7.dex */
public final class SportShareMapFragment$showSportBean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SportShareMapFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportShareMapFragment$showSportBean$1(SportShareMapFragment sportShareMapFragment, Continuation<? super SportShareMapFragment$showSportBean$1> continuation) {
        super(2, continuation);
        this.this$0 = sportShareMapFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportShareMapFragment$showSportBean$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0095, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r9, r3, r8) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SportShareMapFragment sportShareMapFragment;
        List<DataType> list;
        List<DataType> list2;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<DataType> listR0 = this.this$0.R0();
            sportShareMapFragment = this.this$0;
            listR0.clear();
            OptionsRepository optionsRepository = new OptionsRepository(null, 1, null);
            SportShareDataBean sportShareDataBeanR0 = sportShareMapFragment.r0();
            Intrinsics.checkNotNullExpressionValue(sportShareDataBeanR0, "getDataBean(...)");
            String strA = jf4.a(sportShareDataBeanR0);
            this.L$0 = sportShareMapFragment;
            this.L$1 = listR0;
            this.L$2 = listR0;
            this.I$0 = 0;
            this.label = 1;
            Object objG = optionsRepository.g(strA, this);
            if (objG != coroutine_suspended) {
                list = listR0;
                list2 = list;
                obj = objG;
                i = 0;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        i = this.I$0;
        list = (List) this.L$2;
        list2 = (List) this.L$1;
        sportShareMapFragment = (SportShareMapFragment) this.L$0;
        ResultKt.throwOnFailure(obj);
        list.addAll(CollectionsKt.toMutableList((Collection) obj));
        if (list2.size() < 4) {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            SportShareMapFragment$showSportBean$1$1$1 sportShareMapFragment$showSportBean$1$1$1 = new SportShareMapFragment$showSportBean$1$1$1(sportShareMapFragment, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
            this.L$1 = null;
            this.L$2 = null;
            this.I$0 = i;
            this.label = 2;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportShareMapFragment$showSportBean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
