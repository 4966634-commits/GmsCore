package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.protocol.fitness.FitnessProto$RequestWristTemperatureStatus;
import com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureStatus;
import com.oplus.aiunit.vision.jxp;
import com.oplus.aiunit.vision.kjc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jxp;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class jxp {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/jxp$a;", "", "<init>", "()V", "", "value", "", "f", "(I)V", "state", "g", "", IDeviceEvent.FLAG_MAC, "d", "(Ljava/lang/String;)I", "e", CmcdData.STREAMING_FORMAT_HLS, "b", "(Ljava/lang/String;)Ljava/lang/String;", "c", "TAG", "Ljava/lang/String;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jxp$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void i(kjc.a result) {
            Intrinsics.checkNotNullParameter(result, "result");
            int iA = result.a();
            if (iA != 1) {
                if (iA == 2) {
                    f2b.o("WristTemperatureData", " get wrist temperature status bt error");
                    return;
                } else {
                    if (iA != 3) {
                        return;
                    }
                    f2b.o("WristTemperatureData", " get wrist temperature status time out");
                    return;
                }
            }
            MessageEvent messageEventC = result.c();
            if (messageEventC == null) {
                f2b.o("WristTemperatureData", " get wrist temperature status data is null");
                return;
            }
            try {
                FitnessProto$WristTemperatureStatus from = FitnessProto$WristTemperatureStatus.parseFrom(messageEventC.getData());
                if (from == null) {
                    f2b.g("WristTemperatureData", "wrist temperature data from device is null");
                    Unit unit = Unit.INSTANCE;
                } else {
                    Companion companion = jxp.INSTANCE;
                    companion.f(from.getCountdownDays());
                    companion.g(from.getStats());
                }
            } catch (InvalidProtocolBufferException e) {
                f2b.g("WristTemperatureData", "parse data: ex " + e);
                Unit unit2 = Unit.INSTANCE;
            }
        }

        public final String b(String mac) {
            String ssoid = bm.a().getSsoid();
            if (mac == null) {
                mac = "";
            }
            String strD = zpl.d(ssoid + mac + "WristTemperatureCountdown");
            Intrinsics.checkNotNullExpressionValue(strD, "strToMD5(...)");
            return strD;
        }

        public final String c(String mac) {
            String ssoid = bm.a().getSsoid();
            if (mac == null) {
                mac = "";
            }
            String strD = zpl.d(ssoid + mac + "WristTemperatureState");
            Intrinsics.checkNotNullExpressionValue(strD, "strToMD5(...)");
            return strD;
        }

        @JvmStatic
        public final int d(@Nullable String mac) {
            return hnh.m("wrist_temperature_countdown").p(b(mac), -1);
        }

        @JvmStatic
        public final int e(@Nullable String mac) {
            return hnh.m("wrist_temperature_state").p(c(mac), -1);
        }

        @JvmStatic
        public final void f(int value) {
            hnh.m("wrist_temperature_countdown").z(b(jz0.n().q()), value);
            f2b.o("WristTemperatureData", " value = " + value);
        }

        @JvmStatic
        public final void g(int state) {
            hnh.m("wrist_temperature_state").z(c(jz0.n().q()), state);
            f2b.o("WristTemperatureData", " state = " + state);
        }

        @JvmStatic
        public final void h() {
            jz0.n().B(new MessageEvent(5, 124, FitnessProto$RequestWristTemperatureStatus.newBuilder().setTimeStamp((int) System.currentTimeMillis()).build().toByteArray()), new kjc() { // from class: com.oplus.aiunit.vision.ixp
                @Override // com.oplus.aiunit.vision.kjc
                public final void a(kjc.a aVar) {
                    jxp.Companion.i(aVar);
                }
            });
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final int a(@Nullable String str) {
        return INSTANCE.d(str);
    }

    @JvmStatic
    public static final int b(@Nullable String str) {
        return INSTANCE.e(str);
    }

    @JvmStatic
    public static final void c() {
        INSTANCE.h();
    }
}
