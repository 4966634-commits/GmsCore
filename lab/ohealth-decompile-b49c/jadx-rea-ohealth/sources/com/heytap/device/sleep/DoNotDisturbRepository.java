package com.heytap.device.sleep;

import android.annotation.SuppressLint;
import android.app.OplusNotificationManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.dnd.DNDProto$DoNotDisturb;
import com.heytap.health.protocol.dnd.DNDProto$DoNotDisturbSupport;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.xyc;
import com.oplus.aiunit.vision.y9k;
import com.oplus.os.OplusBuild;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/device/sleep/DoNotDisturbRepository;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DoNotDisturbRepository {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final Uri b = Settings.Global.getUriFor("zen_mode");

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0006R\u001f\u0010\u001b\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010!¨\u0006#"}, d2 = {"Lcom/heytap/device/sleep/DoNotDisturbRepository$Companion;", "", "<init>", "()V", "", "d", "()Z", "f", "Lcom/heytap/health/protocol/dnd/DNDProto$DoNotDisturb;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/protocol/dnd/DNDProto$DoNotDisturb;", "isPhoneSupport", "", "j", "(Z)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isDNDEnable", "b", "", "timestamp", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "e", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "DND_URI", "Landroid/net/Uri;", "c", "()Landroid/net/Uri;", "", "TAG", "Ljava/lang/String;", "ZEN_MODE_EXT_INF", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/device/sleep/DoNotDisturbRepository$Companion$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements kp4 {
            @Override // com.oplus.aiunit.vision.kp4
            public void a(String mac, MessageEvent response) {
                Intrinsics.checkNotNullParameter(mac, "mac");
                Intrinsics.checkNotNullParameter(response, "response");
                f2b.o("DoNotDisturbHelper", "Change device dnd success");
            }

            @Override // com.oplus.aiunit.vision.kp4
            public void b(DMCallException throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                f2b.o("DoNotDisturbHelper", "Change device dnd fail=" + throwable);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(boolean isDNDEnable, int timestamp) {
            f2b.o("DoNotDisturbHelper", "Change device dnd, enable=" + isDNDEnable + " timestamp=" + timestamp);
            MessageEvent messageEvent = new MessageEvent(1, 108, DNDProto$DoNotDisturb.newBuilder().setStatus(isDNDEnable ? 1 : 0).setStatusChangedTime(timestamp).build().toByteArray());
            String activeNodeId = lo4.managerApi.getActiveNodeId();
            if (activeNodeId == null) {
                f2b.o("DoNotDisturbHelper", "Change device dnd fail, active device is null");
            } else {
                nn4.m(lo4.devicePrimary.callApi, activeNodeId, messageEvent, new a(), null, 0L, 0, 56, null);
            }
        }

        @SuppressLint({"ServiceCast", "ObsoleteSdkInt"})
        public final void b(boolean isDNDEnable) {
            try {
                f2b.o("DoNotDisturbHelper", "Change phone zenMode=" + (isDNDEnable ? 1 : 0));
                if (!e()) {
                    xyc.a(jf8.a(), isDNDEnable ? 1 : 0, null, "HealthAPP Sync Watch");
                    return;
                }
                f2b.o("DoNotDisturbHelper", "Change phone zenMode=" + (isDNDEnable ? 1 : 0) + ", use new API");
                new OplusNotificationManager().setZenMode(isDNDEnable ? 1 : 0, (Uri) null, "HealthAPP Sync Watch");
            } catch (Throwable th) {
                f2b.o("DoNotDisturbHelper", "Change phone zenMode error=" + th);
            }
        }

        public final Uri c() {
            return DoNotDisturbRepository.b;
        }

        public final boolean d() {
            String currentConnectId = lo4.managerApi.getCurrentConnectId();
            if (currentConnectId == null) {
                return false;
            }
            return y9k.a(currentConnectId).l5();
        }

        public final boolean e() {
            return Build.VERSION.SDK_INT >= 33 && OplusBuild.VERSION.SDK_VERSION >= 34;
        }

        public final boolean f() {
            Object objM4889constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(!TextUtils.isEmpty(Settings.Global.getString(jf8.a().getContentResolver(), "zen_mode_ext_info"))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
                objM4889constructorimpl = Boolean.FALSE;
            }
            return ((Boolean) objM4889constructorimpl).booleanValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object g(@NotNull Continuation<? super DNDProto$DoNotDisturb> continuation) {
            DoNotDisturbRepository$Companion$readDNDFromDevice$1 doNotDisturbRepository$Companion$readDNDFromDevice$1;
            if (continuation instanceof DoNotDisturbRepository$Companion$readDNDFromDevice$1) {
                doNotDisturbRepository$Companion$readDNDFromDevice$1 = (DoNotDisturbRepository$Companion$readDNDFromDevice$1) continuation;
                int i = doNotDisturbRepository$Companion$readDNDFromDevice$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    doNotDisturbRepository$Companion$readDNDFromDevice$1.label = i - Integer.MIN_VALUE;
                } else {
                    doNotDisturbRepository$Companion$readDNDFromDevice$1 = new DoNotDisturbRepository$Companion$readDNDFromDevice$1(this, continuation);
                }
            }
            DoNotDisturbRepository$Companion$readDNDFromDevice$1 doNotDisturbRepository$Companion$readDNDFromDevice$12 = doNotDisturbRepository$Companion$readDNDFromDevice$1;
            Object objB = doNotDisturbRepository$Companion$readDNDFromDevice$12.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = doNotDisturbRepository$Companion$readDNDFromDevice$12.label;
            try {
            } catch (Throwable th) {
                Result.Companion companion = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                String activeNodeId = lo4.managerApi.getActiveNodeId();
                if (activeNodeId != null) {
                    MessageEvent messageEvent = new MessageEvent(1, 107, null);
                    Result.Companion companion2 = Result.INSTANCE;
                    nn4 nn4Var = lo4.devicePrimary.callApi;
                    doNotDisturbRepository$Companion$readDNDFromDevice$12.L$0 = SpillingKt.nullOutSpilledVariable(activeNodeId);
                    doNotDisturbRepository$Companion$readDNDFromDevice$12.L$1 = SpillingKt.nullOutSpilledVariable(messageEvent);
                    doNotDisturbRepository$Companion$readDNDFromDevice$12.I$0 = 0;
                    doNotDisturbRepository$Companion$readDNDFromDevice$12.label = 1;
                    objB = nn4.b(nn4Var, activeNodeId, messageEvent, null, DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT, 0, doNotDisturbRepository$Companion$readDNDFromDevice$12, 20, null);
                    if (objB == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                f2b.g("DoNotDisturbHelper", "Read dnd from device fail, not response");
                return null;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
            MessageEvent messageEvent2 = (MessageEvent) objB;
            if (messageEvent2 == null) {
                Result.m4889constructorimpl(Unit.INSTANCE);
                f2b.g("DoNotDisturbHelper", "Read dnd from device fail, not response");
                return null;
            }
            DNDProto$DoNotDisturb from = DNDProto$DoNotDisturb.parseFrom(messageEvent2.getData());
            f2b.o("DoNotDisturbHelper", "Read device dnd is=" + o1e.c(from));
            return from;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0095 A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:3:0x0003, B:5:0x002d, B:7:0x0045, B:11:0x009b, B:10:0x0095), top: B:20:0x0003 }] */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final DNDProto$DoNotDisturb h() {
            Object objM4889constructorimpl;
            DNDProto$DoNotDisturb dNDProto$DoNotDisturbBuild;
            Object obj = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                String string = Settings.Global.getString(jf8.a().getContentResolver(), "zen_mode_ext_info");
                f2b.o("DoNotDisturbHelper", "Phone dnd extInfo=" + string);
                if (!TextUtils.isEmpty(string)) {
                    Intrinsics.checkNotNull(string);
                    List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() >= 5) {
                        long j = Long.parseLong((String) listSplit$default.get(0));
                        int i = Integer.parseInt((String) listSplit$default.get(4));
                        f2b.o("DoNotDisturbHelper", "Read phone dnd success, status=" + i + " timestamp=" + j);
                        dNDProto$DoNotDisturbBuild = DNDProto$DoNotDisturb.newBuilder().setStatus(i).setStatusChangedTime((int) (j / 1000)).setSupportLinkage(1).build();
                    } else {
                        f2b.o("DoNotDisturbHelper", "Read phone dnd is empty");
                        dNDProto$DoNotDisturbBuild = null;
                    }
                    objM4889constructorimpl = Result.m4889constructorimpl(dNDProto$DoNotDisturbBuild);
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl == null) {
                obj = objM4889constructorimpl;
            } else {
                f2b.g("DoNotDisturbHelper", "Read phone dnd fail, error=" + thM4892exceptionOrNullimpl);
            }
            return (DNDProto$DoNotDisturb) obj;
        }

        public final void i() {
            f2b.o("SleepModeBTRepository", "sendPhoneDNDChangeToDeviceForNoice");
            lo4.devicePrimary.messageApi.b(new MessageEvent(1, 168, new byte[0]));
        }

        public final void j(boolean isPhoneSupport) {
            DNDProto$DoNotDisturbSupport dNDProto$DoNotDisturbSupportBuild = DNDProto$DoNotDisturbSupport.newBuilder().setSupport(isPhoneSupport ? 1 : 0).build();
            lo4.devicePrimary.messageApi.b(new MessageEvent(1, 110, dNDProto$DoNotDisturbSupportBuild.toByteArray()));
            f2b.o("DoNotDisturbHelper", "Send phone support dnd to device, isSupport=" + dNDProto$DoNotDisturbSupportBuild.getSupport());
        }

        public Companion() {
        }
    }
}
