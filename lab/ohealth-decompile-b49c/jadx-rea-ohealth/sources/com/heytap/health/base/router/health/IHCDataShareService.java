package com.heytap.health.base.router.health;

import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.databaseengine.model.OneTimeSport;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/heytap/health/base/router/health/IHCDataShareService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "", "insertAllData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "type", "", "startTime", "endTime", "insertData", "(IJJ)V", "", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSportList", "dataMaxEndTimestamp", "insertOneTimeSportData", "(Ljava/util/List;J)V", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface IHCDataShareService extends IProvider {
    @Nullable
    Object insertAllData(@NotNull Continuation<? super Unit> continuation);

    void insertData(int type, long startTime, long endTime);

    void insertOneTimeSportData(@NotNull List<? extends OneTimeSport> oneTimeSportList, long dataMaxEndTimestamp);
}
