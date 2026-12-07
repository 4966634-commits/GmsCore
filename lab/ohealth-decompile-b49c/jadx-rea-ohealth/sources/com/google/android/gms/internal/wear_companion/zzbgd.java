package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.OperationApplicationException;
import android.net.Uri;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import android.provider.ContactsContract;
import androidx.annotation.WorkerThread;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.jse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@WorkerThread
/* loaded from: classes3.dex */
public final class zzbgd implements zzbfx {
    private final ContentResolver zzb;
    private final zzjxg zzc;
    private final int zzd;

    public zzbgd(ContentResolver contentResolver, int i, zzjxg zzjxgVar) {
        this.zzb = (ContentResolver) jse.s(contentResolver);
        this.zzd = i;
        this.zzc = zzjxgVar;
    }

    private final int zzc(List list, boolean z) throws IOException {
        ArrayList arrayList;
        boolean z2;
        boolean z3 = z;
        int i = 0;
        if (list.isEmpty()) {
            return 0;
        }
        zzbgc zzbgcVar = new zzbgc(null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            zzbfq zzbfqVar = (zzbfq) it.next();
            ArrayList arrayList3 = zzbgcVar.zza;
            int size = arrayList3.size();
            arrayList2.add(Integer.valueOf(size));
            int size2 = i2 + zzbfqVar.zzl.size() + 1 + zzbfqVar.zzm.size();
            Long l = 469L;
            long jLongValue = l.longValue();
            int i5 = i;
            zzbgc zzbgcVar2 = zzbgcVar;
            long j = size2 + 20;
            if (j >= jLongValue) {
                arrayList = arrayList3;
                z2 = true;
            } else {
                arrayList = arrayList3;
                z2 = i5;
            }
            if (true != z3) {
                size = i5;
            }
            int i6 = true != z3 ? i5 : i4;
            zzbgcVar = zzbgcVar2;
            Map map = zzbgcVar.zzb;
            ArrayList arrayList4 = arrayList;
            ArrayList arrayListZzd = zzd(zzbfqVar, z2, size, i6, map);
            if (j >= jLongValue) {
                size2 = i5;
            }
            arrayList4.addAll(arrayListZzd);
            i4++;
            if (!z) {
                i3 += zzf(arrayListZzd, zzbfqVar, !map.isEmpty() ? (zzbga) map.get(Integer.valueOf(i5)) : null) ? 1 : 0;
            }
            z3 = z;
            i2 = size2;
            i = i5;
        }
        boolean z4 = i;
        if (!z) {
            return i3;
        }
        try {
            zze(zzbgcVar, list, arrayList2);
            return i3 + list.size();
        } catch (OperationApplicationException | TransactionTooLargeException unused) {
            zzbgx.zze("DefaultContactDbWriter", "Exception happened when applyBatch, splitting them per contact. ");
            return i3 + zzc(list, z4);
        } catch (RemoteException e) {
            zzbgx.zzg("DefaultContactDbWriter", e, "RemoteException when applyBatch to CP2.");
            throw new IOException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ArrayList zzd(zzbfq zzbfqVar, boolean z, int i, int i2, Map map) {
        ContentProviderOperation.Builder builderWithSelection;
        int i3;
        int i4;
        int i5;
        boolean z2;
        zzbgd zzbgdVar = this;
        ArrayList arrayList = new ArrayList();
        zzbfl zzbflVar = zzbfqVar.zzb;
        zzbfl zzbflVar2 = zzbfl.DELETE;
        if (zzbflVar == zzbflVar2) {
            ContentProviderOperation.Builder builderNewDelete = ContentProviderOperation.newDelete(ContactsContract.RawContacts.CONTENT_URI);
            long j = zzbfqVar.zzd;
            StringBuilder sb = new StringBuilder(String.valueOf(j).length());
            sb.append(j);
            builderWithSelection = builderNewDelete.withSelection("_id=?", new String[]{sb.toString()});
        } else if (zzbflVar == zzbfl.INSERT) {
            builderWithSelection = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI).withValue("account_type", zzbfqVar.zzf).withValue("account_name", zzbfqVar.zzg).withValue("sourceid", null);
        } else {
            ContentProviderOperation.Builder builderNewUpdate = ContentProviderOperation.newUpdate(ContactsContract.RawContacts.CONTENT_URI);
            long j2 = zzbfqVar.zzd;
            StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length());
            sb2.append(j2);
            builderWithSelection = builderNewUpdate.withSelection("_id=?", new String[]{sb2.toString()});
        }
        if (zzbflVar == zzbfl.UPDATE_SOURCE_ID_ONLY) {
            builderWithSelection.withValue("sourceid", null);
        } else if (zzbflVar != zzbflVar2) {
            builderWithSelection.withValue("starred", Integer.valueOf(zzbfqVar.zzh ? 1 : 0));
            builderWithSelection.withValue("pinned", Integer.valueOf(zzbfqVar.zzi));
            if (zzbgdVar.zzd == zzbfv.zza) {
                builderWithSelection.withValue("sync1", 0L).withValue("sync2", null);
            }
        }
        ImmutableList immutableList = zzbfqVar.zzl;
        int size = immutableList.size();
        ImmutableList immutableList2 = zzbfqVar.zzm;
        int size2 = immutableList2.size();
        boolean z3 = true;
        if (!z || size != 0) {
            i3 = size;
            i4 = size2;
        } else if (size2 == 0) {
            builderWithSelection.withYieldAllowed(true);
            i3 = 0;
            i4 = 0;
        } else {
            i4 = size2;
            i3 = 0;
        }
        arrayList.add(builderWithSelection.build());
        int size3 = immutableList.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size3) {
            zzbfe zzbfeVar = (zzbfe) immutableList.get(i7);
            if (z && i6 == i3 - 1 && i4 == 0) {
                z2 = z3;
                i5 = i3;
            } else {
                i5 = i3;
                z2 = false;
            }
            long j3 = zzbfeVar.zzg;
            ContentProviderOperation.Builder builderNewInsert = j3 == -1 ? ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI) : ContentProviderOperation.newUpdate(ContentUris.withAppendedId(ContactsContract.Data.CONTENT_URI, j3));
            if (zzbflVar == zzbfl.INSERT) {
                if (zzbfeVar instanceof zzbfo) {
                }
                builderNewInsert.withValueBackReference("raw_contact_id", i);
            } else {
                builderNewInsert.withValue("raw_contact_id", Long.valueOf(zzbfqVar.zzd));
            }
            if (zzbgdVar.zzd == zzbfv.zza) {
                builderNewInsert.withValue("data_sync1", zzbfeVar.zzh).withValue("data_sync2", zzbfeVar.zzi);
            }
            builderNewInsert.withValue("is_primary", Integer.valueOf(zzbfeVar.zzj ? 1 : 0));
            builderNewInsert.withValue("is_super_primary", Integer.valueOf(zzbfeVar.zzk ? 1 : 0));
            if (z2) {
                builderNewInsert.withYieldAllowed(true);
            }
            zzbfeVar.zza(new zzbgb(zzbgdVar, builderNewInsert, arrayList, map, i2));
            i7++;
            i6++;
            zzbgdVar = this;
            i3 = i5;
            z3 = true;
        }
        int size4 = immutableList2.size();
        int i8 = 0;
        int i9 = 0;
        while (i8 < size4) {
            long jLongValue = ((Long) immutableList2.get(i8)).longValue();
            boolean z4 = z && i9 == i4 + (-1);
            ContentProviderOperation.Builder builderNewDelete2 = ContentProviderOperation.newDelete(ContentUris.withAppendedId(ContactsContract.Data.CONTENT_URI, jLongValue));
            if (z4) {
                builderNewDelete2.withYieldAllowed(true);
            }
            arrayList.add(builderNewDelete2.build());
            i8++;
            i9++;
        }
        return arrayList;
    }

    private final void zze(zzbgc zzbgcVar, List list, List list2) throws RemoteException, IOException, OperationApplicationException {
        ArrayList<ContentProviderOperation> arrayList = zzbgcVar.zza;
        zzbgx.zzb("DefaultContactDbWriter", "Applying a batch of %s operations", Integer.valueOf(arrayList.size()));
        try {
            ContentProviderResult[] contentProviderResultArrApplyBatch = this.zzb.applyBatch("com.android.contacts", arrayList);
            for (int i = 0; i < list.size(); i++) {
                if (((zzbfq) list.get(i)).zzb != zzbfl.INSERT) {
                    long j = ((zzbfq) list.get(i)).zzd;
                } else if (contentProviderResultArrApplyBatch[((Integer) list2.get(i)).intValue()].uri == null) {
                    zzbgx.zzf("DefaultContactDbWriter", "Back reference uri not present, skipping photo write.");
                } else {
                    ContentUris.parseId(contentProviderResultArrApplyBatch[((Integer) list2.get(i)).intValue()].uri);
                }
                if (((zzbga) zzbgcVar.zzb.get(Integer.valueOf(i))) != null) {
                    zzbgx.zza("DefaultContactDbWriter", "Performing a post-create photo write.");
                    throw null;
                }
            }
        } catch (OperationApplicationException | TransactionTooLargeException e) {
            throw e;
        } catch (RemoteException e2) {
            zzbgx.zzf("DefaultContactDbWriter", "RemoteException when applyBatch to CP2.");
            throw e2;
        }
    }

    private final boolean zzf(ArrayList arrayList, zzbfq zzbfqVar, zzbga zzbgaVar) throws RemoteException, OperationApplicationException {
        long id;
        ContentProviderResult[] contentProviderResultArrApplyBatch = new ContentProviderResult[0];
        try {
            Integer numValueOf = Integer.valueOf(arrayList.size());
            String str = zzbfqVar.zze;
            zzbgx.zzb("DefaultContactDbWriter", "Apply %s of operations for contact %s", numValueOf, null);
            contentProviderResultArrApplyBatch = this.zzb.applyBatch("com.android.contacts", arrayList);
        } catch (OperationApplicationException | RemoteException unused) {
            zzbgx.zzf("DefaultContactDbWriter", "Exception when applyBatch to CP2 per contact.");
        }
        if (contentProviderResultArrApplyBatch.length == 0) {
            zzbgx.zzf("DefaultContactDbWriter", "No results for operation batch for this contact.");
            return false;
        }
        if (zzbfqVar.zzb == zzbfl.INSERT) {
            Uri uri = contentProviderResultArrApplyBatch[0].uri;
            if (uri != null) {
                id = ContentUris.parseId(uri);
            } else {
                zzbgx.zzf("DefaultContactDbWriter", "Back reference uri not present for this raw contact, skipping photo write.");
                id = 0;
            }
        } else {
            id = zzbfqVar.zzd;
        }
        if (id == 0 || zzbgaVar == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 61);
        sb.append("Performing a post-create photo write when non-applyBatch for ");
        sb.append(id);
        zzbgx.zza("DefaultContactDbWriter", sb.toString());
        throw null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfx
    public final int zza(List list) throws IOException {
        return zzc(list, true);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfx
    public final long zzb(zzbfq zzbfqVar) throws RemoteException, IOException, OperationApplicationException {
        jse.z(zzbfqVar.zzb == zzbfl.INSERT, "Expected insert operation");
        try {
            ContentProviderResult[] contentProviderResultArrApplyBatch = this.zzb.applyBatch("com.android.contacts", zzd(zzbfqVar, true, 0, 0, new HashMap()));
            if (contentProviderResultArrApplyBatch.length != 0) {
                return ContentUris.parseId(contentProviderResultArrApplyBatch[0].uri);
            }
            zzbgx.zzf("DefaultContactDbWriter", "No results for operation batch for this contact.");
            throw new IOException("No results when inserting raw contact to CP2.");
        } catch (OperationApplicationException | RemoteException e) {
            zzbgx.zzg("DefaultContactDbWriter", e, "Exception when inserting raw contact to CP2.");
            throw new IOException(e);
        }
    }
}
