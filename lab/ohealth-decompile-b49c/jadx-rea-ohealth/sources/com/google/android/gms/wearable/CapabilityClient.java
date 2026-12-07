package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.CapabilityApi;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class CapabilityClient extends b<Wearable.WearableOptions> {

    @NonNull
    public static final String ACTION_CAPABILITY_CHANGED = "com.google.android.gms.wearable.CAPABILITY_CHANGED";
    public static final int FILTER_ALL = 0;
    public static final int FILTER_LITERAL = 0;
    public static final int FILTER_PREFIX = 1;
    public static final int FILTER_REACHABLE = 1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CapabilityFilterType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface NodeFilterType {
    }

    public interface OnCapabilityChangedListener extends CapabilityApi.CapabilityListener {
        @Override // com.google.android.gms.wearable.CapabilityApi.CapabilityListener
        void onCapabilityChanged(@NonNull CapabilityInfo capabilityInfo);
    }

    public CapabilityClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    public abstract nkm<Void> addListener(@NonNull OnCapabilityChangedListener onCapabilityChangedListener, @NonNull Uri uri, int i);

    @NonNull
    public abstract nkm<Void> addListener(@NonNull OnCapabilityChangedListener onCapabilityChangedListener, @NonNull String str);

    @NonNull
    public abstract nkm<Void> addLocalCapability(@NonNull String str);

    @NonNull
    public abstract nkm<Map<String, CapabilityInfo>> getAllCapabilities(int i);

    @NonNull
    public abstract nkm<CapabilityInfo> getCapability(@NonNull String str, int i);

    @NonNull
    public abstract nkm<Boolean> removeListener(@NonNull OnCapabilityChangedListener onCapabilityChangedListener);

    @NonNull
    public abstract nkm<Boolean> removeListener(@NonNull OnCapabilityChangedListener onCapabilityChangedListener, @NonNull String str);

    @NonNull
    public abstract nkm<Void> removeLocalCapability(@NonNull String str);

    public CapabilityClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
