package com.heytap.health.cardiovascular.util;

import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.cardiovascular.model.CardiovascularRepository;
import com.heytap.health.core.router.providers.IECGService;
import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.protocol.dm.DMProto$Package;
import com.heytap.health.protocol.dm.DMProto$PullAppRequest;
import com.heytap.health.protocol.fitness.FitnessProto$CardiovascularPrepareState;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils;
import com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils;
import com.oplus.aiunit.vision.ey2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gy2;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.u1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0006J\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0010\u0010\tJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0006J\u0015\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR$\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/health/cardiovascular/util/CardiovascularUtil;", "", "<init>", "()V", "", "d", "()Z", "e", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", CmcdData.STREAMING_FORMAT_HLS, "isPrepare", "", CmcdData.STREAM_TYPE_LIVE, "(Z)V", "g", "n", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "str", "k", "(Ljava/lang/String;)Ljava/lang/String;", "c", "()Ljava/lang/Boolean;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "TAG", "", "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()J", "o", "(J)V", "lastRemindPrepareTime", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CardiovascularUtil {

    @NotNull
    public static final CardiovascularUtil a = new CardiovascularUtil();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "CardiovascularUtil";

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/cardiovascular/util/CardiovascularUtil$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements kp4 {
        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            f2b.o(CardiovascularUtil.a.b(), "sendOpenAssessmentAppMessage() onResult success");
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o(CardiovascularUtil.a.b(), "sendOpenAssessmentAppMessage() onResult error = " + throwable);
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/cardiovascular/util/CardiovascularUtil$b", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements kp4 {
        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            f2b.o(CardiovascularUtil.a.b(), "sendPrepareStateToDevice() onResult success");
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o(CardiovascularUtil.a.b(), "sendPrepareStateToDevice() onResult error = " + throwable);
        }
    }

    public final long a() {
        long jR = hnh.m("SP_NAME_CARDIOVASCULAR").r("SP_KEY_CARDIOVASCULAR_REMIND_PREPARE_TIME", 0L);
        f2b.o(TAG, "lastRemindPrepareTime get() " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", jR)));
        return jR;
    }

    @NotNull
    public final String b() {
        return TAG;
    }

    @Nullable
    public final Boolean c() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            return null;
        }
        boolean z = gy2.a(userDeviceInfoH).z();
        String str = TAG;
        f2b.c(str, "isDeviceSupportNoEcgVersion() version=" + userDeviceInfoH.getFirmwareVersion());
        f2b.o(str, "isDeviceSupportNoEcgVersion() support60sNoEcg=" + z);
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        String str;
        boolean z;
        String str2;
        EcgActiveStateBean ecgActiveStateBeanQ = EcgActiveStateUtils.INSTANCE.q();
        IECGService iECGService = (IECGService) u1.c().g(IECGService.class);
        String str3 = "";
        if (ecgActiveStateBeanQ == null || (str = ecgActiveStateBeanQ.area) == null) {
            str = "";
        }
        boolean zM1 = iECGService.M1(str);
        if (ecgActiveStateBeanQ != null && (str2 = ecgActiveStateBeanQ.area) != null) {
            str3 = str2;
        }
        boolean zR2 = iECGService.r2(str3);
        if (ecgActiveStateBeanQ != null) {
            z = true;
            if (!ecgActiveStateBeanQ.isActive || (!zM1 && !zR2)) {
                z = false;
            }
        }
        f2b.o(TAG, "isEcgActive() " + ecgActiveStateBeanQ + "; inWhiteList=" + zM1 + "; isInNoRegister=" + zR2);
        return z;
    }

    public final boolean e() {
        EcgActiveStateBean ecgActiveStateBeanQ = EcgActiveStateUtils.INSTANCE.q();
        boolean z = false;
        if (ecgActiveStateBeanQ != null && ecgActiveStateBeanQ.isActive) {
            z = true;
        }
        boolean zD = d();
        boolean zE2 = ((IECGService) u1.c().g(IECGService.class)).e2();
        boolean z2 = z ? zD : zE2;
        f2b.o(TAG, "isEcgModuleEnable() " + z2 + ", active=" + z + ", isEcgCanUse=" + zD + ", watchNeedShowEcg=" + zE2);
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull Continuation<? super Boolean> continuation) {
        CardiovascularUtil$isJoinProject$1 cardiovascularUtil$isJoinProject$1;
        boolean zBooleanValue;
        if (continuation instanceof CardiovascularUtil$isJoinProject$1) {
            cardiovascularUtil$isJoinProject$1 = (CardiovascularUtil$isJoinProject$1) continuation;
            int i = cardiovascularUtil$isJoinProject$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cardiovascularUtil$isJoinProject$1.label = i - Integer.MIN_VALUE;
            } else {
                cardiovascularUtil$isJoinProject$1 = new CardiovascularUtil$isJoinProject$1(this, continuation);
            }
        }
        Object objP = cardiovascularUtil$isJoinProject$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cardiovascularUtil$isJoinProject$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objP);
            ResearchProjectUtils.Companion companion = ResearchProjectUtils.INSTANCE;
            Boolean boolT = companion.t(DBAssessmentRecord.PWV);
            if (boolT != null) {
                zBooleanValue = boolT.booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            }
            cardiovascularUtil$isJoinProject$1.L$0 = SpillingKt.nullOutSpilledVariable(boolT);
            cardiovascularUtil$isJoinProject$1.label = 1;
            objP = companion.p(DBAssessmentRecord.PWV, cardiovascularUtil$isJoinProject$1);
            if (objP == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objP);
        }
        Boolean bool = (Boolean) objP;
        zBooleanValue = bool != null ? bool.booleanValue() : false;
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x010d, code lost:
    
        if (r14 == r1) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x017b, code lost:
    
        if (r14 == r1) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(@NotNull Continuation<? super Boolean> continuation) {
        CardiovascularUtil$isPrepare$1 cardiovascularUtil$isPrepare$1;
        String currActiveMac;
        ey2 ey2VarB;
        boolean zT0;
        int i;
        int i2;
        int i3;
        ey2 ey2Var;
        String str;
        int i4;
        ey2 ey2Var2;
        String str2;
        if (continuation instanceof CardiovascularUtil$isPrepare$1) {
            cardiovascularUtil$isPrepare$1 = (CardiovascularUtil$isPrepare$1) continuation;
            int i5 = cardiovascularUtil$isPrepare$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                cardiovascularUtil$isPrepare$1.label = i5 - Integer.MIN_VALUE;
            } else {
                cardiovascularUtil$isPrepare$1 = new CardiovascularUtil$isPrepare$1(this, continuation);
            }
        }
        Object objR = cardiovascularUtil$isPrepare$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = cardiovascularUtil$isPrepare$1.label;
        boolean z = false;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objR);
            ip4 ip4Var = lo4.managerApi;
            currActiveMac = ip4Var.getCurrActiveMac();
            ey2VarB = gy2.b(currActiveMac);
            UserDeviceInfo userDeviceInfoH = ip4Var.h();
            if (userDeviceInfoH != null && userDeviceInfoH.isConnect()) {
                ResearchProjectUtils.Companion companion = ResearchProjectUtils.INSTANCE;
                cardiovascularUtil$isPrepare$1.L$0 = SpillingKt.nullOutSpilledVariable(currActiveMac);
                cardiovascularUtil$isPrepare$1.L$1 = SpillingKt.nullOutSpilledVariable(ey2VarB);
                cardiovascularUtil$isPrepare$1.I$0 = 0;
                cardiovascularUtil$isPrepare$1.label = 1;
                objR = companion.r(cardiovascularUtil$isPrepare$1);
                if (objR != coroutine_suspended) {
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            zT0 = ey2VarB.t0();
            i = 0;
            if (e()) {
                cardiovascularUtil$isPrepare$1.L$0 = SpillingKt.nullOutSpilledVariable(currActiveMac);
                cardiovascularUtil$isPrepare$1.L$1 = SpillingKt.nullOutSpilledVariable(ey2VarB);
                cardiovascularUtil$isPrepare$1.I$0 = i;
                cardiovascularUtil$isPrepare$1.Z$0 = zT0;
                cardiovascularUtil$isPrepare$1.label = 4;
                Object objJ = j(cardiovascularUtil$isPrepare$1);
                if (objJ != coroutine_suspended) {
                    i3 = i;
                    objR = objJ;
                    ey2Var = ey2VarB;
                    str = currActiveMac;
                    if (((Boolean) objR).booleanValue()) {
                    }
                    f2b.o(TAG, "ecgDisable isPrepare() = " + z);
                    return Boxing.boxBoolean(z);
                }
            } else {
                cardiovascularUtil$isPrepare$1.L$0 = SpillingKt.nullOutSpilledVariable(currActiveMac);
                cardiovascularUtil$isPrepare$1.L$1 = SpillingKt.nullOutSpilledVariable(ey2VarB);
                cardiovascularUtil$isPrepare$1.I$0 = i;
                cardiovascularUtil$isPrepare$1.Z$0 = zT0;
                cardiovascularUtil$isPrepare$1.label = 2;
                Object objJ2 = j(cardiovascularUtil$isPrepare$1);
                if (objJ2 != coroutine_suspended) {
                    i4 = i;
                    objR = objJ2;
                    ey2Var2 = ey2VarB;
                    str2 = currActiveMac;
                    if (((Boolean) objR).booleanValue()) {
                    }
                    f2b.o(TAG, "ecgEnable isPrepare() = " + z);
                    return Boxing.boxBoolean(z);
                }
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                zT0 = cardiovascularUtil$isPrepare$1.Z$0;
                i4 = cardiovascularUtil$isPrepare$1.I$0;
                ey2Var2 = (ey2) cardiovascularUtil$isPrepare$1.L$1;
                str2 = (String) cardiovascularUtil$isPrepare$1.L$0;
                ResultKt.throwOnFailure(objR);
                if (((Boolean) objR).booleanValue()) {
                    if (!zT0) {
                        cardiovascularUtil$isPrepare$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        cardiovascularUtil$isPrepare$1.L$1 = SpillingKt.nullOutSpilledVariable(ey2Var2);
                        cardiovascularUtil$isPrepare$1.I$0 = i4;
                        cardiovascularUtil$isPrepare$1.Z$0 = zT0;
                        cardiovascularUtil$isPrepare$1.label = 3;
                        objR = f(cardiovascularUtil$isPrepare$1);
                    }
                    if (!h()) {
                        z = true;
                    }
                    return Boxing.boxBoolean(z);
                }
                f2b.o(TAG, "ecgEnable isPrepare() = " + z);
                return Boxing.boxBoolean(z);
            }
            if (i6 == 3) {
                ResultKt.throwOnFailure(objR);
                if (((Boolean) objR).booleanValue()) {
                    if (!h() || d()) {
                        z = true;
                    }
                }
                f2b.o(TAG, "ecgEnable isPrepare() = " + z);
                return Boxing.boxBoolean(z);
            }
            if (i6 != 4) {
                if (i6 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objR);
                if (((Boolean) objR).booleanValue()) {
                    z = true;
                }
                f2b.o(TAG, "ecgDisable isPrepare() = " + z);
                return Boxing.boxBoolean(z);
            }
            zT0 = cardiovascularUtil$isPrepare$1.Z$0;
            i3 = cardiovascularUtil$isPrepare$1.I$0;
            ey2Var = (ey2) cardiovascularUtil$isPrepare$1.L$1;
            str = (String) cardiovascularUtil$isPrepare$1.L$0;
            ResultKt.throwOnFailure(objR);
            if (((Boolean) objR).booleanValue()) {
                if (!zT0) {
                    cardiovascularUtil$isPrepare$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    cardiovascularUtil$isPrepare$1.L$1 = SpillingKt.nullOutSpilledVariable(ey2Var);
                    cardiovascularUtil$isPrepare$1.I$0 = i3;
                    cardiovascularUtil$isPrepare$1.Z$0 = zT0;
                    cardiovascularUtil$isPrepare$1.label = 5;
                    objR = f(cardiovascularUtil$isPrepare$1);
                }
                z = true;
            }
            f2b.o(TAG, "ecgDisable isPrepare() = " + z);
            return Boxing.boxBoolean(z);
        }
        i2 = cardiovascularUtil$isPrepare$1.I$0;
        ey2VarB = (ey2) cardiovascularUtil$isPrepare$1.L$1;
        currActiveMac = (String) cardiovascularUtil$isPrepare$1.L$0;
        ResultKt.throwOnFailure(objR);
        int i7 = i2;
        zT0 = ((Boolean) objR).booleanValue();
        i = i7;
        if (e()) {
        }
        return coroutine_suspended;
    }

    public final boolean h() {
        boolean zH = hnh.m("SP_NAME_CARDIOVASCULAR").h("SP_KEY_CARDIOVASCULAR_PREPARE_2_STEP_STATE_SP", false);
        f2b.c(TAG, "isPrepareFromSP get() " + zH);
        return zH;
    }

    public final boolean i() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@NotNull Continuation<? super Boolean> continuation) {
        CardiovascularUtil$isUserInfoComplete$1 cardiovascularUtil$isUserInfoComplete$1;
        if (continuation instanceof CardiovascularUtil$isUserInfoComplete$1) {
            cardiovascularUtil$isUserInfoComplete$1 = (CardiovascularUtil$isUserInfoComplete$1) continuation;
            int i = cardiovascularUtil$isUserInfoComplete$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cardiovascularUtil$isUserInfoComplete$1.label = i - Integer.MIN_VALUE;
            } else {
                cardiovascularUtil$isUserInfoComplete$1 = new CardiovascularUtil$isUserInfoComplete$1(this, continuation);
            }
        }
        Object objE = cardiovascularUtil$isUserInfoComplete$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cardiovascularUtil$isUserInfoComplete$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            CardiovascularRepository cardiovascularRepository = new CardiovascularRepository();
            cardiovascularUtil$isUserInfoComplete$1.label = 1;
            objE = cardiovascularRepository.e(cardiovascularUtil$isUserInfoComplete$1);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objE);
        }
        Map map = (Map) objE;
        return Boxing.boxBoolean((((String) map.get(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT)) == null || ((String) map.get("weight")) == null || ((String) map.get(DBTableConstants.DBFamilyMemberInfoTable.SEX)) == null || ((String) map.get("birth")) == null) ? false : true);
    }

    @NotNull
    public final String k(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "% sek", "%s", false, 4, (Object) null), "% s", "%s", false, 4, (Object) null), "% ث", "%s", false, 4, (Object) null);
    }

    public final void l(boolean isPrepare) {
        hnh.m("SP_NAME_CARDIOVASCULAR").D("SP_KEY_CARDIOVASCULAR_PREPARE_2_STEP_STATE_SP", isPrepare);
    }

    public final void m() {
        ip4 ip4Var = lo4.managerApi;
        nn4.m(lo4.devicePrimary.callApi, ip4Var.getCurrActiveMac(), gy2.b(ip4Var.getCurrActiveMac()).u() ? new MessageEvent(1, DMProto$DMCmdId.CID_DM_PULL_UP_DEVICE_APP_SMALL_VALUE, DMProto$PullAppRequest.newBuilder().setAppName("health_check_app").setWinName("main").build().toByteArray()) : new MessageEvent(1, 31, DMProto$Package.newBuilder().setPackageName("com.heytap.wearable.healthassessment").setAction("heytap.wearable.intent.action.health.START_HEALTH_ASSESSMENT").build().toByteArray()), new a(), null, 0L, 0, 56, null);
    }

    public final void n(boolean isPrepare) {
        f2b.o(TAG, "sendPrepareStateToDevice()  isPrepare = " + isPrepare);
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        FitnessProto$CardiovascularPrepareState.Builder builderNewBuilder = FitnessProto$CardiovascularPrepareState.newBuilder();
        builderNewBuilder.setState(isPrepare ? 1 : 0);
        nn4.m(lo4.devicePrimary.callApi, currActiveMac, new MessageEvent(5, 108, builderNewBuilder.build().toByteArray()), new b(), null, 0L, 0, 56, null);
    }

    public final void o(long j) {
        f2b.n("CardiovascularUtil lastRemindPrepareTime set() " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j)));
        hnh.m("SP_NAME_CARDIOVASCULAR").A("SP_KEY_CARDIOVASCULAR_REMIND_PREPARE_TIME", j);
    }
}
