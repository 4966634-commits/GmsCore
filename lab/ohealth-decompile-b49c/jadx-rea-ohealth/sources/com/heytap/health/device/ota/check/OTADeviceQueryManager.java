package com.heytap.health.device.ota.check;

import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.platform.account.webview.constant.Constants;
import heytap.health.device.protocol.ota.OTAProto$QueryResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJG\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/device/ota/check/OTADeviceQueryManager;", "", "<init>", "()V", "", "nodeId", "language", "", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "", "code", "newVersion", "summary", "size", Constants.KEY_WEB_URL, "c", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "mDqScope", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OTADeviceQueryManager {

    @NotNull
    public static final OTADeviceQueryManager a = new OTADeviceQueryManager();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineScope mDqScope = CoroutineScopeKt.CoroutineScope(fw8.a.b("OTA_DQ"));

    public static /* synthetic */ void d(OTADeviceQueryManager oTADeviceQueryManager, String str, int i, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        if ((i2 & 8) != 0) {
            str3 = "";
        }
        if ((i2 & 16) != 0) {
            str4 = "";
        }
        if ((i2 & 32) != 0) {
            str5 = "";
        }
        oTADeviceQueryManager.c(str, i, str2, str3, str4, str5);
    }

    public final void b(@NotNull String nodeId, @NotNull String language) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(language, "language");
        BuildersKt__Builders_commonKt.launch$default(mDqScope, null, null, new OTADeviceQueryManager$queryUpdate$1(nodeId, language, null), 3, null);
    }

    public final void c(String nodeId, int code, String newVersion, String summary, String size, String url) {
        lo4.devicePrimary.messageApi.a(nodeId, new MessageEvent(27, 16, OTAProto$QueryResult.newBuilder().setResultCode(code).setNewVersion(newVersion).setSummary(summary).setSize(size).setUrl(url).build().toByteArray()));
    }
}
