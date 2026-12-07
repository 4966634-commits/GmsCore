package com.heytap.sports;

import androidx.annotation.Keep;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.sports.SportMainInit;
import com.heytap.sports.utils.EvaluateHelper;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.y6a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Keep
/* loaded from: classes11.dex */
public class SportMainInit extends y6a {
    private static final String TAG = "SportTransportInit";

    public static /* synthetic */ Unit a(Boolean bool) {
        f2b.c(TAG, "initAfterPrivacyAgreed " + bool);
        return null;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        MultiProgressDataStoreRepository multiProgressDataStoreRepositoryA = MultiProgressDataStoreRepository.INSTANCE.a(this.mApplication, "sport_data_store");
        long jM = multiProgressDataStoreRepositoryA.m("first_start_time", -1L);
        f2b.c(TAG, "init firstStartTime $firstStartTime");
        if (jM < 0) {
            multiProgressDataStoreRepositoryA.s("first_start_time", System.currentTimeMillis());
        }
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterPrivacyAgreed() {
        EvaluateHelper.a.f(new Function1() { // from class: com.oplus.aiunit.vision.nek
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportMainInit.a((Boolean) obj);
            }
        });
    }
}
