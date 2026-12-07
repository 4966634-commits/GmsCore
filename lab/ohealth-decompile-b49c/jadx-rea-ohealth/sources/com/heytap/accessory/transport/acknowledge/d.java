package com.heytap.accessory.transport.acknowledge;

import com.heytap.accessory.misc.utils.d;

/* loaded from: classes8.dex */
public class d implements a {
    public final long a;
    public final b b;

    public d(long j, b bVar) {
        this.a = j;
        this.b = bVar;
    }

    @Override // com.heytap.accessory.transport.acknowledge.a
    public void a(int i) {
    }

    @Override // com.heytap.accessory.transport.acknowledge.a
    public boolean b() {
        return false;
    }

    @Override // com.heytap.accessory.transport.acknowledge.a
    public void a(d.b bVar) {
        this.b.a(this.a, bVar.g, bVar.c, bVar.e);
    }

    @Override // com.heytap.accessory.transport.acknowledge.a
    public void a() {
        this.b.a();
    }
}
