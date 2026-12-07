package com.heytap.sports.tabEdit;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.sports.tabEdit.net.UserSportsConfigReq;
import com.oplus.aiunit.vision.SportsTabEnum;
import com.oplus.aiunit.vision.d3l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.qfa;
import com.oplus.aiunit.vision.rfa;
import java.util.ArrayList;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.tabEdit.SportsTabEditViewModel$uploadUserTabConfig$1", f = "SportsTabEditViewModel.kt", i = {0, 0}, l = {208}, m = "invokeSuspend", n = {"cardInfoList", "hideCardInfoList"}, s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nSportsTabEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsTabEditViewModel.kt\ncom/heytap/sports/tabEdit/SportsTabEditViewModel$uploadUserTabConfig$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,379:1\n1#2:380\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsTabEditViewModel$uploadUserTabConfig$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Integer> $uploadData;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsTabEditViewModel$uploadUserTabConfig$1(List<Integer> list, Continuation<? super SportsTabEditViewModel$uploadUserTabConfig$1> continuation) {
        super(2, continuation);
        this.$uploadData = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsTabEditViewModel$uploadUserTabConfig$1(this.$uploadData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String responseCode;
        int iIntValue;
        String responseCode2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.c("SportsEntranceViewModel", "uploadUserConfig started");
            ArrayList arrayList = new ArrayList();
            int size = this.$uploadData.size();
            for (int i2 = 0; i2 < size && (iIntValue = this.$uploadData.get(i2).intValue()) != -1; i2++) {
                SportsTabEnum sportsTabEnumC = d3l.c(Boxing.boxInt(iIntValue));
                if (sportsTabEnumC != null && (responseCode2 = sportsTabEnumC.getResponseCode()) != null) {
                    Boxing.boxBoolean(arrayList.add(new UserSportsConfigReq.CardInfo(responseCode2, i2 + 1)));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size2 = this.$uploadData.size();
            for (int iIndexOf = this.$uploadData.indexOf(Boxing.boxInt(-1)) + 1; iIndexOf < size2; iIndexOf++) {
                SportsTabEnum sportsTabEnumC2 = d3l.c(Boxing.boxInt(this.$uploadData.get(iIndexOf).intValue()));
                if (sportsTabEnumC2 != null && (responseCode = sportsTabEnumC2.getResponseCode()) != null) {
                    Boxing.boxBoolean(arrayList2.add(new UserSportsConfigReq.CardInfo(responseCode, iIndexOf + 1)));
                }
            }
            f2b.c("SportsEntranceViewModel", "uploadUserConfig: upload CardInfo list：" + arrayList + ", hideCardInfoList: " + arrayList2);
            qfa qfaVarA = rfa.a();
            this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
            this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList2);
            this.label = 1;
            obj = qfaVarA.h(arrayList, arrayList2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        f2b.c("SportsEntranceViewModel", "result: " + baseResponse);
        if (baseResponse.getErrorCode() == 0) {
            f2b.c("SportsEntranceViewModel", "uploadUserConfig: cardInfo upload succeed!");
        } else {
            f2b.g("SportsEntranceViewModel", "uploadUserConfig: cardInfo upload failed!");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsTabEditViewModel$uploadUserTabConfig$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
