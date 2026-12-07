package com.google.android.libraries.wear.companion.watchfaces.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import kotlin.Metadata;

@Database(entities = {zzo.class}, exportSchema = false, version = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/database/WatchFacesPhotosDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/watchfaces/database/WatchFacesPhotosDao;", "watchFacesPhotosDao", "()Lcom/google/android/libraries/wear/companion/watchfaces/database/WatchFacesPhotosDao;", "Companion", "java.com.google.android.libraries.wear.companion.watchfaces.database_database"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WatchFacesPhotosDatabase extends RoomDatabase {
    public static final zzz zza = new zzz(null);

    public abstract zzp zza();
}
