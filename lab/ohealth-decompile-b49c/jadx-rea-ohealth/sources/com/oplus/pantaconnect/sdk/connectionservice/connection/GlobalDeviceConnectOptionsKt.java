package com.oplus.pantaconnect.sdk.connectionservice.connection;

import com.oplus.pantaconnect.agents.ConnectType;
import com.oplus.pantaconnect.connection.GlobalDeviceConnectParams;
import com.oplus.pantaconnect.sdk.connection.ConnectionTypeKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0004¨\u0006\u0005"}, d2 = {"options", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectOptions;", "Lcom/oplus/pantaconnect/connection/GlobalDeviceConnectParams;", "toGlobalDeviceConnectOptions", "", "connectionservice_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class GlobalDeviceConnectOptionsKt {
    @NotNull
    public static final GlobalDeviceConnectOptions options(@NotNull GlobalDeviceConnectParams globalDeviceConnectParams) {
        return new GlobalDeviceConnectOptions(ConnectionTypeKt.toConnectionType(ConnectType.forNumber(globalDeviceConnectParams.getConnectType())), ChannelType.values()[globalDeviceConnectParams.getChannelType()], globalDeviceConnectParams.getExtra() != null ? OptionExtensionArgsKt.options(globalDeviceConnectParams.getExtra()) : null, globalDeviceConnectParams.getDirectDecision() != null ? DirectDecisionKt.options(globalDeviceConnectParams.getDirectDecision()) : null);
    }

    @NotNull
    public static final GlobalDeviceConnectOptions toGlobalDeviceConnectOptions(@NotNull byte[] bArr) {
        return options(GlobalDeviceConnectParams.parseFrom(bArr));
    }
}
