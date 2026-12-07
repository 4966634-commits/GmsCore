package com.heytap.health.dataShare.strava.data.utils;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.dataShare.strava.data.StravaApiService;
import com.heytap.health.dataShare.strava.data.entity.ATEntity;
import com.heytap.health.dataShare.strava.data.entity.RFTEntity;
import com.heytap.health.dataShare.strava.data.rsp.RefreshTokenRsp;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.uy6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/utils/AccessTokenUtil;", "", "<init>", "()V", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AccessTokenUtil {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String REFRESH_TOKEN = "refresh_token";

    @NotNull
    private static final String TAG = "AccessTokenUtil";

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u0005H\u0087@¢\u0006\u0002\u0010\bJ&\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/utils/AccessTokenUtil$Companion;", "", "<init>", "()V", "TAG", "", "REFRESH_TOKEN", "getAT", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshAT", "rft", "Lcom/heytap/health/dataShare/strava/data/entity/RFTEntity;", "accessToken", "at", "Lcom/heytap/health/dataShare/strava/data/entity/ATEntity;", "(Lcom/heytap/health/dataShare/strava/data/entity/RFTEntity;Ljava/lang/String;Lcom/heytap/health/dataShare/strava/data/entity/ATEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object refreshAT(RFTEntity rFTEntity, String str, ATEntity aTEntity, Continuation<? super String> continuation) {
            AccessTokenUtil$Companion$refreshAT$1 accessTokenUtil$Companion$refreshAT$1;
            String strA;
            String strA2;
            if (continuation instanceof AccessTokenUtil$Companion$refreshAT$1) {
                accessTokenUtil$Companion$refreshAT$1 = (AccessTokenUtil$Companion$refreshAT$1) continuation;
                int i = accessTokenUtil$Companion$refreshAT$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    accessTokenUtil$Companion$refreshAT$1.label = i - Integer.MIN_VALUE;
                } else {
                    accessTokenUtil$Companion$refreshAT$1 = new AccessTokenUtil$Companion$refreshAT$1(this, continuation);
                }
            }
            AccessTokenUtil$Companion$refreshAT$1 accessTokenUtil$Companion$refreshAT$12 = accessTokenUtil$Companion$refreshAT$1;
            Object objRefreshExpiredAccessToken = accessTokenUtil$Companion$refreshAT$12.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = accessTokenUtil$Companion$refreshAT$12.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objRefreshExpiredAccessToken);
                    MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
                    Context contextA = jf8.a();
                    Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                    int iL = companion.a(contextA, "strava").l("connect_strava_with_client_id", 0);
                    if (1 == iL) {
                        strA = uy6.a(jf8.a(), tg0.N);
                        Intrinsics.checkNotNullExpressionValue(strA, "decrypt(...)");
                        strA2 = uy6.a(jf8.a(), tg0.O);
                        Intrinsics.checkNotNullExpressionValue(strA2, "decrypt(...)");
                    } else {
                        strA = uy6.a(jf8.a(), tg0.L);
                        Intrinsics.checkNotNullExpressionValue(strA, "decrypt(...)");
                        strA2 = uy6.a(jf8.a(), tg0.M);
                        Intrinsics.checkNotNullExpressionValue(strA2, "decrypt(...)");
                    }
                    String str2 = strA2;
                    String str3 = strA;
                    StravaApiService stravaApiService = (StravaApiService) k3h.g(StravaApiService.class);
                    String refreshToken = rFTEntity.getRefreshToken();
                    accessTokenUtil$Companion$refreshAT$12.L$0 = rFTEntity;
                    accessTokenUtil$Companion$refreshAT$12.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    accessTokenUtil$Companion$refreshAT$12.L$2 = aTEntity;
                    accessTokenUtil$Companion$refreshAT$12.L$3 = str;
                    accessTokenUtil$Companion$refreshAT$12.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                    accessTokenUtil$Companion$refreshAT$12.L$5 = SpillingKt.nullOutSpilledVariable(str2);
                    accessTokenUtil$Companion$refreshAT$12.I$0 = iL;
                    accessTokenUtil$Companion$refreshAT$12.label = 1;
                    objRefreshExpiredAccessToken = stravaApiService.refreshExpiredAccessToken(str3, str2, AccessTokenUtil.REFRESH_TOKEN, refreshToken, accessTokenUtil$Companion$refreshAT$12);
                    if (objRefreshExpiredAccessToken == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) accessTokenUtil$Companion$refreshAT$12.L$3;
                    aTEntity = (ATEntity) accessTokenUtil$Companion$refreshAT$12.L$2;
                    rFTEntity = (RFTEntity) accessTokenUtil$Companion$refreshAT$12.L$0;
                    ResultKt.throwOnFailure(objRefreshExpiredAccessToken);
                }
                RefreshTokenRsp refreshTokenRsp = (RefreshTokenRsp) objRefreshExpiredAccessToken;
                f2b.c(AccessTokenUtil.TAG, "refreshTokenRsp:" + refreshTokenRsp);
                if (refreshTokenRsp == null) {
                    return str;
                }
                str = refreshTokenRsp.getAccessToken();
                ATEntity aTEntity2 = new ATEntity(aTEntity.getAthleteId(), refreshTokenRsp.getAccessToken(), refreshTokenRsp.getExpiresAt(), true);
                MultiProgressDataStoreRepository.Companion companion2 = MultiProgressDataStoreRepository.INSTANCE;
                Context contextA2 = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
                companion2.a(contextA2, "strava").t("strava_access_token", nk8.g(aTEntity2));
                RFTEntity rFTEntity2 = new RFTEntity(rFTEntity.getAthleteId(), refreshTokenRsp.getRefreshToken(), true);
                Context contextA3 = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA3, "getAppContext(...)");
                companion2.a(contextA3, "strava").t("strava_refresh_token", nk8.g(rFTEntity2));
                return str;
            } catch (Exception e) {
                f2b.g(AccessTokenUtil.TAG, "refreshAT e:" + e.getMessage());
                return str;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @JvmStatic
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object getAT(@NotNull Continuation<? super String> continuation) {
            AccessTokenUtil$Companion$getAT$1 accessTokenUtil$Companion$getAT$1;
            if (continuation instanceof AccessTokenUtil$Companion$getAT$1) {
                accessTokenUtil$Companion$getAT$1 = (AccessTokenUtil$Companion$getAT$1) continuation;
                int i = accessTokenUtil$Companion$getAT$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    accessTokenUtil$Companion$getAT$1.label = i - Integer.MIN_VALUE;
                } else {
                    accessTokenUtil$Companion$getAT$1 = new AccessTokenUtil$Companion$getAT$1(this, continuation);
                }
            }
            Object objRefreshAT = accessTokenUtil$Companion$getAT$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = accessTokenUtil$Companion$getAT$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objRefreshAT);
                MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
                Context contextA = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                ATEntity aTEntity = (ATEntity) nk8.a(companion.a(contextA, "strava").o("strava_access_token", ""), ATEntity.class);
                Context contextA2 = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
                RFTEntity rFTEntity = (RFTEntity) nk8.a(companion.a(contextA2, "strava").o("strava_refresh_token", ""), RFTEntity.class);
                if (aTEntity == null || rFTEntity == null || !aTEntity.getScope()) {
                    f2b.o(AccessTokenUtil.TAG, "has no scope, return");
                    return "";
                }
                String accessToken = aTEntity.getAccessToken();
                if (aTEntity.getExpiresAt() >= System.currentTimeMillis() / 1000) {
                    return accessToken;
                }
                accessTokenUtil$Companion$getAT$1.L$0 = SpillingKt.nullOutSpilledVariable(aTEntity);
                accessTokenUtil$Companion$getAT$1.L$1 = SpillingKt.nullOutSpilledVariable(rFTEntity);
                accessTokenUtil$Companion$getAT$1.L$2 = SpillingKt.nullOutSpilledVariable(accessToken);
                accessTokenUtil$Companion$getAT$1.label = 1;
                objRefreshAT = refreshAT(rFTEntity, accessToken, aTEntity, accessTokenUtil$Companion$getAT$1);
                if (objRefreshAT == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRefreshAT);
            }
            return (String) objRefreshAT;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @Nullable
    public static final Object getAT(@NotNull Continuation<? super String> continuation) {
        return INSTANCE.getAT(continuation);
    }
}
