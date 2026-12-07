package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
final class zzipj extends zzipz {
    public zzipj(String str, Class cls, boolean z) {
        super("group_by", cls, true);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipz
    public final void zza(Iterator it, zzipy zzipyVar) {
        if (it.hasNext()) {
            Object next = it.next();
            if (!it.hasNext()) {
                zzipyVar.zza(zzd(), next);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            sb.append(next);
            do {
                sb.append(AbstractJsonLexerKt.COMMA);
                sb.append(it.next());
            } while (it.hasNext());
            String strZzd = zzd();
            sb.append(AbstractJsonLexerKt.END_LIST);
            zzipyVar.zza(strZzd, sb.toString());
        }
    }
}
