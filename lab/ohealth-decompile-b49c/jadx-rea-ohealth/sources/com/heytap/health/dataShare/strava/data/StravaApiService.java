package com.heytap.health.dataShare.strava.data;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.dataShare.strava.data.rsp.DeAuthRsp;
import com.heytap.health.dataShare.strava.data.rsp.RefreshTokenRsp;
import com.heytap.health.dataShare.strava.data.rsp.TokenExchangeRsp;
import com.heytap.health.dataShare.strava.data.rsp.UploadRsp;
import com.oplus.aiunit.vision.ab8;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.h5f;
import com.oplus.aiunit.vision.kae;
import com.oplus.aiunit.vision.uq8;
import com.oplus.aiunit.vision.x1e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\tJ8\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\f\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\tJ$\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0012J&\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\b\u0001\u0010\u0011\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0015J$\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u00052\b\b\u0001\u0010\u0011\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0015¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/StravaApiService;", "", "tokenExchanged", "Lcom/heytap/health/dataShare/strava/data/rsp/TokenExchangeRsp;", "clientId", "", "clientSecret", "code", "grantType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshExpiredAccessToken", "Lcom/heytap/health/dataShare/strava/data/rsp/RefreshTokenRsp;", "refreshToken", "uploads", "Lcom/heytap/health/dataShare/strava/data/rsp/UploadRsp;", TtmlNode.TAG_BODY, "Lokhttp3/RequestBody;", "authHeader", "(Lokhttp3/RequestBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkUploadStatus", "id", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deAuthorize", "Lcom/heytap/health/dataShare/strava/data/rsp/DeAuthRsp;", "at", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface StravaApiService {
    @ab8("api/v3/uploads/{id}")
    @Nullable
    Object checkUploadStatus(@kae("id") @Nullable String str, @uq8("Authorization") @NotNull String str2, @NotNull Continuation<? super UploadRsp> continuation);

    @x1e("api/v3/oauth/deauthorize")
    @Nullable
    Object deAuthorize(@h5f(zzfjs.zzae) @NotNull String str, @uq8("Authorization") @NotNull String str2, @NotNull Continuation<? super DeAuthRsp> continuation);

    @x1e("api/v3/oauth/token")
    @Nullable
    Object refreshExpiredAccessToken(@h5f("client_id") @NotNull String str, @h5f("client_secret") @NotNull String str2, @h5f("grant_type") @NotNull String str3, @h5f("refresh_token") @NotNull String str4, @NotNull Continuation<? super RefreshTokenRsp> continuation);

    @x1e("api/v3/oauth/token")
    @Nullable
    Object tokenExchanged(@h5f("client_id") @NotNull String str, @h5f("client_secret") @NotNull String str2, @h5f("code") @NotNull String str3, @h5f("grant_type") @NotNull String str4, @NotNull Continuation<? super TokenExchangeRsp> continuation);

    @x1e("api/v3/uploads")
    @Nullable
    Object uploads(@gy1 @NotNull RequestBody requestBody, @uq8("Authorization") @NotNull String str, @NotNull Continuation<? super UploadRsp> continuation);
}
