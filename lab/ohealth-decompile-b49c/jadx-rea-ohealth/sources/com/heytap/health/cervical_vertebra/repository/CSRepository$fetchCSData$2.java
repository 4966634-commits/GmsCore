package com.heytap.health.cervical_vertebra.repository;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpine;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cervical_vertebra.repository.CSRepository$fetchCSData$2", f = "CSRepository.kt", i = {0}, l = {101}, m = "invokeSuspend", n = {"dataReadOption"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class CSRepository$fetchCSData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<List<CSData>> $dataList;
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    final /* synthetic */ int $type;
    Object L$0;
    Object L$1;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCSRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSRepository.kt\ncom/heytap/health/cervical_vertebra/repository/CSRepository$fetchCSData$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n1869#2,2:233\n*S KotlinDebug\n*F\n+ 1 CSRepository.kt\ncom/heytap/health/cervical_vertebra/repository/CSRepository$fetchCSData$2$1\n*L\n80#1:233,2\n*E\n"})
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<CSData> apply(CommonBackBean commonBackBean) {
            ArrayList arrayList = new ArrayList();
            if (commonBackBean != null && commonBackBean.getObj() != null) {
                f2b.c("CSRepository", "fetchCSData" + commonBackBean.getObj());
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.cervicalspine.CervicalSpine>");
                for (CervicalSpine cervicalSpine : (List) obj) {
                    CSData cSData = new CSData(cervicalSpine.getStartTimestamp(), MathKt.roundToInt(cervicalSpine.getGoodSeconds() / 60.0f) * 60, MathKt.roundToInt(cervicalSpine.getMildSeconds() / 60.0f) * 60, MathKt.roundToInt(cervicalSpine.getHeavySeconds() / 60.0f) * 60, MathKt.roundToInt(cervicalSpine.getLowHeadSeconds() / 60.0f) * 60, MathKt.roundToInt(cervicalSpine.getWearSeconds() / 60.0f) * 60, cervicalSpine.getLowHeadPercent(), cervicalSpine.getEndTimestamp() >= 1640966400000L ? 1 : (int) cervicalSpine.getEndTimestamp());
                    cSData.setLowHeadSeconds(cSData.getMildSeconds() + cSData.getHeavySeconds());
                    cSData.setWearSeconds(cSData.getGoodSeconds() + cSData.getMildSeconds() + cSData.getHeavySeconds());
                    arrayList.add(cSData);
                }
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<CSData> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new ArrayList();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSRepository$fetchCSData$2(long j, long j2, int i, Ref.ObjectRef<List<CSData>> objectRef, Continuation<? super CSRepository$fetchCSData$2> continuation) {
        super(2, continuation);
        this.$startTime = j;
        this.$endTime = j2;
        this.$type = i;
        this.$dataList = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CSRepository$fetchCSData$2(this.$startTime, this.$endTime, this.$type, this.$dataList, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<List<CSData>> objectRef;
        T t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
            dataReadOption.setStartTime(this.$startTime);
            dataReadOption.setEndTime(this.$endTime);
            dataReadOption.setDataTable(1057);
            dataReadOption.setGroupUnitType(this.$type);
            Ref.ObjectRef<List<CSData>> objectRef2 = this.$dataList;
            ocd ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(a.i).n0(b.i);
            Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
            this.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            this.L$1 = objectRef2;
            this.label = 1;
            Object objC = qeh.c(ocdVarN0, this);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            t = objC;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.L$1;
            ResultKt.throwOnFailure(obj);
            t = obj;
        }
        Intrinsics.checkNotNullExpressionValue(t, "awaitOnce(...)");
        objectRef.element = t;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CSRepository$fetchCSData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
