package com.heytap.httpdns.serverHost;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/heytap/httpdns/serverHost/ServerHostInfo;", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes2.dex */
final class ServerHostManager$init$1 extends Lambda implements Function0<List<? extends ServerHostInfo>> {
    final /* synthetic */ ServerHostManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerHostManager$init$1(ServerHostManager serverHostManager) {
        super(0);
        this.this$0 = serverHostManager;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final List<? extends ServerHostInfo> invoke() {
        List<ServerHostInfo> listP = this.this$0.databaseHelper.p();
        return listP != null ? listP : CollectionsKt.emptyList();
    }
}
