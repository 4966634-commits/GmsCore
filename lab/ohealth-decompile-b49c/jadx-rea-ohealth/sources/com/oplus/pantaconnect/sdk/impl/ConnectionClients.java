package com.oplus.pantaconnect.sdk.impl;

import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.sdk.Agent;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.connection.ConnectionOptions;
import com.oplus.pantaconnect.sdk.connection.Payload;
import com.oplus.pantaconnect.sdk.connection.PayloadRequest;
import com.oplus.pantaconnect.sdk.connection.PayloadTransferUpdate;
import com.oplus.pantaconnect.sdk.discovery.AdvertisingOptions;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryOptions;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH&J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH&J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH&J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H&Jl\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00140\u00162\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00162\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00162\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0016H&J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH&J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020$H&J\u0018\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020&H&J\u0010\u0010'\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006*"}, d2 = {"Lcom/oplus/pantaconnect/sdk/impl/ConnectionClients;", "", "acceptConnection", "Ljava/util/concurrent/CompletableFuture;", "Lcom/oplus/pantaconnect/sdk/SealedResult;", "agent", "Lcom/oplus/pantaconnect/sdk/Agent;", "options", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionOptions;", "acceptPayload", "payload", "Lcom/oplus/pantaconnect/sdk/connection/Payload;", "authResponse", "isAgree", "", "cancelPayload", "close", "reason", "", "registerPayloadReceiver", "", "receiveCallback", "Lkotlin/Function1;", "requestCallback", "Lcom/oplus/pantaconnect/sdk/connection/PayloadRequest;", "updateCallback", "Lcom/oplus/pantaconnect/sdk/connection/PayloadTransferUpdate;", "closeConnectionCallback", "", "rejectConnection", "rejectPayload", "requestConnection", "sendPayload", "startAdvertising", "client", "Lcom/oplus/pantaconnect/agents/InternalAgentClient;", "Lcom/oplus/pantaconnect/sdk/discovery/AdvertisingOptions;", "startDiscovery", "Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryOptions;", "stopAdvertising", "stopDiscovery", "unregisterPayloadReceiver", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface ConnectionClients {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void registerPayloadReceiver$default(ConnectionClients connectionClients, Agent agent, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerPayloadReceiver");
            }
            if ((i & 4) != 0) {
                function12 = null;
            }
            if ((i & 8) != 0) {
                function13 = null;
            }
            if ((i & 16) != 0) {
                function14 = null;
            }
            connectionClients.registerPayloadReceiver(agent, function1, function12, function13, function14);
        }
    }

    @NotNull
    CompletableFuture<SealedResult> acceptConnection(@NotNull Agent agent, @NotNull ConnectionOptions options);

    @NotNull
    CompletableFuture<SealedResult> acceptPayload(@NotNull Agent agent, @NotNull Payload payload);

    @NotNull
    CompletableFuture<SealedResult> authResponse(@NotNull Agent agent, boolean isAgree);

    @NotNull
    CompletableFuture<SealedResult> cancelPayload(@NotNull Agent agent, @NotNull Payload payload);

    @NotNull
    CompletableFuture<SealedResult> close(@NotNull Agent agent, @NotNull String reason);

    void registerPayloadReceiver(@NotNull Agent agent, @NotNull Function1<? super Payload, Unit> receiveCallback, @Nullable Function1<? super PayloadRequest, Unit> requestCallback, @Nullable Function1<? super PayloadTransferUpdate, Unit> updateCallback, @Nullable Function1<? super Integer, Unit> closeConnectionCallback);

    @NotNull
    CompletableFuture<SealedResult> rejectConnection(@NotNull Agent agent);

    @NotNull
    CompletableFuture<SealedResult> rejectPayload(@NotNull Agent agent, @NotNull Payload payload);

    @NotNull
    CompletableFuture<SealedResult> requestConnection(@NotNull Agent agent, @NotNull ConnectionOptions options);

    @NotNull
    CompletableFuture<SealedResult> sendPayload(@NotNull Agent agent, @NotNull Payload payload);

    @NotNull
    SealedResult startAdvertising(@NotNull InternalAgentClient client, @NotNull AdvertisingOptions options);

    @NotNull
    SealedResult startDiscovery(@NotNull InternalAgentClient client, @NotNull DiscoveryOptions options);

    @NotNull
    SealedResult stopAdvertising(@NotNull InternalAgentClient client);

    @NotNull
    SealedResult stopDiscovery(@NotNull InternalAgentClient client);

    void unregisterPayloadReceiver(@NotNull Agent agent);
}
