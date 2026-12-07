package androidx.health.connect.client.impl;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.aggregate.AggregationResult;
import androidx.health.connect.client.aggregate.AggregationResultGroupedByDuration;
import androidx.health.connect.client.aggregate.AggregationResultGroupedByPeriod;
import androidx.health.connect.client.impl.converters.aggregate.ProtoToAggregateDataRowKt;
import androidx.health.connect.client.impl.converters.datatype.DataTypeConverterKt;
import androidx.health.connect.client.impl.converters.datatype.DataTypeIdPairConverterKt;
import androidx.health.connect.client.impl.converters.records.ProtoToRecordConvertersKt;
import androidx.health.connect.client.impl.converters.records.RecordToProtoConvertersKt;
import androidx.health.connect.client.impl.converters.request.AggregateRequestToProtoKt;
import androidx.health.connect.client.impl.converters.request.DeleteDataRangeRequestToProtoKt;
import androidx.health.connect.client.impl.converters.request.ReadDataRangeRequestToProtoKt;
import androidx.health.connect.client.impl.converters.request.ReadDataRequestToProtoKt;
import androidx.health.connect.client.impl.converters.response.ProtoToChangesResponseKt;
import androidx.health.connect.client.impl.converters.response.ProtoToReadRecordsResponseKt;
import androidx.health.connect.client.permission.HealthPermission;
import androidx.health.connect.client.records.Record;
import androidx.health.connect.client.records.metadata.DataOrigin;
import androidx.health.connect.client.request.AggregateGroupByDurationRequest;
import androidx.health.connect.client.request.AggregateGroupByPeriodRequest;
import androidx.health.connect.client.request.AggregateRequest;
import androidx.health.connect.client.request.ChangesTokenRequest;
import androidx.health.connect.client.request.ReadRecordsRequest;
import androidx.health.connect.client.response.ChangesResponse;
import androidx.health.connect.client.response.InsertRecordsResponse;
import androidx.health.connect.client.response.ReadRecordResponse;
import androidx.health.connect.client.response.ReadRecordsResponse;
import androidx.health.connect.client.time.TimeRangeFilter;
import androidx.health.platform.client.HealthDataAsyncClient;
import androidx.health.platform.client.impl.logger.Logger;
import androidx.health.platform.client.proto.DataProto;
import androidx.health.platform.client.proto.PermissionProto;
import androidx.health.platform.client.proto.RequestProto;
import androidx.health.platform.client.proto.ResponseProto;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.dwa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.guava.ListenableFutureKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u000e\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\u0006\u0010\u000e\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018J&\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J:\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020)H\u0096@¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070,H\u0096@¢\u0006\u0002\u0010-J\u001c\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006H\u0096@¢\u0006\u0002\u00101J4\u00102\u001a\b\u0012\u0004\u0012\u0002H403\"\b\b\u0000\u00104*\u00020\u001d2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H40\u001c2\u0006\u00105\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u00106J,\u00107\u001a\b\u0012\u0004\u0012\u0002H408\"\b\b\u0000\u00104*\u00020\u001d2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H409H\u0096@¢\u0006\u0002\u0010:J\u000e\u0010;\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010-J\u001c\u0010<\u001a\u00020\u001a2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006H\u0096@¢\u0006\u0002\u00101J\"\u0010=\u001a\u0002H4\"\u0004\b\u0000\u001042\f\u0010>\u001a\b\u0012\u0004\u0012\u0002H40?H\u0082\b¢\u0006\u0002\u0010@R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006A"}, d2 = {"Landroidx/health/connect/client/impl/HealthConnectClientImpl;", "Landroidx/health/connect/client/HealthConnectClient;", "Landroidx/health/connect/client/PermissionController;", "delegate", "Landroidx/health/platform/client/HealthDataAsyncClient;", "allPermissions", "", "", "(Landroidx/health/platform/client/HealthDataAsyncClient;Ljava/util/List;)V", "permissionController", "getPermissionController", "()Landroidx/health/connect/client/PermissionController;", "aggregate", "Landroidx/health/connect/client/aggregate/AggregationResult;", "request", "Landroidx/health/connect/client/request/AggregateRequest;", "(Landroidx/health/connect/client/request/AggregateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aggregateGroupByDuration", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration;", "Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;", "(Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aggregateGroupByPeriod", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByPeriod;", "Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;", "(Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRecords", "", "recordType", "Lkotlin/reflect/KClass;", "Landroidx/health/connect/client/records/Record;", "timeRangeFilter", "Landroidx/health/connect/client/time/TimeRangeFilter;", "(Lkotlin/reflect/KClass;Landroidx/health/connect/client/time/TimeRangeFilter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordIdsList", "clientRecordIdsList", "(Lkotlin/reflect/KClass;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChanges", "Landroidx/health/connect/client/response/ChangesResponse;", "changesToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChangesToken", "Landroidx/health/connect/client/request/ChangesTokenRequest;", "(Landroidx/health/connect/client/request/ChangesTokenRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGrantedPermissions", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertRecords", "Landroidx/health/connect/client/response/InsertRecordsResponse;", "records", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readRecord", "Landroidx/health/connect/client/response/ReadRecordResponse;", ExifInterface.GPS_DIRECTION_TRUE, "recordId", "(Lkotlin/reflect/KClass;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readRecords", "Landroidx/health/connect/client/response/ReadRecordsResponse;", "Landroidx/health/connect/client/request/ReadRecordsRequest;", "(Landroidx/health/connect/client/request/ReadRecordsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeAllPermissions", "updateRecords", "wrapRemoteException", "function", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthConnectClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthConnectClientImpl.kt\nandroidx/health/connect/client/impl/HealthConnectClientImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,287:1\n274#1,2:294\n276#1,8:304\n274#1,10:312\n274#1,2:322\n276#1,8:328\n274#1,2:336\n276#1,8:342\n274#1,10:350\n274#1,10:360\n274#1,10:370\n274#1,2:380\n276#1,8:390\n274#1,10:398\n274#1,10:408\n274#1,10:418\n274#1,10:428\n274#1,10:442\n76#2:288\n96#2,5:289\n1549#3:296\n1620#3,3:297\n1549#3:300\n1620#3,3:301\n1549#3:324\n1620#3,3:325\n1549#3:338\n1620#3,3:339\n1549#3:382\n1620#3,3:383\n1549#3:386\n1620#3,3:387\n1549#3:438\n1620#3,3:439\n1549#3:452\n1620#3,3:453\n*S KotlinDebug\n*F\n+ 1 HealthConnectClientImpl.kt\nandroidx/health/connect/client/impl/HealthConnectClientImpl\n*L\n85#1:294,2\n85#1:304,8\n106#1:312,10\n117#1:322,2\n117#1:328,8\n125#1:336,2\n125#1:342,8\n136#1:350,10\n154#1:360,10\n166#1:370,10\n176#1:380,2\n176#1:390,8\n199#1:398,10\n220#1:408,10\n230#1:418,10\n243#1:428,10\n258#1:442,10\n71#1:288\n71#1:289,5\n89#1:296\n89#1:297,3\n95#1:300\n95#1:301,3\n118#1:324\n118#1:325,3\n126#1:338\n126#1:339,3\n180#1:382\n180#1:383,3\n182#1:386\n182#1:387,3\n246#1:438\n246#1:439,3\n261#1:452\n261#1:453,3\n*E\n"})
/* loaded from: classes5.dex */
public final class HealthConnectClientImpl implements HealthConnectClient, PermissionController {

    @NotNull
    private final List<String> allPermissions;

    @NotNull
    private final HealthDataAsyncClient delegate;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE}, m = "aggregate", n = {}, s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$aggregate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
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
            return HealthConnectClientImpl.this.aggregate(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {Proto.SyncEventMessage.OUTFIT_WF_VERSION_FIELD_NUMBER}, m = "aggregateGroupByDuration", n = {}, s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByDuration$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10111 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C10111(Continuation<? super C10111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.aggregateGroupByDuration(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {259}, m = "aggregateGroupByPeriod", n = {}, s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByPeriod$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C10121(Continuation<? super C10121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.aggregateGroupByPeriod(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0, 0}, l = {142}, m = "deleteRecords", n = {"recordIdsList", "clientRecordIdsList"}, s = {"L$0", "L$1"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10131 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C10131(Continuation<? super C10131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.deleteRecords(null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {156}, m = "deleteRecords", n = {}, s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$3, reason: invalid class name */
    public static final class AnonymousClass3 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.deleteRecords(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0}, l = {206}, m = "getChanges", n = {"changesToken"}, s = {"L$0"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$getChanges$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10141 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C10141(Continuation<? super C10141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.getChanges(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE}, m = "getChangesToken", n = {}, s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$getChangesToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10151 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C10151(Continuation<? super C10151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.getChangesToken(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0}, l = {94}, m = "getGrantedPermissions", n = {"this"}, s = {"L$0"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$getGrantedPermissions$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C10161(Continuation<? super C10161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.getGrantedPermissions(this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0}, l = {118}, m = "insertRecords", n = {"records"}, s = {"L$0"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$insertRecords$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10171 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C10171(Continuation<? super C10171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.insertRecords(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0}, l = {167}, m = "readRecord", n = {"recordId"}, s = {"L$0"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$readRecord$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10181<T extends Record> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C10181(Continuation<? super C10181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.readRecord(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {221}, m = "readRecords", n = {}, s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$readRecords$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10191<T extends Record> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C10191(Continuation<? super C10191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.readRecords(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {107}, m = "revokeAllPermissions", n = {}, s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$revokeAllPermissions$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10201 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C10201(Continuation<? super C10201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.revokeAllPermissions(this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0}, l = {126}, m = "updateRecords", n = {"records"}, s = {"L$0"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$updateRecords$1, reason: invalid class name and case insensitive filesystem */
    public static final class C10211 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C10211(Continuation<? super C10211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.updateRecords(null, this);
        }
    }

    public HealthConnectClientImpl(@NotNull HealthDataAsyncClient delegate, @NotNull List<String> allPermissions) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(allPermissions, "allPermissions");
        this.delegate = delegate;
        this.allPermissions = allPermissions;
    }

    private final <T> T wrapRemoteException(Function0<? extends T> function) throws Throwable {
        try {
            return function.invoke();
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object aggregate(@NotNull AggregateRequest aggregateRequest, @NotNull Continuation<? super AggregationResult> continuation) throws Throwable {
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
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                dwa<ResponseProto.AggregateDataResponse> dwaVarAggregate = this.delegate.aggregate(AggregateRequestToProtoKt.toProto(aggregateRequest));
                anonymousClass1.label = 1;
                objAwait = ListenableFutureKt.await(dwaVarAggregate, anonymousClass1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            List<DataProto.AggregateDataRow> rowsList = ((ResponseProto.AggregateDataResponse) objAwait).getRowsList();
            Intrinsics.checkNotNullExpressionValue(rowsList, "responseProto.rowsList");
            Object objFirst = CollectionsKt.first((List<? extends Object>) rowsList);
            Intrinsics.checkNotNullExpressionValue(objFirst, "responseProto.rowsList.first()");
            AggregationResult aggregationResultRetrieveAggregateDataRow = ProtoToAggregateDataRowKt.retrieveAggregateDataRow((DataProto.AggregateDataRow) objFirst);
            Logger.debug("HealthConnectClient", "Retrieved " + (aggregationResultRetrieveAggregateDataRow.getLongValues$connect_client_release().size() + aggregationResultRetrieveAggregateDataRow.getDoubleValues$connect_client_release().size()) + " metrics.");
            return aggregationResultRetrieveAggregateDataRow;
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object aggregateGroupByDuration(@NotNull AggregateGroupByDurationRequest aggregateGroupByDurationRequest, @NotNull Continuation<? super List<AggregationResultGroupedByDuration>> continuation) throws Throwable {
        C10111 c10111;
        if (continuation instanceof C10111) {
            c10111 = (C10111) continuation;
            int i = c10111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10111.label = i - Integer.MIN_VALUE;
            } else {
                c10111 = new C10111(continuation);
            }
        }
        Object objAwait = c10111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10111.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                dwa<ResponseProto.AggregateDataResponse> dwaVarAggregate = this.delegate.aggregate(AggregateRequestToProtoKt.toProto(aggregateGroupByDurationRequest));
                c10111.label = 1;
                objAwait = ListenableFutureKt.await(dwaVarAggregate, c10111);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            List<DataProto.AggregateDataRow> rowsList = ((ResponseProto.AggregateDataResponse) objAwait).getRowsList();
            Intrinsics.checkNotNullExpressionValue(rowsList, "responseProto.rowsList");
            List<DataProto.AggregateDataRow> list = rowsList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DataProto.AggregateDataRow it : list) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                arrayList.add(ProtoToAggregateDataRowKt.toAggregateDataRowGroupByDuration(it));
            }
            List list2 = CollectionsKt.toList(arrayList);
            Logger.debug("HealthConnectClient", "Retrieved " + list2.size() + " duration aggregation buckets.");
            return list2;
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object aggregateGroupByPeriod(@NotNull AggregateGroupByPeriodRequest aggregateGroupByPeriodRequest, @NotNull Continuation<? super List<AggregationResultGroupedByPeriod>> continuation) throws Throwable {
        C10121 c10121;
        if (continuation instanceof C10121) {
            c10121 = (C10121) continuation;
            int i = c10121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10121.label = i - Integer.MIN_VALUE;
            } else {
                c10121 = new C10121(continuation);
            }
        }
        Object objAwait = c10121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10121.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                dwa<ResponseProto.AggregateDataResponse> dwaVarAggregate = this.delegate.aggregate(AggregateRequestToProtoKt.toProto(aggregateGroupByPeriodRequest));
                c10121.label = 1;
                objAwait = ListenableFutureKt.await(dwaVarAggregate, c10121);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            List<DataProto.AggregateDataRow> rowsList = ((ResponseProto.AggregateDataResponse) objAwait).getRowsList();
            Intrinsics.checkNotNullExpressionValue(rowsList, "responseProto.rowsList");
            List<DataProto.AggregateDataRow> list = rowsList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DataProto.AggregateDataRow it : list) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                arrayList.add(ProtoToAggregateDataRowKt.toAggregateDataRowGroupByPeriod(it));
            }
            List list2 = CollectionsKt.toList(arrayList);
            Logger.debug("HealthConnectClient", "Retrieved " + list2.size() + " period aggregation buckets.");
            return list2;
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object deleteRecords(@NotNull KClass<? extends Record> kClass, @NotNull List<String> list, @NotNull List<String> list2, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C10131 c10131;
        if (continuation instanceof C10131) {
            c10131 = (C10131) continuation;
            int i = c10131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10131.label = i - Integer.MIN_VALUE;
            } else {
                c10131 = new C10131(continuation);
            }
        }
        Object obj = c10131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10131.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                dwa<Unit> dwaVarDeleteData = this.delegate.deleteData(DataTypeIdPairConverterKt.toDataTypeIdPairProtoList(kClass, list), DataTypeIdPairConverterKt.toDataTypeIdPairProtoList(kClass, list2));
                c10131.L$0 = list;
                c10131.L$1 = list2;
                c10131.label = 1;
                if (ListenableFutureKt.await(dwaVarDeleteData, c10131) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) c10131.L$1;
                list = (List) c10131.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Logger.debug("HealthConnectClient", (list.size() + list2.size()) + " records deleted.");
            return Unit.INSTANCE;
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getChanges(@NotNull String str, @NotNull Continuation<? super ChangesResponse> continuation) throws Throwable {
        C10141 c10141;
        if (continuation instanceof C10141) {
            c10141 = (C10141) continuation;
            int i = c10141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10141.label = i - Integer.MIN_VALUE;
            } else {
                c10141 = new C10141(continuation);
            }
        }
        Object objAwait = c10141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10141.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                HealthDataAsyncClient healthDataAsyncClient = this.delegate;
                RequestProto.GetChangesRequest getChangesRequestBuild = RequestProto.GetChangesRequest.newBuilder().setChangesToken(str).build();
                Intrinsics.checkNotNullExpressionValue(getChangesRequestBuild, "newBuilder()\n           …                 .build()");
                dwa<ResponseProto.GetChangesResponse> changes = healthDataAsyncClient.getChanges(getChangesRequestBuild);
                c10141.L$0 = str;
                c10141.label = 1;
                objAwait = ListenableFutureKt.await(changes, c10141);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c10141.L$0;
                ResultKt.throwOnFailure(objAwait);
            }
            ResponseProto.GetChangesResponse getChangesResponse = (ResponseProto.GetChangesResponse) objAwait;
            Logger.debug("HealthConnectClient", "Retrieved changes successful with " + str + ", next token " + getChangesResponse.getNextChangesToken() + '.');
            return ProtoToChangesResponseKt.toChangesResponse(getChangesResponse);
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getChangesToken(@NotNull ChangesTokenRequest changesTokenRequest, @NotNull Continuation<? super String> continuation) throws Throwable {
        C10151 c10151;
        if (continuation instanceof C10151) {
            c10151 = (C10151) continuation;
            int i = c10151.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10151.label = i - Integer.MIN_VALUE;
            } else {
                c10151 = new C10151(continuation);
            }
        }
        Object objAwait = c10151.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10151.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                HealthDataAsyncClient healthDataAsyncClient = this.delegate;
                RequestProto.GetChangesTokenRequest.Builder builderNewBuilder = RequestProto.GetChangesTokenRequest.newBuilder();
                Set<KClass<? extends Record>> recordTypes$connect_client_release = changesTokenRequest.getRecordTypes$connect_client_release();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(recordTypes$connect_client_release, 10));
                Iterator<T> it = recordTypes$connect_client_release.iterator();
                while (it.hasNext()) {
                    arrayList.add(DataTypeConverterKt.toDataType((KClass) it.next()));
                }
                RequestProto.GetChangesTokenRequest.Builder builderAddAllDataType = builderNewBuilder.addAllDataType(arrayList);
                Set<DataOrigin> dataOriginFilters$connect_client_release = changesTokenRequest.getDataOriginFilters$connect_client_release();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(dataOriginFilters$connect_client_release, 10));
                Iterator<T> it2 = dataOriginFilters$connect_client_release.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(DataProto.DataOrigin.newBuilder().setApplicationId(((DataOrigin) it2.next()).getPackageName()).build());
                }
                RequestProto.GetChangesTokenRequest getChangesTokenRequestBuild = builderAddAllDataType.addAllDataOriginFilters(arrayList2).build();
                Intrinsics.checkNotNullExpressionValue(getChangesTokenRequestBuild, "newBuilder()\n           …                 .build()");
                dwa<ResponseProto.GetChangesTokenResponse> changesToken = healthDataAsyncClient.getChangesToken(getChangesTokenRequestBuild);
                c10151.label = 1;
                objAwait = ListenableFutureKt.await(changesToken, c10151);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            String changeToken = ((ResponseProto.GetChangesTokenResponse) objAwait).getChangesToken();
            Logger.debug("HealthConnectClient", "Retrieved change token " + changeToken + '.');
            Intrinsics.checkNotNullExpressionValue(changeToken, "changeToken");
            return changeToken;
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.PermissionController
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getGrantedPermissions(@NotNull Continuation<? super Set<String>> continuation) throws Throwable {
        C10161 c10161;
        if (continuation instanceof C10161) {
            c10161 = (C10161) continuation;
            int i = c10161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10161.label = i - Integer.MIN_VALUE;
            } else {
                c10161 = new C10161(continuation);
            }
        }
        Object objAwait = c10161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10161.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                HealthDataAsyncClient healthDataAsyncClient = this.delegate;
                List<String> list = this.allPermissions;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(PermissionProto.Permission.newBuilder().setPermission((String) it.next()).build());
                }
                dwa<Set<PermissionProto.Permission>> dwaVarFilterGrantedPermissions = healthDataAsyncClient.filterGrantedPermissions(CollectionsKt.toSet(arrayList));
                c10161.L$0 = this;
                c10161.label = 1;
                objAwait = ListenableFutureKt.await(dwaVarFilterGrantedPermissions, c10161);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (HealthConnectClientImpl) c10161.L$0;
                ResultKt.throwOnFailure(objAwait);
            }
            Iterable iterable = (Iterable) objAwait;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((PermissionProto.Permission) it2.next()).getPermission());
            }
            Set set = CollectionsKt.toSet(arrayList2);
            Logger.debug("HealthConnectClient", "Granted " + set.size() + " out of " + this.allPermissions.size() + " permissions.");
            return set;
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    @Override // androidx.health.connect.client.HealthConnectClient
    @NotNull
    public PermissionController getPermissionController() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object insertRecords(@NotNull List<? extends Record> list, @NotNull Continuation<? super InsertRecordsResponse> continuation) throws Throwable {
        C10171 c10171;
        if (continuation instanceof C10171) {
            c10171 = (C10171) continuation;
            int i = c10171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10171.label = i - Integer.MIN_VALUE;
            } else {
                c10171 = new C10171(continuation);
            }
        }
        Object objAwait = c10171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10171.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                HealthDataAsyncClient healthDataAsyncClient = this.delegate;
                List<? extends Record> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(RecordToProtoConvertersKt.toProto((Record) it.next()));
                }
                dwa<List<String>> dwaVarInsertData = healthDataAsyncClient.insertData(arrayList);
                c10171.L$0 = list;
                c10171.label = 1;
                objAwait = ListenableFutureKt.await(dwaVarInsertData, c10171);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c10171.L$0;
                ResultKt.throwOnFailure(objAwait);
            }
            List list3 = (List) objAwait;
            Logger.debug("HealthConnectClient", list.size() + " records inserted.");
            return new InsertRecordsResponse(list3);
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T extends Record> Object readRecord(@NotNull KClass<T> kClass, @NotNull String str, @NotNull Continuation<? super ReadRecordResponse<T>> continuation) throws Throwable {
        C10181 c10181;
        if (continuation instanceof C10181) {
            c10181 = (C10181) continuation;
            int i = c10181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10181.label = i - Integer.MIN_VALUE;
            } else {
                c10181 = new C10181(continuation);
            }
        }
        Object objAwait = c10181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10181.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                dwa<DataProto.DataPoint> data = this.delegate.readData(ReadDataRequestToProtoKt.toReadDataRequestProto(kClass, str));
                c10181.L$0 = str;
                c10181.label = 1;
                objAwait = ListenableFutureKt.await(data, c10181);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c10181.L$0;
                ResultKt.throwOnFailure(objAwait);
            }
            Record record = ProtoToRecordConvertersKt.toRecord((DataProto.DataPoint) objAwait);
            Intrinsics.checkNotNull(record, "null cannot be cast to non-null type T of androidx.health.connect.client.impl.HealthConnectClientImpl.readRecord");
            ReadRecordResponse readRecordResponse = new ReadRecordResponse(record);
            Logger.debug("HealthConnectClient", "Reading record of " + str + " successful.");
            return readRecordResponse;
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T extends Record> Object readRecords(@NotNull ReadRecordsRequest<T> readRecordsRequest, @NotNull Continuation<? super ReadRecordsResponse<T>> continuation) throws Throwable {
        C10191 c10191;
        if (continuation instanceof C10191) {
            c10191 = (C10191) continuation;
            int i = c10191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10191.label = i - Integer.MIN_VALUE;
            } else {
                c10191 = new C10191(continuation);
            }
        }
        Object objAwait = c10191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10191.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                dwa<ResponseProto.ReadDataRangeResponse> dataRange = this.delegate.readDataRange(ReadDataRangeRequestToProtoKt.toReadDataRangeRequestProto(readRecordsRequest));
                c10191.label = 1;
                objAwait = ListenableFutureKt.await(dataRange, c10191);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            ReadRecordsResponse readRecordsResponse = ProtoToReadRecordsResponseKt.toReadRecordsResponse((ResponseProto.ReadDataRangeResponse) objAwait);
            Logger.debug("HealthConnectClient", "Retrieve records successful.");
            return readRecordsResponse;
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.PermissionController
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object revokeAllPermissions(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        C10201 c10201;
        if (continuation instanceof C10201) {
            c10201 = (C10201) continuation;
            int i = c10201.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10201.label = i - Integer.MIN_VALUE;
            } else {
                c10201 = new C10201(continuation);
            }
        }
        Object obj = c10201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10201.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                dwa<Unit> dwaVarRevokeAllPermissions = this.delegate.revokeAllPermissions();
                c10201.label = 1;
                if (ListenableFutureKt.await(dwaVarRevokeAllPermissions, c10201) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Logger.debug("HealthConnectClient", "Revoked all permissions.");
            return Unit.INSTANCE;
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object updateRecords(@NotNull List<? extends Record> list, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C10211 c10211;
        if (continuation instanceof C10211) {
            c10211 = (C10211) continuation;
            int i = c10211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10211.label = i - Integer.MIN_VALUE;
            } else {
                c10211 = new C10211(continuation);
            }
        }
        Object obj = c10211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10211.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                HealthDataAsyncClient healthDataAsyncClient = this.delegate;
                List<? extends Record> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(RecordToProtoConvertersKt.toProto((Record) it.next()));
                }
                dwa<Unit> dwaVarUpdateData = healthDataAsyncClient.updateData(arrayList);
                c10211.L$0 = list;
                c10211.label = 1;
                if (ListenableFutureKt.await(dwaVarUpdateData, c10211) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c10211.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Logger.debug("HealthConnectClient", list.size() + " records updated.");
            return Unit.INSTANCE;
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    public /* synthetic */ HealthConnectClientImpl(HealthDataAsyncClient healthDataAsyncClient, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            Map<KClass<? extends Record>, String> rECORD_TYPE_TO_PERMISSION$connect_client_release = HealthPermission.INSTANCE.getRECORD_TYPE_TO_PERMISSION$connect_client_release();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<KClass<? extends Record>, String> entry : rECORD_TYPE_TO_PERMISSION$connect_client_release.entrySet()) {
                CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new String[]{HealthPermission.WRITE_PERMISSION_PREFIX + entry.getValue(), HealthPermission.READ_PERMISSION_PREFIX + entry.getValue()}));
            }
            listCreateListBuilder.addAll(arrayList);
            listCreateListBuilder.add(HealthPermission.PERMISSION_WRITE_EXERCISE_ROUTE);
            listCreateListBuilder.add(HealthPermission.PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND);
            list = CollectionsKt.build(listCreateListBuilder);
        }
        this(healthDataAsyncClient, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object deleteRecords(@NotNull KClass<? extends Record> kClass, @NotNull TimeRangeFilter timeRangeFilter, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass3 anonymousClass3;
        Throwable deadObjectException;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i = anonymousClass3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        }
        Object obj = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass3.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                dwa<Unit> dwaVarDeleteDataRange = this.delegate.deleteDataRange(DeleteDataRangeRequestToProtoKt.toDeleteDataRangeRequestProto(kClass, timeRangeFilter));
                anonymousClass3.label = 1;
                if (ListenableFutureKt.await(dwaVarDeleteDataRange, anonymousClass3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Logger.debug("HealthConnectClient", "Records deletion successful.");
            return Unit.INSTANCE;
        } catch (RemoteException e) {
            if (!(e instanceof DeadObjectException)) {
                deadObjectException = e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage());
            } else {
                deadObjectException = new DeadObjectException(e.getMessage());
            }
            deadObjectException.initCause(e);
            throw deadObjectException;
        }
    }
}
