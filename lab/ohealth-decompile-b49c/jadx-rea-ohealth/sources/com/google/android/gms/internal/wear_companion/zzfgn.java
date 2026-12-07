package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public class zzfgn {
    private static final String zzc = "com.samsung.ims.entitlement.provider";
    private static final Uri zzd = Uri.parse("content://com.samsung.ims.entitlement.provider");
    private static final String zze = "aka_token";
    private static final String zzf = "slot";
    private final Context zza;
    private Cursor zzb;

    public zzfgn(Context context) {
        this.zza = context;
    }

    public String zza() {
        Uri.Builder builderBuildUpon = Uri.withAppendedPath(zzd, zze).buildUpon();
        builderBuildUpon.appendQueryParameter(zzf, String.valueOf(zzfhd.zza().zzs()));
        Cursor cursorQuery = this.zza.getContentResolver().query(builderBuildUpon.build(), null, null, null, null);
        this.zzb = cursorQuery;
        if (cursorQuery == null) {
            OdsaLog.d("IMS do not have eapAka module");
            return zzfgp.zza;
        }
        int columnIndex = cursorQuery.getColumnIndex(zze);
        this.zzb.moveToNext();
        return this.zzb.getString(columnIndex);
    }
}
