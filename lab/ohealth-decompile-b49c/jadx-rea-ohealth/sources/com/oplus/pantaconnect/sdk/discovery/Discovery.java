package com.oplus.pantaconnect.sdk.discovery;

import com.oplus.pantaconnect.sdk.connection.ConnectionCallback;
import com.oplus.pantaconnect.sdk.impl.DiscoveryImpl;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\b\u0010\u0002\u001a\u00020\u0003H&J&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000eH&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0012"}, d2 = {"Lcom/oplus/pantaconnect/sdk/discovery/Discovery;", "", "getClientId", "", "startAdvertising", "Ljava/util/concurrent/CompletableFuture;", "", "serviceId", "options", "Lcom/oplus/pantaconnect/sdk/discovery/AdvertisingOptions;", "callback", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionCallback;", "startDiscovery", "Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryOptions;", "Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryCallback;", "stopAdvertising", "stopDiscovery", "Companion", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface Discovery {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/oplus/pantaconnect/sdk/discovery/Discovery$Companion;", "", "()V", "create", "Lcom/oplus/pantaconnect/sdk/discovery/Discovery;", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Discovery create() {
            return new DiscoveryImpl(null, null, 3, null);
        }
    }

    @JvmStatic
    @NotNull
    static Discovery create() {
        return INSTANCE.create();
    }

    @NotNull
    String getClientId();

    @NotNull
    CompletableFuture<Boolean> startAdvertising(@NotNull String serviceId, @NotNull AdvertisingOptions options, @NotNull ConnectionCallback callback);

    @NotNull
    CompletableFuture<Boolean> startDiscovery(@NotNull String serviceId, @NotNull DiscoveryOptions options, @NotNull DiscoveryCallback callback);

    @NotNull
    CompletableFuture<Boolean> stopAdvertising();

    @NotNull
    CompletableFuture<Boolean> stopDiscovery();
}
