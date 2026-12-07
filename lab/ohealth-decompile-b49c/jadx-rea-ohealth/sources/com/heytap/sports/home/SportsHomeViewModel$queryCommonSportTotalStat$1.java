package com.heytap.sports.home;

import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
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
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$queryCommonSportTotalStat$1", f = "SportsHomeViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {287, 294}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-SportsHomeViewModel$queryCommonSportTotalStat$1$1", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-SportsHomeViewModel$queryCommonSportTotalStat$1$1"}, s = {"L$0", "L$2", "L$3", "I$0", "I$3", "L$0", "L$2", "L$3", "I$0", "I$3"})
@SourceDebugExtension({"SMAP\nSportsHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$queryCommonSportTotalStat$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,716:1\n13472#2,2:717\n*S KotlinDebug\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$queryCommonSportTotalStat$1\n*L\n285#1:717,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsHomeViewModel$queryCommonSportTotalStat$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ SportsHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeViewModel$queryCommonSportTotalStat$1(SportsHomeViewModel sportsHomeViewModel, Continuation<? super SportsHomeViewModel$queryCommonSportTotalStat$1> continuation) {
        super(2, continuation);
        this.this$0 = sportsHomeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsHomeViewModel$queryCommonSportTotalStat$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0203  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x01f3 -> B:20:0x01f8). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        Triple[] tripleArr;
        SportsHomeViewModel sportsHomeViewModel;
        int i2;
        int i3;
        Triple triple;
        Triple[] tripleArr2;
        SportsHomeViewModel sportsHomeViewModel2;
        Triple triple2;
        MutableLiveData mutableLiveData;
        int i4;
        Object objH;
        char c;
        Object objH2;
        SportsHomeViewModel$queryCommonSportTotalStat$1 sportsHomeViewModel$queryCommonSportTotalStat$1 = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = sportsHomeViewModel$queryCommonSportTotalStat$1.label;
        int i6 = 0;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            i = 9;
            tripleArr = new Triple[]{new Triple(Boxing.boxInt(908), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.t0(), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.n0()), new Triple(Boxing.boxInt(104), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.u0(), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.o0()), new Triple(Boxing.boxInt(36), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.r0(), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.l0()), new Triple(Boxing.boxInt(107), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.w0(), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.q0()), new Triple(Boxing.boxInt(610), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.v0(), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.p0()), new Triple(Boxing.boxInt(604), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.f0(), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.i0()), new Triple(Boxing.boxInt(611), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.h0(), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.k0()), new Triple(Boxing.boxInt(608), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.s0(), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.m0()), new Triple(Boxing.boxInt(103), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.g0(), sportsHomeViewModel$queryCommonSportTotalStat$1.this$0.j0())};
            sportsHomeViewModel = sportsHomeViewModel$queryCommonSportTotalStat$1.this$0;
            i2 = 0;
            i3 = 0;
            if (i2 < i) {
            }
        } else {
            if (i5 == 1) {
                int i7 = sportsHomeViewModel$queryCommonSportTotalStat$1.I$3;
                int i8 = sportsHomeViewModel$queryCommonSportTotalStat$1.I$2;
                int i9 = sportsHomeViewModel$queryCommonSportTotalStat$1.I$1;
                int i10 = sportsHomeViewModel$queryCommonSportTotalStat$1.I$0;
                mutableLiveData = (MutableLiveData) sportsHomeViewModel$queryCommonSportTotalStat$1.L$4;
                triple2 = (Triple) sportsHomeViewModel$queryCommonSportTotalStat$1.L$3;
                Triple triple3 = (Triple) sportsHomeViewModel$queryCommonSportTotalStat$1.L$2;
                sportsHomeViewModel2 = (SportsHomeViewModel) sportsHomeViewModel$queryCommonSportTotalStat$1.L$1;
                tripleArr2 = (Triple[]) sportsHomeViewModel$queryCommonSportTotalStat$1.L$0;
                ResultKt.throwOnFailure(obj);
                i2 = i9;
                i3 = i10;
                triple = triple3;
                i = i8;
                i4 = i7;
                objH = obj;
                mutableLiveData.postValue(objH);
                MutableLiveData mutableLiveData2 = (MutableLiveData) triple2.getThird();
                SportsHomeRepository sportsHomeRepository = sportsHomeViewModel2.repository;
                long jH = sportsHomeViewModel2.H(System.currentTimeMillis());
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iIntValue = ((Number) triple2.getFirst()).intValue();
                sportsHomeViewModel$queryCommonSportTotalStat$1.L$0 = tripleArr2;
                sportsHomeViewModel$queryCommonSportTotalStat$1.L$1 = sportsHomeViewModel2;
                sportsHomeViewModel$queryCommonSportTotalStat$1.L$2 = SpillingKt.nullOutSpilledVariable(triple);
                sportsHomeViewModel$queryCommonSportTotalStat$1.L$3 = SpillingKt.nullOutSpilledVariable(triple2);
                sportsHomeViewModel$queryCommonSportTotalStat$1.L$4 = mutableLiveData2;
                sportsHomeViewModel$queryCommonSportTotalStat$1.I$0 = i3;
                sportsHomeViewModel$queryCommonSportTotalStat$1.I$1 = i2;
                sportsHomeViewModel$queryCommonSportTotalStat$1.I$2 = i;
                sportsHomeViewModel$queryCommonSportTotalStat$1.I$3 = i4;
                c = 2;
                sportsHomeViewModel$queryCommonSportTotalStat$1.label = 2;
                objH2 = sportsHomeRepository.h(jH, jCurrentTimeMillis, iIntValue, sportsHomeViewModel$queryCommonSportTotalStat$1);
                if (objH2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = sportsHomeViewModel$queryCommonSportTotalStat$1.I$2;
            int i12 = sportsHomeViewModel$queryCommonSportTotalStat$1.I$1;
            int i13 = sportsHomeViewModel$queryCommonSportTotalStat$1.I$0;
            MutableLiveData mutableLiveData3 = (MutableLiveData) sportsHomeViewModel$queryCommonSportTotalStat$1.L$4;
            SportsHomeViewModel sportsHomeViewModel3 = (SportsHomeViewModel) sportsHomeViewModel$queryCommonSportTotalStat$1.L$1;
            Triple[] tripleArr3 = (Triple[]) sportsHomeViewModel$queryCommonSportTotalStat$1.L$0;
            ResultKt.throwOnFailure(obj);
            i = i11;
            i3 = i13;
            sportsHomeViewModel = sportsHomeViewModel3;
            tripleArr = tripleArr3;
            c = 2;
            objH2 = obj;
            mutableLiveData3.postValue(objH2);
            i2 = i12 + 1;
            sportsHomeViewModel$queryCommonSportTotalStat$1 = this;
            i6 = 0;
            if (i2 < i) {
                Triple triple4 = tripleArr[i2];
                MutableLiveData mutableLiveData4 = (MutableLiveData) triple4.getSecond();
                SportsHomeRepository sportsHomeRepository2 = sportsHomeViewModel.repository;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                int iIntValue2 = ((Number) triple4.getFirst()).intValue();
                sportsHomeViewModel$queryCommonSportTotalStat$1.L$0 = tripleArr;
                sportsHomeViewModel$queryCommonSportTotalStat$1.L$1 = sportsHomeViewModel;
                sportsHomeViewModel$queryCommonSportTotalStat$1.L$2 = SpillingKt.nullOutSpilledVariable(triple4);
                sportsHomeViewModel$queryCommonSportTotalStat$1.L$3 = triple4;
                sportsHomeViewModel$queryCommonSportTotalStat$1.L$4 = mutableLiveData4;
                sportsHomeViewModel$queryCommonSportTotalStat$1.I$0 = i3;
                sportsHomeViewModel$queryCommonSportTotalStat$1.I$1 = i2;
                sportsHomeViewModel$queryCommonSportTotalStat$1.I$2 = i;
                sportsHomeViewModel$queryCommonSportTotalStat$1.I$3 = i6;
                sportsHomeViewModel$queryCommonSportTotalStat$1.label = 1;
                triple = triple4;
                objH = sportsHomeRepository2.h(0L, jCurrentTimeMillis2, iIntValue2, sportsHomeViewModel$queryCommonSportTotalStat$1);
                if (objH != coroutine_suspended) {
                    SportsHomeViewModel sportsHomeViewModel4 = sportsHomeViewModel;
                    tripleArr2 = tripleArr;
                    sportsHomeViewModel2 = sportsHomeViewModel4;
                    mutableLiveData = mutableLiveData4;
                    i4 = i6;
                    triple2 = triple;
                    mutableLiveData.postValue(objH);
                    MutableLiveData mutableLiveData22 = (MutableLiveData) triple2.getThird();
                    SportsHomeRepository sportsHomeRepository3 = sportsHomeViewModel2.repository;
                    long jH2 = sportsHomeViewModel2.H(System.currentTimeMillis());
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    int iIntValue3 = ((Number) triple2.getFirst()).intValue();
                    sportsHomeViewModel$queryCommonSportTotalStat$1.L$0 = tripleArr2;
                    sportsHomeViewModel$queryCommonSportTotalStat$1.L$1 = sportsHomeViewModel2;
                    sportsHomeViewModel$queryCommonSportTotalStat$1.L$2 = SpillingKt.nullOutSpilledVariable(triple);
                    sportsHomeViewModel$queryCommonSportTotalStat$1.L$3 = SpillingKt.nullOutSpilledVariable(triple2);
                    sportsHomeViewModel$queryCommonSportTotalStat$1.L$4 = mutableLiveData22;
                    sportsHomeViewModel$queryCommonSportTotalStat$1.I$0 = i3;
                    sportsHomeViewModel$queryCommonSportTotalStat$1.I$1 = i2;
                    sportsHomeViewModel$queryCommonSportTotalStat$1.I$2 = i;
                    sportsHomeViewModel$queryCommonSportTotalStat$1.I$3 = i4;
                    c = 2;
                    sportsHomeViewModel$queryCommonSportTotalStat$1.label = 2;
                    objH2 = sportsHomeRepository3.h(jH2, jCurrentTimeMillis3, iIntValue3, sportsHomeViewModel$queryCommonSportTotalStat$1);
                    if (objH2 != coroutine_suspended) {
                        Triple[] tripleArr4 = tripleArr2;
                        sportsHomeViewModel = sportsHomeViewModel2;
                        tripleArr = tripleArr4;
                        mutableLiveData3 = mutableLiveData22;
                        i12 = i2;
                        mutableLiveData3.postValue(objH2);
                        i2 = i12 + 1;
                        sportsHomeViewModel$queryCommonSportTotalStat$1 = this;
                        i6 = 0;
                        if (i2 < i) {
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsHomeViewModel$queryCommonSportTotalStat$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
