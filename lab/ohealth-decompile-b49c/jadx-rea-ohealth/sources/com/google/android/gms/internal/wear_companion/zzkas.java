package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import okhttp3.ResponseBody;
import org.simpleframework.xml.Serializer;

/* loaded from: classes3.dex */
final class zzkas implements zzjyc {
    private final Class zza;
    private final Serializer zzb;

    public zzkas(Class cls, Serializer serializer, boolean z) {
        this.zza = cls;
        this.zzb = serializer;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyc
    public final /* synthetic */ Object zza(Object obj) throws IOException {
        ResponseBody responseBody = (ResponseBody) obj;
        try {
            try {
                try {
                    Serializer serializer = this.zzb;
                    Class cls = this.zza;
                    Object obj2 = serializer.read((Class<? extends Object>) cls, responseBody.charStream(), false);
                    if (obj2 != null) {
                        return obj2;
                    }
                    throw new IllegalStateException("Could not deserialize body as " + cls);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (IOException | RuntimeException e2) {
                throw e2;
            }
        } finally {
            responseBody.close();
        }
    }
}
