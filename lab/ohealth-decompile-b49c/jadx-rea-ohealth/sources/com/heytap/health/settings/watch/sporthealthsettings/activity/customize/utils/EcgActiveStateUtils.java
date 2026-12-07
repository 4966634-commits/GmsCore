package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils;

import android.text.TextUtils;
import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.router.providers.IECGService;
import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.fitness.FitnessProto$EcgActiveState;
import com.heytap.health.protocol.fitness.FitnessProto$EcgActiveStateReply;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.kjc;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.rq6;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.zpl;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings/activity/customize/utils/EcgActiveStateUtils;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class EcgActiveStateUtils {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String b = "EcgActiveStateUtils";

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ9\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010#\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00072\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010(J%\u0010,\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00072\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010(J\u000f\u0010/\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u0010(J\u000f\u00100\u001a\u00020\u000fH\u0002¢\u0006\u0004\b0\u00101R\u001a\u00102\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010(R$\u0010:\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010=\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b;\u00107\"\u0004\b<\u00109R\u0014\u0010>\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u00103R\u0014\u0010?\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u00103R\u0014\u0010@\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u00103R\u0014\u0010A\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010C\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010B¨\u0006D"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings/activity/customize/utils/EcgActiveStateUtils$Companion;", "", "<init>", "()V", "", ExifInterface.LONGITUDE_EAST, "Lcom/oplus/aiunit/vision/ci3;", "Lcom/heytap/health/device_settings/setting/EcgActiveStateBean;", "resultCallback", "n", "(Lcom/oplus/aiunit/vision/ci3;)V", "", "activeTime", "", "activeArea", "", "syncSpAndCloud", CmcdData.STREAM_TYPE_LIVE, "(JLjava/lang/String;ZLcom/oplus/aiunit/vision/ci3;)V", "k", "q", "()Lcom/heytap/health/device_settings/setting/EcgActiveStateBean;", "activeState", "needLimit", "y", "(Lcom/heytap/health/device_settings/setting/EcgActiveStateBean;Z)V", TtmlNode.TAG_P, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countryCode", "", "o", "(Ljava/lang/String;)I", "state", "Lkotlin/Function1;", "callback", "z", "(Lcom/heytap/health/device_settings/setting/EcgActiveStateBean;Lkotlin/jvm/functions/Function1;)V", "B", "(Lcom/heytap/health/device_settings/setting/EcgActiveStateBean;)V", "r", "()Ljava/lang/String;", "bean", "Lkotlin/Function0;", "block", "j", "(Lcom/heytap/health/device_settings/setting/EcgActiveStateBean;Lkotlin/jvm/functions/Function0;)V", "u", CmcdData.STREAMING_FORMAT_SS, "x", "()Z", "TAG", "Ljava/lang/String;", "w", "value", "t", "()J", "C", "(J)V", "lastRemindPrepareTime", "v", "D", "saveEcgStateToCloudTime", "ECG_ACTIVE_SETTING_KEY", "ECG_RTOS_ACTIVE_SETTING_KEY", "SP_KEY_ECG_REMIND_PREPARE_TIME", "ACTIVATE_SOURCE_NEED_ACTIVATE", "I", "ACTIVATE_SOURCE_NO_REGISTER", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEcgActiveStateUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgActiveStateUtils.kt\ncom/heytap/health/settings/watch/sporthealthsettings/activity/customize/utils/EcgActiveStateUtils$Companion\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,486:1\n351#2,11:487\n1#3:498\n*S KotlinDebug\n*F\n+ 1 EcgActiveStateUtils.kt\ncom/heytap/health/settings/watch/sporthealthsettings/activity/customize/utils/EcgActiveStateUtils$Companion\n*L\n244#1:487,11\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void A(Function1 function1, kjc.a result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (!result.d()) {
                function1.invoke(Boolean.FALSE);
                if (result.e()) {
                    f2b.o(EcgActiveStateUtils.INSTANCE.w(), "enableEcgActive result time out");
                    return;
                } else {
                    f2b.o(EcgActiveStateUtils.INSTANCE.w(), "enableEcgActive result BT error");
                    return;
                }
            }
            try {
                FitnessProto$EcgActiveStateReply from = FitnessProto$EcgActiveStateReply.parseFrom(result.c().getData());
                int type = from.getType();
                int value = from.getValue();
                boolean z = type == 2;
                f2b.o(EcgActiveStateUtils.INSTANCE.w(), "enableEcgActive result type: " + type + " value=" + value);
                function1.invoke(Boolean.valueOf(z));
            } catch (InvalidProtocolBufferException e) {
                f2b.o(EcgActiveStateUtils.INSTANCE.w(), "Parse enableEcgActive response msg fail=" + e);
                function1.invoke(Boolean.FALSE);
            }
        }

        public static final Unit m(boolean z, EcgActiveStateBean ecgActiveStateBean, ci3 ci3Var, boolean z2) {
            if (z2) {
                if (z) {
                    Companion companion = EcgActiveStateUtils.INSTANCE;
                    companion.B(ecgActiveStateBean);
                    companion.y(ecgActiveStateBean, false);
                }
                if (ci3Var != null) {
                    ci3Var.onResult(ecgActiveStateBean);
                }
            } else if (ci3Var != null) {
                ci3Var.onResult(null);
            }
            return Unit.INSTANCE;
        }

        public final void B(EcgActiveStateBean state) {
            f2b.c(w(), "setEcgActiveStateSp() value=" + state);
            hnh.m("ecg_active_state").B(r(), GsonUtil.e(state));
        }

        public final void C(long j) {
            f2b.o(w(), "lastRemindPrepareTime set() " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j)));
            hnh.m("ecg_active_state").A(u(), j);
        }

        public final void D(long j) {
            hnh.m("ecg_active_state").A(s(), j);
        }

        @JvmStatic
        public final void E() {
            if (!bm.a().isLogin()) {
                f2b.g(w(), "syncDeviceEcgActiveState() fail no login");
                return;
            }
            if (!jz0.n().t()) {
                f2b.g(w(), "syncDeviceEcgActiveState() fail bt no connect");
                return;
            }
            if (lo4.businessApi.getVirtualAccountData(lo4.managerApi.getCurrentConnectId()) != null) {
                f2b.g(w(), "syncDeviceEcgActiveState() family device, don't sync");
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1(null), 3, null);
            }
        }

        public final void j(EcgActiveStateBean bean, Function0<Unit> block) {
            if (bean.registerAreaSate != 0 || TextUtils.isEmpty(bean.area)) {
                return;
            }
            String area = bean.area;
            Intrinsics.checkNotNullExpressionValue(area, "area");
            bean.registerAreaSate = o(area);
            block.invoke();
        }

        @JvmStatic
        public final void k() {
            f2b.c(w(), "clearEcgActiveStateSp()");
            hnh.m("ecg_active_state").H(r());
        }

        @JvmStatic
        public final void l(long activeTime, @NotNull String activeArea, final boolean syncSpAndCloud, @Nullable final ci3<EcgActiveStateBean> resultCallback) {
            Intrinsics.checkNotNullParameter(activeArea, "activeArea");
            final EcgActiveStateBean ecgActiveStateBean = new EcgActiveStateBean(true, activeTime, activeArea, o(activeArea));
            ip4 ip4Var = lo4.managerApi;
            if (!ip4Var.isCurrentConnected()) {
                if (resultCallback != null) {
                    resultCallback.onResult(null);
                }
                f2b.o(w(), "device disconn");
                return;
            }
            if (lo4.businessApi.getVirtualAccountData(ip4Var.getCurrentConnectId()) == null) {
                z(ecgActiveStateBean, new Function1() { // from class: com.oplus.aiunit.vision.iq6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EcgActiveStateUtils.Companion.m(syncSpAndCloud, ecgActiveStateBean, resultCallback, ((Boolean) obj).booleanValue());
                    }
                });
                return;
            }
            f2b.v(w(), "enableDeviceEcgActiveState() family device, no support");
            if (resultCallback != null) {
                resultCallback.onResult(null);
            }
        }

        @JvmStatic
        public final void n(@NotNull ci3<EcgActiveStateBean> resultCallback) {
            Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
            if (!bm.a().isLogin()) {
                f2b.o(w(), "getAccountEcgActiveState() no login return null");
                resultCallback.onResult(null);
                return;
            }
            EcgActiveStateBean ecgActiveStateBeanQ = q();
            if (ecgActiveStateBeanQ == null || !ecgActiveStateBeanQ.isActive) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new EcgActiveStateUtils$Companion$getAccountEcgActiveState$1(resultCallback, null), 3, null);
                return;
            }
            f2b.o(w(), "getAccountEcgActiveState() from Sp = " + ecgActiveStateBeanQ);
            resultCallback.onResult(ecgActiveStateBeanQ);
        }

        public final int o(String countryCode) {
            return ((IECGService) u1.c().g(IECGService.class)).r2(countryCode) ? 2 : 1;
        }

        public final Object p(Continuation<? super EcgActiveStateBean> continuation) {
            return BuildersKt.withContext(Dispatchers.getIO(), new EcgActiveStateUtils$Companion$getCloudEcgActiveState$2(null), continuation);
        }

        @Nullable
        public final EcgActiveStateBean q() {
            String strR = r();
            boolean zE = hnh.m("ecg_active_state").e(strR);
            String strT = zE ? hnh.m("ecg_active_state").t(strR) : null;
            f2b.o(w(), "getEcgActiveStateSp() hasSp=" + zE + "; result=" + strT);
            if (strT != null) {
                return (EcgActiveStateBean) GsonUtil.a(strT, EcgActiveStateBean.class);
            }
            return null;
        }

        public final String r() {
            if (x()) {
                String strD = zpl.d(bm.a().getSsoid() + "AccountRtosEcgActiveState");
                Intrinsics.checkNotNull(strD);
                return strD;
            }
            String strD2 = zpl.d(bm.a().getSsoid() + "AccountEcgActiveState");
            Intrinsics.checkNotNull(strD2);
            return strD2;
        }

        public final String s() {
            if (x()) {
                return bm.a().getSsoid() + "SP_SAVE_TO_CLOUD_RTOS";
            }
            return bm.a().getSsoid() + "SP_SAVE_TO_CLOUD";
        }

        public final long t() {
            long jR = hnh.m("ecg_active_state").r(u(), 0L);
            f2b.o(w(), "lastRemindPrepareTime get() " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", jR)));
            return jR;
        }

        public final String u() {
            return x() ? "SP_KEY_RTOS_ECG_REMIND_PREPARE_TIME" : "SP_KEY_ECG_REMIND_PREPARE_TIME";
        }

        public final long v() {
            hnh hnhVarM = hnh.m("ecg_active_state");
            String strS = s();
            if (!hnhVarM.e(strS)) {
                return 0L;
            }
            long jR = hnhVarM.r(strS, 0L);
            f2b.o(w(), "hadSaveEcgStateToCloud get() " + jR);
            return jR;
        }

        @NotNull
        public final String w() {
            return EcgActiveStateUtils.b;
        }

        public final boolean x() {
            UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
            return userDeviceInfoH != null && rq6.a(userDeviceInfoH.getMac()).d();
        }

        @JvmStatic
        public final void y(EcgActiveStateBean activeState, boolean needLimit) {
            boolean z = v() == 0 || System.currentTimeMillis() - v() > 604800000;
            if (!needLimit || z) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new EcgActiveStateUtils$Companion$saveAccountEcgActiveStateToCloud$1(activeState, null), 3, null);
            } else {
                f2b.o(w(), "saveAccountEcgActiveState no need to sync to cloud, return");
            }
        }

        public final void z(EcgActiveStateBean state, final Function1<? super Boolean, Unit> callback) {
            boolean z = state.isActive;
            f2b.o(w(), "enable Ecg Active = " + (z ? 1 : 0));
            IECGService iECGService = (IECGService) u1.c().g(IECGService.class);
            jz0.n().A(new MessageEvent(5, 107, FitnessProto$EcgActiveState.newBuilder().setType(2).setValue(z ? 1 : 0).setActiveTime(state.activeTime).setArea(state.area).setIsAreaInWhitelist(iECGService.M1(state.area) || iECGService.r2(state.area)).setRegistrationState(state.registerAreaSate).setCompatVersion(1).build().toByteArray()), 5000, new kjc() { // from class: com.oplus.aiunit.vision.hq6
                @Override // com.oplus.aiunit.vision.kjc
                public final void a(kjc.a aVar) {
                    EcgActiveStateUtils.Companion.A(callback, aVar);
                }
            });
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final void b() {
        INSTANCE.k();
    }

    @JvmStatic
    public static final void c(long j, @NotNull String str, boolean z, @Nullable ci3<EcgActiveStateBean> ci3Var) {
        INSTANCE.l(j, str, z, ci3Var);
    }

    @JvmStatic
    public static final void d(@NotNull ci3<EcgActiveStateBean> ci3Var) {
        INSTANCE.n(ci3Var);
    }

    @JvmStatic
    public static final void e() {
        INSTANCE.E();
    }
}
