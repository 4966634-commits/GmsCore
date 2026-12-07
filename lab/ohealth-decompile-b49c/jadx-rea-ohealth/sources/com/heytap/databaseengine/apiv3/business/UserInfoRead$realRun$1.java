package com.heytap.databaseengine.apiv3.business;

import com.heytap.databaseengine.callback.ICommonListener;
import com.oplus.aiunit.vision.k7o;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\n\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00022\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"com/heytap/databaseengine/apiv3/business/UserInfoRead$realRun$1", "Lcom/heytap/databaseengine/callback/ICommonListener$Stub;", "", "intent", "", "", "data", "", "onSuccess", "(ILjava/util/List;)V", "errCode", "errMsg", "onFailure", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class UserInfoRead$realRun$1 extends ICommonListener.Stub {
    final /* synthetic */ k7o this$0;

    public UserInfoRead$realRun$1(k7o k7oVar) {
    }

    @Override // com.heytap.databaseengine.callback.ICommonListener
    public void onFailure(int errCode, List<Object> errMsg) {
        k7o.c(null);
        throw null;
    }

    @Override // com.heytap.databaseengine.callback.ICommonListener
    public void onSuccess(int intent, List<Object> data) {
        k7o.c(null);
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.apiv3.data.DataSet>");
        throw null;
    }
}
