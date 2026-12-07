package com.heytap.health.dataShare.strava;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.base.router.health.IStravaShareService;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.dataShare.strava.data.IStravaStore;
import com.heytap.health.dataShare.strava.data.utils.AccessTokenUtil;
import com.heytap.health.dataShare.strava.data.utils.EncodeActivity;
import com.heytap.health.dataShare.strava.data.utils.UploadFilesToStrava;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.x1q;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/health/StravaDataManager")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0016\u0010\u000f\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/dataShare/strava/StravaDataManager;", "Lcom/heytap/health/base/router/health/IStravaShareService;", "<init>", "()V", "mContext", "Landroid/content/Context;", "insertAllData", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertData", "type", "", "startTime", "", "endTime", "insertOneTimeSportData", "oneTimeSportList", "", "Lcom/heytap/databaseengine/model/OneTimeSport;", "init", "context", "TransportDataType", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StravaDataManager implements IStravaShareService {
    private static final long GLOBAL_SYNC_START_TIME = 1546272000000L;

    @NotNull
    private static final String TAG = "ST_StravaDataManager";
    private Context mContext;
    public static final int $stable = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/dataShare/strava/StravaDataManager$TransportDataType;", "", "<init>", "(Ljava/lang/String;I)V", "WORKOUT", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TransportDataType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TransportDataType[] $VALUES;
        public static final TransportDataType WORKOUT = new TransportDataType("WORKOUT", 0);

        private static final /* synthetic */ TransportDataType[] $values() {
            return new TransportDataType[]{WORKOUT};
        }

        static {
            TransportDataType[] transportDataTypeArr$values = $values();
            $VALUES = transportDataTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(transportDataTypeArr$values);
        }

        private TransportDataType(String str, int i) {
        }

        @NotNull
        public static EnumEntries<TransportDataType> getEntries() {
            return $ENTRIES;
        }

        public static TransportDataType valueOf(String str) {
            return (TransportDataType) Enum.valueOf(TransportDataType.class, str);
        }

        public static TransportDataType[] values() {
            return (TransportDataType[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.strava.StravaDataManager", f = "StravaDataManager.kt", i = {0, 0}, l = {48}, m = "insertAllData", n = {"dataTypes", "type"}, s = {"L$0", "L$1"})
    /* renamed from: com.heytap.health.dataShare.strava.StravaDataManager$insertAllData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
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
            return StravaDataManager.this.insertAllData(this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.strava.StravaDataManager$insertData$1", f = "StravaDataManager.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.dataShare.strava.StravaDataManager$insertData$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $endTime;
        final /* synthetic */ long $startTime;
        final /* synthetic */ int $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11421(int i, long j, long j2, Continuation<? super C11421> continuation) {
            super(2, continuation);
            this.$type = i;
            this.$startTime = j;
            this.$endTime = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11421(this.$type, this.$startTime, this.$endTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IStravaStore dataStore = StravaDataStoreFactory.INSTANCE.getDataStore(StravaDataTypeConverter.INSTANCE.getOrDefault(this.$type));
                if (dataStore == null) {
                    return null;
                }
                long j = this.$startTime;
                long j2 = this.$endTime;
                this.label = 1;
                if (dataStore.insert(j, j2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.strava.StravaDataManager$insertOneTimeSportData$1", f = "StravaDataManager.kt", i = {1}, l = {80, 84}, m = "invokeSuspend", n = {"accessToken"}, s = {"L$0"})
    /* renamed from: com.heytap.health.dataShare.strava.StravaDataManager$insertOneTimeSportData$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<OneTimeSport> $oneTimeSportList;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11431(List<OneTimeSport> list, Continuation<? super C11431> continuation) {
            super(2, continuation);
            this.$oneTimeSportList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11431(this.$oneTimeSportList, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00c8, code lost:
        
            if (r1.uploadFiles(r11, r10) == r0) goto L35;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                for (OneTimeSport oneTimeSport : this.$oneTimeSportList) {
                    String[] PHONE_DEVICE = o56.j;
                    Intrinsics.checkNotNullExpressionValue(PHONE_DEVICE, "PHONE_DEVICE");
                    if (ArraysKt.contains(PHONE_DEVICE, oneTimeSport.getDeviceType())) {
                        f2b.v(StravaDataManager.TAG, "data not from wearable devices");
                    } else {
                        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSport.getMetaData(), SportMetaData.class);
                        if (sportMetaData != null) {
                            if (oneTimeSport.getStartTimestamp() <= 0) {
                                f2b.v(StravaDataManager.TAG, "data's start time should > 0");
                            } else {
                                if (oneTimeSport.getStartTimestamp() <= oneTimeSport.getStartTimestamp()) {
                                    f2b.v(StravaDataManager.TAG, "end time should > start time");
                                    oneTimeSport.setEndTimestamp(oneTimeSport.getStartTimestamp() + sportMetaData.getTotalTime());
                                }
                                oneTimeSport.setData(x1q.c(oneTimeSport.getData()));
                                EncodeActivity.INSTANCE.createTimeBasedActivity(oneTimeSport);
                            }
                        }
                    }
                }
                f2b.o(StravaDataManager.TAG, "insertOneTimeSportData uploadFilesToStrava");
                AccessTokenUtil.Companion companion = AccessTokenUtil.INSTANCE;
                this.label = 1;
                obj = companion.getAT(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) obj;
            if (str.length() == 0) {
                return Unit.INSTANCE;
            }
            UploadFilesToStrava.Companion companion2 = UploadFilesToStrava.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0058 -> B:23:0x007c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0078 -> B:22:0x007a). Please report as a decompilation issue!!! */
    @Override // com.heytap.health.base.router.health.IStravaShareService
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object insertAllData(@NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        TransportDataType[] transportDataTypeArrValues;
        int length;
        int i;
        AnonymousClass1 anonymousClass12;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o(TAG, "insertAllData");
            transportDataTypeArrValues = TransportDataType.values();
            length = transportDataTypeArrValues.length;
            i = 0;
            anonymousClass12 = anonymousClass1;
            if (i >= length) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = anonymousClass1.I$1;
            i = anonymousClass1.I$0;
            TransportDataType[] transportDataTypeArr = (TransportDataType[]) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            anonymousClass12 = anonymousClass1;
            transportDataTypeArrValues = transportDataTypeArr;
            i++;
            if (i >= length) {
                return Unit.INSTANCE;
            }
            TransportDataType transportDataType = transportDataTypeArrValues[i];
            IStravaStore dataStore = StravaDataStoreFactory.INSTANCE.getDataStore(transportDataType);
            if (dataStore != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                anonymousClass12.L$0 = transportDataTypeArrValues;
                anonymousClass12.L$1 = SpillingKt.nullOutSpilledVariable(transportDataType);
                anonymousClass12.I$0 = i;
                anonymousClass12.I$1 = length;
                anonymousClass12.label = 1;
                if (dataStore.insert(1546272000000L, jCurrentTimeMillis, anonymousClass12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                transportDataTypeArr = transportDataTypeArrValues;
                anonymousClass1 = anonymousClass12;
                anonymousClass12 = anonymousClass1;
                transportDataTypeArrValues = transportDataTypeArr;
            }
            i++;
            if (i >= length) {
            }
        }
    }

    public void insertData(int type, long startTime, long endTime) throws InterruptedException {
        f2b.o(TAG, "insertData");
        BuildersKt__BuildersKt.runBlocking$default(null, new C11421(type, startTime, endTime, null), 1, null);
    }

    @Override // com.heytap.health.base.router.health.IStravaShareService
    public void insertOneTimeSportData(@NotNull List<OneTimeSport> oneTimeSportList) throws InterruptedException {
        Intrinsics.checkNotNullParameter(oneTimeSportList, "oneTimeSportList");
        f2b.o(TAG, "insertOneTimeSportData");
        BuildersKt__BuildersKt.runBlocking$default(null, new C11431(oneTimeSportList, null), 1, null);
    }
}
