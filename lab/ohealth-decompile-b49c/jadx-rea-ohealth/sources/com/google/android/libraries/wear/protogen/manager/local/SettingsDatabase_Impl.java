package com.google.android.libraries.wear.protogen.manager.local;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegateMarker;
import com.oplus.aiunit.vision.q0t;
import com.oplus.aiunit.vision.v1s;
import com.oplus.aiunit.vision.zws;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public final class SettingsDatabase_Impl extends SettingsDatabase {
    public volatile v1s h;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.performClear(false, "bool_setting", "int_setting");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "bool_setting", "int_setting");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final /* synthetic */ RoomOpenDelegateMarker createOpenDelegate() {
        return new q0t(this, 1, "6b34c9175d8a552e6c75a5688c4c4a64", "5bf7f14cdcb9c8c65870c30160bf483d");
    }

    @Override // com.google.android.libraries.wear.protogen.manager.local.SettingsDatabase
    public final v1s f() {
        v1s v1sVar;
        if (this.h != null) {
            return this.h;
        }
        synchronized (this) {
            try {
                if (this.h == null) {
                    this.h = new zws(this);
                }
                v1sVar = this.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v1sVar;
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
        map.put(v1s.class, Collections.EMPTY_LIST);
        return map;
    }
}
