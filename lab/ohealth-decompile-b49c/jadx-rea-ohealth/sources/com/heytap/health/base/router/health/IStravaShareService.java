package com.heytap.health.base.router.health;

import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.databaseengine.model.OneTimeSport;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/base/router/health/IStravaShareService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "", "insertAllData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSportList", "insertOneTimeSportData", "(Ljava/util/List;)V", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface IStravaShareService extends IProvider {
    @Nullable
    Object insertAllData(@NotNull Continuation<? super Unit> continuation);

    void insertOneTimeSportData(@NotNull List<OneTimeSport> oneTimeSportList);
}
