package com.google.android.gms.smartdevice.postsetup;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.nkm;

/* loaded from: classes3.dex */
public interface PostSetupApi {
    @NonNull
    nkm<ConnectionHint> getConnectionHint();

    @NonNull
    nkm<Bundle> getRestoreInformation();

    @NonNull
    nkm<PostSetupAuthData> sourceAuthenticate(@NonNull HandshakeData handshakeData);

    @NonNull
    nkm<HandshakeData> sourceHandshakeInit(@NonNull HandshakeData handshakeData);

    @NonNull
    nkm<Void> startRestore();

    @NonNull
    nkm<StartServiceResponse> startServiceOnSource(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle);

    @NonNull
    nkm<PostSetupAuthData> targetAuthenticate(@NonNull HandshakeData handshakeData);

    @NonNull
    nkm<HandshakeData> targetHandshakeFinish(@NonNull HandshakeData handshakeData);

    @NonNull
    nkm<HandshakeData> targetHandshakeInit();
}
