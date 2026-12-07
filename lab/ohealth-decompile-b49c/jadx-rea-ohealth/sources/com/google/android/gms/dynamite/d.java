package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes3.dex */
public final class d implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0202a interfaceC0202a) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0202a.a(context, str);
        bVar.a = iA;
        if (iA != 0) {
            bVar.c = -1;
            return bVar;
        }
        int iB = interfaceC0202a.b(context, str, true);
        bVar.b = iB;
        if (iB != 0) {
            bVar.c = 1;
        }
        return bVar;
    }
}
