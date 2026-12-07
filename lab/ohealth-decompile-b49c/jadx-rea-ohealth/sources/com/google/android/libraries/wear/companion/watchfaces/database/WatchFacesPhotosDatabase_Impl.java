package com.google.android.libraries.wear.companion.watchfaces.database;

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
public final class WatchFacesPhotosDatabase_Impl extends WatchFacesPhotosDatabase {
    private volatile zzp zzb;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.performClear(false, "WatchFacePhotosMetadata");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "WatchFacePhotosMetadata");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final /* synthetic */ RoomOpenDelegateMarker createOpenDelegate() {
        return new zzaa(this, 1, "43353e89431765f99d151d369e2592b5", "401b1916a7fc5bc52e728d7df2c02a45");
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
        map.put(zzp.class, Collections.EMPTY_LIST);
        return map;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.WatchFacesPhotosDatabase
    public final zzp zza() {
        zzp zzpVar;
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb == null) {
                    this.zzb = new zzy(this);
                }
                zzpVar = this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzpVar;
    }
}
