package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
public final class zziit implements zziiv {
    public static final zziih zza = new zziih(null);
    private static final String zze;
    private final Context zzb;
    private final com.google.android.libraries.wear.companion.watchfaces.database.zzp zzc;
    private final zziiu zzd;
    private final zzdrl zzf;

    static {
        String strZzb = zzbne.zzb("WFPhotosStorageManager");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zziit(Context context, com.google.android.libraries.wear.companion.watchfaces.database.zzp watchFacePhotosDao, zziiu watchFacesPhotosExtractor, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(watchFacePhotosDao, "watchFacePhotosDao");
        Intrinsics.checkNotNullParameter(watchFacesPhotosExtractor, "watchFacesPhotosExtractor");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzb = context;
        this.zzc = watchFacePhotosDao;
        this.zzd = watchFacesPhotosExtractor;
        this.zzf = featureFlags;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzn(String str, int i, List list, Continuation continuation) {
        zziik zziikVar;
        List arrayList;
        String str2;
        Iterator it;
        String str3;
        if (continuation instanceof zziik) {
            zziikVar = (zziik) continuation;
            int i2 = zziikVar.zzf;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zziikVar.zzf = i2 - Integer.MIN_VALUE;
            } else {
                zziikVar = new zziik(this, continuation);
            }
        }
        Object obj = zziikVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zziikVar.zzf;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            arrayList = new ArrayList();
            String strZzw = zzw(str, Boxing.boxInt(i));
            str2 = str;
            it = list.iterator();
            str3 = strZzw;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = zziikVar.zzc;
            it = (Iterator) zziikVar.zzb;
            str3 = zziikVar.zzh;
            arrayList = (List) zziikVar.zza;
            str2 = zziikVar.zzg;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            String str4 = (String) it.next();
            String str5 = zze;
            if (Log.isLoggable(str5, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 45 + String.valueOf(str4).length());
                sb.append("Deleting photo for favoriteId: ");
                sb.append(i);
                sb.append(" and photoId: ");
                sb.append(str4);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str5.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str5, it2.next());
                }
            }
            if (zzr(str3, str4).isSuccess()) {
                com.google.android.libraries.wear.companion.watchfaces.database.zzp zzpVar = this.zzc;
                zziikVar.zzg = str2;
                zziikVar.zza = arrayList;
                zziikVar.zzh = str3;
                zziikVar.zzb = it;
                zziikVar.zzc = i;
                zziikVar.zzf = 1;
                if (zzpVar.zze(str2, i, str4, zziikVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                arrayList.add(str4);
                if (Log.isLoggable(str5, 6)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 115 + String.valueOf(str4).length() + 1);
                    sb2.append("Cannot delete photo from disk and database - Photo not found/Failed to delete Photo with favoriteId: ");
                    sb2.append(i);
                    sb2.append(" and photoId: ");
                    sb2.append(str4);
                    sb2.append(".");
                    Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str5.length()).iterator();
                    while (it3.hasNext()) {
                        Log.e(str5, it3.next());
                    }
                }
            }
        }
        return arrayList.isEmpty() ? Unit.INSTANCE : Result.INSTANCE.createFailure(CollectionsKt.toList(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ae, code lost:
    
        if (r8.zzg(r9, r10, r0) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
    
        if (r8.zzf(r9, r0) == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(String str, Integer num, Continuation continuation) {
        zziij zziijVar;
        if (continuation instanceof zziij) {
            zziijVar = (zziij) continuation;
            int i = zziijVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziijVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziijVar = new zziij(this, continuation);
            }
        }
        Object obj = zziijVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziijVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = zze;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45 + String.valueOf(num).length());
                sb.append("Deleting photos for nodeId: ");
                sb.append(str);
                sb.append(" and favoriteId: ");
                sb.append(num);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            if (!zzs(zzw(str, num)).isSuccess()) {
                if (Log.isLoggable(str2, 6)) {
                    Iterator<String> it2 = StringsKt.chunked("Cannot delete photos from disk and database - Directory not found/Failed to delete Directory.", 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str2, it2.next());
                    }
                }
                zziijVar.zzc = 3;
                Object objZzv = zzv(3, str, num, zziijVar);
                if (objZzv != coroutine_suspended) {
                    return objZzv;
                }
            } else if (num != null) {
                com.google.android.libraries.wear.companion.watchfaces.database.zzp zzpVar = this.zzc;
                int iIntValue = num.intValue();
                zziijVar.zzc = 1;
            } else {
                com.google.android.libraries.wear.companion.watchfaces.database.zzp zzpVar2 = this.zzc;
                zziijVar.zzc = 2;
            }
            return coroutine_suspended;
        }
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        return SuccessOrFailure.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02c8  */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01ef -> B:13:0x004c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzp(List list, String str, String str2, int i, Continuation continuation) {
        zziir zziirVar;
        String str3;
        zziir zziirVar2;
        Iterator it;
        File file;
        String str4;
        int i2;
        ArrayList arrayList;
        String str5;
        String str6;
        ArrayList arrayList2;
        File file2;
        Iterator it2;
        zzaum zzaumVar;
        SuccessOrFailure successOrFailure;
        int i3;
        FileOutputStream fileOutputStream;
        int i4;
        if (continuation instanceof zziir) {
            zziirVar = (zziir) continuation;
            int i5 = zziirVar.zzg;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zziirVar.zzg = i5 - Integer.MIN_VALUE;
            } else {
                zziirVar = new zziir(this, continuation);
            }
        }
        Object objZzd = zziirVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = zziirVar.zzg;
        int i7 = 4;
        int i8 = 6;
        if (i6 != 0) {
            if (i6 == 1) {
                i2 = zziirVar.zzd;
                zzaumVar = zziirVar.zzj;
                it2 = (Iterator) zziirVar.zzc;
                file2 = (File) zziirVar.zzb;
                ?? r13 = (List) zziirVar.zza;
                str6 = zziirVar.zzi;
                str5 = zziirVar.zzh;
                ResultKt.throwOnFailure(objZzd);
                arrayList2 = r13;
                String strZza = zzaumVar.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getPhotoId(...)");
                zziirVar.zzh = str5;
                zziirVar.zzi = str6;
                zziirVar.zza = arrayList2;
                zziirVar.zzb = file2;
                zziirVar.zzc = it2;
                zziirVar.zzj = zzaumVar;
                zziirVar.zzd = i2;
                zziirVar.zzg = 2;
                objZzd = this.zzc.zzd(str6, i2, strZza, zziirVar);
                if (objZzd != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = zziirVar.zzd;
            zzaumVar = zziirVar.zzj;
            it2 = (Iterator) zziirVar.zzc;
            File file3 = (File) zziirVar.zzb;
            ?? r132 = (List) zziirVar.zza;
            String str7 = zziirVar.zzi;
            str5 = zziirVar.zzh;
            ResultKt.throwOnFailure(objZzd);
            zziirVar2 = zziirVar;
            str4 = str7;
            file = file3;
            ArrayList arrayList3 = r132;
            Iterator it3 = it2;
            str3 = str5;
            if (((Boolean) objZzd).booleanValue()) {
                String str8 = zze;
                i4 = 4;
                if (Log.isLoggable(str8, 4)) {
                    new StringBuilder(String.valueOf(zzaumVar).length() + 53);
                    Objects.toString(zzaumVar);
                    Iterator<String> it4 = StringsKt.chunked("Failed to insert metadata into database for photoId: ".concat(String.valueOf(zzaumVar)), 4064 - str8.length()).iterator();
                    while (it4.hasNext()) {
                        Log.i(str8, it4.next());
                    }
                }
                String strZza2 = zzaumVar.zza();
                Intrinsics.checkNotNullExpressionValue(strZza2, "getPhotoId(...)");
                zzr(str3, strZza2);
                arrayList3.add(zzaumVar);
            } else {
                i4 = 4;
            }
            i7 = i4;
            arrayList = arrayList3;
            i8 = 6;
            it = it3;
            while (it.hasNext()) {
                zzaum zzaumVar2 = (zzaum) it.next();
                File file4 = new File(file, zzaumVar2.zza());
                if (file4.exists()) {
                    String str9 = zze;
                    if (Log.isLoggable(str9, i7)) {
                        String strZza3 = zzaumVar2.zza();
                        StringBuilder sb = new StringBuilder(String.valueOf(strZza3).length() + 34);
                        sb.append("File with photoId: ");
                        sb.append(strZza3);
                        sb.append(" already exists");
                        Iterator<String> it5 = StringsKt.chunked(sb.toString(), 4064 - str9.length()).iterator();
                        while (it5.hasNext()) {
                            Log.i(str9, it5.next());
                        }
                        i3 = 4;
                    } else {
                        i3 = i7;
                    }
                } else {
                    try {
                        byte[] bArrZzs = zzaumVar2.zzb().zzs();
                        try {
                        } catch (IOException e) {
                            String str10 = zze;
                            if (Log.isLoggable(str10, i8)) {
                                Iterator<String> it6 = StringsKt.chunked("Failed to save photo with photoId: ".concat(String.valueOf(zzaumVar2.zza())), 4064 - str10.length()).iterator();
                                while (it6.hasNext()) {
                                    Log.e(str10, it6.next(), e);
                                }
                            }
                            arrayList.add(zzaumVar2);
                            successOrFailure = SuccessOrFailure.FAILURE;
                        }
                        fileOutputStream.write(bArrZzs);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        successOrFailure = SuccessOrFailure.SUCCESS;
                        if (successOrFailure.isSuccess()) {
                            com.google.android.libraries.wear.companion.watchfaces.database.zzp zzpVar = this.zzc;
                            String strZza4 = zzaumVar2.zza();
                            Intrinsics.checkNotNullExpressionValue(strZza4, "getPhotoId(...)");
                            com.google.android.libraries.wear.companion.watchfaces.database.zzo zzoVar = new com.google.android.libraries.wear.companion.watchfaces.database.zzo(str4, i2, strZza4);
                            zziirVar2.zzh = str3;
                            zziirVar2.zzi = str4;
                            zziirVar2.zza = arrayList;
                            zziirVar2.zzb = file;
                            zziirVar2.zzc = it;
                            zziirVar2.zzj = zzaumVar2;
                            zziirVar2.zzd = i2;
                            zziirVar2.zzg = 1;
                            if (zzpVar.zza(zzoVar, zziirVar2) != coroutine_suspended) {
                                File file5 = file;
                                str6 = str4;
                                zziirVar = zziirVar2;
                                file2 = file5;
                                Iterator it7 = it;
                                arrayList2 = arrayList;
                                zzaumVar = zzaumVar2;
                                str5 = str3;
                                it2 = it7;
                                String strZza5 = zzaumVar.zza();
                                Intrinsics.checkNotNullExpressionValue(strZza5, "getPhotoId(...)");
                                zziirVar.zzh = str5;
                                zziirVar.zzi = str6;
                                zziirVar.zza = arrayList2;
                                zziirVar.zzb = file2;
                                zziirVar.zzc = it2;
                                zziirVar.zzj = zzaumVar;
                                zziirVar.zzd = i2;
                                zziirVar.zzg = 2;
                                objZzd = this.zzc.zzd(str6, i2, strZza5, zziirVar);
                                if (objZzd != coroutine_suspended) {
                                    File file6 = file2;
                                    zziirVar2 = zziirVar;
                                    str4 = str6;
                                    file = file6;
                                    arrayList3 = arrayList2;
                                    Iterator it32 = it2;
                                    str3 = str5;
                                    if (((Boolean) objZzd).booleanValue()) {
                                    }
                                    i7 = i4;
                                    arrayList = arrayList3;
                                    i8 = 6;
                                    it = it32;
                                    while (it.hasNext()) {
                                    }
                                }
                            }
                            return coroutine_suspended;
                        }
                        i3 = 4;
                        arrayList.add(zzaumVar2);
                        String str11 = zze;
                        if (Log.isLoggable(str11, 6)) {
                            String strZza6 = zzaumVar2.zza();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 45 + String.valueOf(strZza6).length() + 64);
                            sb2.append("Photo metadata for favoriteId: ");
                            sb2.append(i2);
                            sb2.append(" and photoId: ");
                            sb2.append(strZza6);
                            sb2.append(" not saved - Photo already exists/ Failed to save photo to disk.");
                            Iterator<String> it8 = StringsKt.chunked(sb2.toString(), 4064 - str11.length()).iterator();
                            while (it8.hasNext()) {
                                Log.e(str11, it8.next());
                            }
                        }
                    } finally {
                    }
                    fileOutputStream = new FileOutputStream(file4);
                }
                i7 = i3;
                i8 = 6;
            }
            return !arrayList.isEmpty() ? Unit.INSTANCE : Result.INSTANCE.createFailure(CollectionsKt.toList(arrayList));
        }
        ResultKt.throwOnFailure(objZzd);
        ArrayList arrayList4 = new ArrayList();
        str3 = str;
        File file7 = new File(this.zzb.getFilesDir(), str3);
        if (!file7.exists()) {
            try {
                file7.mkdirs();
            } catch (IOException e2) {
                String str12 = zze;
                if (Log.isLoggable(str12, 6)) {
                    Iterator<String> it9 = StringsKt.chunked("Failed to create directories to save photos.", 4064 - str12.length()).iterator();
                    while (it9.hasNext()) {
                        Log.e(str12, it9.next(), e2);
                    }
                }
                return Result.INSTANCE.createFailure(CollectionsKt.emptyList());
            }
        }
        zziirVar2 = zziirVar;
        it = list.iterator();
        file = file7;
        str4 = str2;
        i2 = i;
        arrayList = arrayList4;
        while (it.hasNext()) {
        }
        if (!arrayList.isEmpty()) {
        }
    }

    private final byte[] zzq(String str, String str2) {
        File filesDir = this.zzb.getFilesDir();
        StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        File file = new File(filesDir, sb.toString());
        if (!file.exists()) {
            String str3 = zze;
            if (Log.isLoggable(str3, 6)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 26);
                sb2.append("File with name ");
                sb2.append(str2);
                sb2.append(" not found.");
                Iterator<String> it = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str3, it.next());
                }
            }
            return null;
        }
        try {
            return FilesKt.readBytes(file);
        } catch (IOException e) {
            String str4 = zze;
            if (Log.isLoggable(str4, 6)) {
                StringBuilder sb3 = new StringBuilder(str.length() + 23 + String.valueOf(str2).length());
                sb3.append("Failed to fetch file  ");
                sb3.append(str);
                sb3.append("/");
                sb3.append(str2);
                Iterator<String> it2 = StringsKt.chunked(sb3.toString(), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str4, it2.next(), e);
                }
            }
            return null;
        }
    }

    private final SuccessOrFailure zzr(String str, String str2) {
        File filesDir = this.zzb.getFilesDir();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        File file = new File(filesDir, sb.toString());
        if (!file.exists()) {
            String str3 = zze;
            if (Log.isLoggable(str3, 6)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 6 + String.valueOf(str2).length() + 10);
                sb2.append("File ");
                sb2.append(str);
                sb2.append("/");
                sb2.append(str2);
                sb2.append(" not found");
                Iterator<String> it = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str3, it.next());
                }
            }
            return SuccessOrFailure.FAILURE;
        }
        try {
            file.delete();
            return SuccessOrFailure.SUCCESS;
        } catch (IOException e) {
            String str4 = zze;
            if (Log.isLoggable(str4, 6)) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 24 + String.valueOf(str2).length());
                sb3.append("Failed to delete file: ");
                sb3.append(str);
                sb3.append("/");
                sb3.append(str2);
                Iterator<String> it2 = StringsKt.chunked(sb3.toString(), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str4, it2.next(), e);
                }
            }
            return SuccessOrFailure.FAILURE;
        }
    }

    private final SuccessOrFailure zzs(String str) {
        File file = new File(this.zzb.getFilesDir(), str);
        if (file.exists()) {
            try {
                FilesKt.deleteRecursively(file);
                return SuccessOrFailure.SUCCESS;
            } catch (IOException e) {
                String str2 = zze;
                if (Log.isLoggable(str2, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failed to delete file: ".concat(str), 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str2, it.next(), e);
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
        }
        String str3 = zze;
        if (Log.isLoggable(str3, 6)) {
            StringBuilder sb = new StringBuilder(str.length() + 20);
            sb.append("Directory ");
            sb.append(str);
            sb.append(" not found");
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.e(str3, it2.next());
            }
        }
        return SuccessOrFailure.FAILURE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01a9, code lost:
    
        if (r1 != r2) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzt(int i, String str, int i2, List list, String str2, Continuation continuation) {
        zziiq zziiqVar;
        zziit zziitVar;
        List list2;
        String str3;
        int i3;
        String str4;
        Object objZzp;
        String str5;
        int i4;
        String str6;
        int i5;
        Object objM4798errorOrNullimpl;
        int i6 = i;
        if (continuation instanceof zziiq) {
            zziiqVar = (zziiq) continuation;
            int i7 = zziiqVar.zzf;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                zziiqVar.zzf = i7 - Integer.MIN_VALUE;
                zziitVar = this;
            } else {
                zziitVar = this;
                zziiqVar = new zziiq(zziitVar, continuation);
            }
        }
        zziiq zziiqVar2 = zziiqVar;
        Object objZzt = zziiqVar2.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = zziiqVar2.zzf;
        if (i8 == 0) {
            ResultKt.throwOnFailure(objZzt);
            if (i6 == 3) {
                String str7 = zze;
                if (Log.isLoggable(str7, 6)) {
                    Iterator<String> it = StringsKt.chunked("Maximum retry attempts: 3 reached for saving photos.", 4064 - str7.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str7, it.next());
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
            zziiqVar2.zzg = str;
            list2 = list;
            zziiqVar2.zzc = list2;
            str3 = str2;
            zziiqVar2.zzh = str3;
            zziiqVar2.zza = i6;
            i3 = i2;
            zziiqVar2.zzb = i3;
            zziiqVar2.zzf = 1;
            if (DelayKt.delay(1000L, zziiqVar2) != coroutine_suspended) {
                str4 = str;
            }
            return coroutine_suspended;
        }
        if (i8 == 1) {
            int i9 = zziiqVar2.zzb;
            int i10 = zziiqVar2.zza;
            str3 = zziiqVar2.zzh;
            List list3 = (List) zziiqVar2.zzc;
            str4 = zziiqVar2.zzg;
            ResultKt.throwOnFailure(objZzt);
            i3 = i9;
            i6 = i10;
            list2 = list3;
        } else {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzt);
                return (SuccessOrFailure) objZzt;
            }
            int i11 = zziiqVar2.zzb;
            i4 = zziiqVar2.zza;
            String str8 = (String) zziiqVar2.zzc;
            str5 = zziiqVar2.zzg;
            ResultKt.throwOnFailure(objZzt);
            objZzp = ((Result) objZzt).getZza();
            i5 = i11;
            str6 = str8;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzp);
            if (objM4798errorOrNullimpl != null) {
                String str9 = zze;
                if (Log.isLoggable(str9, 4)) {
                    int i12 = i4 + 1;
                    StringBuilder sb = new StringBuilder(String.valueOf(i12).length() + 49 + String.valueOf(i5).length());
                    sb.append("Save successful on retry number ");
                    sb.append(i12);
                    sb.append(" for favoriteId: ");
                    sb.append(i5);
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str9.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str9, it2.next());
                    }
                }
                return SuccessOrFailure.SUCCESS;
            }
            zziiqVar2.zzg = null;
            zziiqVar2.zzc = null;
            zziiqVar2.zzf = 3;
            objZzt = zzt(i4 + 1, str5, i5, (List) objM4798errorOrNullimpl, str6, zziiqVar2);
        }
        String str10 = zze;
        if (Log.isLoggable(str10, 4)) {
            int i13 = i6 + 1;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 41);
            sb2.append("Retry attempt ");
            sb2.append(i13);
            sb2.append(" to save watch face photos.");
            Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str10.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str10, it3.next());
            }
        }
        zziiqVar2.zzg = str4;
        zziiqVar2.zzc = str3;
        zziiqVar2.zzh = null;
        zziiqVar2.zza = i6;
        zziiqVar2.zzb = i3;
        zziiqVar2.zzf = 2;
        String str11 = str3;
        String str12 = str4;
        objZzp = zziitVar.zzp(list2, str11, str12, i3, zziiqVar2);
        str5 = str12;
        if (objZzp != coroutine_suspended) {
            i4 = i6;
            str6 = str11;
            i5 = i3;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzp);
            if (objM4798errorOrNullimpl != null) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x017d, code lost:
    
        if (r2 != r6) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzu(int i, String str, int i2, List list, Continuation continuation) {
        zziio zziioVar;
        List list2;
        int i3;
        String str2;
        Object objZzn;
        int i4;
        String str3;
        Object objM4798errorOrNullimpl;
        int i5 = i;
        if (continuation instanceof zziio) {
            zziioVar = (zziio) continuation;
            int i6 = zziioVar.zzf;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                zziioVar.zzf = i6 - Integer.MIN_VALUE;
            } else {
                zziioVar = new zziio(this, continuation);
            }
        }
        zziio zziioVar2 = zziioVar;
        Object objZzu = zziioVar2.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = zziioVar2.zzf;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objZzu);
            if (i5 == 3) {
                String str4 = zze;
                if (Log.isLoggable(str4, 6)) {
                    Iterator<String> it = StringsKt.chunked("Maximum retry attempts for deleting: 3 reached for deleting photos.", 4064 - str4.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str4, it.next());
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
            zziioVar2.zzg = str;
            list2 = list;
            zziioVar2.zzc = list2;
            zziioVar2.zza = i5;
            i3 = i2;
            zziioVar2.zzb = i3;
            zziioVar2.zzf = 1;
            if (DelayKt.delay(1000L, zziioVar2) != coroutine_suspended) {
                str2 = str;
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            int i8 = zziioVar2.zzb;
            int i9 = zziioVar2.zza;
            List list3 = (List) zziioVar2.zzc;
            str2 = zziioVar2.zzg;
            ResultKt.throwOnFailure(objZzu);
            i3 = i8;
            i5 = i9;
            list2 = list3;
        } else {
            if (i7 != 2) {
                if (i7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzu);
                return (SuccessOrFailure) objZzu;
            }
            int i10 = zziioVar2.zzb;
            int i11 = zziioVar2.zza;
            str3 = zziioVar2.zzg;
            ResultKt.throwOnFailure(objZzu);
            objZzn = ((Result) objZzu).getZza();
            i4 = i10;
            i5 = i11;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzn);
            if (objM4798errorOrNullimpl != null) {
                String str5 = zze;
                if (Log.isLoggable(str5, 4)) {
                    int i12 = i5 + 1;
                    StringBuilder sb = new StringBuilder(String.valueOf(i12).length() + 53 + String.valueOf(i4).length());
                    sb.append("Deletion successful on retry number ");
                    sb.append(i12);
                    sb.append(" for favoriteId: ");
                    sb.append(i4);
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str5.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str5, it2.next());
                    }
                }
                return SuccessOrFailure.SUCCESS;
            }
            zziioVar2.zzg = null;
            zziioVar2.zzf = 3;
            objZzu = zzu(i5 + 1, str3, i4, (List) objM4798errorOrNullimpl, zziioVar2);
        }
        String str6 = zze;
        if (Log.isLoggable(str6, 4)) {
            int i13 = i5 + 1;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 43);
            sb2.append("Retry attempt ");
            sb2.append(i13);
            sb2.append(" to delete watch face photos.");
            Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str6.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str6, it3.next());
            }
        }
        zziioVar2.zzg = str2;
        zziioVar2.zzc = null;
        zziioVar2.zza = i5;
        zziioVar2.zzb = i3;
        zziioVar2.zzf = 2;
        objZzn = zzn(str2, i3, list2, zziioVar2);
        if (objZzn != coroutine_suspended) {
            i4 = i3;
            str3 = str2;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzn);
            if (objM4798errorOrNullimpl != null) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzv(int i, String str, Integer num, Continuation continuation) {
        zziip zziipVar;
        String str2;
        Integer num2;
        if (continuation instanceof zziip) {
            zziipVar = (zziip) continuation;
            int i2 = zziipVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zziipVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zziipVar = new zziip(this, continuation);
            }
        }
        Object objZzo = zziipVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zziipVar.zzd;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZzo);
            if (i != 3) {
                zziipVar.zze = str;
                zziipVar.zzf = num;
                zziipVar.zza = i;
                zziipVar.zzd = 1;
                if (DelayKt.delay(1000L, zziipVar) != coroutine_suspended) {
                }
            }
            String str3 = zze;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it = StringsKt.chunked("Maximum retry attempts for deleting: 3 reached for deleting photos for nodeId/favoriteId.", 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str3, it.next());
                }
            }
            return SuccessOrFailure.FAILURE;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzo);
                return objZzo;
            }
            i = zziipVar.zza;
            num2 = zziipVar.zzf;
            str2 = zziipVar.zze;
            ResultKt.throwOnFailure(objZzo);
            if (((SuccessOrFailure) objZzo).isSuccess()) {
                zziipVar.zze = null;
                zziipVar.zzf = null;
                zziipVar.zzd = 3;
                Object objZzv = zzv(i + 1, str2, num2, zziipVar);
                return objZzv == coroutine_suspended ? coroutine_suspended : objZzv;
            }
            String str4 = zze;
            if (Log.isLoggable(str4, 4)) {
                int i4 = i + 1;
                StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + 41 + String.valueOf(num2).length() + 2 + String.valueOf(num2).length());
                sb.append("Deletion successful on retry number ");
                sb.append(i4);
                sb.append(" for ");
                sb.append(num2);
                sb.append(": ");
                sb.append(num2);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str4, it2.next());
                }
            }
            return SuccessOrFailure.SUCCESS;
        }
        i = zziipVar.zza;
        num = zziipVar.zzf;
        str = zziipVar.zze;
        ResultKt.throwOnFailure(objZzo);
        String str5 = zze;
        if (Log.isLoggable(str5, 4)) {
            int i5 = i + 1;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i5).length() + 42);
            sb2.append("Watch face photos deletion retry attempt:");
            sb2.append(i5);
            sb2.append(".");
            Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str5.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str5, it3.next());
            }
        }
        zziipVar.zze = str;
        zziipVar.zzf = num;
        zziipVar.zza = i;
        zziipVar.zzd = 2;
        objZzo = zzo(str, num, zziipVar);
        if (objZzo != coroutine_suspended) {
            Integer num3 = num;
            str2 = str;
            num2 = num3;
            if (((SuccessOrFailure) objZzo).isSuccess()) {
            }
        }
    }

    private final String zzw(String str, Integer num) {
        if (num == null) {
            return "watchface_photos/".concat(String.valueOf(str));
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 18 + num.toString().length());
        sb.append("watchface_photos/");
        sb.append(str);
        sb.append("/");
        sb.append(num);
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fb, code lost:
    
        if (r12 != r0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zziiv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(List list, String str, int i, Continuation continuation) {
        zziis zziisVar;
        zziit zziitVar;
        Object objZzp;
        String str2;
        String str3;
        int i2;
        if (continuation instanceof zziis) {
            zziisVar = (zziis) continuation;
            int i3 = zziisVar.zzd;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zziisVar.zzd = i3 - Integer.MIN_VALUE;
            } else {
                zziisVar = new zziis(this, continuation);
            }
        }
        zziis zziisVar2 = zziisVar;
        Object objZzt = zziisVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zziisVar2.zzd;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objZzt);
            if (list.isEmpty()) {
                String str4 = zze;
                if (Log.isLoggable(str4, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failure - List of photoInfos is empty.", 4064 - str4.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str4, it.next());
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
            String str5 = zze;
            if (Log.isLoggable(str5, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
                sb.append("Saving photos for favoriteId: ");
                sb.append(i);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str5.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str5, it2.next());
                }
            }
            String strZzw = zzw(str, Boxing.boxInt(i));
            zziisVar2.zze = str;
            zziisVar2.zzf = strZzw;
            zziisVar2.zza = i;
            zziisVar2.zzd = 1;
            zziitVar = this;
            objZzp = zziitVar.zzp(list, strZzw, str, i, zziisVar2);
            if (objZzp != coroutine_suspended) {
                str2 = strZzw;
                str3 = str;
                i2 = i;
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzt);
            return (SuccessOrFailure) objZzt;
        }
        int i5 = zziisVar2.zza;
        str2 = zziisVar2.zzf;
        String str6 = zziisVar2.zze;
        ResultKt.throwOnFailure(objZzt);
        objZzp = ((Result) objZzt).getZza();
        zziitVar = this;
        str3 = str6;
        i2 = i5;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzp);
        if (objM4798errorOrNullimpl == null) {
            return SuccessOrFailure.SUCCESS;
        }
        zziisVar2.zze = null;
        zziisVar2.zzf = null;
        zziisVar2.zzd = 2;
        objZzt = zziitVar.zzt(3, str3, i2, (List) objM4798errorOrNullimpl, str2, zziisVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zziiv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, int i, Continuation continuation) {
        zziin zziinVar;
        if (continuation instanceof zziin) {
            zziinVar = (zziin) continuation;
            int i2 = zziinVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zziinVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zziinVar = new zziin(this, continuation);
            }
        }
        Object objZzc = zziinVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zziinVar.zzd;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZzc);
            String str2 = zze;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 45 + String.valueOf(str).length());
                sb.append("Getting photos for favoriteId: ");
                sb.append(i);
                sb.append(" with nodeId: ");
                sb.append(str);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            com.google.android.libraries.wear.companion.watchfaces.database.zzp zzpVar = this.zzc;
            zziinVar.zze = str;
            zziinVar.zza = i;
            zziinVar.zzd = 1;
            objZzc = zzpVar.zzc(str, i, zziinVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = zziinVar.zza;
            str = zziinVar.zze;
            ResultKt.throwOnFailure(objZzc);
        }
        List<com.google.android.libraries.wear.companion.watchfaces.database.zzo> list = (List) objZzc;
        String str3 = zze;
        if (Log.isLoggable(str3, 4)) {
            int size = list.size();
            StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 33);
            sb2.append("Number of photos metadata in db: ");
            sb2.append(size);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str3, it2.next());
            }
        }
        String strZzw = zzw(str, Boxing.boxInt(i));
        ArrayList arrayList = new ArrayList();
        for (com.google.android.libraries.wear.companion.watchfaces.database.zzo zzoVar : list) {
            byte[] bArrZzq = zzq(strZzw, zzoVar.zzc());
            if (bArrZzq != null) {
                Boxing.boxBoolean(arrayList.add(new WatchFacesModel.PhotoInfo(zzoVar.zzc(), this.zzd.zzc(bArrZzq))));
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bf, code lost:
    
        if (r11 == r0) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zziiv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(String str, Integer num, List list, Continuation continuation) {
        zziii zziiiVar;
        Object objZzn;
        if (continuation instanceof zziii) {
            zziiiVar = (zziii) continuation;
            int i = zziiiVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziiiVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziiiVar = new zziii(this, continuation);
            }
        }
        zziii zziiiVar2 = zziiiVar;
        Object objZzu = zziiiVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziiiVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzu);
            List list2 = list;
            if (!list2.isEmpty() && num == null) {
                String str2 = zze;
                if (Log.isLoggable(str2, 6)) {
                    Iterator<String> it = StringsKt.chunked("Incorrect input. favoriteId cannot be null when photoIds list is not empty.", 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str2, it.next());
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
            if (list2.isEmpty() || num == null) {
                zziiiVar2.zzc = 3;
                Object objZzo = zzo(str, num, zziiiVar2);
                if (objZzo != coroutine_suspended) {
                    return objZzo;
                }
            } else {
                int iIntValue = num.intValue();
                zziiiVar2.zzd = str;
                zziiiVar2.zze = num;
                zziiiVar2.zzc = 1;
                objZzn = zzn(str, iIntValue, list, zziiiVar2);
                if (objZzn != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objZzu);
                return (SuccessOrFailure) objZzu;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzu);
            return objZzu;
        }
        num = zziiiVar2.zze;
        str = zziiiVar2.zzd;
        ResultKt.throwOnFailure(objZzu);
        objZzn = ((Result) objZzu).getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzn);
        if (objM4798errorOrNullimpl == null) {
            return SuccessOrFailure.SUCCESS;
        }
        int iIntValue2 = num.intValue();
        zziiiVar2.zzd = null;
        zziiiVar2.zze = null;
        zziiiVar2.zzc = 2;
        objZzu = zzu(3, str, iIntValue2, (List) objM4798errorOrNullimpl, zziiiVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zziiv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(String str, Continuation continuation) {
        zziil zziilVar;
        if (continuation instanceof zziil) {
            zziilVar = (zziil) continuation;
            int i = zziilVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziilVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziilVar = new zziil(this, continuation);
            }
        }
        Object objZzb = zziilVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziilVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            com.google.android.libraries.wear.companion.watchfaces.database.zzp zzpVar = this.zzc;
            zziilVar.zzc = 1;
            objZzb = zzpVar.zzb(str, zziilVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzb);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : (List) objZzb) {
            Integer numBoxInt = Boxing.boxInt(((com.google.android.libraries.wear.companion.watchfaces.database.zzo) obj).zzb());
            Object arrayList = linkedHashMap.get(numBoxInt);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numBoxInt, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(((com.google.android.libraries.wear.companion.watchfaces.database.zzo) it.next()).zzc());
            }
            linkedHashMap2.put(key, arrayList2);
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zziiv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, int i, Continuation continuation) {
        zziim zziimVar;
        if (continuation instanceof zziim) {
            zziimVar = (zziim) continuation;
            int i2 = zziimVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zziimVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zziimVar = new zziim(this, continuation);
            }
        }
        Object objZzc = zziimVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zziimVar.zzc;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZzc);
            com.google.android.libraries.wear.companion.watchfaces.database.zzp zzpVar = this.zzc;
            zziimVar.zzc = 1;
            objZzc = zzpVar.zzc(str, i, zziimVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
        }
        List list = (List) objZzc;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.google.android.libraries.wear.companion.watchfaces.database.zzo) it.next()).zzc());
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziiv
    public final Object zzf(List list, List list2, Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!list2.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
