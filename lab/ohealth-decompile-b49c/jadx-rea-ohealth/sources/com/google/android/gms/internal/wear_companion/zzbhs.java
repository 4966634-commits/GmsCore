package com.google.android.gms.internal.wear_companion;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import androidx.core.content.ContextCompat;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class zzbhs {
    public static final /* synthetic */ int zza = 0;
    private static final String[] zzb = {"com.android.", "com.google.", "com.chrome.", "com.nest.", "com.waymo.", "com.waze", "com.waze."};
    private static final String[] zzc;
    private static final String[] zzd;

    static {
        String str = Build.HARDWARE;
        zzc = new String[]{"media", (str.equals("goldfish") || str.equals("ranchu")) ? "androidx.test.services.storage.runfiles" : ""};
        zzd = new String[]{"", "", "com.google.android.apps.docs.storage.legacy"};
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x01d3, code lost:
    
        if (r5 == r12.zza()) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (r12.zza() == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
    
        if (r12.zza() != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0160, code lost:
    
        if (r11.startsWith(zzc(r2)) != false) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InputStream zza(final Context context, Uri uri, zzbhr zzbhrVar) throws IOException, ErrnoException {
        File dataDir;
        ContentResolver contentResolver = context.getContentResolver();
        if (Build.VERSION.SDK_INT < 30) {
            uri = Uri.parse(uri.toString());
        }
        String scheme = uri.getScheme();
        if ("android.resource".equals(scheme)) {
            return contentResolver.openInputStream(uri);
        }
        int i = 0;
        if (DBDataCollection.CONTENT.equals(scheme)) {
            String authority = uri.getAuthority();
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
            if (providerInfoResolveContentProvider == null) {
                int iLastIndexOf = authority.lastIndexOf(64);
                if (iLastIndexOf >= 0) {
                    authority = authority.substring(iLastIndexOf + 1);
                    providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
                }
                if (providerInfoResolveContentProvider == null) {
                }
            }
            int[] iArr = zzbhm.zza;
            int iZzb = zzbhrVar.zzb(context, new zzbht(uri, providerInfoResolveContentProvider, authority));
            int i2 = iZzb - 1;
            if (iZzb == 0) {
                throw null;
            }
            int i3 = iArr[i2];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (!context.getPackageName().equals(providerInfoResolveContentProvider.packageName)) {
                        if (!zzbhrVar.zza()) {
                            if (context.checkUriPermission(uri, Process.myPid(), Process.myUid(), 1) != 0 && providerInfoResolveContentProvider.exported) {
                                String[] strArr = zzc;
                                int length = strArr.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= 2) {
                                        String[] strArr2 = zzd;
                                        int length2 = strArr2.length;
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= 3) {
                                                String[] strArr3 = zzb;
                                                while (i < 7) {
                                                    String str = strArr3[i];
                                                    if (str.charAt(str.length() - 1) == '.') {
                                                        if (!providerInfoResolveContentProvider.packageName.startsWith(str)) {
                                                            i++;
                                                        }
                                                    } else if (!providerInfoResolveContentProvider.packageName.equals(str)) {
                                                        i++;
                                                    }
                                                }
                                            } else {
                                                if (strArr2[i5].equals(authority)) {
                                                    break;
                                                }
                                                i5++;
                                            }
                                        }
                                    } else {
                                        if (strArr[i4].equals(authority)) {
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                            }
                        }
                    }
                }
                throw new FileNotFoundException("Can't open content uri.");
            }
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                return inputStreamOpenInputStream;
            }
            throw new FileNotFoundException("Content resolver returned null value.");
        }
        if (!"file".equals(scheme)) {
            throw new FileNotFoundException("Unsupported scheme");
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(Uri.fromFile(new File(uri.getPath()).getCanonicalFile()), "r");
            try {
                String canonicalPath = new File(uri.getPath()).getCanonicalPath();
                zzb(parcelFileDescriptorOpenFileDescriptor, canonicalPath);
                if (!canonicalPath.startsWith("/proc/") && !canonicalPath.startsWith("/data/misc/")) {
                    int[] iArr2 = zzbhm.zza;
                    int iZzc = zzbhrVar.zzc(context, canonicalPath);
                    int i6 = iZzc - 1;
                    if (iZzc == 0) {
                        throw null;
                    }
                    int i7 = iArr2[i6];
                    if (i7 != 1) {
                        if (i7 != 2) {
                            File dataDir2 = ContextCompat.getDataDir(context);
                            if (dataDir2 == null) {
                                if (!canonicalPath.startsWith(zzc(Environment.getDataDirectory()))) {
                                    Context contextCreateDeviceProtectedStorageContext = ContextCompat.createDeviceProtectedStorageContext(context);
                                    if (contextCreateDeviceProtectedStorageContext == null || (dataDir = ContextCompat.getDataDir(contextCreateDeviceProtectedStorageContext)) == null || !canonicalPath.startsWith(zzc(dataDir))) {
                                        File[] fileArrZzd = zzd(new Callable() { // from class: com.google.android.gms.internal.wear_companion.zzbho
                                            @Override // java.util.concurrent.Callable
                                            public final /* synthetic */ Object call() {
                                                int i8 = zzbhs.zza;
                                                return ContextCompat.getExternalFilesDirs(context, null);
                                            }
                                        });
                                        int length3 = fileArrZzd.length;
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < length3) {
                                                File file = fileArrZzd[i8];
                                                if (file != null && canonicalPath.startsWith(zzc(file))) {
                                                    break;
                                                }
                                                i8++;
                                            } else {
                                                for (File file2 : zzd(new Callable() { // from class: com.google.android.gms.internal.wear_companion.zzbhn
                                                    @Override // java.util.concurrent.Callable
                                                    public final /* synthetic */ Object call() {
                                                        int i9 = zzbhs.zza;
                                                        return ContextCompat.getExternalCacheDirs(context);
                                                    }
                                                })) {
                                                    if (file2 == null || !canonicalPath.startsWith(zzc(file2))) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i = 1;
                            }
                        }
                    }
                    return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorOpenFileDescriptor);
                }
                throw new FileNotFoundException("Can't open file: ".concat(canonicalPath));
            } catch (FileNotFoundException e) {
                zze(parcelFileDescriptorOpenFileDescriptor, e);
                throw e;
            } catch (IOException e2) {
                FileNotFoundException fileNotFoundException = new FileNotFoundException("Validation failed.");
                fileNotFoundException.initCause(e2);
                zze(parcelFileDescriptorOpenFileDescriptor, fileNotFoundException);
                throw fileNotFoundException;
            }
        } catch (IOException e3) {
            FileNotFoundException fileNotFoundException2 = new FileNotFoundException("Canonicalization failed.");
            fileNotFoundException2.initCause(e3);
            throw fileNotFoundException2;
        }
    }

    private static void zzb(ParcelFileDescriptor parcelFileDescriptor, String str) throws IOException, ErrnoException {
        try {
            StructStat structStatFstat = Os.fstat(parcelFileDescriptor.getFileDescriptor());
            try {
                StructStat structStatLstat = Os.lstat(str);
                if (OsConstants.S_ISLNK(structStatLstat.st_mode)) {
                    throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(str)));
                }
                if (structStatFstat.st_dev != structStatLstat.st_dev || structStatFstat.st_ino != structStatLstat.st_ino) {
                    throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(str)));
                }
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        } catch (ErrnoException e2) {
            throw new IOException(e2);
        }
    }

    private static String zzc(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        return !canonicalPath.endsWith("/") ? canonicalPath.concat("/") : canonicalPath;
    }

    private static File[] zzd(Callable callable) {
        try {
            return (File[]) callable.call();
        } catch (NullPointerException e) {
            throw e;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    private static void zze(ParcelFileDescriptor parcelFileDescriptor, FileNotFoundException fileNotFoundException) throws IOException {
        try {
            parcelFileDescriptor.close();
        } catch (IOException e) {
            fileNotFoundException.addSuppressed(e);
        }
    }
}
