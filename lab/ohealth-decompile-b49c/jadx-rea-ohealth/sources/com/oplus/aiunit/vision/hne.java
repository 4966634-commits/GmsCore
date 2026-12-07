package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.physiqueevaluation.QueryPhysiqueEvaluationRsp;

/* loaded from: classes8.dex */
public interface hne {
    @x1e("v1/c2s/physique/evaluation/reportPhysiqueEvaluation")
    ocd<DBBaseResponse<Object>> a(@gy1 Object obj);

    @x1e("v1/c2s/physique/evaluation/deletePhysiqueEvaluation")
    ocd<DBBaseResponse<Object>> b();

    @x1e("v1/c2s/physique/evaluation/queryMyPhysiqueEvaluation")
    ocd<DBBaseResponse<QueryPhysiqueEvaluationRsp>> c(@gy1 Object obj);
}
