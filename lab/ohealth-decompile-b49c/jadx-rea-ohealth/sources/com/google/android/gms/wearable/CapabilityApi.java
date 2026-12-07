package com.google.android.gms.wearable;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.p2h;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

@Deprecated
/* loaded from: classes3.dex */
public interface CapabilityApi {

    @NonNull
    public static final String ACTION_CAPABILITY_CHANGED = "com.google.android.gms.wearable.CAPABILITY_CHANGED";
    public static final int FILTER_ALL = 0;
    public static final int FILTER_LITERAL = 0;
    public static final int FILTER_PREFIX = 1;
    public static final int FILTER_REACHABLE = 1;

    @Deprecated
    public interface AddLocalCapabilityResult extends p2h {
        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface CapabilityFilterType {
    }

    @Deprecated
    public interface CapabilityListener {
        void onCapabilityChanged(@NonNull CapabilityInfo capabilityInfo);
    }

    @Deprecated
    public interface GetAllCapabilitiesResult extends p2h {
        @NonNull
        Map<String, CapabilityInfo> getAllCapabilities();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();
    }

    @Deprecated
    public interface GetCapabilityResult extends p2h {
        @NonNull
        CapabilityInfo getCapability();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface NodeFilterType {
    }

    @Deprecated
    public interface RemoveLocalCapabilityResult extends p2h {
        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();
    }

    @NonNull
    hbe<Status> addCapabilityListener(@NonNull c cVar, @NonNull CapabilityListener capabilityListener, @NonNull String str);

    @NonNull
    hbe<Status> addListener(@NonNull c cVar, @NonNull CapabilityListener capabilityListener, @NonNull Uri uri, int i);

    @NonNull
    hbe<AddLocalCapabilityResult> addLocalCapability(@NonNull c cVar, @NonNull String str);

    @NonNull
    hbe<GetAllCapabilitiesResult> getAllCapabilities(@NonNull c cVar, int i);

    @NonNull
    hbe<GetCapabilityResult> getCapability(@NonNull c cVar, @NonNull String str, int i);

    @NonNull
    hbe<Status> removeCapabilityListener(@NonNull c cVar, @NonNull CapabilityListener capabilityListener, @NonNull String str);

    @NonNull
    hbe<Status> removeListener(@NonNull c cVar, @NonNull CapabilityListener capabilityListener);

    @NonNull
    hbe<RemoveLocalCapabilityResult> removeLocalCapability(@NonNull c cVar, @NonNull String str);
}
