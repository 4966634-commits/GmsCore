package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.ShareApiException;
import com.heytap.health.watch.watchface.network.bean.share.QueryMyShareCodesReq;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/pbi;", "", "<init>", "()V", "", "lastShareId", "", "size", "Lcom/oplus/aiunit/vision/lki;", "", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "b", "(Ljava/lang/Long;I)Lcom/oplus/aiunit/vision/lki;", "Lcom/heytap/health/watch/watchface/network/bean/share/QueryMyShareCodesReq;", "req", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/network/bean/share/QueryMyShareCodesReq;)Lcom/oplus/aiunit/vision/lki;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class pbi {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<ShareCodeDto> apply(ResponsesBody<List<ShareCodeDto>> response) throws ShareApiException {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response.getErrorCode() == 0) {
                List<ShareCodeDto> body = response.getBody();
                return body == null ? CollectionsKt.emptyList() : body;
            }
            String message = response.getMessage();
            if (message == null) {
                message = "queryMyShareCodes failed";
            }
            throw new ShareApiException(message, 0, null, 6, null);
        }
    }

    @NotNull
    public final lki<List<ShareCodeDto>> a(@NotNull QueryMyShareCodesReq req) {
        Intrinsics.checkNotNullParameter(req, "req");
        lki lkiVarS = ((top) wop.b(top.class)).g(req).M().s(a.i);
        Intrinsics.checkNotNullExpressionValue(lkiVarS, "map(...)");
        return lkiVarS;
    }

    @NotNull
    public final lki<List<ShareCodeDto>> b(@Nullable Long lastShareId, int size) {
        return a(new QueryMyShareCodesReq(lastShareId, size));
    }
}
