package com.heytap.health.dataShare.strava.data.utils;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/utils/AuthValueUtil;", "", "<init>", "()V", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AuthValueUtil {
    public static final int $stable = 0;
    public static final int CLOSE_STATE = 0;
    public static final int CONNECT_STRAVA_WITH_NEW_CLIENT_ID = 1;
    public static final int CONNECT_STRAVA_WITH_OLD_CLIENT_ID = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LOGIN_NO_CLOUD = "000000000";

    @NotNull
    private static final String NO_ACCOUNT = "13579000";
    public static final int OPEN_STATE = 1;

    @NotNull
    private static final String TAG = "AuthValueUtil";

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/utils/AuthValueUtil$Companion;", "", "<init>", "()V", "TAG", "", "CLOSE_STATE", "", "OPEN_STATE", "CONNECT_STRAVA_WITH_OLD_CLIENT_ID", "CONNECT_STRAVA_WITH_NEW_CLIENT_ID", "LOGIN_NO_CLOUD", "NO_ACCOUNT", "getBtnState", "userId", "insertDataStoreUseUserIdData", "", "btnState", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void insertDataStoreUseUserIdData(int btnState, String userId) {
            MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            companion.a(contextA, "strava").r("strava_connect_state", btnState);
            String strU = hnh.m("strava").u(userId + "_strava_access_token", "");
            Context contextA2 = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
            companion.a(contextA2, "strava").t("strava_access_token", strU);
            String strU2 = hnh.m("strava").u(userId + "_strava_refresh_token", "");
            Context contextA3 = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA3, "getAppContext(...)");
            companion.a(contextA3, "strava").t("strava_refresh_token", strU2);
        }

        @JvmStatic
        public final int getBtnState(@NotNull String userId) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            int iK = companion.a(contextA, "strava").k("strava_connect_state");
            if (iK != -1) {
                f2b.o(AuthValueUtil.TAG, "state from datastore");
                return iK;
            }
            int iP = hnh.m("strava").p(userId + "_strava_connect_state", 0);
            if (iP == 1) {
                f2b.o(AuthValueUtil.TAG, "state from current user");
                insertDataStoreUseUserIdData(iP, userId);
                return iP;
            }
            int iP2 = hnh.m("strava").p("000000000_strava_connect_state", 0);
            if (iP2 == 1) {
                f2b.o(AuthValueUtil.TAG, "state from login no cloud");
                insertDataStoreUseUserIdData(iP2, AuthValueUtil.LOGIN_NO_CLOUD);
                return iP2;
            }
            f2b.o(AuthValueUtil.TAG, "state from no account");
            int iP3 = hnh.m("strava").p("13579000_strava_connect_state", 0);
            insertDataStoreUseUserIdData(iP3, AuthValueUtil.NO_ACCOUNT);
            return iP3;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final int getBtnState(@NotNull String str) {
        return INSTANCE.getBtnState(str);
    }
}
