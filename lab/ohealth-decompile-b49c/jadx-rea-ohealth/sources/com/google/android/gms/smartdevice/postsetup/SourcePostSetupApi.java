package com.google.android.gms.smartdevice.postsetup;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.nkm;

/* loaded from: classes3.dex */
public interface SourcePostSetupApi {
    @NonNull
    nkm<PostSetupAuthData> authenticate(@NonNull HandshakeData handshakeData);

    @NonNull
    nkm<ConnectionHint> getConnectionHint();

    @NonNull
    nkm<HandshakeData> handshakeInit(@NonNull HandshakeData handshakeData);
}
