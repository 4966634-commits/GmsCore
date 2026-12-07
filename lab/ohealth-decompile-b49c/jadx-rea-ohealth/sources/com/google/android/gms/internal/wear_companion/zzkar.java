package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.l22;
import java.io.IOException;
import java.io.OutputStreamWriter;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.simpleframework.xml.Serializer;

/* loaded from: classes3.dex */
final class zzkar implements zzjyc {
    private static final MediaType zza = MediaType.get("application/xml; charset=UTF-8");
    private final Serializer zzb;

    public zzkar(Serializer serializer) {
        this.zzb = serializer;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyc
    public final /* synthetic */ Object zza(Object obj) throws IOException {
        l22 l22Var = new l22();
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(l22Var.i0(), "UTF-8");
            this.zzb.write(obj, outputStreamWriter);
            outputStreamWriter.flush();
            return RequestBody.create(zza, l22Var.A());
        } catch (IOException | RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
