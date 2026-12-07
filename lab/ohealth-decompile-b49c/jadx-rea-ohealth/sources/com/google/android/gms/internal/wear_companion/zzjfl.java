package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
final class zzjfl extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        URI uri = (URI) obj;
        zzjgyVar.zzm(uri == null ? null : uri.toASCIIString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final URI zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        try {
            String strZzj = zzjgwVar.zzj();
            if (strZzj.equals(AbstractJsonLexerKt.NULL)) {
                return null;
            }
            return new URI(strZzj);
        } catch (URISyntaxException e) {
            throw new zzjas(e);
        }
    }
}
