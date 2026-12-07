package com.oplus.pantaconnect.sdk.discovery;

import com.google.protobuf.ByteString;
import com.oplus.pantaconnect.sdk.RequestScope;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryExtension;", "", "requestScope", "Lcom/oplus/pantaconnect/sdk/RequestScope;", "getRequestScope", "()Lcom/oplus/pantaconnect/sdk/RequestScope;", "type", "", "getType", "()Ljava/lang/String;", "advertisingOptions", "Lcom/google/protobuf/ByteString;", "discoveryOptions", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface DiscoveryExtension {
    @NotNull
    ByteString advertisingOptions();

    @NotNull
    ByteString discoveryOptions();

    @NotNull
    RequestScope getRequestScope();

    @NotNull
    String getType();
}
