package com.google.android.libraries.wear.companion.database.wear;

import androidx.room.AutoMigration;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.google.android.gms.internal.wear_companion.zzdcn;
import com.google.android.gms.internal.wear_companion.zzdco;
import com.google.android.gms.internal.wear_companion.zzfcm;
import com.google.android.gms.internal.wear_companion.zzfcn;
import com.google.android.gms.internal.wear_companion.zzgoy;
import com.google.android.gms.internal.wear_companion.zzgpf;
import com.google.android.gms.internal.wear_companion.zzhru;
import com.google.android.gms.internal.wear_companion.zzhrv;
import kotlin.Metadata;

@Database(autoMigrations = {@AutoMigration(from = 3, to = 4)}, entities = {zzfcm.class, zzgpf.class, zzdcn.class, zzhru.class}, exportSchema = true, version = 4)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/database/wear/WearDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/notification/tracker/database/NotificationTimeTrackerDao;", "notificationTimeTrackerDao", "()Lcom/google/android/libraries/wear/companion/notification/tracker/database/NotificationTimeTrackerDao;", "Lcom/google/android/libraries/wear/companion/esim/cache/EsimProfileCacheDao;", "esimProfileCacheDao", "()Lcom/google/android/libraries/wear/companion/esim/cache/EsimProfileCacheDao;", "Lcom/google/android/libraries/wear/companion/setup/model/database/ConnectionTypeDao;", "connectionTypeDao", "()Lcom/google/android/libraries/wear/companion/setup/model/database/ConnectionTypeDao;", "Lcom/google/android/libraries/wear/companion/setup/watchsetupstatus/database/WatchSetupStatusEntityDao;", "watchSetupStatusEntityDao", "()Lcom/google/android/libraries/wear/companion/setup/watchsetupstatus/database/WatchSetupStatusEntityDao;", "Companion", "java.com.google.android.libraries.wear.companion.database.wear_database"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WearDatabase extends RoomDatabase {
    public static final zzd zza = new zzd(null);

    public abstract zzfcn zza();

    public abstract zzdco zzb();

    public abstract zzgoy zzc();

    public abstract zzhrv zzd();
}
