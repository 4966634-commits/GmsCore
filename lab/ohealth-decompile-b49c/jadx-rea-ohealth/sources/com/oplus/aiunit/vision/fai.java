package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.ShareApiException;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateReq;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateResp;
import com.heytap.health.watch.watchface.network.bean.share.UserUpdateShareStatusReq;
import com.heytap.health.watch.watchface.network.bean.share.UserUpdateShareStatusResp;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ-\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/fai;", "", "<init>", "()V", "", "shareId", "", "targetStatus", "Lcom/oplus/aiunit/vision/lki;", "Lcom/heytap/health/watch/watchface/network/bean/share/UserUpdateShareStatusResp;", "e", "(JI)Lcom/oplus/aiunit/vision/lki;", "b", "(J)Lcom/oplus/aiunit/vision/lki;", "d", "sourceShareId", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "shareDays", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateResp;", "c", "(JLcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;I)Lcom/oplus/aiunit/vision/lki;", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;", "req", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;)Lcom/oplus/aiunit/vision/lki;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class fai {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShareCreateResp apply(ResponsesBody<ShareCreateResp> response) throws ShareApiException {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response.getErrorCode() == 0 && response.getBody() != null) {
                ShareCreateResp body = response.getBody();
                Intrinsics.checkNotNull(body);
                return body;
            }
            String message = response.getMessage();
            if (message == null) {
                message = "share/create failed";
            }
            throw new ShareApiException(message, response.getErrorCode(), response.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserUpdateShareStatusResp apply(ResponsesBody<UserUpdateShareStatusResp> response) throws ShareApiException {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response.getErrorCode() == 0 && response.getBody() != null) {
                UserUpdateShareStatusResp body = response.getBody();
                Intrinsics.checkNotNull(body);
                return body;
            }
            String message = response.getMessage();
            if (message == null) {
                message = "userUpdateShareStatus failed";
            }
            throw new ShareApiException(message, 0, null, 6, null);
        }
    }

    @NotNull
    public final lki<ShareCreateResp> a(@NotNull ShareCreateReq req) {
        Intrinsics.checkNotNullParameter(req, "req");
        lki lkiVarS = ((top) wop.b(top.class)).c(req).D0(mqh.d()).M().s(a.i);
        Intrinsics.checkNotNullExpressionValue(lkiVarS, "map(...)");
        return lkiVarS;
    }

    @NotNull
    public final lki<UserUpdateShareStatusResp> b(long shareId) {
        return e(shareId, 1);
    }

    @NotNull
    public final lki<ShareCreateResp> c(long sourceShareId, @Nullable Proto.DeviceInfo deviceInfo, int shareDays) {
        return a(new ShareCreateReq(null, null, deviceInfo != null ? deviceInfo.getModel() : null, null, null, Integer.valueOf(shareDays), null, null, null, null, Long.valueOf(sourceShareId), null, tci.a.b(deviceInfo), 3035, null));
    }

    @NotNull
    public final lki<UserUpdateShareStatusResp> d(long shareId) {
        return e(shareId, 0);
    }

    @NotNull
    public final lki<UserUpdateShareStatusResp> e(long shareId, int targetStatus) {
        lki lkiVarS = ((top) wop.b(top.class)).n(new UserUpdateShareStatusReq(shareId, targetStatus)).D0(mqh.d()).M().s(b.i);
        Intrinsics.checkNotNullExpressionValue(lkiVarS, "map(...)");
        return lkiVarS;
    }
}
