package com.heytap.device.data.sporthealth.receive;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoRequest;
import com.heytap.health.protocol.fitness.FitnessProto$UserBodyInfoResponse;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfo;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.yv0;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.platform.account.webview.constant.Constants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/SyncAccountBodyInfoProcessor;", "Lcom/heytap/device/data/sporthealth/receive/o;", "<init>", "()V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/protocol/fitness/FitnessProto$UserBodyInfoRequest;", "deviceData", "d", "(Lcom/heytap/health/protocol/fitness/FitnessProto$UserBodyInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/protocol/userinfo/UserInfoProto$UserInfo;", "userInfoProto", "", "errorCode", "c", "(Lcom/heytap/health/protocol/userinfo/UserInfoProto$UserInfo;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncAccountBodyInfoProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncAccountBodyInfoProcessor.kt\ncom/heytap/device/data/sporthealth/receive/SyncAccountBodyInfoProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncAccountBodyInfoProcessor implements o {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String j = "SyncBodyInfoProcessor";

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/SyncAccountBodyInfoProcessor$a;", "", "<init>", "()V", "", "birthDay", "", "c", "(I)Ljava/lang/String;", "", "byte0", "byte1", "b", "(BB)I", "TAG", "Ljava/lang/String;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.device.data.sporthealth.receive.SyncAccountBodyInfoProcessor$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int b(byte byte0, byte byte1) {
            return ((byte1 << 8) & 65280) | (byte0 & 255);
        }

        public final String c(int birthDay) {
            byte b = (byte) (birthDay & 255);
            byte b2 = (byte) ((birthDay >> 8) & 255);
            int iB = b((byte) ((birthDay >> 16) & 255), (byte) ((birthDay >> 24) & 255));
            Calendar calendar = Calendar.getInstance();
            calendar.set(iB, b2 - 1, b);
            return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(calendar.getTime());
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/device/data/sporthealth/receive/SyncAccountBodyInfoProcessor$b", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yv0<CommonBackBean> {
        public final /* synthetic */ UserInfo i;

        public b(UserInfo userInfo) {
            this.i = userInfo;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            f2b.o(SyncAccountBodyInfoProcessor.j, " set local user info , errorCode:" + (result != null ? Integer.valueOf(result.getErrorCode()) : null));
            hnh.l().B("user_metric_height", this.i.getHeight());
            hnh.l().B("user_metric_weight", this.i.getWeight());
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.SyncAccountBodyInfoProcessor$onMessageReceived$1", f = "SyncAccountBodyInfoProcessor.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.device.data.sporthealth.receive.SyncAccountBodyInfoProcessor$onMessageReceived$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FitnessProto$UserBodyInfoRequest $deviceRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FitnessProto$UserBodyInfoRequest fitnessProto$UserBodyInfoRequest, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$deviceRequest = fitnessProto$UserBodyInfoRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SyncAccountBodyInfoProcessor.this.new AnonymousClass1(this.$deviceRequest, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SyncAccountBodyInfoProcessor syncAccountBodyInfoProcessor = SyncAccountBodyInfoProcessor.this;
                FitnessProto$UserBodyInfoRequest fitnessProto$UserBodyInfoRequest = this.$deviceRequest;
                Intrinsics.checkNotNull(fitnessProto$UserBodyInfoRequest);
                this.label = 1;
                if (syncAccountBodyInfoProcessor.d(fitnessProto$UserBodyInfoRequest, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        return CollectionsKt.listOf(o.a.a(5, 161));
    }

    public final void c(UserInfoProto$UserInfo userInfoProto, int errorCode) {
        f2b.c(j, "onSyncSuccess reply device response:" + userInfoProto + ";");
        FitnessProto$UserBodyInfoResponse.Builder builderNewBuilder = FitnessProto$UserBodyInfoResponse.newBuilder();
        builderNewBuilder.setUserinfo(userInfoProto);
        builderNewBuilder.setErrorCode(errorCode);
        jz0.n().z(new MessageEvent(5, 161, builderNewBuilder.build().toByteArray()));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(FitnessProto$UserBodyInfoRequest fitnessProto$UserBodyInfoRequest, Continuation<? super Unit> continuation) {
        SyncAccountBodyInfoProcessor$updateUserInfoLocal$1 syncAccountBodyInfoProcessor$updateUserInfoLocal$1;
        String strValueOf;
        String strValueOf2;
        String strC;
        String ssoid;
        String str;
        long j2;
        UserInfo userInfo;
        if (continuation instanceof SyncAccountBodyInfoProcessor$updateUserInfoLocal$1) {
            syncAccountBodyInfoProcessor$updateUserInfoLocal$1 = (SyncAccountBodyInfoProcessor$updateUserInfoLocal$1) continuation;
            int i = syncAccountBodyInfoProcessor$updateUserInfoLocal$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                syncAccountBodyInfoProcessor$updateUserInfoLocal$1.label = i - Integer.MIN_VALUE;
            } else {
                syncAccountBodyInfoProcessor$updateUserInfoLocal$1 = new SyncAccountBodyInfoProcessor$updateUserInfoLocal$1(this, continuation);
            }
        }
        Object obj = syncAccountBodyInfoProcessor$updateUserInfoLocal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = syncAccountBodyInfoProcessor$updateUserInfoLocal$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            strValueOf = String.valueOf(fitnessProto$UserBodyInfoRequest.getUserinfo().getWeightOfg());
            strValueOf2 = String.valueOf(fitnessProto$UserBodyInfoRequest.getUserinfo().getHeight() * 10);
            strC = INSTANCE.c(fitnessProto$UserBodyInfoRequest.getUserinfo().getAge());
            String str2 = fitnessProto$UserBodyInfoRequest.getUserinfo().getSex() == 0 ? UserInfo.SEX_FEMALE : "M";
            long modifierTime = fitnessProto$UserBodyInfoRequest.getUserinfo().getModifierTime();
            f2b.c(j, "updateUserInfo height=" + strValueOf2 + " weight=" + strValueOf + " gender=" + str2 + " birth=" + strC);
            ssoid = bm.a().getSsoid();
            ocd<CommonBackBean> ocdVarD0 = SportHealthDataAPI.getInstance().getUserInfo(ssoid).D0(mqh.d());
            Intrinsics.checkNotNullExpressionValue(ocdVarD0, "subscribeOn(...)");
            syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$0 = SpillingKt.nullOutSpilledVariable(fitnessProto$UserBodyInfoRequest);
            syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$1 = strValueOf;
            syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$2 = strValueOf2;
            syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$3 = strC;
            syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$4 = str2;
            syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$5 = ssoid;
            syncAccountBodyInfoProcessor$updateUserInfoLocal$1.J$0 = modifierTime;
            syncAccountBodyInfoProcessor$updateUserInfoLocal$1.label = 1;
            Object objC = qeh.c(ocdVarD0, syncAccountBodyInfoProcessor$updateUserInfoLocal$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = str2;
            obj = objC;
            j2 = modifierTime;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = syncAccountBodyInfoProcessor$updateUserInfoLocal$1.J$0;
            ssoid = (String) syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$5;
            str = (String) syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$4;
            strC = (String) syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$3;
            strValueOf2 = (String) syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$2;
            strValueOf = (String) syncAccountBodyInfoProcessor$updateUserInfoLocal$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) {
            userInfo = new UserInfo();
        } else {
            Object obj2 = commonBackBean.getObj();
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list == null || (userInfo = (UserInfo) CollectionsKt.getOrNull(list, 0)) == null) {
                userInfo = new UserInfo();
            }
        }
        userInfo.setSsoid(ssoid);
        userInfo.setBirthday(strC);
        userInfo.setWeight(strValueOf);
        userInfo.setHeight(strValueOf2);
        userInfo.setSex(str);
        userInfo.setModifiedTime(j2);
        if (TextUtils.isEmpty(userInfo.getAccountName())) {
            userInfo.setAccountName(" ");
        }
        if (userInfo.getModifiedTime() == 0) {
            userInfo.setModifiedTime(System.currentTimeMillis());
        }
        userInfo.setInsertDataType(3);
        SportHealthDataAPI.getInstance().setUserInfo(userInfo).D0(mqh.d()).subscribe(new b(userInfo));
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        try {
            FitnessProto$UserBodyInfoRequest from = FitnessProto$UserBodyInfoRequest.parseFrom(messageEvent.getData());
            String str = j;
            f2b.c(str, "OnMessageReceived info=" + from);
            if (from.getUserinfo() == null) {
                f2b.g(str, "onMessageReceived() userInfo is null!");
                return;
            }
            if (lo4.businessApi.getVirtualAccountData(lo4.managerApi.getCurrentConnectId()) != null) {
                f2b.g(str, "onMessageReceived() family device, don't sync");
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(from, null), 3, null);
            UserInfoProto$UserInfo userinfo = from.getUserinfo();
            Intrinsics.checkNotNullExpressionValue(userinfo, "getUserinfo(...)");
            c(userinfo, 0);
        } catch (InvalidProtocolBufferException e) {
            f2b.g(j, "Parse userBodyInfo sync fail=" + e);
        }
    }
}
