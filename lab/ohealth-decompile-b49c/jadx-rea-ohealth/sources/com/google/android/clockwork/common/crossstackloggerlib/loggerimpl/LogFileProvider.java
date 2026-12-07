package com.google.android.clockwork.common.crossstackloggerlib.loggerimpl;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzbgx;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.oplus.aiunit.vision.jse;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* loaded from: classes5.dex */
public final class LogFileProvider extends ContentProvider {
    public final /* synthetic */ Uri a(File file) {
        String strValueOf = String.valueOf(((Context) jse.s(getContext())).getPackageName());
        return new Uri.Builder().scheme(DBDataCollection.CONTENT).authority(strValueOf.concat(".csd")).path(b().toPath().relativize(file.toPath()).toString()).build();
    }

    public final File b() {
        return new File(((Context) jse.s(getContext())).getFilesDir(), "cross_stack_logs");
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, @Nullable String str, @Nullable String[] strArr) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Uri insert(Uri uri, @Nullable ContentValues contentValues) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        jse.m(Objects.equals(str, "r"), "Only read-only mode is allowed but got: %s", str);
        jse.m(Objects.equals(uri.getScheme(), DBDataCollection.CONTENT), "Invalid scheme: %s", uri.getScheme());
        File file = new File(b(), (String) jse.s(uri.getPath()));
        File fileB = b();
        boolean z = false;
        try {
            if (fileB.isDirectory()) {
                if (file.getCanonicalPath().startsWith(fileB.getCanonicalPath())) {
                    z = true;
                }
            }
        } catch (IOException e) {
            String string = fileB.toString();
            String string2 = file.toString();
            StringBuilder sb = new StringBuilder(string.length() + 48 + string2.length());
            sb.append("Failed to get canonical path for dir: ");
            sb.append(string);
            sb.append(" or file: ");
            sb.append(string2);
            zzbgx.zzg("LogFileProvider", e, sb.toString());
        }
        jse.m(z, "Invalid path: %s", uri.getPath());
        return ParcelFileDescriptor.open(file, 268435456);
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Cursor query(Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) throws IOException {
        jse.m(Objects.equals(uri.getPath(), "/list"), "Invalid path: %s", uri.getPath());
        final MatrixCursor matrixCursor = new MatrixCursor(new String[]{"file_content_uri"});
        File fileB = b();
        if (fileB.isDirectory()) {
            try {
                Stream<Path> streamWalk = Files.walk(fileB.toPath(), new FileVisitOption[0]);
                try {
                    streamWalk.map(new Function() { // from class: com.oplus.aiunit.vision.gmr
                        @Override // java.util.function.Function
                        public final /* synthetic */ Object apply(Object obj) {
                            return ((Path) obj).toFile();
                        }
                    }).filter(new Predicate() { // from class: com.oplus.aiunit.vision.k5r
                        @Override // java.util.function.Predicate
                        public final /* synthetic */ boolean test(Object obj) {
                            return ((File) obj).isFile();
                        }
                    }).map(new Function() { // from class: com.oplus.aiunit.vision.vgr
                        @Override // java.util.function.Function
                        public final /* synthetic */ Object apply(Object obj) {
                            return this.a.a((File) obj);
                        }
                    }).forEach(new Consumer() { // from class: com.oplus.aiunit.vision.sar
                        @Override // java.util.function.Consumer
                        public final /* synthetic */ void accept(Object obj) {
                            matrixCursor.addRow(new Object[]{((Uri) obj).toString()});
                        }
                    });
                    streamWalk.close();
                    return matrixCursor;
                } finally {
                }
            } catch (IOException e) {
                zzbgx.zzg("LogFileProvider", e, "Failed to walk directory: ".concat(fileB.toString()));
            }
        }
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        throw new UnsupportedOperationException();
    }
}
