package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.wristtemperature.WristTemperaturePOJO;
import com.heytap.databaseengineservice.sync.responsebean.wristtemperature.WristTemperatureStatPOJO;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JB\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\t\u0010\nJ<\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\f\u0010\nJB\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\r\u0010\nJ\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\u00112\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00060\u00112\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0016\u0010\u0013J\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0017\u0010\u0010¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/typ;", "", "", "vSsoid", "fSsoid", TtmlNode.TAG_BODY, "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/wristtemperature/WristTemperaturePOJO;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "c", "e", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "f", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ocd;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/wristtemperature/WristTemperatureStatPOJO;", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface typ {
    @x1e("v4/c2s/health/wrist/temperature/syncWristTemperatureStat")
    @Nullable
    Object a(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation);

    @x1e("v4/c2s/health/wrist/temperature/pullWristTemperatureDetailData")
    @Nullable
    Object b(@uq8("virtual-ssoid") @Nullable String str, @uq8("encrypt-friend-ssoid") @Nullable String str2, @gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<WristTemperaturePOJO>>> continuation);

    @x1e("v4/c2s/health/wrist/temperature/queryWristTemperatureDetailVersion")
    @Nullable
    Object c(@uq8("virtual-ssoid") @Nullable String str, @uq8("encrypt-friend-ssoid") @Nullable String str2, @gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation);

    @x1e("v1/c2s/health/wrist/temperature/pullStatVersionPageData")
    @NotNull
    ocd<DBBaseResponse<ResponseVersionsData<WristTemperatureStatPOJO>>> d(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @Nullable Object body);

    @x1e("v4/c2s/health/wrist/temperature/queryWristTemperatureDetailData")
    @Nullable
    Object e(@uq8("virtual-ssoid") @Nullable String str, @uq8("encrypt-friend-ssoid") @Nullable String str2, @gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<WristTemperaturePOJO>>> continuation);

    @x1e("v4/c2s/health/wrist/temperature/syncWristTemperatureDetail")
    @Nullable
    Object f(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation);

    @x1e("v4/c2s/health/wrist/temperature/queryWristTemperatureStatVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> g(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @Nullable Object body);
}
