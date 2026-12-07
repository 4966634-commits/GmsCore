package com.google.android.gms.internal.wear_companion;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.provider.ContactsContract;
import com.oplus.aiunit.vision.jse;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class zzbfz implements zzbfb {
    private static final String[] zza = {"_id", "contact_last_updated_timestamp"};
    private static final String[] zzb = {"_id"};
    private static final String[] zzc = {"mimetype", "data_id", "data_version", "data1", "data2", "data3", "data4", "data5", "data6", "data7", "data8", "data9", "data10", "data14", "data15", "data_sync1", "data_sync2", "is_primary", "is_super_primary"};
    private static final String[] zzd = {"_id", "account_name", "account_type", "times_contacted", "last_time_contacted", "starred", "version"};
    private static final String[] zze = {"contact_deleted_timestamp", "contact_id"};
    private static final String[] zzf = {"_id"};
    private final ContentResolver zzg;

    public zzbfz(ContentResolver contentResolver, boolean z) {
        this.zzg = (ContentResolver) jse.s(contentResolver);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfb
    public final zzbgv zza(long j) throws IOException, IllegalArgumentException {
        try {
            Cursor cursorQuery = this.zzg.query(Uri.withAppendedPath(ContentUris.withAppendedId(ContactsContract.RawContacts.CONTENT_URI, j), "entity"), zzc, null, null, null);
            if (cursorQuery == null) {
                throw new IOException("Null cursor returned for query");
            }
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("mimetype");
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("data_id");
            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("data_version");
            int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("data1");
            int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("data2");
            int columnIndexOrThrow6 = cursorQuery.getColumnIndexOrThrow("data3");
            int columnIndexOrThrow7 = cursorQuery.getColumnIndexOrThrow("data4");
            int columnIndexOrThrow8 = cursorQuery.getColumnIndexOrThrow("data5");
            int columnIndexOrThrow9 = cursorQuery.getColumnIndexOrThrow("data6");
            int columnIndexOrThrow10 = cursorQuery.getColumnIndexOrThrow("data7");
            int columnIndexOrThrow11 = cursorQuery.getColumnIndexOrThrow("data8");
            int columnIndexOrThrow12 = cursorQuery.getColumnIndexOrThrow("data9");
            int columnIndexOrThrow13 = cursorQuery.getColumnIndexOrThrow("data10");
            int columnIndexOrThrow14 = cursorQuery.getColumnIndexOrThrow("data14");
            int columnIndexOrThrow15 = cursorQuery.getColumnIndexOrThrow("data15");
            return new zzbfy(this, cursorQuery, columnIndexOrThrow, columnIndexOrThrow3, columnIndexOrThrow2, cursorQuery.getColumnIndexOrThrow("is_primary"), cursorQuery.getColumnIndexOrThrow("is_super_primary"), cursorQuery.getColumnIndexOrThrow("data_sync1"), cursorQuery.getColumnIndexOrThrow("data_sync2"), columnIndexOrThrow4, columnIndexOrThrow5, columnIndexOrThrow8, columnIndexOrThrow6, columnIndexOrThrow7, columnIndexOrThrow9, columnIndexOrThrow10, columnIndexOrThrow11, columnIndexOrThrow12, columnIndexOrThrow15, columnIndexOrThrow14, columnIndexOrThrow13);
        } catch (SQLiteException e) {
            throw new IOException(e);
        }
    }
}
