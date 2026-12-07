package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.account.DeleteUserDataBySceneReq;
import com.heytap.databaseengineservice.sync.responsebean.account.UserDataDeleteRecordRsp;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jj5;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/account/DeleteUserDataBySceneReq;", TtmlNode.TAG_BODY, "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/account/UserDataDeleteRecordRsp;", "b", "(Lcom/heytap/databaseengineservice/sync/responsebean/account/DeleteUserDataBySceneReq;)Lcom/oplus/aiunit/vision/ocd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface jj5 {
    @x1e("v5/c2s/account/deleteUserDataByScene")
    @NotNull
    ocd<DBBaseResponse<Object>> a(@gy1 @NotNull DeleteUserDataBySceneReq body);

    @x1e("v5/c2s/account/queryUserDataDeleteRecord")
    @NotNull
    ocd<DBBaseResponse<UserDataDeleteRecordRsp>> b(@gy1 @NotNull DeleteUserDataBySceneReq body);
}
