package com.google.android.gms.smartdevice.postsetup;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.nkm;

/* loaded from: classes3.dex */
public interface TargetPostSetupApi {
    @NonNull
    nkm<PostSetupAuthData> authenticate(@NonNull HandshakeData handshakeData);

    @NonNull
    nkm<Void> cleanRestoreInformation();

    @NonNull
    nkm<ConnectionHint> getConnectionHint();

    @NonNull
    nkm<Bundle> getRestoreInformation();

    @NonNull
    nkm<HandshakeData> handshakeFinish(@NonNull HandshakeData handshakeData);

    @NonNull
    nkm<HandshakeData> handshakeInit();

    @NonNull
    nkm<Void> startRestore();
}
