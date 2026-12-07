package com.oplus.aiunit.vision;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.bloodsugar.BloodSugarPOJO;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JB\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\t\u0010\nJB\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u000b\u0010\nJ<\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\r\u0010\nJ\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ov1;", "", "", "vSsoid", "fSsoid", TtmlNode.TAG_BODY, "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/bloodsugar/BloodSugarPOJO;", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "d", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "b", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface ov1 {
    @x1e("v4/c2s/health/glucose/syncGlucoseDetail")
    @Nullable
    Object b(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation);

    @x1e("v4/c2s/health/glucose/queryGlucoseDetail")
    @Nullable
    Object c(@uq8("virtual-ssoid") @Nullable String str, @uq8("encrypt-friend-ssoid") @Nullable String str2, @gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<BloodSugarPOJO>>> continuation);

    @x1e("v4/c2s/health/glucose/queryGlucoseDetailVersion")
    @Nullable
    Object d(@uq8("virtual-ssoid") @Nullable String str, @uq8("encrypt-friend-ssoid") @Nullable String str2, @gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation);

    @x1e("v4/c2s/health/glucose/pullGlucoseDetail")
    @Nullable
    Object e(@uq8("virtual-ssoid") @Nullable String str, @uq8("encrypt-friend-ssoid") @Nullable String str2, @gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<BloodSugarPOJO>>> continuation);
}
