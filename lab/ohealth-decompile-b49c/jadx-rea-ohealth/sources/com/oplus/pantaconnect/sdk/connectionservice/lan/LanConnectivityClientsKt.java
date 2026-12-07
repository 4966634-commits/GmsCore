package com.oplus.pantaconnect.sdk.connectionservice.lan;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"createLanConnectivityClients", "Lcom/oplus/pantaconnect/sdk/connectionservice/lan/LanConnectivityClients;", "connectionservice_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class LanConnectivityClientsKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final LanConnectivityClients createLanConnectivityClients() {
        return new LanConnectivityClientsImpl(null, 1, 0 == true ? 1 : 0);
    }
}
