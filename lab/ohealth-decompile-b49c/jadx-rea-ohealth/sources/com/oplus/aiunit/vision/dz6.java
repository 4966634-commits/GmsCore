package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fr0;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class dz6 {
    public static final fr0.c<String> d = fr0.c.a("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    public final List<SocketAddress> a;
    public final fr0 b;
    public final int c;

    public dz6(List<SocketAddress> list, fr0 fr0Var) {
        jse.e(!list.isEmpty(), "addrs is empty");
        List<SocketAddress> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.a = listUnmodifiableList;
        this.b = (fr0) jse.t(fr0Var, "attrs");
        this.c = listUnmodifiableList.hashCode();
    }

    public List<SocketAddress> a() {
        return this.a;
    }

    public fr0 b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz6)) {
            return false;
        }
        dz6 dz6Var = (dz6) obj;
        if (this.a.size() != dz6Var.a.size()) {
            return false;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (!this.a.get(i).equals(dz6Var.a.get(i))) {
                return false;
            }
        }
        return this.b.equals(dz6Var.b);
    }

    public int hashCode() {
        return this.c;
    }

    public String toString() {
        return "[" + this.a + "/" + this.b + "]";
    }

    public dz6(SocketAddress socketAddress) {
        this(socketAddress, fr0.c);
    }

    public dz6(SocketAddress socketAddress, fr0 fr0Var) {
        this((List<SocketAddress>) Collections.singletonList(socketAddress), fr0Var);
    }
}
