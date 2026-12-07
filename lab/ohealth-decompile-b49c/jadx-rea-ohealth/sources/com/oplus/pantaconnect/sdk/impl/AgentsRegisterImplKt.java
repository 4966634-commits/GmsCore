package com.oplus.pantaconnect.sdk.impl;

import android.content.Intent;
import android.os.Process;
import com.oplus.pantaconnect.agents.AgentEvent;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.sdk.Agent;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.connection.ConnectionCallback;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryCallback;
import com.oplus.pantaconnect.sdk.exception.CallbackFunctionNotFoundException;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a%\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\n\u001a%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\f¢\u0006\u0002\u0010\r\u001a\u0014\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\f\u0010\u0013\u001a\u00020\u0010*\u00020\u0007H\u0000\u001a\u0014\u0010\u0014\u001a\u00020\u0015*\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0014\u0010\u0014\u001a\u00020\u0015*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¨\u0006\u0016"}, d2 = {"getAgentRegister", "Lcom/oplus/pantaconnect/sdk/impl/AgentsRegister;", "attachConnectionCallback", "Lkotlin/Result;", "", "Landroid/content/Intent;", "serviceId", "", "callback", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionCallback;", "(Landroid/content/Intent;Ljava/lang/String;Lcom/oplus/pantaconnect/sdk/connection/ConnectionCallback;)Ljava/lang/Object;", "attachDiscoveryCallback", "Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryCallback;", "(Landroid/content/Intent;Ljava/lang/String;Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryCallback;)Ljava/lang/Object;", "buildAgent", "Lcom/oplus/pantaconnect/sdk/Agent;", "Lcom/oplus/pantaconnect/agents/InternalAgentClient;", "agentEvent", "Lcom/oplus/pantaconnect/agents/AgentEvent;", "buildAgentClient", "handleEvents", "", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AgentsRegisterImplKt {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AgentEvent.EventType.values().length];
            try {
                iArr[AgentEvent.EventType.AGENT_CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AgentEvent.EventType.EXTENSION_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AgentEvent.EventType.AGENT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AgentEvent.EventType.AGENT_LOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final Object attachConnectionCallback(@NotNull Intent intent, @NotNull String str, @NotNull ConnectionCallback connectionCallback) {
        try {
            byte[] byteArrayExtra = intent.getByteArrayExtra("startAdvertising");
            if (byteArrayExtra == null) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m4889constructorimpl(ResultKt.createFailure(new CallbackFunctionNotFoundException(0, null, 3, null)));
            }
            AgentEvent from = AgentEvent.parseFrom(byteArrayExtra);
            if (!Intrinsics.areEqual(from.getClient().getChannelName(), str)) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m4889constructorimpl(ResultKt.createFailure(new CallbackFunctionNotFoundException(0, null, 3, null)));
            }
            handleEvents(connectionCallback, from);
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m4889constructorimpl(Boolean.TRUE);
        } catch (Exception e) {
            SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "ConnectionCallback", null, 2, null).debug("attachConnectionCallback e: " + e.getMessage());
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m4889constructorimpl(ResultKt.createFailure(e));
        }
    }

    @NotNull
    public static final Object attachDiscoveryCallback(@NotNull Intent intent, @NotNull String str, @NotNull DiscoveryCallback discoveryCallback) {
        try {
            byte[] byteArrayExtra = intent.getByteArrayExtra("startDiscovery");
            if (byteArrayExtra == null) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m4889constructorimpl(ResultKt.createFailure(new CallbackFunctionNotFoundException(0, null, 3, null)));
            }
            AgentEvent from = AgentEvent.parseFrom(byteArrayExtra);
            if (!Intrinsics.areEqual(from.getClient().getChannelName(), str)) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m4889constructorimpl(ResultKt.createFailure(new CallbackFunctionNotFoundException(0, null, 3, null)));
            }
            handleEvents(discoveryCallback, from);
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m4889constructorimpl(Boolean.TRUE);
        } catch (Exception e) {
            SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "DiscoveryCallback", null, 2, null).debug("attachDiscoveryCallback e: " + e.getMessage());
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m4889constructorimpl(ResultKt.createFailure(e));
        }
    }

    private static final Agent buildAgent(InternalAgentClient internalAgentClient, AgentEvent agentEvent) {
        AgentImpl agentImpl = new AgentImpl(internalAgentClient.getAgentId(), internalAgentClient.getChannelName(), agentEvent.getDisplayName(), null, agentEvent.getExtension(), null, 40, null);
        long connectionId = agentEvent.getClient().getConnectionId();
        boolean z = false;
        boolean z2 = false;
        agentImpl.addRemoteConnection$core_release(new RemoteConnectionImpl(agentImpl, z, z2, connectionId, null, 16, null));
        return agentImpl;
    }

    @NotNull
    public static final InternalAgentClient buildAgentClient(@NotNull String str) {
        InternalAgentClient.Builder builderNewBuilder = InternalAgentClient.newBuilder();
        builderNewBuilder.setAgentId(str);
        builderNewBuilder.setPid(Process.myPid());
        builderNewBuilder.setPkg(PlatformInitialization.INSTANCE.getContext().getPackageName());
        return builderNewBuilder.build();
    }

    @NotNull
    public static final AgentsRegister getAgentRegister() {
        return new AgentsRegisterImpl();
    }

    public static final void handleEvents(@NotNull ConnectionCallback connectionCallback, @NotNull AgentEvent agentEvent) {
        Agent agentBuildAgent = buildAgent(agentEvent.getClient(), agentEvent);
        SdkLogger default$default = SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "ConnectionCallback", null, 2, null);
        default$default.info("receive agent event: " + agentEvent.getType());
        AgentEvent.EventType type = agentEvent.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            connectionCallback.onAgentConnected(agentBuildAgent);
            return;
        }
        if (i == 2) {
            connectionCallback.onConnectionEvent(agentBuildAgent, agentEvent.getExtension().getType(), agentEvent.getExtension().getArgs().toByteArray());
            return;
        }
        default$default.warning("ignore the event(" + agentEvent.getType() + ')');
    }

    public static final void handleEvents(@NotNull DiscoveryCallback discoveryCallback, @NotNull AgentEvent agentEvent) {
        Agent agentBuildAgent = buildAgent(agentEvent.getClient(), agentEvent);
        SdkLogger default$default = SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "DiscoveryCallback", null, 2, null);
        default$default.debug("receive agent event: " + agentEvent.getType() + ", agent: " + agentBuildAgent);
        AgentEvent.EventType type = agentEvent.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 3) {
            discoveryCallback.onAgentFound(agentBuildAgent);
            return;
        }
        if (i != 4) {
            default$default.warning("ignore the event(" + agentEvent.getType() + ')');
            return;
        }
        discoveryCallback.onAgentLost(agentBuildAgent);
    }
}
