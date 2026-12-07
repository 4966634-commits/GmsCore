package com.oplus.pantaconnect.sdk.impl;

import android.net.Uri;
import com.oplus.pantaconnect.sdk.Agent;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.connection.ConnectionReceiver;
import com.oplus.pantaconnect.sdk.connection.Payload;
import com.oplus.pantaconnect.sdk.connection.PayloadRequest;
import com.oplus.pantaconnect.sdk.connection.PayloadTransferUpdate;
import com.oplus.pantaconnect.sdk.connection.RemoteConnection;
import com.oplus.pantaconnect.sdk.ext.ByteArrayExtKt;
import com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020%H\u0016J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010(\u001a\u00020\"H\u0016J\u0010\u0010)\u001a\u00020 2\u0006\u0010$\u001a\u00020%H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/oplus/pantaconnect/sdk/impl/RemoteConnectionImpl;", "Lcom/oplus/pantaconnect/sdk/connection/RemoteConnection;", "agent", "Lcom/oplus/pantaconnect/sdk/Agent;", "isClosed", "", "isCancelled", "connectionId", "", "connectionClients", "Lcom/oplus/pantaconnect/sdk/impl/ConnectionClients;", "(Lcom/oplus/pantaconnect/sdk/Agent;ZZJLcom/oplus/pantaconnect/sdk/impl/ConnectionClients;)V", "getAgent", "()Lcom/oplus/pantaconnect/sdk/Agent;", "()Z", "setCancelled", "(Z)V", "setClosed", "logger", "Lcom/oplus/pantaconnect/sdk/logger/SdkLogger;", "getLogger", "()Lcom/oplus/pantaconnect/sdk/logger/SdkLogger;", "acceptPayload", "Ljava/util/concurrent/CompletableFuture;", "payload", "Lcom/oplus/pantaconnect/sdk/connection/Payload;", "payloadId", "", "uri", "Landroid/net/Uri;", "cancelPayload", "close", "", "reason", "", "registerConnectionReceiver", "receiver", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionReceiver;", "rejectPayload", "send", "toString", "unregisterConnectionReceiver", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class RemoteConnectionImpl implements RemoteConnection {

    @NotNull
    private final Agent agent;

    @NotNull
    private final ConnectionClients connectionClients;
    private long connectionId;
    private boolean isCancelled;
    private boolean isClosed;

    @NotNull
    private final SdkLogger logger;

    public RemoteConnectionImpl(@NotNull Agent agent, boolean z, boolean z2, long j, @NotNull ConnectionClients connectionClients) {
        this.agent = agent;
        this.isClosed = z;
        this.isCancelled = z2;
        this.connectionId = j;
        this.connectionClients = connectionClients;
        this.logger = SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "RemoteConnection", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean acceptPayload$lambda$10(RemoteConnectionImpl remoteConnectionImpl, Payload payload) throws ExecutionException, InterruptedException {
        remoteConnectionImpl.connectionClients.acceptPayload(remoteConnectionImpl.getAgent(), payload).get();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean cancelPayload$lambda$9(RemoteConnectionImpl remoteConnectionImpl, int i) throws ExecutionException, InterruptedException {
        remoteConnectionImpl.connectionClients.cancelPayload(remoteConnectionImpl.getAgent(), new Payload(Payload.Type.FILE, null, i, 2, null)).get();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerConnectionReceiver$lambda$2(final RemoteConnectionImpl remoteConnectionImpl, final ConnectionReceiver connectionReceiver) {
        remoteConnectionImpl.connectionClients.registerPayloadReceiver(remoteConnectionImpl.getAgent(), new Function1<Payload, Unit>() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl$registerConnectionReceiver$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Payload payload) {
                invoke2(payload);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Payload payload) {
                try {
                    connectionReceiver.onPayloadReceived(remoteConnectionImpl, payload);
                } catch (Exception e) {
                    remoteConnectionImpl.getLogger().warning("onPayloadReceived exception: " + e);
                }
            }
        }, new Function1<PayloadRequest, Unit>() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl$registerConnectionReceiver$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PayloadRequest payloadRequest) {
                invoke2(payloadRequest);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PayloadRequest payloadRequest) {
                try {
                    connectionReceiver.onPayloadRequest(remoteConnectionImpl, payloadRequest);
                } catch (Exception e) {
                    remoteConnectionImpl.getLogger().warning("onPayloadRequest exception: " + e);
                }
            }
        }, new Function1<PayloadTransferUpdate, Unit>() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl$registerConnectionReceiver$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PayloadTransferUpdate payloadTransferUpdate) {
                invoke2(payloadTransferUpdate);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PayloadTransferUpdate payloadTransferUpdate) {
                try {
                    connectionReceiver.onPayloadTransferUpdate(remoteConnectionImpl, payloadTransferUpdate);
                } catch (Exception e) {
                    remoteConnectionImpl.getLogger().warning("onPayloadTransferUpdate exception: " + e);
                }
            }
        }, new Function1<Integer, Unit>() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl$registerConnectionReceiver$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                try {
                    connectionReceiver.onConnectionClosed(remoteConnectionImpl, i);
                } catch (Exception e) {
                    remoteConnectionImpl.getLogger().warning("onConnectionClosed exception: " + e);
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void registerConnectionReceiver$lambda$4(RemoteConnectionImpl remoteConnectionImpl, Throwable th) {
        remoteConnectionImpl.logger.error(th.getMessage());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean rejectPayload$lambda$8(RemoteConnectionImpl remoteConnectionImpl, int i) throws ExecutionException, InterruptedException {
        remoteConnectionImpl.connectionClients.rejectPayload(remoteConnectionImpl.getAgent(), new Payload(Payload.Type.FILE, null, i, 2, null)).get();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void send$lambda$1(CompletableFuture completableFuture, Throwable th) {
        completableFuture.completeExceptionally(th);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unregisterConnectionReceiver$lambda$5(RemoteConnectionImpl remoteConnectionImpl) {
        remoteConnectionImpl.connectionClients.unregisterPayloadReceiver(remoteConnectionImpl.getAgent());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void unregisterConnectionReceiver$lambda$7(RemoteConnectionImpl remoteConnectionImpl, Throwable th) {
        remoteConnectionImpl.logger.error(th.getMessage());
        return null;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    @NotNull
    public CompletableFuture<Boolean> acceptPayload(int i) {
        return RemoteConnection.DefaultImpls.acceptPayload(this, i);
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    @NotNull
    public CompletableFuture<Boolean> cancelPayload(final int payloadId) {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.jvg
            @Override // java.util.function.Supplier
            public final Object get() {
                return RemoteConnectionImpl.cancelPayload$lambda$9(this.a, payloadId);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void close() {
        RemoteConnection.DefaultImpls.close(this);
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    @NotNull
    public Agent getAgent() {
        return this.agent;
    }

    @NotNull
    public final SdkLogger getLogger() {
        return this.logger;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    /* renamed from: isCancelled, reason: from getter */
    public boolean getIsCancelled() {
        return this.isCancelled;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    /* renamed from: isClosed, reason: from getter */
    public boolean getIsClosed() {
        return this.isClosed;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void registerConnectionReceiver(@NotNull final ConnectionReceiver receiver) {
        CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.nvg
            @Override // java.util.function.Supplier
            public final Object get() {
                return RemoteConnectionImpl.registerConnectionReceiver$lambda$2(this.a, receiver);
            }
        });
        final Function1<Unit, Unit> function1 = new Function1<Unit, Unit>() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl.registerConnectionReceiver.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                invoke2(unit);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Unit unit) {
                RemoteConnectionImpl.this.getLogger().info("register payload receiver success.");
            }
        };
        completableFutureSupplyAsync.thenAcceptAsync(new Consumer() { // from class: com.oplus.aiunit.vision.ovg
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        }).exceptionally(new Function() { // from class: com.oplus.aiunit.vision.pvg
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return RemoteConnectionImpl.registerConnectionReceiver$lambda$4(this.a, (Throwable) obj);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    @NotNull
    public CompletableFuture<Boolean> rejectPayload(final int payloadId) {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.mvg
            @Override // java.util.function.Supplier
            public final Object get() {
                return RemoteConnectionImpl.rejectPayload$lambda$8(this.a, payloadId);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    @NotNull
    public CompletableFuture<Integer> send(@NotNull Payload payload) {
        final CompletableFuture<Integer> completableFuture = new CompletableFuture<>();
        CompletableFuture<SealedResult> completableFutureSendPayload = this.connectionClients.sendPayload(getAgent(), payload);
        final Function1<SealedResult, Unit> function1 = new Function1<SealedResult, Unit>() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl.send.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SealedResult sealedResult) {
                invoke2(sealedResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SealedResult sealedResult) {
                if (sealedResult.getResultCode() == ResultCode.SUCCESS) {
                    byte[] byteArray = sealedResult.getData().toByteArray();
                    completableFuture.complete(Integer.valueOf(byteArray.length == 0 ? 0 : ByteArrayExtKt.toInt32(byteArray)));
                }
            }
        };
        completableFutureSendPayload.thenAcceptAsync(new Consumer() { // from class: com.oplus.aiunit.vision.ivg
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        }).exceptionally(new Function() { // from class: com.oplus.aiunit.vision.kvg
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return RemoteConnectionImpl.send$lambda$1(completableFuture, (Throwable) obj);
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void setCancelled(boolean z) {
        this.isCancelled = z;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void setClosed(boolean z) {
        this.isClosed = z;
    }

    @NotNull
    public String toString() {
        return "RemoteConnectionImpl(connectionId=" + this.connectionId + ", serviceId='" + getAgent().getServiceId() + "', displayName=" + ((Object) getAgent().getDisplayName()) + ')';
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void unregisterConnectionReceiver(@NotNull ConnectionReceiver receiver) {
        CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.qvg
            @Override // java.util.function.Supplier
            public final Object get() {
                return RemoteConnectionImpl.unregisterConnectionReceiver$lambda$5(this.a);
            }
        });
        final Function1<Unit, Unit> function1 = new Function1<Unit, Unit>() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl.unregisterConnectionReceiver.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                invoke2(unit);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Unit unit) {
                RemoteConnectionImpl.this.getLogger().info("unregister payload receiver.");
            }
        };
        completableFutureSupplyAsync.thenAcceptAsync(new Consumer() { // from class: com.oplus.aiunit.vision.rvg
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        }).exceptionally(new Function() { // from class: com.oplus.aiunit.vision.svg
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return RemoteConnectionImpl.unregisterConnectionReceiver$lambda$7(this.a, (Throwable) obj);
            }
        });
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    @NotNull
    public CompletableFuture<Boolean> acceptPayload(int payloadId, @Nullable Uri uri) {
        Payload.Type type = (uri == null || Intrinsics.areEqual(uri, Uri.EMPTY)) ? Payload.Type.STREAM : Payload.Type.FILE;
        this.logger.info("accept payload, type: " + type);
        return acceptPayload(new Payload(type, uri, payloadId));
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void close(@Nullable String reason) {
        ConnectionClients connectionClients = this.connectionClients;
        Agent agent = getAgent();
        if (reason == null) {
            reason = "no reason.";
        }
        connectionClients.close(agent, reason);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ RemoteConnectionImpl(com.oplus.pantaconnect.sdk.Agent r8, boolean r9, boolean r10, long r11, com.oplus.pantaconnect.sdk.impl.ConnectionClients r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r7 = this;
            r15 = r14 & 8
            if (r15 == 0) goto L6
            r11 = 0
        L6:
            r2 = r11
            r11 = r14 & 16
            if (r11 == 0) goto L1a
            com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl r0 = new com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl
            r4 = 1
            r5 = 0
            r1 = 0
            r0.<init>(r1, r2, r4, r5)
            r6 = r0
            r1 = r8
            r4 = r2
            r0 = r7
        L17:
            r2 = r9
            r3 = r10
            goto L1f
        L1a:
            r6 = r13
            r0 = r7
            r1 = r8
            r4 = r2
            goto L17
        L1f:
            r0.<init>(r1, r2, r3, r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl.<init>(com.oplus.pantaconnect.sdk.Agent, boolean, boolean, long, com.oplus.pantaconnect.sdk.impl.ConnectionClients, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private final CompletableFuture<Boolean> acceptPayload(final Payload payload) {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.oplus.aiunit.vision.lvg
            @Override // java.util.function.Supplier
            public final Object get() {
                return RemoteConnectionImpl.acceptPayload$lambda$10(this.a, payload);
            }
        });
    }
}
