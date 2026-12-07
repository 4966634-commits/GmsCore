package com.heytap.health.dataShare.strava.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.dataShare.strava.data.utils.AccessTokenUtil;
import com.heytap.health.dataShare.strava.data.utils.EncodeActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.yv0;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/STWorkoutStore;", "Lcom/heytap/health/dataShare/strava/data/IStravaStore;", "<init>", "()V", "insert", "", "startTimestamp", "", "endTimestamp", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class STWorkoutStore implements IStravaStore {
    public static final int $stable = 0;

    @NotNull
    private static final String TAG = "ST_STWorkoutStore";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.strava.data.STWorkoutStore", f = "STWorkoutStore.kt", i = {0, 0}, l = {41}, m = "insert", n = {"startTimestamp", "endTimestamp"}, s = {"J$0", "J$1"})
    /* renamed from: com.heytap.health.dataShare.strava.data.STWorkoutStore$insert$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return STWorkoutStore.this.insert(0L, 0L, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.dataShare.strava.data.IStravaStore
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object insert(long j, long j2, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object at = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(at);
            AccessTokenUtil.Companion companion = AccessTokenUtil.INSTANCE;
            anonymousClass1.J$0 = j;
            anonymousClass1.J$1 = j2;
            anonymousClass1.label = 1;
            at = companion.getAT(anonymousClass1);
            if (at == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = anonymousClass1.J$1;
            j = anonymousClass1.J$0;
            ResultKt.throwOnFailure(at);
        }
        final String str = (String) at;
        if (str.length() == 0) {
            return Unit.INSTANCE;
        }
        f2b.o(TAG, "fetch onetime sport data begin");
        if (j2 - j > 2678400000L) {
            f2b.o(TAG, "read data time range more than 31 days! change start time");
            j = j2 - 2678400000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1004);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new yv0<CommonBackBean>() { // from class: com.heytap.health.dataShare.strava.data.STWorkoutStore.insert.2
            @Override // com.oplus.aiunit.vision.yv0
            public void next(CommonBackBean result) throws InterruptedException {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.getObj() == null) {
                    f2b.o(STWorkoutStore.TAG, "fetched null");
                    return;
                }
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.OneTimeSport>");
                List<OneTimeSport> list = (List) obj;
                f2b.o(STWorkoutStore.TAG, "data size:" + list.size());
                for (OneTimeSport oneTimeSport : list) {
                    String[] PHONE_DEVICE = o56.j;
                    Intrinsics.checkNotNullExpressionValue(PHONE_DEVICE, "PHONE_DEVICE");
                    if (ArraysKt.contains(PHONE_DEVICE, oneTimeSport.getDeviceType())) {
                        f2b.v(STWorkoutStore.TAG, "data not from wearable devices");
                    } else {
                        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSport.getMetaData(), SportMetaData.class);
                        if (sportMetaData != null) {
                            if (oneTimeSport.getStartTimestamp() <= 0) {
                                f2b.v(STWorkoutStore.TAG, "data's start time should > 0");
                            } else {
                                if (oneTimeSport.getEndTimestamp() <= oneTimeSport.getStartTimestamp()) {
                                    f2b.v(STWorkoutStore.TAG, "end time should > start time");
                                    oneTimeSport.setEndTimestamp(oneTimeSport.getStartTimestamp() + sportMetaData.getTotalTime());
                                }
                                EncodeActivity.INSTANCE.createTimeBasedActivity(oneTimeSport);
                            }
                        }
                    }
                }
                BuildersKt__BuildersKt.runBlocking$default(null, new STWorkoutStore$insert$2$next$1(str, null), 1, null);
            }
        });
        return Unit.INSTANCE;
    }
}
