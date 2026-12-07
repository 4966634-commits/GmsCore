package com.heytap.health.dataShare.healthconnect;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.health.base.router.health.IHCDataShareService;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.dataShare.healthconnect.data.IHCDataStore;
import com.heytap.health.dataShare.healthconnect.data.SyncWorkoutDataToHC;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.x1q;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/health/HealthConnectDataManager")
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u000e\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\fJ \u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u001e\u0010\u0013\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/HealthConnectDataManager;", "Lcom/heytap/health/base/router/health/IHCDataShareService;", "<init>", "()V", "mContext", "Landroid/content/Context;", "checkAvailability", "", "context", "revokeAllPermissions", "", "insertAllData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertData", "type", "", "startTime", "", "endTime", "insertOneTimeSportData", "oneTimeSportList", "", "Lcom/heytap/databaseengine/model/OneTimeSport;", "dataMaxEndTimestamp", "init", "TransportDataType", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HealthConnectDataManager implements IHCDataShareService {
    private static final long GLOBAL_SYNC_START_TIME = 1546272000000L;

    @NotNull
    private static final String TAG = "HC_HealthConnectDataManager";
    private Context mContext;
    public static final int $stable = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/HealthConnectDataManager$TransportDataType;", "", "<init>", "(Ljava/lang/String;I)V", HeytapHealthParams.DAILY_ACTIVITY, HeytapHealthParams.HEART_RATE, HeytapHealthParams.SLEEP, "OXYGEN_SATURATION", "HEIGHT", "WEIGHT", "HRV", "RESPIRATORY_RATE", "WORKOUT", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TransportDataType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TransportDataType[] $VALUES;
        public static final TransportDataType DAILY_ACTIVITY = new TransportDataType(HeytapHealthParams.DAILY_ACTIVITY, 0);
        public static final TransportDataType HEART_RATE = new TransportDataType(HeytapHealthParams.HEART_RATE, 1);
        public static final TransportDataType SLEEP = new TransportDataType(HeytapHealthParams.SLEEP, 2);
        public static final TransportDataType OXYGEN_SATURATION = new TransportDataType("OXYGEN_SATURATION", 3);
        public static final TransportDataType HEIGHT = new TransportDataType("HEIGHT", 4);
        public static final TransportDataType WEIGHT = new TransportDataType("WEIGHT", 5);
        public static final TransportDataType HRV = new TransportDataType("HRV", 6);
        public static final TransportDataType RESPIRATORY_RATE = new TransportDataType("RESPIRATORY_RATE", 7);
        public static final TransportDataType WORKOUT = new TransportDataType("WORKOUT", 8);

        private static final /* synthetic */ TransportDataType[] $values() {
            return new TransportDataType[]{DAILY_ACTIVITY, HEART_RATE, SLEEP, OXYGEN_SATURATION, HEIGHT, WEIGHT, HRV, RESPIRATORY_RATE, WORKOUT};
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
    @DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.HealthConnectDataManager", f = "HealthConnectDataManager.kt", i = {0, 0, 0}, l = {103}, m = "insertAllData", n = {"dataTypes", "type", "time"}, s = {"L$0", "L$1", "J$0"})
    /* renamed from: com.heytap.health.dataShare.healthconnect.HealthConnectDataManager$insertAllData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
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
            return HealthConnectDataManager.this.insertAllData(this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.HealthConnectDataManager$insertData$1", f = "HealthConnectDataManager.kt", i = {0}, l = {121}, m = "invokeSuspend", n = {"time"}, s = {"J$0"})
    /* renamed from: com.heytap.health.dataShare.healthconnect.HealthConnectDataManager$insertData$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $endTime;
        final /* synthetic */ long $startTime;
        final /* synthetic */ int $type;
        long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11371(int i, long j, long j2, Continuation<? super C11371> continuation) {
            super(2, continuation);
            this.$type = i;
            this.$startTime = j;
            this.$endTime = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HealthConnectDataManager.this.new C11371(this.$type, this.$startTime, this.$endTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MultiProgressDataStoreRepository.Companion aVar = MultiProgressDataStoreRepository.INSTANCE;
                Context context = HealthConnectDataManager.this.mContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context = null;
                }
                long jM = aVar.a(context, "hearth_connect_sp").m(String.valueOf(this.$type), System.currentTimeMillis() - 2592000000L);
                f2b.o(HealthConnectDataManager.TAG, "type:" + this.$type + ", time:" + jM + ", start:" + this.$startTime);
                IHCDataStore dataStore = HCDataStoreFactory.INSTANCE.getDataStore(HCDataTypeConverter.INSTANCE.getOrDefault(this.$type));
                if (dataStore == null) {
                    return null;
                }
                HealthConnectClient.Companion companion = HealthConnectClient.INSTANCE;
                Context context2 = HealthConnectDataManager.this.mContext;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context2 = null;
                }
                HealthConnectClient orCreate$default = HealthConnectClient.Companion.getOrCreate$default(companion, context2, null, 2, null);
                long jCoerceAtMost = RangesKt.coerceAtMost(this.$startTime, jM);
                long j = this.$endTime;
                this.J$0 = jM;
                this.label = 1;
                if (dataStore.insert(orCreate$default, jCoerceAtMost, j, this) == coroutine_suspended) {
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
            return ((C11371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.HealthConnectDataManager$insertOneTimeSportData$1", f = "HealthConnectDataManager.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.dataShare.healthconnect.HealthConnectDataManager$insertOneTimeSportData$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $dataMaxEndTimestamp;
        final /* synthetic */ List<OneTimeSport> $oneTimeSportList;
        int label;
        final /* synthetic */ HealthConnectDataManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C11381(List<? extends OneTimeSport> list, HealthConnectDataManager healthConnectDataManager, long j, Continuation<? super C11381> continuation) {
            super(2, continuation);
            this.$oneTimeSportList = list;
            this.this$0 = healthConnectDataManager;
            this.$dataMaxEndTimestamp = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11381(this.$oneTimeSportList, this.this$0, this.$dataMaxEndTimestamp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                for (OneTimeSport oneTimeSport : this.$oneTimeSportList) {
                    oneTimeSport.setData(x1q.c(oneTimeSport.getData()));
                }
                f2b.o(HealthConnectDataManager.TAG, "sync data to HC");
                SyncWorkoutDataToHC.Companion companion = SyncWorkoutDataToHC.INSTANCE;
                HealthConnectClient.Companion companion2 = HealthConnectClient.INSTANCE;
                Context context = this.this$0.mContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context = null;
                }
                HealthConnectClient orCreate$default = HealthConnectClient.Companion.getOrCreate$default(companion2, context, null, 2, null);
                List<OneTimeSport> list = this.$oneTimeSportList;
                long j = this.$dataMaxEndTimestamp;
                this.label = 1;
                if (companion.syncWorkoutToHc(orCreate$default, list, j, this) == coroutine_suspended) {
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
            return ((C11381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.HealthConnectDataManager$revokeAllPermissions$1", f = "HealthConnectDataManager.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.dataShare.healthconnect.HealthConnectDataManager$revokeAllPermissions$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11391(Context context, Continuation<? super C11391> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11391(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PermissionController permissionController = HealthConnectClient.Companion.getOrCreate$default(HealthConnectClient.INSTANCE, this.$context, null, 2, null).getPermissionController();
                this.label = 1;
                if (permissionController.revokeAllPermissions(this) == coroutine_suspended) {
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
            return ((C11391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public boolean checkAvailability(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            int sdkStatus$default = HealthConnectClient.Companion.getSdkStatus$default(HealthConnectClient.INSTANCE, context, null, 2, null);
            f2b.o(TAG, "sdk status" + sdkStatus$default);
            if (sdkStatus$default == 1) {
                return false;
            }
            if (sdkStatus$default == 2) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setPackage("com.android.vending");
                intent.setData(Uri.parse("market://details?id=com.google.android.apps.healthdata&url=healthconnect%3A%2F%2Fonboarding"));
                intent.putExtra("overlay", true);
                intent.putExtra("callerId", context.getPackageName());
                context.startActivity(intent);
            }
            return true;
        } catch (Exception e) {
            f2b.g(TAG, "checkAvailability e:" + e.getMessage());
            return false;
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:12:0x003b, B:28:0x0071, B:30:0x0079, B:31:0x007d, B:33:0x009e, B:35:0x00a4, B:36:0x00a8, B:19:0x0050, B:21:0x0056, B:22:0x005a, B:24:0x0061, B:26:0x0069), top: B:47:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00d8 -> B:40:0x00db). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00de -> B:41:0x00dc). Please report as a decompilation issue!!! */
    @Override // com.heytap.health.base.router.health.IHCDataShareService
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object insertAllData(@NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        TransportDataType[] transportDataTypeArrValues;
        int length;
        int i;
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
        int i4 = 2;
        String str = "mContext";
        try {
        } catch (Exception e) {
            f2b.g(TAG, "insertAllData e:" + e.getMessage());
        }
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            HealthConnectClient.Companion companion = HealthConnectClient.INSTANCE;
            Context context = this.mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            if (HealthConnectClient.Companion.getSdkStatus$default(companion, context, null, 2, null) != 3) {
                f2b.o(TAG, "sdk is unavailable");
                return Unit.INSTANCE;
            }
            transportDataTypeArrValues = TransportDataType.values();
            length = transportDataTypeArrValues.length;
            i = 0;
            if (i < length) {
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        length = anonymousClass1.I$1;
        i = anonymousClass1.I$0;
        TransportDataType[] transportDataTypeArr = (TransportDataType[]) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        String str2 = "mContext";
        transportDataTypeArrValues = transportDataTypeArr;
        i++;
        str = str2;
        i4 = 2;
        if (i < length) {
            TransportDataType transportDataType = transportDataTypeArrValues[i];
            MultiProgressDataStoreRepository.Companion aVar = MultiProgressDataStoreRepository.INSTANCE;
            Context context2 = this.mContext;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                context2 = null;
            }
            long jM = aVar.a(context2, "hearth_connect_sp").m(String.valueOf(HCDataTypeConverter.INSTANCE.getTableOrDefault(transportDataType)), 1546272000000L);
            IHCDataStore dataStore = HCDataStoreFactory.INSTANCE.getDataStore(transportDataType);
            if (dataStore != null) {
                HealthConnectClient.Companion companion2 = HealthConnectClient.INSTANCE;
                Context context3 = this.mContext;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                    context3 = null;
                }
                HealthConnectClient orCreate$default = HealthConnectClient.Companion.getOrCreate$default(companion2, context3, null, i4, null);
                str2 = str;
                long jCoerceAtMost = RangesKt.coerceAtMost(1546272000000L, jM);
                long jCurrentTimeMillis = System.currentTimeMillis();
                anonymousClass1.L$0 = transportDataTypeArrValues;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(transportDataType);
                anonymousClass1.I$0 = i;
                anonymousClass1.I$1 = length;
                anonymousClass1.J$0 = jM;
                anonymousClass1.label = 1;
                AnonymousClass1 anonymousClass12 = anonymousClass1;
                if (dataStore.insert(orCreate$default, jCoerceAtMost, jCurrentTimeMillis, anonymousClass12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                transportDataTypeArr = transportDataTypeArrValues;
                anonymousClass1 = anonymousClass12;
                transportDataTypeArrValues = transportDataTypeArr;
                i++;
                str = str2;
                i4 = 2;
                if (i < length) {
                }
            } else {
                str2 = str;
                i++;
                str = str2;
                i4 = 2;
                if (i < length) {
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.router.health.IHCDataShareService
    public synchronized void insertData(int type, long startTime, long endTime) {
        try {
            HealthConnectClient.Companion companion = HealthConnectClient.INSTANCE;
            Context context = this.mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            if (HealthConnectClient.Companion.getSdkStatus$default(companion, context, null, 2, null) != 3) {
                f2b.o(TAG, "sdk is unavailable");
            } else {
                BuildersKt__BuildersKt.runBlocking$default(null, new C11371(type, startTime, endTime, null), 1, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.heytap.health.base.router.health.IHCDataShareService
    public synchronized void insertOneTimeSportData(@NotNull List<? extends OneTimeSport> oneTimeSportList, long dataMaxEndTimestamp) throws Throwable {
        HealthConnectDataManager healthConnectDataManager;
        Throwable th;
        try {
            try {
                Intrinsics.checkNotNullParameter(oneTimeSportList, "oneTimeSportList");
                HealthConnectClient.Companion companion = HealthConnectClient.INSTANCE;
                Context context = this.mContext;
                if (context == null) {
                    try {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context = null;
                    } catch (Throwable th2) {
                        th = th2;
                        healthConnectDataManager = this;
                        throw th;
                    }
                }
                if (HealthConnectClient.Companion.getSdkStatus$default(companion, context, null, 2, null) != 3) {
                    f2b.o(TAG, "sdk is unavailable");
                } else {
                    BuildersKt__BuildersKt.runBlocking$default(null, new C11381(oneTimeSportList, this, dataMaxEndTimestamp, null), 1, null);
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            healthConnectDataManager = this;
            th = th;
            throw th;
        }
    }

    public void revokeAllPermissions(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (HealthConnectClient.Companion.getSdkStatus$default(HealthConnectClient.INSTANCE, context, null, 2, null) != 3) {
                f2b.o(TAG, "sdk is unavailable");
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C11391(context, null), 3, null);
            }
        } catch (Exception e) {
            f2b.g(TAG, "revokeAllPermissions e:" + e.getMessage());
        }
    }
}
