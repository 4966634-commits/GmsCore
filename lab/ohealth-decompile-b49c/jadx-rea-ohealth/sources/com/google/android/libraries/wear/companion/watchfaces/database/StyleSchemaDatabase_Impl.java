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
public final class StyleSchemaDatabase_Impl extends StyleSchemaDatabase {
    private volatile zza zzb;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.performClear(false, "StyleSchemaEntity");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "StyleSchemaEntity");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final /* synthetic */ RoomOpenDelegateMarker createOpenDelegate() {
        return new zzm(this, 1, "785f75d94bc56238744287d2e9a0b87d", "ad32dc84903be644415fedd57ef66ab3");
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

    @Override // com.google.android.libraries.wear.companion.watchfaces.database.StyleSchemaDatabase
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
