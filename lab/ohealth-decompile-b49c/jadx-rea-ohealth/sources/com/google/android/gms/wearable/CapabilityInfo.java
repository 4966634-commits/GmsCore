package com.google.android.gms.wearable;

import androidx.annotation.NonNull;
import java.util.Set;

/* loaded from: classes3.dex */
public interface CapabilityInfo {
    @NonNull
    String getName();

    @NonNull
    Set<Node> getNodes();
}
