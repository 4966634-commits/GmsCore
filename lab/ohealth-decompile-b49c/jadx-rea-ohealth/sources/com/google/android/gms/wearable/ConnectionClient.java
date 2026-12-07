package com.google.android.gms.wearable;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@zzv
/* loaded from: classes3.dex */
public abstract class ConnectionClient extends b<Wearable.WearableOptions> {

    @Target({ElementType.TYPE_USE})
    @zzv
    @Retention(RetentionPolicy.SOURCE)
    public @interface ConnectionState {

        @zzv
        public static final int ACCOUNTS_MATCHED = 5;

        @zzv
        public static final int ASSOCIATION_TERMINATED = 6;

        @zzv
        public static final int CONNECTED = 0;

        @zzv
        public static final int CONTROL_PLANE_CONNECTED = 4;

        @zzv
        public static final int FAILED_ACCOUNTS_MISMATCH = -2;

        @zzv
        public static final int FAILED_CANCELLED = -9;

        @zzv
        public static final int FAILED_CONNECT_MALFORMED = -7;

        @zzv
        public static final int FAILED_FEATURE_DISABLED = -5;

        @zzv
        public static final int FAILED_MIGRATION_ALREADY_IN_PROGRESS = -8;

        @zzv
        public static final int FAILED_MIGRATION_MISMATCH = -6;

        @zzv
        public static final int FAILED_NO_BLUETOOTH_CONN = -3;

        @zzv
        public static final int FAILED_NO_CONNECT_RXED = -4;

        @zzv
        public static final int FAILED_UNKNOWN = -1;

        @zzv
        public static final int HANDSHAKE_COMPLETE = 2;

        @zzv
        public static final int HANDSHAKE_IN_PROGRESS = 1;

        @zzv
        public static final int OLD_NODE_SUSPENDED = 3;
    }

    @zzv
    public interface OnConnectionStateChangeListener {
        @zzv
        void onConnectionStateChanged(@NonNull ConnectionStateEvent connectionStateEvent);
    }

    public ConnectionClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    @zzv
    public abstract nkm<Void> addConnectionStateChangeListener(@NonNull OnConnectionStateChangeListener onConnectionStateChangeListener, @Nullable String str);

    @NonNull
    @zzv
    public abstract nkm<Void> associateDeviceAndAccountWithFastPair(@NonNull String str, @NonNull Account account, @NonNull String str2, @Nullable String str3);

    @NonNull
    @zzv
    public abstract nkm<Void> awaitDataSyncCompletion(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Void> cancelMigration(@NonNull ConnectionConfiguration connectionConfiguration);

    @NonNull
    @zzv
    public abstract nkm<Void> disableConnection(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Void> enableConnection(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Void> flushBatchedData(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<CloudSyncOptInStatus> getCloudSyncOptInStatus();

    @NonNull
    @zzv
    public abstract nkm<Boolean> getCloudSyncSetting();

    @NonNull
    @zzv
    public abstract nkm<ConnectionConfiguration[]> getConfigs();

    @NonNull
    @zzv
    public abstract nkm<Boolean> getPhoneSwitchingEnabled();

    @NonNull
    @zzv
    public abstract nkm<ConnectionConfiguration[]> getRelatedConfigs();

    @NonNull
    @zzv
    public abstract nkm<Void> optInCloudSync(boolean z);

    @NonNull
    @zzv
    public abstract nkm<Void> putConfig(@NonNull ConnectionConfiguration connectionConfiguration);

    @NonNull
    @zzv
    public abstract nkm<Void> removeConfig(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Boolean> removeConnectionStateChangeListener(@NonNull OnConnectionStateChangeListener onConnectionStateChangeListener);

    @NonNull
    @zzv
    public abstract nkm<Void> retryConnection(@NonNull String str, boolean z);

    @NonNull
    @zzv
    public abstract nkm<Void> setCloudSyncSetting(@NonNull String str, boolean z);

    @NonNull
    @zzv
    public abstract nkm<Void> setCloudSyncSetting(boolean z);

    @NonNull
    @zzv
    public abstract nkm<Void> updateConfig(@NonNull ConnectionConfiguration connectionConfiguration);

    @NonNull
    @zzv
    public abstract nkm<Void> updateConnectionRetryStrategy(@NonNull String str, int i);

    @NonNull
    @zzv
    public abstract nkm<Void> updateDelayConfig(@NonNull ConnectionDelayConfig connectionDelayConfig);

    public ConnectionClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
