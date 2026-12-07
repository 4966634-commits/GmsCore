package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.storage.StorageManager;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0087@¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/qx5;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/aiunit/vision/pp0;", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "d", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/pp0;", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "connectDeviceInfo", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "userDeviceInfo", "", "f", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceInfoRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceInfoRepository.kt\ncom/heytap/health/devicemanager/DeviceInfoRepository\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,168:1\n351#2,11:169\n*S KotlinDebug\n*F\n+ 1 DeviceInfoRepository.kt\ncom/heytap/health/devicemanager/DeviceInfoRepository\n*L\n114#1:169,11\n*E\n"})
/* loaded from: classes10.dex */
public final class qx5 {

    @NotNull
    public static final qx5 a = new qx5();

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/qx5$a", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "commonBackBean", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends yv0<CommonBackBean> {
        public final /* synthetic */ Function1<Result<? extends MessageEvent>, Unit> i;
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Result<? extends MessageEvent>, Unit> function1, String str, String str2) {
            this.i = function1;
            this.j = str;
            this.k = str2;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            Function1<Result<? extends MessageEvent>, Unit> function1 = this.i;
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(e))));
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            try {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.UserInfo>");
                List list = (List) obj;
                if (commonBackBean.getErrorCode() != 0) {
                    Function1<Result<? extends MessageEvent>, Unit> function1 = this.i;
                    Result.Companion companion = Result.INSTANCE;
                    function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("get userInfo error " + commonBackBean.getErrorCode())))));
                    return;
                }
                if (list.isEmpty()) {
                    Function1<Result<? extends MessageEvent>, Unit> function12 = this.i;
                    Result.Companion companion2 = Result.INSTANCE;
                    function12.invoke(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("userInfoList is empty")))));
                    return;
                }
                UserInfo userInfo = (UserInfo) list.get(0);
                f2b.c("DeviceInfoEvent", "userInfo = " + userInfo);
                String accountName = userInfo.getAccountName();
                if (accountName == null) {
                    Function1<Result<? extends MessageEvent>, Unit> function13 = this.i;
                    Result.Companion companion3 = Result.INSTANCE;
                    function13.invoke(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("get userInfo accountName is null")))));
                } else {
                    StorageManager.a.e(this.j, accountName);
                    MessageEvent messageEventQ = d5c.q(accountName, this.k);
                    Intrinsics.checkNotNullExpressionValue(messageEventQ, "getConnectedDeviceInfo(...)");
                    this.i.invoke(Result.m4888boximpl(Result.m4889constructorimpl(messageEventQ)));
                }
            } catch (Exception e) {
                Function1<Result<? extends MessageEvent>, Unit> function14 = this.i;
                Result.Companion companion4 = Result.INSTANCE;
                function14.invoke(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("get userInfo exception ", e)))));
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final pp0<MessageEvent> d(@Nullable final String mac) {
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.nx5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qx5.e(mac, (Function1) obj);
            }
        });
    }

    public static final Unit e(String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str == null || str.length() == 0) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("mac is null")))));
            return Unit.INSTANCE;
        }
        String ssoid = bm.a().getSsoid();
        boolean zIsLoggable = Log.isLoggable("mookTourist", 2);
        boolean zS = ml0.s();
        if (!zS && zIsLoggable) {
            r6p.b("DeviceInfoEvent", "makeRequestDeviceInfoEvent: default ssoid, " + ml0.h() + " release=" + zS + " mook=" + zIsLoggable);
            Result.Companion companion2 = Result.INSTANCE;
            callback.invoke(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("error ssoid")))));
            return Unit.INSTANCE;
        }
        if (ssoid == null) {
            Result.Companion companion3 = Result.INSTANCE;
            callback.invoke(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("get userInfo ssoid is null")))));
            return Unit.INSTANCE;
        }
        String strA = StorageManager.a.a(ssoid);
        if (strA == null) {
            SportHealthDataAPI.getInstance().getUserInfo(ssoid).h0(oc0.b()).subscribe(new a(callback, ssoid, str));
            return Unit.INSTANCE;
        }
        MessageEvent messageEventQ = d5c.q(strA, str);
        Intrinsics.checkNotNullExpressionValue(messageEventQ, "getConnectedDeviceInfo(...)");
        r6p.d("DeviceInfoEvent", "makeRequestDeviceInfoEvent: from sp");
        callback.invoke(Result.m4888boximpl(Result.m4889constructorimpl(messageEventQ)));
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void f(@NotNull final DMProto$ConnectDeviceInfo connectDeviceInfo, @NotNull final UserDeviceInfo userDeviceInfo) {
        Intrinsics.checkNotNullParameter(connectDeviceInfo, "connectDeviceInfo");
        Intrinsics.checkNotNullParameter(userDeviceInfo, "userDeviceInfo");
        userDeviceInfo.setModel(connectDeviceInfo.getDeviceModel());
        userDeviceInfo.setDeviceName((String) ur5.e(userDeviceInfo.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.ox5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qx5.g(userDeviceInfo, (DeviceModel) obj);
            }
        }));
        userDeviceInfo.setDeviceType(connectDeviceInfo.getDeviceType());
        userDeviceInfo.setSubDeviceType(((Number) ur5.e(connectDeviceInfo.getDeviceModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.px5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(qx5.h(connectDeviceInfo, (DeviceModel) obj));
            }
        })).intValue());
        userDeviceInfo.setHardwareVersion(connectDeviceInfo.getDeviceHardVersion());
        userDeviceInfo.setFirmwareVersion(connectDeviceInfo.getDeviceSoftVersion());
        userDeviceInfo.setImei(connectDeviceInfo.getDeviceImei());
        userDeviceInfo.setDeviceOsVersion(connectDeviceInfo.getOsVersion());
        userDeviceInfo.setOtaVersion(connectDeviceInfo.getDeviceOtaVersion());
        userDeviceInfo.setDeviceSn(w56.a(connectDeviceInfo.getDeviceSn(), ""));
        userDeviceInfo.setDeviceUniqueId(w56.a(connectDeviceInfo.getDeviceBtMac(), ""));
        if (!TextUtils.isEmpty(connectDeviceInfo.getDeviceSku())) {
            userDeviceInfo.setSkuCode(connectDeviceInfo.getDeviceSku());
        }
        userDeviceInfo.setGuid(connectDeviceInfo.getGuid());
        userDeviceInfo.setRegion(connectDeviceInfo.getRegion());
    }

    public static final String g(UserDeviceInfo userDeviceInfo, DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        if (!applyMode.M()) {
            String deviceName = userDeviceInfo.getDeviceName();
            return (deviceName == null || deviceName.length() == 0) ? applyMode.i7("") : deviceName;
        }
        Node nodeByMac = lo4.managerApi.getNodeByMac(userDeviceInfo.getMac());
        if (nodeByMac != null) {
            return nodeByMac.getDisplayName();
        }
        return null;
    }

    public static final int h(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.u7(dMProto$ConnectDeviceInfo.getBoardId(), dMProto$ConnectDeviceInfo.getProjectId());
    }

    @JvmStatic
    @Nullable
    public static final Object i(@NotNull String str, @NotNull DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, @NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        List<? extends UserDeviceInfo> list = (List) CollectionsKt.toCollection(lo4.managerApi.getBoundDeviceInfos(), new ArrayList());
        boolean z = false;
        for (UserDeviceInfo userDeviceInfo : list) {
            if (TextUtils.equals(userDeviceInfo.getMac(), str)) {
                f(dMProto$ConnectDeviceInfo, userDeviceInfo);
                z = true;
            }
        }
        if (!z) {
            UserDeviceInfo userDeviceInfo2 = new UserDeviceInfo(dMProto$ConnectDeviceInfo.getDeviceBtMac());
            f(dMProto$ConnectDeviceInfo, userDeviceInfo2);
            list.add(userDeviceInfo2);
        }
        boolean zUpdateDeviceInfos = lo4.managerApi.updateDeviceInfos(list, "DeviceInfoEvent");
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(zUpdateDeviceInfos)));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
