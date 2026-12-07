package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.sports.recommend.IRecommendAidl;
import com.heytap.sports.recommend.IRecommendCB;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.repo.TransportRegionClient;
import com.heytap.sports.recommend.service.AiCoachRegionState;
import com.oplus.health.apiprovider.ClientManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0080@¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/hn8;", "", "<init>", "()V", "", "accountCountry", "requestScope", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "c", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "healthStatus", "Lcom/heytap/sports/recommend/IRecommendCB;", "callBack", "", "b", "(Lcom/heytap/sports/recommend/bean/HealthStatus;Lcom/heytap/sports/recommend/IRecommendCB;)V", "Lcom/heytap/sports/recommend/repo/TransportRegionClient;", "Lcom/heytap/sports/recommend/repo/TransportRegionClient;", "regionClient", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class hn8 {

    @NotNull
    public static final hn8 a = new hn8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final TransportRegionClient regionClient = new TransportRegionClient(0, new Function0() { // from class: com.oplus.aiunit.vision.fn8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return hn8.d();
        }
    }, 1, null);

    public static final IRecommendAidl d() {
        return (IRecommendAidl) ClientManager.getInstance().getBuildService("recommend", new gn8());
    }

    public final void b(@NotNull HealthStatus healthStatus, @NotNull IRecommendCB callBack) {
        Intrinsics.checkNotNullParameter(healthStatus, "healthStatus");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        try {
            IRecommendAidl iRecommendAidl = (IRecommendAidl) ClientManager.getInstance().getBuildService("recommend", new gn8());
            if (iRecommendAidl != null) {
                iRecommendAidl.analyze(healthStatus, callBack);
            } else {
                f2b.g("HRecommendManager", "recommend provider unavailable");
                callBack.onResult(null, 6);
            }
        } catch (Exception e) {
            f2b.g("HRecommendManager", "requestRecommendSportFromCloud exception: " + e.getMessage());
            try {
                callBack.onResult(null, 6);
            } catch (RemoteException e2) {
                f2b.g("HRecommendManager", "callBack error: " + e2.getMessage());
            }
        }
    }

    @Nullable
    public final Object c(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super AiCoachRegionState> continuation) {
        return regionClient.f(str, str2, continuation);
    }
}
