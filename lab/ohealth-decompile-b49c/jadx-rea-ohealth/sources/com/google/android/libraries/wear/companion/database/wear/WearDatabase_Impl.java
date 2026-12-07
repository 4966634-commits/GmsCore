package com.google.android.libraries.wear.companion.database.wear;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegateMarker;
import com.google.android.gms.internal.wear_companion.zzdco;
import com.google.android.gms.internal.wear_companion.zzdcw;
import com.google.android.gms.internal.wear_companion.zzfcn;
import com.google.android.gms.internal.wear_companion.zzfcs;
import com.google.android.gms.internal.wear_companion.zzgoy;
import com.google.android.gms.internal.wear_companion.zzgpe;
import com.google.android.gms.internal.wear_companion.zzhrv;
import com.google.android.gms.internal.wear_companion.zzhsj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public final class WearDatabase_Impl extends WearDatabase {
    private volatile zzfcn zzb;
    private volatile zzdco zzc;
    private volatile zzgoy zzd;
    private volatile zzhrv zze;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.performClear(false, "AppEntry", "connection_type", "EsimProfileCache", "watch_setup_status");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "AppEntry", "connection_type", "EsimProfileCache", "watch_setup_status");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final /* synthetic */ RoomOpenDelegateMarker createOpenDelegate() {
        return new zzf(this, 4, "90384b079c1cb659b8e0074943e22855", "15dad44e57cd252168e97c8802c72df8");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public final List getAutoMigrations(@NonNull Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zze());
        return arrayList;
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
        List list = Collections.EMPTY_LIST;
        map.put(zzfcn.class, list);
        map.put(zzdco.class, list);
        map.put(zzgoy.class, list);
        map.put(zzhrv.class, list);
        return map;
    }

    @Override // com.google.android.libraries.wear.companion.database.wear.WearDatabase
    public final zzfcn zza() {
        zzfcn zzfcnVar;
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb == null) {
                    this.zzb = new zzfcs(this);
                }
                zzfcnVar = this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzfcnVar;
    }

    @Override // com.google.android.libraries.wear.companion.database.wear.WearDatabase
    public final zzdco zzb() {
        zzdco zzdcoVar;
        if (this.zzc != null) {
            return this.zzc;
        }
        synchronized (this) {
            try {
                if (this.zzc == null) {
                    this.zzc = new zzdcw(this);
                }
                zzdcoVar = this.zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzdcoVar;
    }

    @Override // com.google.android.libraries.wear.companion.database.wear.WearDatabase
    public final zzgoy zzc() {
        zzgoy zzgoyVar;
        if (this.zzd != null) {
            return this.zzd;
        }
        synchronized (this) {
            try {
                if (this.zzd == null) {
                    this.zzd = new zzgpe(this);
                }
                zzgoyVar = this.zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgoyVar;
    }

    @Override // com.google.android.libraries.wear.companion.database.wear.WearDatabase
    public final zzhrv zzd() {
        zzhrv zzhrvVar;
        if (this.zze != null) {
            return this.zze;
        }
        synchronized (this) {
            try {
                if (this.zze == null) {
                    this.zze = new zzhsj(this);
                }
                zzhrvVar = this.zze;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzhrvVar;
    }
}
