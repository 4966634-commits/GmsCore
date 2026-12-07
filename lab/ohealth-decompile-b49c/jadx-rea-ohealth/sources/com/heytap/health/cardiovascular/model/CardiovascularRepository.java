package com.heytap.health.cardiovascular.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.kc9;
import com.oplus.aiunit.vision.ny2;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/cardiovascular/model/CardiovascularRepository;", "", "<init>", "()V", "", "endTime", "", DataCollection.COUNT, "", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "b", "(Ljava/lang/Long;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ecgId", "Lcom/heytap/databaseengine/model/ECGRecord;", "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CardiovascularRepository {
    public static /* synthetic */ Object c(CardiovascularRepository cardiovascularRepository, Long l, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l = null;
        }
        return cardiovascularRepository.b(l, i, continuation);
    }

    @Nullable
    public final Object a(@NotNull Continuation<? super List<? extends AssessmentRecord>> continuation) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1051);
        dataReadOption.setSortOrder(1);
        return BuildersKt.withContext(Dispatchers.getIO(), new CardiovascularRepository$fetchCardiovascularCardData$2(dataReadOption, null), continuation);
    }

    @Nullable
    public final Object b(@Nullable Long l, int i, @NotNull Continuation<? super List<? extends AssessmentRecord>> continuation) {
        DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
        dataReadOptionV2.setSsoid(bm.a().getSsoid());
        dataReadOptionV2.setStartTime(0L);
        dataReadOptionV2.setEndTime(l != null ? l.longValue() : System.currentTimeMillis());
        dataReadOptionV2.setDataTable(1051);
        dataReadOptionV2.setSortOrder(1);
        dataReadOptionV2.setCount(i);
        dataReadOptionV2.setIntConditionArray(ny2.a.a());
        return BuildersKt.withContext(fw8.a.e(), new CardiovascularRepository$queryQuicklyCheckUpDataList$2(dataReadOptionV2, null), continuation);
    }

    @Nullable
    public final Object d(@NotNull String str, @NotNull Continuation<? super List<? extends ECGRecord>> continuation) {
        f2b.b("CardiovascularRepository requestEcgData() ecgId=" + str);
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1012);
        dataReadOption.setDataId(str);
        return BuildersKt.withContext(Dispatchers.getIO(), new CardiovascularRepository$requestEcgRecord$2(dataReadOption, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(@NotNull Continuation<? super Map<String, String>> continuation) {
        CardiovascularRepository$requestUserInfo$1 cardiovascularRepository$requestUserInfo$1;
        String birthday;
        String weight;
        String sex;
        if (continuation instanceof CardiovascularRepository$requestUserInfo$1) {
            cardiovascularRepository$requestUserInfo$1 = (CardiovascularRepository$requestUserInfo$1) continuation;
            int i = cardiovascularRepository$requestUserInfo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cardiovascularRepository$requestUserInfo$1.label = i - Integer.MIN_VALUE;
            } else {
                cardiovascularRepository$requestUserInfo$1 = new CardiovascularRepository$requestUserInfo$1(this, continuation);
            }
        }
        Object objC = cardiovascularRepository$requestUserInfo$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cardiovascularRepository$requestUserInfo$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            ocd<CommonBackBean> ocdVarH0 = SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).h0(oc0.b());
            Intrinsics.checkNotNullExpressionValue(ocdVarH0, "observeOn(...)");
            cardiovascularRepository$requestUserInfo$1.label = 1;
            objC = qeh.c(ocdVarH0, cardiovascularRepository$requestUserInfo$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        String str = null;
        if (commonBackBean == null || commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) {
            birthday = null;
            weight = null;
            sex = null;
        } else {
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<com.heytap.databaseengine.model.UserInfo>");
            ArrayList arrayList = (ArrayList) obj;
            if (CollectionsKt.getOrNull(arrayList, 0) != null) {
                UserInfo userInfo = (UserInfo) arrayList.get(0);
                String height = userInfo.getHeight();
                weight = userInfo.getWeight();
                sex = userInfo.getSex();
                birthday = userInfo.getBirthday();
                kc9 kc9Var = kc9.a;
                if (kc9Var.e()) {
                    height = null;
                }
                if (kc9Var.f()) {
                    weight = null;
                }
                if (kc9Var.d()) {
                    sex = null;
                }
                if (kc9Var.c()) {
                    birthday = null;
                }
                str = height;
            }
        }
        return MapsKt.mapOf(TuplesKt.to(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, str), TuplesKt.to("weight", weight), TuplesKt.to(DBTableConstants.DBFamilyMemberInfoTable.SEX, sex), TuplesKt.to("birth", birthday));
    }
}
