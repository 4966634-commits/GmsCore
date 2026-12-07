package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemError;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import com.heytap.health.watch.watchface.network.bean.share.ReportDownloadResp;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/zog;", "", "<init>", "()V", "", "shareCode", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/oplus/aiunit/vision/lki;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "b", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/oplus/aiunit/vision/lki;", "", "shareId", "", "c", "(JLjava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/oplus/aiunit/vision/lki;", "resource", "redeemRootPath", "Lcom/oplus/aiunit/vision/ocd;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/oplus/aiunit/vision/tog;", "Lcom/oplus/aiunit/vision/tog;", "downloadHelper", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class zog {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final tog downloadHelper = new tog();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RedeemResourceResp apply(ResponsesBody<RedeemResourceResp> response) throws RedeemError {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response.getErrorCode() != 0 || response.getBody() == null) {
                throw uog.a.b(response.getErrorCode(), response.getMessage());
            }
            RedeemResourceResp body = response.getBody();
            Intrinsics.checkNotNull(body);
            RedeemResourceResp redeemResourceResp = body;
            uog.a.d(redeemResourceResp);
            return redeemResourceResp;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        public final void a(ResponsesBody<ReportDownloadResp> response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response.getErrorCode() != 0) {
                hnp.g("RedeemRepository", "reportDownload failed: " + response.getMessage());
                return;
            }
            ReportDownloadResp body = response.getBody();
            hnp.a("RedeemRepository", "reportDownload success, downloadLogId=" + (body != null ? Long.valueOf(body.getDownloadLogId()) : null));
        }

        @Override // com.oplus.aiunit.vision.g98
        public /* bridge */ /* synthetic */ Object apply(Object obj) {
            a((ResponsesBody) obj);
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final ocd<Float> a(@NotNull RedeemResourceResp resource, @Nullable String redeemRootPath) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        return this.downloadHelper.c(resource, redeemRootPath);
    }

    @NotNull
    public final lki<RedeemResourceResp> b(@NotNull String shareCode, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        lki lkiVarS = ((top) wop.b(top.class)).l(jog.a.a(shareCode, deviceInfo)).D0(mqh.d()).M().s(b.i);
        Intrinsics.checkNotNullExpressionValue(lkiVarS, "map(...)");
        return lkiVarS;
    }

    @NotNull
    public final lki<Unit> c(long shareId, @NotNull String shareCode, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        lki lkiVarS = ((top) wop.b(top.class)).d(jog.a.b(shareId, shareCode, deviceInfo)).D0(mqh.d()).M().s(c.i);
        Intrinsics.checkNotNullExpressionValue(lkiVarS, "map(...)");
        return lkiVarS;
    }
}
