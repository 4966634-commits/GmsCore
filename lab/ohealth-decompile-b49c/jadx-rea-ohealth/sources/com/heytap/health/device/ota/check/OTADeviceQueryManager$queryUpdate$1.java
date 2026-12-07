package com.heytap.health.device.ota.check;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.check.OTADeviceQueryManager$queryUpdate$1;
import com.heytap.health.device.ota.privacy.DevicePrivacyManager;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.h7d;
import com.oplus.aiunit.vision.n8d;
import com.oplus.aiunit.vision.o6d;
import com.oplus.aiunit.vision.p6d;
import com.oplus.aiunit.vision.q8d;
import com.oplus.aiunit.vision.r6d;
import com.oplus.aiunit.vision.yv5;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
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
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.ota.check.OTADeviceQueryManager$queryUpdate$1", f = "OTADeviceQueryManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class OTADeviceQueryManager$queryUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $language;
    final /* synthetic */ String $nodeId;
    int label;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/device/ota/check/OTADeviceQueryManager$queryUpdate$1$a", "Lcom/oplus/aiunit/vision/n8d;", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", "", "b", "(Lcom/heytap/health/device/ota/bean/OTAVersion;)V", "", "throwable", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Throwable;)V", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements n8d {
        public final /* synthetic */ DMProto$ConnectDeviceInfo a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/device/ota/check/OTADeviceQueryManager$queryUpdate$1$a$a", "Lcom/oplus/aiunit/vision/p6d;", "Lcom/oplus/aiunit/vision/o6d;", "otaDescription", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o6d;)V", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.device.ota.check.OTADeviceQueryManager$queryUpdate$1$a$a, reason: collision with other inner class name */
        public static final class C0336a implements p6d {
            public final /* synthetic */ String a;

            public C0336a(String str) {
                this.a = str;
            }

            @Override // com.oplus.aiunit.vision.p6d
            public void a(o6d otaDescription) {
                String str;
                OTADeviceQueryManager oTADeviceQueryManager = OTADeviceQueryManager.a;
                String str2 = this.a;
                if (otaDescription == null || (str = otaDescription.c) == null) {
                    str = "";
                }
                OTADeviceQueryManager.d(oTADeviceQueryManager, str2, 2, null, str, null, null, 52, null);
            }
        }

        public a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, String str, String str2) {
            this.a = dMProto$ConnectDeviceInfo;
            this.b = str;
            this.c = str2;
        }

        public static final Unit d(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, OTAVersion oTAVersion, String str, String str2, boolean z) {
            String strF = z ? DevicePrivacyManager.f(dMProto$ConnectDeviceInfo, oTAVersion, str) : "";
            OTADeviceQueryManager oTADeviceQueryManager = OTADeviceQueryManager.a;
            String otaVersion = oTAVersion.otaVersion;
            Intrinsics.checkNotNullExpressionValue(otaVersion, "otaVersion");
            String summary = oTAVersion.summary;
            Intrinsics.checkNotNullExpressionValue(summary, "summary");
            String size = oTAVersion.size;
            Intrinsics.checkNotNullExpressionValue(size, "size");
            String strA = h7d.a(Long.parseLong(size));
            Intrinsics.checkNotNullExpressionValue(strA, "formatSize(...)");
            oTADeviceQueryManager.c(str2, 1, otaVersion, summary, strA, strF);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void a(Throwable throwable) {
            OTADeviceQueryManager.d(OTADeviceQueryManager.a, this.c, 3, null, null, null, null, 60, null);
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void b(final OTAVersion otaVersion) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
            if (otaVersion == null) {
                q8d.n(this.a, this.b, new C0336a(this.c));
                return;
            }
            final DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo = this.a;
            final String str = this.b;
            final String str2 = this.c;
            DevicePrivacyManager.d(dMProto$ConnectDeviceInfo, otaVersion, str, new Function1() { // from class: com.oplus.aiunit.vision.t6d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OTADeviceQueryManager$queryUpdate$1.a.d(dMProto$ConnectDeviceInfo, otaVersion, str, str2, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTADeviceQueryManager$queryUpdate$1(String str, String str2, Continuation<? super OTADeviceQueryManager$queryUpdate$1> continuation) {
        super(2, continuation);
        this.$nodeId = str;
        this.$language = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(String str, String str2, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        String deviceOtaVersion;
        if (dMProto$ConnectDeviceInfo == null || (deviceOtaVersion = dMProto$ConnectDeviceInfo.getDeviceOtaVersion()) == null || deviceOtaVersion.length() == 0) {
            OTADeviceQueryManager.d(OTADeviceQueryManager.a, str, 3, null, null, null, null, 60, null);
        } else {
            q8d.a.o(dMProto$ConnectDeviceInfo, str2, new a(dMProto$ConnectDeviceInfo, str2, str));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OTADeviceQueryManager$queryUpdate$1(this.$nodeId, this.$language, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        r6d r6dVarC = r6d.c();
        final String str = this.$nodeId;
        final String str2 = this.$language;
        r6dVarC.d(str, new yv5() { // from class: com.heytap.health.device.ota.check.a
            @Override // com.oplus.aiunit.vision.yv5
            public final void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
                OTADeviceQueryManager$queryUpdate$1.invokeSuspend$lambda$0(str, str2, dMProto$ConnectDeviceInfo);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OTADeviceQueryManager$queryUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
