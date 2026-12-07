package com.heytap.health.settings.watch.sporthealthsettings2;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.protocol.fitness.FitnessProto$IntRequest;
import com.heytap.health.protocol.fitness.FitnessProto$SHSData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SHSettingsData;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSettingBTRepository;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.c36;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.khh;
import com.oplus.aiunit.vision.kjc;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.r5k;
import com.oplus.aiunit.vision.z36;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingBTRepository;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SHSettingBTRepository {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingBTRepository$Companion;", "", "<init>", "()V", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "item", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_MESSAGE, "Lcom/oplus/aiunit/vision/ci3;", "", "callback", "", "d", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/ci3;)V", "c", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "switchType", "deviceMac", "deviceModel", "Lcom/oplus/aiunit/vision/pp0;", "Lcom/oplus/aiunit/vision/c36;", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/pp0;", "TAG", "Ljava/lang/String;", "", "SH_SETTING_BT_MSG_TIMEOUT", "J", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit f(String str, String str2, String str3, final Function1 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            if (!Intrinsics.areEqual(str, lo4.managerApi.getCurrentConnectId())) {
                block.invoke(Result.m4888boximpl(Result.m4889constructorimpl(null)));
                return Unit.INSTANCE;
            }
            FitnessProto$IntRequest fitnessProto$IntRequestBuild = FitnessProto$IntRequest.newBuilder().setValue(bbo.v(str2)).build();
            final boolean zD2 = z36.a(str3).D2();
            jz0.n().A(new MessageEvent(5, zD2 ? FitnessProto$FitnessCmdId.CMD_MCU_READ_SPORT_HEALTH_SETTING_VALUE : 71, fitnessProto$IntRequestBuild.toByteArray()), AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, new kjc() { // from class: com.oplus.aiunit.vision.dgh
                @Override // com.oplus.aiunit.vision.kjc
                public final void a(kjc.a aVar) {
                    SHSettingBTRepository.Companion.g(zD2, block, aVar);
                }
            });
            return Unit.INSTANCE;
        }

        public static final void g(boolean z, Function1 function1, kjc.a result) {
            String data;
            Intrinsics.checkNotNullParameter(result, "result");
            if (!result.d()) {
                f2b.o("SHS-SettingBTRepository", "Load setting from device fail=" + result.b());
                function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(null)));
                return;
            }
            try {
                if (z) {
                    String strC = o1e.c(FitnessProtoV2$SHSettingsData.parseFrom(result.c().getData()));
                    Intrinsics.checkNotNullExpressionValue(strC, "toJson(...)");
                    data = StringsKt.replace$default(new Regex("_\":").replace(strC, "\":"), "aFib", "AFib", false, 4, (Object) null);
                    f2b.o("SHS-SettingBTRepository", "Device sport health setting data=" + o1e.c(data));
                } else {
                    FitnessProto$SHSData from = FitnessProto$SHSData.parseFrom(result.c().getData());
                    f2b.o("SHS-SettingBTRepository", "Device sport health setting data=" + o1e.c(from));
                    data = from.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                }
                if (data.length() == 0) {
                    f2b.o("SHS-SettingBTRepository", "Parse device setting fail jsonData isEmpty");
                    function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(null)));
                    return;
                }
                try {
                    function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl((c36) new Gson().fromJson(data, c36.class))));
                } catch (Exception e) {
                    f2b.g("SHS-SettingBTRepository", "Parse device setting fail=" + e);
                    function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(null)));
                }
            } catch (InvalidProtocolBufferException e2) {
                f2b.o("SHS-SettingBTRepository", "Parse device shs msg msg fail=" + e2);
                function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(null)));
            }
        }

        @JvmStatic
        public final void c(@NotNull SportHealthSetting item, @Nullable MessageEvent msg) {
            Intrinsics.checkNotNullParameter(item, "item");
            d(item, msg, null);
        }

        @JvmStatic
        public final void d(@NotNull SportHealthSetting item, @Nullable MessageEvent msg, @Nullable ci3<Integer> callback) {
            Intrinsics.checkNotNullParameter(item, "item");
            ip4 ip4Var = lo4.managerApi;
            if (!ip4Var.isCurrentConnected()) {
                if (khh.INSTANCE.d(item)) {
                    if (callback != null) {
                        callback.onResult(0);
                    }
                } else if (callback != null) {
                    callback.onResult(1);
                }
                f2b.o("SHS-SettingBTRepository", "Change device setting fail device disconnect");
                return;
            }
            String currentConnectId = ip4Var.getCurrentConnectId();
            if (msg != null) {
                BuildersKt__Builders_commonKt.launch$default(r5k.j, null, null, new SHSettingBTRepository$Companion$changeDeviceSetting$1(currentConnectId, msg, callback, item, null), 3, null);
                return;
            }
            if (khh.INSTANCE.d(item)) {
                if (callback != null) {
                    callback.onResult(0);
                }
            } else if (callback != null) {
                callback.onResult(3);
            }
            f2b.o("SHS-SettingBTRepository", "Change device setting fail, msg is null setting = " + item.name());
        }

        @NotNull
        public final pp0<c36> e(@NotNull final String switchType, @NotNull final String deviceMac, @NotNull final String deviceModel) {
            Intrinsics.checkNotNullParameter(switchType, "switchType");
            Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
            Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
            return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.cgh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SHSettingBTRepository.Companion.f(deviceMac, switchType, deviceModel, (Function1) obj);
                }
            });
        }

        public Companion() {
        }
    }
}
