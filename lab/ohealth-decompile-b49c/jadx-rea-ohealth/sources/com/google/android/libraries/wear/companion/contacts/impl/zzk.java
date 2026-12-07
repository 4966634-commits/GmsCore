package com.google.android.libraries.wear.companion.contacts.impl;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.provider.ContactsContract;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcxf;
import com.google.android.gms.internal.wear_companion.zzcxw;
import com.google.android.libraries.wear.common.result.Result;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzk implements zzcxw {
    public static final zza zza = new zza(null);
    private static final String zzc;
    private static final String[] zzd;
    private static final String[] zze;
    private static final String[] zzf;
    private static final String[] zzg;
    private static final String[] zzh;
    private static final String[] zzi;
    private final ContentResolver zzb;

    static {
        String strZzb = zzbne.zzb("ContactDatabaseReader");
        zzbni.zzb(strZzb);
        zzc = strZzb;
        zzd = new String[]{"_id", "contact_last_updated_timestamp"};
        zze = new String[]{"_id"};
        zzf = new String[]{"mimetype", "data_id", "data_version", "is_primary", "is_super_primary", "data1", "data2", "data3", "data4", "data5", "data6", "data7", "data8", "data9", "data10", "data14", "data15"};
        zzg = new String[]{"_id", "account_name", "account_type", "starred", "pinned", "version", "sourceid", "contact_id"};
        zzh = new String[]{"contact_deleted_timestamp", "contact_id"};
        zzi = new String[]{"_id"};
    }

    public zzk(ContentResolver contentResolver) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        this.zzb = contentResolver;
    }

    public static /* synthetic */ int zzh(zzk zzkVar, Uri uri, String str, String str2, String[] strArr, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return zzkVar.zzi(uri, "_count", str2, null);
    }

    private final int zzi(Uri uri, String str, String str2, String[] strArr) {
        Object objZzj = zzj(uri, new String[]{"_count"}, str2, null);
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzj);
        if (objM4798errorOrNullimpl != null) {
            IOException iOException = (IOException) objM4798errorOrNullimpl;
            String str3 = zzc;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it = StringsKt.chunked("Exception hit when fetching contacts count.", 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str3, it.next(), iOException);
                }
            }
            return -1;
        }
        Cursor cursor = (Cursor) objZzj;
        try {
            Cursor cursor2 = cursor;
            if (cursor2.moveToFirst()) {
                int i = cursor2.getInt(cursor2.getColumnIndexOrThrow("_count"));
                CloseableKt.closeFinally(cursor, null);
                return i;
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor, null);
            return -1;
        } finally {
        }
    }

    private final Object zzj(Uri uri, String[] strArr, String str, String[] strArr2) {
        try {
            Cursor cursorQuery = this.zzb.query(uri, strArr, str, strArr2, null);
            return cursorQuery == null ? Result.INSTANCE.createFailure(new IOException("Null cursor returned for query")) : cursorQuery;
        } catch (SQLiteException e) {
            return Result.INSTANCE.createFailure(new IOException(e));
        } catch (IllegalArgumentException e2) {
            return Result.INSTANCE.createFailure(new IOException(e2));
        } catch (SecurityException e3) {
            return Result.INSTANCE.createFailure(new IOException(e3));
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxw
    public final Object zza(zzcxf contactIdVariant, long j) {
        Uri CONTENT_RAW_CONTACTS_URI;
        Intrinsics.checkNotNullParameter(contactIdVariant, "contactIdVariant");
        int[] iArr = zzb.zza;
        int i = iArr[contactIdVariant.ordinal()];
        if (i == 1) {
            CONTENT_RAW_CONTACTS_URI = ContactsContract.Profile.CONTENT_RAW_CONTACTS_URI;
            Intrinsics.checkNotNullExpressionValue(CONTENT_RAW_CONTACTS_URI, "CONTENT_RAW_CONTACTS_URI");
        } else if (i == 2) {
            CONTENT_RAW_CONTACTS_URI = ContactsContract.RawContacts.CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(CONTENT_RAW_CONTACTS_URI, "CONTENT_URI");
        } else {
            if (contactIdVariant != zzcxf.zzc) {
                throw new IllegalStateException("Check failed.");
            }
            CONTENT_RAW_CONTACTS_URI = ContactsContract.RawContacts.CONTENT_URI;
            Intrinsics.checkNotNull(CONTENT_RAW_CONTACTS_URI);
        }
        int i2 = iArr[contactIdVariant.ordinal()];
        String str = "contact_id=?";
        if (i2 != 1 && i2 != 2) {
            if (contactIdVariant != zzcxf.zzc) {
                throw new IllegalStateException("Check failed.");
            }
            str = "_id=?";
        }
        Object objZzj = zzj(CONTENT_RAW_CONTACTS_URI, zzg, str, new String[]{String.valueOf(j)});
        try {
            if (!Result.m4803isSuccessimpl(objZzj)) {
                return objZzj;
            }
            Cursor cursor = (Cursor) objZzj;
            return new zzh(cursor, cursor.getColumnIndexOrThrow("_id"), cursor.getColumnIndexOrThrow("starred"), cursor.getColumnIndexOrThrow("pinned"), cursor.getColumnIndexOrThrow("version"), cursor.getColumnIndexOrThrow("account_name"), cursor.getColumnIndexOrThrow("account_type"), cursor.getColumnIndexOrThrow("sourceid"), cursor.getColumnIndexOrThrow("contact_id"));
        } catch (Throwable th) {
            if (th instanceof IOException) {
                return Result.INSTANCE.createFailure(th);
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxw
    public final Object zzb(long j) {
        Uri CONTENT_URI = ContactsContract.DeletedContacts.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
        Object objZzj = zzj(CONTENT_URI, zzh, "contact_deleted_timestamp>?", new String[]{String.valueOf(j)});
        try {
            if (!Result.m4803isSuccessimpl(objZzj)) {
                return objZzj;
            }
            Cursor cursor = (Cursor) objZzj;
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("contact_id");
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("contact_deleted_timestamp");
            cursor.moveToFirst();
            return new zzf(cursor, columnIndexOrThrow, columnIndexOrThrow2);
        } catch (Throwable th) {
            if (th instanceof IOException) {
                return Result.INSTANCE.createFailure(th);
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxw
    public final Object zzc(long j) {
        Uri CONTENT_URI = ContactsContract.Contacts.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
        String[] strArr = zzd;
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 31);
        sb.append("contact_last_updated_timestamp>");
        sb.append(j);
        Object objZzj = zzj(CONTENT_URI, strArr, sb.toString(), null);
        try {
            if (!Result.m4803isSuccessimpl(objZzj)) {
                return objZzj;
            }
            Cursor cursor = (Cursor) objZzj;
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("contact_last_updated_timestamp");
            cursor.moveToFirst();
            return new zzj(cursor, columnIndexOrThrow, columnIndexOrThrow2);
        } catch (Throwable th) {
            if (th instanceof IOException) {
                return Result.INSTANCE.createFailure(th);
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxw
    public final Object zzd(long j) {
        Uri uriWithAppendedId = ContentUris.withAppendedId(ContactsContract.RawContacts.CONTENT_URI, j);
        Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
        Uri uriWithAppendedPath = Uri.withAppendedPath(uriWithAppendedId, "entity");
        Intrinsics.checkNotNull(uriWithAppendedPath);
        Object objZzj = zzj(uriWithAppendedPath, zzf, null, null);
        try {
            if (!Result.m4803isSuccessimpl(objZzj)) {
                return objZzj;
            }
            Cursor cursor = (Cursor) objZzj;
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("mimetype");
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("data_id");
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("data_version");
            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("is_primary");
            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("is_super_primary");
            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("data1");
            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow("data2");
            int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow("data3");
            int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow("data4");
            int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow("data5");
            int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow("data6");
            int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow("data7");
            int columnIndexOrThrow13 = cursor.getColumnIndexOrThrow("data8");
            int columnIndexOrThrow14 = cursor.getColumnIndexOrThrow("data9");
            int columnIndexOrThrow15 = cursor.getColumnIndexOrThrow("data10");
            return new zzd(cursor, columnIndexOrThrow, columnIndexOrThrow3, columnIndexOrThrow2, columnIndexOrThrow4, columnIndexOrThrow5, columnIndexOrThrow6, columnIndexOrThrow7, columnIndexOrThrow10, columnIndexOrThrow8, columnIndexOrThrow9, columnIndexOrThrow11, columnIndexOrThrow12, columnIndexOrThrow13, columnIndexOrThrow14, cursor.getColumnIndexOrThrow("data15"), cursor.getColumnIndexOrThrow("data14"), columnIndexOrThrow15);
        } catch (Throwable th) {
            if (th instanceof IOException) {
                return Result.INSTANCE.createFailure(th);
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxw
    public final InputStream zze(long j) throws FileNotFoundException {
        if (j == 0) {
            String str = zzc;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("No display photo.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            return null;
        }
        Uri uriWithAppendedId = ContentUris.withAppendedId(ContactsContract.DisplayPhoto.CONTENT_URI, j);
        Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
        try {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.zzb.openAssetFileDescriptor(uriWithAppendedId, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                return assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
            }
            return null;
        } catch (IOException e) {
            String str2 = zzc;
            if (Log.isLoggable(str2, 6)) {
                StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 37);
                sb.append("Couldn't load display photo with id ");
                sb.append(j);
                sb.append(".");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next(), e);
                }
            }
            return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxw
    public final int zzf() {
        Uri CONTENT_URI = ContactsContract.Contacts.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
        return zzh(this, CONTENT_URI, "_count", null, null, 12, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxw
    public final int zzg() {
        Uri CONTENT_URI = ContactsContract.RawContacts.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
        return zzh(this, CONTENT_URI, "_count", "deleted=0", null, 8, null);
    }
}
