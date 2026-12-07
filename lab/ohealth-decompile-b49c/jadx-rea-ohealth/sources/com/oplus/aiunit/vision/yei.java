package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.ShareApiException;
import com.heytap.health.watch.watchface.network.bean.share.ShareStatusReq;
import com.heytap.health.watch.watchface.network.bean.share.ShareStatusResp;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/yei;", "", "<init>", "()V", "", "shareId", "Lcom/oplus/aiunit/vision/lki;", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Lcom/oplus/aiunit/vision/lki;", "", "shareCode", "c", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/lki;", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusReq;", "req", "b", "(Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusReq;)Lcom/oplus/aiunit/vision/lki;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class yei {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShareStatusResp apply(ResponsesBody<ShareStatusResp> response) throws ShareApiException {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response.getErrorCode() == 0 && response.getBody() != null) {
                ShareStatusResp body = response.getBody();
                Intrinsics.checkNotNull(body);
                return body;
            }
            String message = response.getMessage();
            if (message == null) {
                message = "queryShareStatus failed";
            }
            throw new ShareApiException(message, 0, null, 6, null);
        }
    }

    @NotNull
    public final lki<ShareStatusResp> a(long shareId) {
        return b(new ShareStatusReq(Long.valueOf(shareId), null, 2, null));
    }

    public final lki<ShareStatusResp> b(ShareStatusReq req) {
        lki lkiVarS = ((top) wop.b(top.class)).b(req).D0(mqh.d()).M().s(a.i);
        Intrinsics.checkNotNullExpressionValue(lkiVarS, "map(...)");
        return lkiVarS;
    }

    @NotNull
    public final lki<ShareStatusResp> c(@NotNull String shareCode) {
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        return b(new ShareStatusReq(null, shareCode, 1, null));
    }
}
