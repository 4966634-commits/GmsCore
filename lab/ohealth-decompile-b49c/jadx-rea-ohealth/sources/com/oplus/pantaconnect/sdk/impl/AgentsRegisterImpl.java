package com.oplus.pantaconnect.sdk.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.Role;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.exception.IpcInterfaceNullPointException;
import com.oplus.pantaconnect.sdk.ipc.AppIpc;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\r\u0010\u000e\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000fJ\b\u0010\u0010\u001a\u00020\nH\u0002J8\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013j\u0002`\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/oplus/pantaconnect/sdk/impl/AgentsRegisterImpl;", "Lcom/oplus/pantaconnect/sdk/impl/AgentsRegister;", "()V", "context", "Landroid/content/Context;", "logger", "Lcom/oplus/pantaconnect/sdk/logger/SdkLogger;", "buildInternalAgentClient", "Lcom/oplus/pantaconnect/agents/InternalAgentClient;", "id", "", "channelName", "role", "Lcom/oplus/pantaconnect/agents/Role;", "getLocalAppName", "getLocalAppName$core_release", "getPackageName", "registerAgents", "response", "Lkotlin/Function1;", "", "", "Lcom/oplus/pantaconnect/sdk/ipc/Response;", "unregisterAgents", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AgentsRegisterImpl implements AgentsRegister {

    @NotNull
    private final SdkLogger logger = SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "AgentsRegisterImpl", null, 2, null);

    @NotNull
    private final Context context = PlatformInitialization.INSTANCE.getContext();

    private final String getPackageName() {
        return this.context.getPackageName();
    }

    @Override // com.oplus.pantaconnect.sdk.impl.AgentsRegister
    @NotNull
    public InternalAgentClient buildInternalAgentClient(@NotNull String id, @NotNull String channelName, @NotNull Role role) {
        InternalAgentClient.Builder builderNewBuilder = InternalAgentClient.newBuilder();
        builderNewBuilder.setAgentId(id);
        builderNewBuilder.setPkg(getPackageName());
        builderNewBuilder.setPid(Process.myPid());
        builderNewBuilder.setChannelName(channelName);
        builderNewBuilder.setAppName(getLocalAppName$core_release());
        builderNewBuilder.setRole(role);
        return builderNewBuilder.build();
    }

    @VisibleForTesting
    @NotNull
    public final String getLocalAppName$core_release() {
        try {
            PackageManager packageManager = this.context.getPackageManager();
            return packageManager.getApplicationLabel(Build.VERSION.SDK_INT >= 33 ? packageManager.getApplicationInfo(getPackageName(), PackageManager.ApplicationInfoFlags.of(128L)) : packageManager.getApplicationInfo(getPackageName(), 128)).toString();
        } catch (PackageManager.NameNotFoundException e) {
            this.logger.error("get app name error, " + e.getMessage());
            return "";
        }
    }

    @Override // com.oplus.pantaconnect.sdk.impl.AgentsRegister
    @NotNull
    public InternalAgentClient registerAgents(@NotNull String id, @NotNull String channelName, @NotNull Role role, @NotNull Function1<? super byte[], Boolean> response) throws IpcInterfaceNullPointException, RemoteException {
        InternalAgentClient.Builder builderNewBuilder = InternalAgentClient.newBuilder();
        builderNewBuilder.setAgentId(id);
        builderNewBuilder.setPkg(getPackageName());
        builderNewBuilder.setPid(Process.myPid());
        builderNewBuilder.setChannelName(channelName);
        builderNewBuilder.setAppName(getLocalAppName$core_release());
        builderNewBuilder.setRole(role);
        InternalAgentClient internalAgentClientBuild = builderNewBuilder.build();
        this.logger.info("register agents: " + internalAgentClientBuild);
        AppIpc.remoteRequest$default(null, "registerAgents", null, internalAgentClientBuild.toByteArray(), response, 5, null);
        return internalAgentClientBuild;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.AgentsRegister
    @NotNull
    public InternalAgentClient unregisterAgents(@NotNull String id) {
        this.logger.info("unregister agents: " + id);
        InternalAgentClient.Builder builderNewBuilder = InternalAgentClient.newBuilder();
        builderNewBuilder.setAgentId(id);
        builderNewBuilder.setPid(Process.myPid());
        builderNewBuilder.setPkg(getPackageName());
        InternalAgentClient internalAgentClientBuild = builderNewBuilder.build();
        AppIpc.remoteRequest$default(null, "unregisterAgents", null, internalAgentClientBuild.toByteArray(), 5, null);
        return internalAgentClientBuild;
    }
}
