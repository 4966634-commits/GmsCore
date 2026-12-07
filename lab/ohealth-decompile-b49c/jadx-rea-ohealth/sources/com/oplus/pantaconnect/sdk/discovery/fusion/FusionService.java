package com.oplus.pantaconnect.sdk.discovery.fusion;

import android.content.Intent;
import com.heytap.accessory.utils.XmlReader;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000bH&J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0017H&J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u001a"}, d2 = {"Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionService;", "", "activeAncs", "Ljava/util/concurrent/CompletableFuture;", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/ServiceNode;", "protocolDeviceId", "", XmlReader.VALUE_ENABLE, "", "getServiceDataFromIntent", "intent", "Landroid/content/Intent;", "publishService", ServiceNodeBundleKeys.SERVICE_INFO, "Lcom/oplus/pantaconnect/sdk/discovery/fusion/ServiceInfo;", "options", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionPublishOptions;", "queryRemoteServiceInfo", "serviceId", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionDiscoveryOptions;", "callback", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/QueryResultCallback;", "registerServiceListener", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/ServiceListener;", "unbindAncs", "Companion", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface FusionService {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionService$Companion;", "", "()V", "create", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionService;", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final FusionService create() {
            return new FusionServiceImpl(null, 1, null);
        }
    }

    @JvmStatic
    @NotNull
    static FusionService create() {
        return INSTANCE.create();
    }

    @NotNull
    CompletableFuture<ServiceNode> activeAncs(@NotNull String protocolDeviceId, boolean enable);

    @Nullable
    ServiceNode getServiceDataFromIntent(@NotNull Intent intent);

    @NotNull
    CompletableFuture<Boolean> publishService(@NotNull ServiceInfo serviceInfo, @NotNull FusionPublishOptions options);

    @NotNull
    CompletableFuture<Boolean> queryRemoteServiceInfo(@NotNull String serviceId, @NotNull FusionDiscoveryOptions options, @NotNull QueryResultCallback callback);

    @NotNull
    CompletableFuture<Boolean> registerServiceListener(@NotNull String serviceId, @NotNull FusionDiscoveryOptions options, @NotNull ServiceListener callback);

    @NotNull
    CompletableFuture<Boolean> unbindAncs(@NotNull String protocolDeviceId);
}
