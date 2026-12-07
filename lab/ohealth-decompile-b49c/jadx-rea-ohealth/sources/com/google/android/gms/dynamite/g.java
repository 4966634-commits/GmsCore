package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes3.dex */
public final class g implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0202a interfaceC0202a) throws DynamiteModule.LoadingException {
        int iB;
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0202a.a(context, str);
        bVar.a = iA;
        int i = 1;
        int i2 = 0;
        if (iA != 0) {
            iB = interfaceC0202a.b(context, str, false);
            bVar.b = iB;
        } else {
            iB = interfaceC0202a.b(context, str, true);
            bVar.b = iB;
        }
        int i3 = bVar.a;
        if (i3 == 0) {
            if (iB == 0) {
                i = 0;
            }
            bVar.c = i;
            return bVar;
        }
        i2 = i3;
        if (i2 >= iB) {
            i = -1;
        }
        bVar.c = i;
        return bVar;
    }
}
