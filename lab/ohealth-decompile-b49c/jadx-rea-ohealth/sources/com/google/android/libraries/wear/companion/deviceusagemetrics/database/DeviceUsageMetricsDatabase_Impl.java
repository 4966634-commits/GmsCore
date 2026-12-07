package com.google.android.libraries.wear.companion.deviceusagemetrics.database;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegateMarker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public final class DeviceUsageMetricsDatabase_Impl extends DeviceUsageMetricsDatabase {
    private volatile zza zzb;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.performClear(false, "DeviceUsageMetricsMetadata", "OnOffBodyMetricsEntry");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "DeviceUsageMetricsMetadata", "OnOffBodyMetricsEntry");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final /* synthetic */ RoomOpenDelegateMarker createOpenDelegate() {
        return new zzm(this, 1, "e1abc3d1ca4072293717759395e7d6e3", "78f5007b13d3d28ca363f90c03e9517d");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final List getAutoMigrations(@NonNull Map map) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final Map getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(zza.class, Collections.EMPTY_LIST);
        return map;
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.database.DeviceUsageMetricsDatabase
    public final zza zza() {
        zza zzaVar;
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb == null) {
                    this.zzb = new zzk(this);
                }
                zzaVar = this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzaVar;
    }
}
