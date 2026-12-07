package com.heytap.device.data.sporthealth.receive;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfo;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.UserInfoProcessor$handleUserInfoRsp$1", f = "UserInfoProcessor.kt", i = {0, 1, 1, 1, 1}, l = {68, 89}, m = "invokeSuspend", n = {"userId", "userId", "readUserInfoResult", "readUserInfo", "$i$a$-let-UserInfoProcessor$handleUserInfoRsp$1$2"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0"})
@SourceDebugExtension({"SMAP\nUserInfoProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserInfoProcessor.kt\ncom/heytap/device/data/sporthealth/receive/UserInfoProcessor$handleUserInfoRsp$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
/* loaded from: classes8.dex */
public final class UserInfoProcessor$handleUserInfoRsp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UserInfoProto$UserInfo $data;
    final /* synthetic */ String $mac;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ UserInfoProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoProcessor$handleUserInfoRsp$1(UserInfoProto$UserInfo userInfoProto$UserInfo, UserInfoProcessor userInfoProcessor, String str, Continuation<? super UserInfoProcessor$handleUserInfoRsp$1> continuation) {
        super(2, continuation);
        this.$data = userInfoProto$UserInfo;
        this.this$0 = userInfoProcessor;
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserInfoProcessor$handleUserInfoRsp$1(this.$data, this.this$0, this.$mac, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0182, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0254  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String ssoid;
        Object objC;
        boolean z;
        Object objC2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ssoid = bm.a().getSsoid();
            ocd<CommonBackBean> userInfo = SportHealthDataAPI.getInstance().getUserInfo(ssoid);
            Intrinsics.checkNotNullExpressionValue(userInfo, "getUserInfo(...)");
            this.L$0 = ssoid;
            this.label = 1;
            objC = qeh.c(userInfo, this);
            if (objC != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objC2 = obj;
            z = false;
            Intrinsics.checkNotNullExpressionValue(objC2, "awaitOnce(...)");
            CommonBackBean commonBackBean = (CommonBackBean) objC2;
            f2b.o("UserInfoProcessor", "setUserInfo errCode:" + commonBackBean.getErrorCode() + " " + (commonBackBean.getObj() != null ? true : z));
            if (commonBackBean.getErrorCode() == 0) {
                f2b.o("UserInfoProcessor", "save user info from device success");
            } else {
                f2b.g("UserInfoProcessor", "save user info from device failed");
            }
            return Unit.INSTANCE;
        }
        ssoid = (String) this.L$0;
        ResultKt.throwOnFailure(obj);
        objC = obj;
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean2 = (CommonBackBean) objC;
        Object obj2 = commonBackBean2.getObj();
        UserInfo userInfo2 = null;
        List list = obj2 instanceof List ? (List) obj2 : null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                UserInfo userInfo3 = next instanceof UserInfo ? (UserInfo) next : null;
                if (userInfo3 != null) {
                    userInfo2 = userInfo3;
                    break;
                }
            }
            if (userInfo2 != null) {
                UserInfoProto$UserInfo userInfoProto$UserInfo = this.$data;
                UserInfoProcessor userInfoProcessor = this.this$0;
                String str = this.$mac;
                if (userInfo2.getModifiedTime() < userInfoProto$UserInfo.getModifierTime()) {
                    userInfo2.setHeight(String.valueOf(userInfoProto$UserInfo.getHeight() * 10));
                    userInfo2.setWeight(String.valueOf(userInfoProto$UserInfo.getWeightOfg()));
                    userInfo2.setSex(userInfoProto$UserInfo.getSex() == 1 ? "M" : UserInfo.SEX_FEMALE);
                    String string = Integer.toString(userInfoProto$UserInfo.getAge(), CharsKt.checkRadix(16));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    userInfo2.setBirthday(userInfoProcessor.d(StringsKt.padStart(string, 8, '0')));
                    userInfo2.setBloodPressureType(userInfoProto$UserInfo.getBloodPressureType());
                    userInfo2.setInsertDataType(3);
                    userInfo2.setModifiedTime(userInfoProto$UserInfo.getModifierTime());
                    f2b.c("UserInfoProcessor", "device user info h:" + userInfoProto$UserInfo.getHeight() + ", w:" + userInfoProto$UserInfo.getWeight() + ", wg:" + userInfoProto$UserInfo.getWeightOfg() + ", sex:" + userInfoProto$UserInfo.getSex() + ", birth:" + userInfoProto$UserInfo.getAge() + ", mt:" + userInfoProto$UserInfo.getModifierTime() + ", bpt:" + userInfoProto$UserInfo.getBloodPressureType());
                    ocd<CommonBackBean> userInfo4 = SportHealthDataAPI.getInstance().setUserInfo(userInfo2);
                    Intrinsics.checkNotNullExpressionValue(userInfo4, "setUserInfo(...)");
                    this.L$0 = ssoid;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(commonBackBean2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(userInfo2);
                    z = false;
                    this.I$0 = 0;
                    this.label = 2;
                    objC2 = qeh.c(userInfo4, this);
                } else {
                    UserInfoProto$UserInfo.Builder builderNewBuilder = UserInfoProto$UserInfo.newBuilder();
                    String weight = userInfo2.getWeight();
                    Intrinsics.checkNotNullExpressionValue(weight, "getWeight(...)");
                    builderNewBuilder.setWeight(Integer.parseInt(weight) / 1000);
                    String height = userInfo2.getHeight();
                    Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                    builderNewBuilder.setHeight(Integer.parseInt(height) / 10);
                    builderNewBuilder.setSex(userInfoProcessor.e(userInfo2.getSex()));
                    String birthday = userInfo2.getBirthday();
                    Intrinsics.checkNotNullExpressionValue(birthday, "getBirthday(...)");
                    builderNewBuilder.setAge(userInfoProcessor.f(birthday));
                    String weight2 = userInfo2.getWeight();
                    Intrinsics.checkNotNullExpressionValue(weight2, "getWeight(...)");
                    builderNewBuilder.setWeightOfg(Integer.parseInt(weight2));
                    builderNewBuilder.setModifierTime(userInfo2.getModifiedTime());
                    builderNewBuilder.setBloodPressureType(userInfo2.getBloodPressureType());
                    lo4.devicePrimary.messageApi.a(str, new MessageEvent(5, UserInfoProto$UserInfoCmdId.CID_RECEIVER_USER_INFO_FROM_DEVICE_VALUE, builderNewBuilder.build().toByteArray()));
                    f2b.o("UserInfoProcessor", "User info report confirmed by device: " + str);
                }
            } else {
                f2b.v("UserInfoProcessor", "No user info found for userId: " + ssoid + ", skip sync");
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserInfoProcessor$handleUserInfoRsp$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
