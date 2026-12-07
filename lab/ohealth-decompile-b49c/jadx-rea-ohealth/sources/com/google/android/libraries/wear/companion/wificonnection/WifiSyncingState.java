package com.google.android.libraries.wear.companion.wificonnection;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState;", "", "<init>", "()V", "NotStarted", "SyncingSelectedWifi", "Failure", "Synced", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState$Failure;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState$NotStarted;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState$Synced;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState$SyncingSelectedWifi;", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WifiSyncingState {

    @PublicApi
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState$Failure;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failure extends WifiSyncingState {
        public static final Failure INSTANCE = new Failure();

        private Failure() {
            super(null);
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState$NotStarted;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NotStarted extends WifiSyncingState {
        public static final NotStarted INSTANCE = new NotStarted();

        private NotStarted() {
            super(null);
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState$Synced;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Synced extends WifiSyncingState {
        public static final Synced INSTANCE = new Synced();

        private Synced() {
            super(null);
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState$SyncingSelectedWifi;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SyncingSelectedWifi extends WifiSyncingState {
        public static final SyncingSelectedWifi INSTANCE = new SyncingSelectedWifi();

        private SyncingSelectedWifi() {
            super(null);
        }
    }

    private WifiSyncingState() {
        throw null;
    }

    public /* synthetic */ WifiSyncingState(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
