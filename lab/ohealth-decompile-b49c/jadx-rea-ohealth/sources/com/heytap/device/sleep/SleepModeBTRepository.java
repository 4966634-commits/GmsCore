package com.heytap.device.sleep;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.SleepModelSettings;
import com.heytap.device.sleep.SleepModeBTRepository;
import com.heytap.health.protocol.fitness.FitnessProto$CloseMusic;
import com.heytap.health.protocol.fitness.FitnessProto$IntRequest;
import com.heytap.health.protocol.fitness.FitnessProto$SleepGoal;
import com.heytap.health.protocol.fitness.FitnessProto$SleepModelSetting;
import com.heytap.health.protocol.fitness.FitnessProto$SleepSetting;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.pcj;
import com.oplus.aiunit.vision.qck;
import com.oplus.aiunit.vision.taj;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/device/sleep/SleepModeBTRepository;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SleepModeBTRepository {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010#\u001a\u00020\"H\u0086@¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\nH\u0007¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\nH\u0007¢\u0006\u0004\b2\u00101J\u001f\u00104\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u001eH\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"2\u0006\u00106\u001a\u00020\u001eH\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/heytap/device/sleep/SleepModeBTRepository$Companion;", "", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;", "rest", "v", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;)V", "", "isMcuSetting", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;Z)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRemind;", "stayUpRemind", "w", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRemind;)V", "j", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRemind;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "bedTimeRemind", "r", "c", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRemind;Z)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "isCloseMusic", "q", "(Z)V", "d", "(ZZ)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "", "time", "u", "(I)V", "Lcom/heytap/databaseengine/model/SleepModelSettings;", "setting", "f", "(Lcom/heytap/databaseengine/model/SleepModelSettings;Z)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "t", "(Lcom/heytap/databaseengine/model/SleepModelSettings;)V", "Lcom/heytap/health/protocol/fitness/FitnessProto$SleepModelSetting;", TtmlNode.TAG_P, "(Lcom/heytap/databaseengine/model/SleepModelSettings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lcom/heytap/databaseengine/model/SleepModelSettings;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "sleepGoal", "g", "(IZ)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "k", "maxRestCountPerDay", "o", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;I)Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;", CmcdConfiguration.KEY_CONTENT_ID, CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/databaseengine/model/SleepModelSettings;I)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "", "TAG", "Ljava/lang/String;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final boolean l(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.o8() || applyInfo.D8(es5.BaseDevice.a.b.c) || applyInfo.p8();
        }

        public static final boolean n(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.j8();
        }

        @JvmStatic
        @NotNull
        public final MessageEvent c(@NotNull SleepSettingBean.SleepRemind bedTimeRemind, boolean isMcuSetting) {
            Intrinsics.checkNotNullParameter(bedTimeRemind, "bedTimeRemind");
            return new MessageEvent(5, isMcuSetting ? 208 : 77, pcj.B(bedTimeRemind).toByteArray());
        }

        @JvmStatic
        @NotNull
        public final MessageEvent d(boolean isCloseMusic, boolean isMcuSetting) {
            return new MessageEvent(5, isMcuSetting ? 207 : 76, FitnessProto$CloseMusic.newBuilder().setCloseMusic(isCloseMusic ? 1 : 0).build().toByteArray());
        }

        @JvmStatic
        @NotNull
        public final MessageEvent e(@NotNull SleepModelSettings setting) {
            Intrinsics.checkNotNullParameter(setting, "setting");
            return h(setting, k() ? 204 : 73);
        }

        @JvmStatic
        @NotNull
        public final MessageEvent f(@NotNull SleepModelSettings setting, boolean isMcuSetting) {
            Intrinsics.checkNotNullParameter(setting, "setting");
            return h(setting, isMcuSetting ? 205 : 74);
        }

        @JvmStatic
        @NotNull
        public final MessageEvent g(int sleepGoal, boolean isMcuSetting) {
            return new MessageEvent(5, isMcuSetting ? 210 : 81, FitnessProto$SleepGoal.newBuilder().setSleepGoalTime(sleepGoal).build().toByteArray());
        }

        public final MessageEvent h(SleepModelSettings setting, int cid) {
            return new MessageEvent(5, cid, pcj.C(setting).toByteArray());
        }

        @JvmStatic
        @NotNull
        public final MessageEvent i(@NotNull SleepSettingBean.SleepRestSetting rest, boolean isMcuSetting) {
            FitnessProto$SleepSetting fitnessProto$SleepSettingD;
            Intrinsics.checkNotNullParameter(rest, "rest");
            boolean zM = pcj.m();
            int iF = pcj.f();
            if (zM) {
                fitnessProto$SleepSettingD = pcj.D(o(rest, iF));
            } else {
                taj tajVar = taj.a;
                List<SleepSettingBean.SleepRest> sleepRests = rest.getSleepRests();
                Intrinsics.checkNotNullExpressionValue(sleepRests, "getSleepRests(...)");
                fitnessProto$SleepSettingD = pcj.A(tajVar.m(tajVar.d(sleepRests)));
            }
            f2b.o("SleepModeBTRepository", "Build sleep rest pb msg, supportMultipleRest=" + zM + " maxRestCountPerDay=" + iF + " restSize=" + rest.getSleepRests().size());
            return new MessageEvent(5, isMcuSetting ? 206 : 75, fitnessProto$SleepSettingD.toByteArray());
        }

        @JvmStatic
        @NotNull
        public final MessageEvent j(@NotNull SleepSettingBean.SleepRemind stayUpRemind) {
            Intrinsics.checkNotNullParameter(stayUpRemind, "stayUpRemind");
            return new MessageEvent(5, 78, pcj.E(stayUpRemind).toByteArray());
        }

        @JvmStatic
        public final boolean k() {
            return ((Boolean) ur5.d(pcj.b()).a(new Function1() { // from class: com.oplus.aiunit.vision.c7j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SleepModeBTRepository.Companion.l((uv5) obj));
                }
            })).booleanValue();
        }

        @JvmStatic
        public final boolean m() {
            return ((Boolean) ur5.d(pcj.b()).a(new Function1() { // from class: com.oplus.aiunit.vision.d7j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SleepModeBTRepository.Companion.n((uv5) obj));
                }
            })).booleanValue();
        }

        public final SleepSettingBean.SleepRestSetting o(SleepSettingBean.SleepRestSetting rest, int maxRestCountPerDay) {
            taj tajVar = taj.a;
            List<SleepSettingBean.SleepRest> sleepRests = rest.getSleepRests();
            Intrinsics.checkNotNullExpressionValue(sleepRests, "getSleepRests(...)");
            List<SleepSettingBean.SleepRest> listK = tajVar.k(sleepRests, maxRestCountPerDay);
            if (listK == rest.getSleepRests()) {
                return rest;
            }
            SleepSettingBean.SleepRestSetting sleepRestSetting = new SleepSettingBean.SleepRestSetting();
            sleepRestSetting.setSleepRestSwitch(rest.getSleepRestSwitch());
            sleepRestSetting.setSleepRests(listK);
            return sleepRestSetting;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object p(@NotNull SleepModelSettings sleepModelSettings, @NotNull Continuation<? super FitnessProto$SleepModelSetting> continuation) {
            SleepModeBTRepository$Companion$readDeviceSleepModeState$1 sleepModeBTRepository$Companion$readDeviceSleepModeState$1;
            if (continuation instanceof SleepModeBTRepository$Companion$readDeviceSleepModeState$1) {
                sleepModeBTRepository$Companion$readDeviceSleepModeState$1 = (SleepModeBTRepository$Companion$readDeviceSleepModeState$1) continuation;
                int i = sleepModeBTRepository$Companion$readDeviceSleepModeState$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    sleepModeBTRepository$Companion$readDeviceSleepModeState$1.label = i - Integer.MIN_VALUE;
                } else {
                    sleepModeBTRepository$Companion$readDeviceSleepModeState$1 = new SleepModeBTRepository$Companion$readDeviceSleepModeState$1(this, continuation);
                }
            }
            SleepModeBTRepository$Companion$readDeviceSleepModeState$1 sleepModeBTRepository$Companion$readDeviceSleepModeState$12 = sleepModeBTRepository$Companion$readDeviceSleepModeState$1;
            Object objF = sleepModeBTRepository$Companion$readDeviceSleepModeState$12.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = sleepModeBTRepository$Companion$readDeviceSleepModeState$12.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objF);
                    SleepModelSettings sleepModelSettingsM4830clone = sleepModelSettings.m4830clone();
                    Intrinsics.checkNotNullExpressionValue(sleepModelSettingsM4830clone, "clone(...)");
                    sleepModelSettingsM4830clone.setTimestamp(0L);
                    MessageEvent messageEventE = e(sleepModelSettings);
                    Result.Companion companion = Result.INSTANCE;
                    nn4 nn4Var = lo4.devicePrimary.callApi;
                    sleepModeBTRepository$Companion$readDeviceSleepModeState$12.L$0 = SpillingKt.nullOutSpilledVariable(sleepModelSettings);
                    sleepModeBTRepository$Companion$readDeviceSleepModeState$12.L$1 = SpillingKt.nullOutSpilledVariable(sleepModelSettingsM4830clone);
                    sleepModeBTRepository$Companion$readDeviceSleepModeState$12.L$2 = SpillingKt.nullOutSpilledVariable(messageEventE);
                    sleepModeBTRepository$Companion$readDeviceSleepModeState$12.I$0 = 0;
                    sleepModeBTRepository$Companion$readDeviceSleepModeState$12.label = 1;
                    objF = nn4.f(nn4Var, messageEventE, null, 0L, 0, sleepModeBTRepository$Companion$readDeviceSleepModeState$12, 14, null);
                    if (objF == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objF);
                }
                MessageEvent messageEvent = (MessageEvent) objF;
                if (messageEvent != null) {
                    return FitnessProto$SleepModelSetting.parseFrom(messageEvent.getData());
                }
                f2b.g("SleepModeManager", "readDeviceSleepModeState sendMessageWithCoroutine response is null");
                return null;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
                if (thM4892exceptionOrNullimpl != null) {
                    f2b.o("SleepModeManager", "Read device sleep mode, parse response msg fail:" + thM4892exceptionOrNullimpl);
                }
                return null;
            }
        }

        @JvmStatic
        public final void q(boolean isCloseMusic) {
            f2b.o("SleepModeBTRepository", "Send Msg Close music  to devices, isClose=" + isCloseMusic);
            jz0.n().z(d(isCloseMusic, k()));
        }

        @JvmStatic
        public final void r(@NotNull SleepSettingBean.SleepRemind bedTimeRemind) {
            Intrinsics.checkNotNullParameter(bedTimeRemind, "bedTimeRemind");
            if (bedTimeRemind.getRemindSwitch() == -1 || bedTimeRemind.getRemindTime() == -1) {
                return;
            }
            MessageEvent messageEventC = c(bedTimeRemind, k());
            f2b.o("SleepModeBTRepository", "Send Msg BED_TIME to devices =" + o1e.c(bedTimeRemind));
            jz0.n().z(messageEventC);
        }

        @JvmStatic
        public final void s() {
            if (pcj.t() && qck.a(pcj.b())) {
                return;
            }
            jz0.n().z(new MessageEvent(5, 80, FitnessProto$IntRequest.newBuilder().setValue(100000).build().toByteArray()));
        }

        @JvmStatic
        public final void t(@NotNull SleepModelSettings setting) {
            Intrinsics.checkNotNullParameter(setting, "setting");
            MessageEvent messageEventE = e(setting);
            f2b.o("SleepModeBTRepository", "Send get sleep mode msg to device=" + o1e.c(setting) + " cid=" + messageEventE.getCommandId());
            jz0.n().z(messageEventE);
        }

        public final void u(int time) {
            boolean zK = k();
            f2b.o("SleepModeBTRepository", "Send sleep goal to device, goal=" + time + " isMcu=" + zK);
            jz0.n().z(g(time, zK));
        }

        @JvmStatic
        public final void v(@Nullable SleepSettingBean.SleepRestSetting rest) {
            if (!jz0.n().t()) {
                f2b.o("SleepModeBTRepository", "Send sleep rest to device fail, device not connect");
                return;
            }
            if (rest == null) {
                f2b.o("SleepModeBTRepository", "Send sleep rest to device fail, rest is null");
                return;
            }
            f2b.o("SleepModeBTRepository", "Send sleep rest to device, rest=" + rest);
            jz0.n().z(i(rest, k()));
        }

        @JvmStatic
        public final void w(@NotNull SleepSettingBean.SleepRemind stayUpRemind) {
            Intrinsics.checkNotNullParameter(stayUpRemind, "stayUpRemind");
            if (stayUpRemind.getRemindSwitch() == -1 || stayUpRemind.getRemindTime() == -1) {
                return;
            }
            f2b.o("SleepModeBTRepository", "Send Msg Stay up BED_TIME to devices =" + o1e.c(stayUpRemind));
            jz0.n().z(j(stayUpRemind));
        }

        public Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final MessageEvent a(@NotNull SleepSettingBean.SleepRemind sleepRemind, boolean z) {
        return INSTANCE.c(sleepRemind, z);
    }

    @JvmStatic
    @NotNull
    public static final MessageEvent b(boolean z, boolean z2) {
        return INSTANCE.d(z, z2);
    }

    @JvmStatic
    @NotNull
    public static final MessageEvent c(@NotNull SleepModelSettings sleepModelSettings, boolean z) {
        return INSTANCE.f(sleepModelSettings, z);
    }

    @JvmStatic
    @NotNull
    public static final MessageEvent d(int i, boolean z) {
        return INSTANCE.g(i, z);
    }

    @JvmStatic
    @NotNull
    public static final MessageEvent e(@NotNull SleepSettingBean.SleepRestSetting sleepRestSetting, boolean z) {
        return INSTANCE.i(sleepRestSetting, z);
    }

    @JvmStatic
    @NotNull
    public static final MessageEvent f(@NotNull SleepSettingBean.SleepRemind sleepRemind) {
        return INSTANCE.j(sleepRemind);
    }

    @JvmStatic
    public static final boolean g() {
        return INSTANCE.k();
    }
}
