package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.network.bean.share.QueryResourceByCodeReq;
import com.heytap.health.watch.watchface.network.bean.share.ReportDownloadReq;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/jog;", "", "<init>", "()V", "", "shareCode", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/heytap/health/watch/watchface/network/bean/share/QueryResourceByCodeReq;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/heytap/health/watch/watchface/network/bean/share/QueryResourceByCodeReq;", "", "shareId", "Lcom/heytap/health/watch/watchface/network/bean/share/ReportDownloadReq;", "b", "(JLjava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/heytap/health/watch/watchface/network/bean/share/ReportDownloadReq;", "", "c", "()I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedeemApiHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemApiHelper.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemApiHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
/* loaded from: classes2.dex */
public final class jog {

    @NotNull
    public static final jog a = new jog();

    @NotNull
    public final QueryResourceByCodeReq a(@NotNull String shareCode, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        tci tciVar = tci.a;
        return new QueryResourceByCodeReq(shareCode, tciVar.b(deviceInfo), deviceInfo != null ? deviceInfo.getModel() : null, tciVar.c(deviceInfo), Integer.valueOf(c()));
    }

    @NotNull
    public final ReportDownloadReq b(long shareId, @NotNull String shareCode, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        Long lValueOf = Long.valueOf(shareId);
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        String string = lValueOf != null ? lValueOf.toString() : null;
        tci tciVar = tci.a;
        return new ReportDownloadReq(string, shareCode, tciVar.a(deviceInfo), tciVar.b(deviceInfo), deviceInfo != null ? deviceInfo.getModel() : null, tciVar.c(deviceInfo), Integer.valueOf(c()), "health_app");
    }

    public final int c() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf((int) jf8.a().getPackageManager().getPackageInfo(jf8.a().getPackageName(), 0).getLongVersionCode()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = 0;
        }
        return ((Number) objM4889constructorimpl).intValue();
    }
}
