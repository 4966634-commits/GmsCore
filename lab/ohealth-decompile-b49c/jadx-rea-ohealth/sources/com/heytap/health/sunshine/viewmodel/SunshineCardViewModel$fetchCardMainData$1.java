package com.heytap.health.sunshine.viewmodel;

import com.heytap.databaseengine.model.sunshine.SunshineDetail;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.sunshine.model.SunshineRepository;
import com.heytap.health.sunshine.viewmodel.SunshineCardViewModel;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SunshineCardViewModel$fetchCardMainData$1", f = "SunshineCardViewModel.kt", i = {0, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {59, 61, 73, 74}, m = "invokeSuspend", n = {"ssoid", "ssoid", "lastTime", "ssoid", "lastDate", "lastTime", "startTime", "endTime", "ssoid", "lastDate", "dayBean", "lastTime", "startTime", "endTime"}, s = {"L$0", "L$0", "J$0", "L$0", "L$1", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "J$0", "J$1", "J$2"})
@SourceDebugExtension({"SMAP\nSunshineCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineCardViewModel.kt\ncom/heytap/health/sunshine/viewmodel/SunshineCardViewModel$fetchCardMainData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n295#2,2:122\n1#3:124\n*S KotlinDebug\n*F\n+ 1 SunshineCardViewModel.kt\ncom/heytap/health/sunshine/viewmodel/SunshineCardViewModel$fetchCardMainData$1\n*L\n75#1:122,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SunshineCardViewModel$fetchCardMainData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SunshineCardViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SunshineCardViewModel$fetchCardMainData$1(SunshineCardViewModel sunshineCardViewModel, Continuation<? super SunshineCardViewModel$fetchCardMainData$1> continuation) {
        super(2, continuation);
        this.this$0 = sunshineCardViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SunshineCardViewModel$fetchCardMainData$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c0, code lost:
    
        if (r5 == r9) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0158, code lost:
    
        if (r0 != r9) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String ssoid;
        Object objC;
        long jLongValue;
        Object objY;
        long j;
        long j2;
        long dataCreatedTimestamp;
        Object objC2;
        String str;
        LocalDate localDate;
        List list;
        Object objH;
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ssoid = bm.a().getSsoid();
            if (ssoid == null || ssoid.length() == 0) {
                f2b.v("SunshineCardVM", "fetchCardMainData ssoid empty");
                this.this$0._cardData.postValue(null);
                return Unit.INSTANCE;
            }
            this.this$0.mRepository.j(ssoid);
            ocd<Long> ocdVarA = this.this$0.mRepository.a();
            this.L$0 = SpillingKt.nullOutSpilledVariable(ssoid);
            this.label = 1;
            objC = qeh.c(ocdVarA, this);
            if (objC != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ssoid = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            objC = obj;
        } else {
            if (i == 2) {
                ssoid = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                objY = obj;
                jLongValue = ((Number) objY).longValue();
                String str2 = ssoid;
                j = jLongValue;
                if (j != Long.MIN_VALUE) {
                    f2b.v("SunshineCardVM", "fetchCardMainData no stat data, card empty");
                    this.this$0._cardData.postValue(null);
                    return Unit.INSTANCE;
                }
                LocalDate localDateI = wv8.a.i(j);
                LocalDateTime localDateTimeAtStartOfDay = localDateI.atStartOfDay();
                Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
                long jY = z45.y(localDateTimeAtStartOfDay);
                LocalDateTime localDateTimeAtStartOfDay2 = localDateI.plusDays(1L).atStartOfDay();
                Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay2, "atStartOfDay(...)");
                long jY2 = z45.y(localDateTimeAtStartOfDay2) - 1;
                SunshineRepository sunshineRepository = this.this$0.mRepository;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(localDateI);
                this.J$0 = j;
                this.J$1 = jY;
                this.J$2 = jY2;
                this.label = 3;
                j2 = jY2;
                dataCreatedTimestamp = jY;
                objC2 = SunshineRepository.c(sunshineRepository, dataCreatedTimestamp, j2, 0, this, 4, null);
                if (objC2 != coroutine_suspended) {
                    str = str2;
                    localDate = localDateI;
                    list = (List) objC2;
                    SunshineRepository sunshineRepository2 = this.this$0.mRepository;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(localDate);
                    this.L$2 = list;
                    this.J$0 = j;
                    this.J$1 = dataCreatedTimestamp;
                    this.J$2 = j2;
                    this.label = 4;
                    objH = SunshineRepository.h(sunshineRepository2, dataCreatedTimestamp, j2, 0, this, 4, null);
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j3 = this.J$1;
                List list2 = (List) this.L$2;
                ResultKt.throwOnFailure(obj);
                list = list2;
                dataCreatedTimestamp = j3;
                objH = obj;
                List list3 = (List) objH;
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((SunshineStat) next).getDate() == h55.i(dataCreatedTimestamp)) {
                        break;
                    }
                }
                SunshineStat sunshineStat = (SunshineStat) next;
                if (sunshineStat == null) {
                    sunshineStat = (SunshineStat) CollectionsKt.firstOrNull(list3);
                }
                Integer numBoxInt = Boxing.boxInt(sunshineStat != null ? sunshineStat.getTargetDuration() : 0);
                Integer num = numBoxInt.intValue() > 0 ? numBoxInt : null;
                int iIntValue = num != null ? num.intValue() : 20;
                OLiveData oLiveData = this.this$0._cardData;
                SunshineDetail sunshineDetail = (SunshineDetail) CollectionsKt.lastOrNull(list);
                if (sunshineDetail != null) {
                    dataCreatedTimestamp = sunshineDetail.getDataCreatedTimestamp();
                }
                oLiveData.postValue(new SunshineCardViewModel.SunshineCardData(dataCreatedTimestamp, sunshineStat != null ? sunshineStat.getTotalDuration() : 0, iIntValue));
                return Unit.INSTANCE;
            }
            long j4 = this.J$2;
            long j5 = this.J$1;
            long j6 = this.J$0;
            localDate = (LocalDate) this.L$1;
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            j = j6;
            objC2 = obj;
            dataCreatedTimestamp = j5;
            j2 = j4;
            list = (List) objC2;
            SunshineRepository sunshineRepository22 = this.this$0.mRepository;
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = SpillingKt.nullOutSpilledVariable(localDate);
            this.L$2 = list;
            this.J$0 = j;
            this.J$1 = dataCreatedTimestamp;
            this.J$2 = j2;
            this.label = 4;
            objH = SunshineRepository.h(sunshineRepository22, dataCreatedTimestamp, j2, 0, this, 4, null);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        jLongValue = ((Number) objC).longValue();
        if (jLongValue == Long.MIN_VALUE) {
            SunshineCardViewModel sunshineCardViewModel = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(ssoid);
            this.J$0 = jLongValue;
            this.label = 2;
            objY = sunshineCardViewModel.y(this);
        } else {
            String str22 = ssoid;
            j = jLongValue;
            if (j != Long.MIN_VALUE) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SunshineCardViewModel$fetchCardMainData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
