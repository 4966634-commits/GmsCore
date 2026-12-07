package io.grpc.internal;

import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.lpc;
import com.oplus.aiunit.vision.mfl;
import com.oplus.aiunit.vision.nfa;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class i extends lpc {
    public static final boolean a = nfa.a(i.class.getClassLoader());

    @Override // com.oplus.aiunit.vision.kpc.d
    public String getDefaultScheme() {
        return "dns";
    }

    @Override // com.oplus.aiunit.vision.lpc
    public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // com.oplus.aiunit.vision.lpc
    public boolean isAvailable() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.kpc.d
    public kpc newNameResolver(URI uri, kpc.b bVar) {
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String str = (String) jse.t(uri.getPath(), "targetPath");
        jse.n(str.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", str, uri);
        return new DnsNameResolver(uri.getAuthority(), str.substring(1), bVar, GrpcUtil.u, mfl.d(), a);
    }

    @Override // com.oplus.aiunit.vision.lpc
    public int priority() {
        return 5;
    }
}
