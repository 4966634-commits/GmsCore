package com.google.android.libraries.wear.companion.wificonnection;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState;", "", "<init>", "()V", "NotStarted", "Adding", "Failure", "Added", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState$Added;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState$Adding;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState$Failure;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState$NotStarted;", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WifiAddingState {

    @PublicApi
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState$Added;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState;", "network", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;", "<init>", "(Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;)V", "getNetwork", "()Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Added extends WifiAddingState {
        private final WifiNetworkInfo zza;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Added(WifiNetworkInfo network) {
            super(null);
            Intrinsics.checkNotNullParameter(network, "network");
            this.zza = network;
        }

        /* renamed from: getNetwork, reason: from getter */
        public final WifiNetworkInfo getZza() {
            return this.zza;
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState$Adding;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState;", "network", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;", "<init>", "(Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;)V", "getNetwork", "()Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Adding extends WifiAddingState {
        private final WifiNetworkInfo zza;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Adding(WifiNetworkInfo network) {
            super(null);
            Intrinsics.checkNotNullParameter(network, "network");
            this.zza = network;
        }

        /* renamed from: getNetwork, reason: from getter */
        public final WifiNetworkInfo getZza() {
            return this.zza;
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState$Failure;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/wificonnection/ConnectionError;", "<init>", "(Lcom/google/android/libraries/wear/companion/wificonnection/ConnectionError;)V", "getError", "()Lcom/google/android/libraries/wear/companion/wificonnection/ConnectionError;", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failure extends WifiAddingState {
        private final ConnectionError zza;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(ConnectionError error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.zza = error;
        }

        /* renamed from: getError, reason: from getter */
        public final ConnectionError getZza() {
            return this.zza;
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState$NotStarted;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NotStarted extends WifiAddingState {
        public static final NotStarted INSTANCE = new NotStarted();

        private NotStarted() {
            super(null);
        }
    }

    private WifiAddingState() {
        throw null;
    }

    public /* synthetic */ WifiAddingState(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
