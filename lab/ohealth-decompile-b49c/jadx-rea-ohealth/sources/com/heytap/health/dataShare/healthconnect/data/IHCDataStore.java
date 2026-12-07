package com.heytap.health.dataShare.healthconnect.data;

import androidx.health.connect.client.HealthConnectClient;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/dataShare/healthconnect/data/IHCDataStore;", "", "insert", "", "healthConnectClient", "Landroidx/health/connect/client/HealthConnectClient;", "startTimestamp", "", "endTimestamp", "(Landroidx/health/connect/client/HealthConnectClient;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface IHCDataStore {
    @Nullable
    Object insert(@NotNull HealthConnectClient healthConnectClient, long j, long j2, @NotNull Continuation<? super Unit> continuation);
}
