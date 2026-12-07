package com.heytap.health.device.ota.check;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.ota.bean.OTASpBean;
import com.heytap.health.device.ota.bean.OTAStatus;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.check.OTADeviceTransManager$start$1;
import com.heytap.health.device.ota.privacy.DevicePrivacyManager;
import com.heytap.health.device.ota.task.AutoOTATask;
import com.heytap.health.device.ota.task.OTATask;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.e7d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nt9;
import com.oplus.aiunit.vision.o6d;
import com.oplus.aiunit.vision.r6d;
import com.oplus.aiunit.vision.v6d;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.yv5;
import heytap.health.device.protocol.ota.OTAProto$RequestTransfer;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.ota.check.OTADeviceTransManager$start$1", f = "OTADeviceTransManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class OTADeviceTransManager$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $nodeId;
    final /* synthetic */ OTAProto$RequestTransfer $params;
    int label;

    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001b"}, d2 = {"com/heytap/health/device/ota/check/OTADeviceTransManager$start$1$a", "Lcom/oplus/aiunit/vision/nt9;", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", "", "c", "(Lcom/heytap/health/device/ota/bean/OTAVersion;)V", "Lcom/oplus/aiunit/vision/o6d;", "description", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o6d;)V", "Lcom/heytap/health/device/ota/bean/OTAStatus;", "status", "f", "(Lcom/heytap/health/device/ota/bean/OTAStatus;)V", "e", "d", "b", "()V", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "mOTAVersion", "", "J", "mStartTime", "", "I", "mDownloadPercent", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements nt9 {

        /* renamed from: a, reason: from kotlin metadata */
        public OTAVersion mOTAVersion;

        /* renamed from: b, reason: from kotlin metadata */
        public long mStartTime = -1;

        /* renamed from: c, reason: from kotlin metadata */
        public int mDownloadPercent = -1;
        public final /* synthetic */ String d;
        public final /* synthetic */ OTAProto$RequestTransfer e;
        public final /* synthetic */ DMProto$ConnectDeviceInfo f;
        public final /* synthetic */ boolean g;

        public a(String str, OTAProto$RequestTransfer oTAProto$RequestTransfer, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, boolean z) {
            this.d = str;
            this.e = oTAProto$RequestTransfer;
            this.f = dMProto$ConnectDeviceInfo;
            this.g = z;
        }

        public static final Unit h(String str, boolean z) throws IllegalArgumentException {
            if (z) {
                f2b.o("OTADeviceTransManager", "need allow new privacy, return");
                OTADeviceTransManager oTADeviceTransManager = OTADeviceTransManager.a;
                oTADeviceTransManager.g(str, 6);
                oTADeviceTransManager.e(false);
            } else {
                f2b.o("OTADeviceTransManager", "start silence update");
                OTADeviceTransManager.a.g(str, 1);
                OTATask oTATask = OTADeviceTransManager.mTask;
                if (oTATask != null) {
                    oTATask.startDownload();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void a(o6d description) {
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void b() {
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void c(OTAVersion otaVersion) throws IllegalArgumentException {
            this.mOTAVersion = otaVersion;
            if (otaVersion == null) {
                OTADeviceTransManager oTADeviceTransManager = OTADeviceTransManager.a;
                oTADeviceTransManager.g(this.d, 2);
                oTADeviceTransManager.e(false);
                return;
            }
            if (this.e.getRequestCode() != 2) {
                DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo = this.f;
                String strD = bra.d();
                Intrinsics.checkNotNullExpressionValue(strD, "getLanguageNoCountry(...)");
                String strReplace$default = StringsKt.replace$default(strD, "_", "-", false, 4, (Object) null);
                final String str = this.d;
                DevicePrivacyManager.d(dMProto$ConnectDeviceInfo, otaVersion, strReplace$default, new Function1() { // from class: com.oplus.aiunit.vision.u6d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OTADeviceTransManager$start$1.a.h(str, ((Boolean) obj).booleanValue());
                    }
                });
                return;
            }
            String deviceBtMac = this.f.getDeviceBtMac();
            Intrinsics.checkNotNullExpressionValue(deviceBtMac, "getDeviceBtMac(...)");
            DevicePrivacyManager.g(deviceBtMac, otaVersion.otaVersion);
            File fileD = v6d.d(otaVersion.firmwareUrl);
            if (this.e.getCheckNetwork() && wrc.d(jf8.a()) && fileD == null) {
                f2b.o("OTADeviceTransManager", "mobile network and has not download");
                OTADeviceTransManager oTADeviceTransManager2 = OTADeviceTransManager.a;
                oTADeviceTransManager2.g(this.d, 7);
                oTADeviceTransManager2.e(false);
                return;
            }
            OTATask oTATask = OTADeviceTransManager.mTask;
            if (oTATask != null) {
                oTATask.startDownload();
            }
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void d(OTAStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            int status2 = status.getStatus();
            if (status2 == 100 || status2 == 1200) {
                return;
            }
            if (status2 == 1400) {
                e7d.b();
                OTADeviceTransManager.a.e(true);
            } else if (status2 != 1600) {
                f2b.o("OTADeviceTransManager", "silence transfer result: " + status.getStatus());
                OTADeviceTransManager.a.e(false);
            }
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void e(OTAStatus status) throws IllegalArgumentException {
            OTAVersion oTAVersion;
            Intrinsics.checkNotNullParameter(status, "status");
            f2b.o("OTADeviceTransManager", "onDownloadComplete: " + status);
            if (status.getStatus() == 400 && (oTAVersion = this.mOTAVersion) != null) {
                Intrinsics.checkNotNull(oTAVersion);
                if (v6d.d(oTAVersion.firmwareUrl) != null) {
                    if (this.g) {
                        OTADeviceTransManager.i(OTADeviceTransManager.a, this.d, 1, 0, 4, null);
                    }
                    this.mStartTime = System.currentTimeMillis();
                    f2b.o("OTADeviceTransManager", "silence update start send");
                    OTATask oTATask = OTADeviceTransManager.mTask;
                    if (oTATask != null) {
                        oTATask.startSend();
                        return;
                    }
                    return;
                }
            }
            OTADeviceTransManager oTADeviceTransManager = OTADeviceTransManager.a;
            oTADeviceTransManager.g(this.d, 5);
            OTADeviceTransManager.i(oTADeviceTransManager, this.d, 3, 0, 4, null);
            oTADeviceTransManager.e(false);
        }

        @Override // com.oplus.aiunit.vision.nt9
        public void f(OTAStatus status) {
            int iRoundToInt;
            if (!this.g || status == null || status.getStatus() != 200 || this.mDownloadPercent == (iRoundToInt = MathKt.roundToInt(status.getProgress()))) {
                return;
            }
            this.mDownloadPercent = iRoundToInt;
            OTADeviceTransManager.a.h(this.d, 2, iRoundToInt);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTADeviceTransManager$start$1(OTAProto$RequestTransfer oTAProto$RequestTransfer, String str, Continuation<? super OTADeviceTransManager$start$1> continuation) {
        super(2, continuation);
        this.$params = oTAProto$RequestTransfer;
        this.$nodeId = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(boolean z, String str, OTAProto$RequestTransfer oTAProto$RequestTransfer, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        if (dMProto$ConnectDeviceInfo == null) {
            f2b.o("OTADeviceTransManager", "deviceInfo is empty, return");
            OTADeviceTransManager.a.e(false);
            return;
        }
        f2b.c("OTADeviceTransManager", "deviceInfo: " + dMProto$ConnectDeviceInfo);
        OTASpBean oTASpBeanNewItem = OTASpBean.newItem(dMProto$ConnectDeviceInfo.getDeviceBtMac());
        if (!z && !oTASpBeanNewItem.isAutoDownload()) {
            f2b.o("OTADeviceTransManager", "auto update is false, return");
            OTADeviceTransManager oTADeviceTransManager = OTADeviceTransManager.a;
            oTADeviceTransManager.e(false);
            oTADeviceTransManager.g(str, 4);
            return;
        }
        OTADeviceTransManager oTADeviceTransManager2 = OTADeviceTransManager.a;
        OTADeviceTransManager.mTask = z ? new OTATask(dMProto$ConnectDeviceInfo) : new AutoOTATask(dMProto$ConnectDeviceInfo);
        a aVar = new a(str, oTAProto$RequestTransfer, dMProto$ConnectDeviceInfo, z);
        OTATask oTATask = OTADeviceTransManager.mTask;
        if (oTATask != null) {
            oTATask.setCallback(aVar);
        }
        OTATask oTATask2 = OTADeviceTransManager.mTask;
        if (oTATask2 != null) {
            oTATask2.startCheck();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OTADeviceTransManager$start$1(this.$params, this.$nodeId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final boolean z = this.$params.getRequestCode() == 2;
        if (!z) {
            OTATask oTATask = OTADeviceTransManager.mTask;
            if (oTATask != null && oTATask.isSilence()) {
                f2b.o("OTADeviceTransManager", "already start background task, return");
                return Unit.INSTANCE;
            }
        } else if (OTADeviceTransManager.mTask != null) {
            OTATask oTATask2 = OTADeviceTransManager.mTask;
            Intrinsics.checkNotNull(oTATask2);
            if (!oTATask2.isSilence()) {
                f2b.o("OTADeviceTransManager", "already start foreground task, return");
                return Unit.INSTANCE;
            }
        }
        if (!lo4.managerApi.isConnected(this.$nodeId)) {
            f2b.o("OTADeviceTransManager", "not connect, return");
            OTADeviceTransManager.a.e(false);
            return Unit.INSTANCE;
        }
        r6d r6dVarC = r6d.c();
        final String str = this.$nodeId;
        final OTAProto$RequestTransfer oTAProto$RequestTransfer = this.$params;
        r6dVarC.d(str, new yv5() { // from class: com.heytap.health.device.ota.check.b
            @Override // com.oplus.aiunit.vision.yv5
            public final void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
                OTADeviceTransManager$start$1.invokeSuspend$lambda$0(z, str, oTAProto$RequestTransfer, dMProto$ConnectDeviceInfo);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OTADeviceTransManager$start$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
