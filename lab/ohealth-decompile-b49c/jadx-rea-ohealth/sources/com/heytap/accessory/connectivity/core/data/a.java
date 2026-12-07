package com.heytap.accessory.connectivity.core.data;

/* loaded from: classes3.dex */
public class a {
    public int a;
    public String b;
    public int c;

    public String toString() {
        StringBuilder sbA = com.heytap.accessory.base.objectpool.a.a();
        try {
            sbA.append(",Connectivity: ");
            sbA.append(this.a);
            sbA.append(",Retry: ");
            sbA.append(this.c);
            sbA.append(",Package: ");
            sbA.append(this.b);
            return sbA.toString();
        } finally {
            com.heytap.accessory.base.objectpool.a.a(sbA);
        }
    }
}
