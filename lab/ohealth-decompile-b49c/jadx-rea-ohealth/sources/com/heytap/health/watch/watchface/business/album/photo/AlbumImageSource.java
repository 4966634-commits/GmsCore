package com.heytap.health.watch.watchface.business.album.photo;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.CursorLoader;
import androidx.loader.content.Loader;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.album.bean.ImageFolder;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.ac0;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.lp7;
import com.oplus.aiunit.vision.mli;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ot9;
import com.oplus.aiunit.vision.sv0;
import com.oplus.aiunit.vision.vki;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AlbumImageSource implements LoaderManager.LoaderCallbacks<Cursor> {
    public static final String[] d = {"_display_name", "_data", "_size", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "mime_type", "datetaken", "_id"};
    public final FragmentActivity a;
    public final b b;
    public final LoaderManager c;

    public class a implements eli<ArrayList<ImageFolder>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@NonNull ArrayList<ImageFolder> arrayList) {
            a3a.g().n(arrayList);
            AlbumImageSource.this.b.b(arrayList);
            AlbumImageSource.this.a.getSupportLoaderManager().destroyLoader(0);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(@NonNull Throwable th) {
            hnp.b("AlbumImageSource", "[onError] --> error=" + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(@NonNull io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public interface b {
        void b(List<ImageFolder> list);
    }

    public AlbumImageSource(FragmentActivity fragmentActivity, b bVar) {
        this.a = fragmentActivity;
        this.b = bVar;
        LoaderManager supportLoaderManager = fragmentActivity.getSupportLoaderManager();
        this.c = supportLoaderManager;
        supportLoaderManager.initLoader(0, null, this);
    }

    public static boolean d(Context context) {
        boolean z = false;
        if (context == null) {
            hnp.a("AlbumImageSource", "[hasImages] context = null");
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        String[] strArr = d;
        Cursor cursorQuery = contentResolver.query(uri, strArr, null, null, strArr[6] + " DESC");
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            z = true;
        }
        ot9.a(cursorQuery, "AlbumImageSource");
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Cursor cursor, vki vkiVar) throws Throwable {
        File parentFile;
        ArrayList arrayList = new ArrayList();
        if (cursor != null) {
            ArrayList<ImageItem> arrayList2 = new ArrayList<>();
            while (cursor.moveToNext()) {
                ImageItem imageItem = new ImageItem();
                String[] strArr = d;
                imageItem.mName = cursor.getString(cursor.getColumnIndexOrThrow(strArr[0]));
                imageItem.mPath = cursor.getString(cursor.getColumnIndexOrThrow(strArr[1]));
                imageItem.mSize = cursor.getLong(cursor.getColumnIndexOrThrow(strArr[2]));
                imageItem.mWidth = cursor.getInt(cursor.getColumnIndexOrThrow(strArr[3]));
                imageItem.mHeight = cursor.getInt(cursor.getColumnIndexOrThrow(strArr[4]));
                imageItem.mMimeType = cursor.getString(cursor.getColumnIndexOrThrow(strArr[5]));
                imageItem.mAddTime = cursor.getLong(cursor.getColumnIndexOrThrow(strArr[6]));
                long j = cursor.getLong(cursor.getColumnIndexOrThrow(strArr[7]));
                imageItem.mId = j;
                imageItem.mUriPath = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j).toString();
                f2b.o("AlbumImageSource", "imageItem: " + imageItem);
                if (TextUtils.isEmpty(imageItem.mName)) {
                    String str = imageItem.mPath;
                    if (str != null) {
                        imageItem.mName = lp7.m(str);
                    }
                    if (TextUtils.isEmpty(imageItem.mName)) {
                    }
                }
                if (!imageItem.mName.toLowerCase(Locale.getDefault()).endsWith(".png") && !imageItem.mName.toLowerCase(Locale.getDefault()).endsWith(".jpg")) {
                    f2b.v("AlbumImageSource", "[onLoadFinished] this image is not png or jpg and not load to album :" + imageItem.mName);
                } else if (imageItem.mSize > 104857600) {
                    f2b.v("AlbumImageSource", "[onLoadFinished] this image is too large and not load to album: " + imageItem.mName);
                } else if (imageItem.mPath != null && (parentFile = new File(imageItem.mPath).getParentFile()) != null) {
                    arrayList2.add(imageItem);
                    ImageFolder imageFolder = new ImageFolder();
                    imageFolder.mName = parentFile.getName();
                    imageFolder.mPath = parentFile.getAbsolutePath();
                    if (arrayList.contains(imageFolder)) {
                        ((ImageFolder) arrayList.get(arrayList.indexOf(imageFolder))).mImages.add(imageItem);
                    } else {
                        ArrayList<ImageItem> arrayList3 = new ArrayList<>();
                        arrayList3.add(imageItem);
                        imageFolder.mCover = imageItem;
                        imageFolder.mImages = arrayList3;
                        arrayList.add(imageFolder);
                    }
                }
            }
            if (cursor.getCount() > 0) {
                ImageFolder imageFolder2 = new ImageFolder();
                imageFolder2.mName = this.a.getString(R$string.watch_face_album_all_photos);
                imageFolder2.mPath = "/";
                if (arrayList2.size() > 0) {
                    imageFolder2.mCover = arrayList2.get(0);
                }
                imageFolder2.mImages = arrayList2;
                arrayList.add(0, imageFolder2);
            }
        }
        vkiVar.onSuccess(arrayList);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onLoadFinished(@NonNull Loader<Cursor> loader, final Cursor cursor) {
        ((mli) lki.f(new gli() { // from class: com.oplus.aiunit.vision.j30
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.e(cursor, vkiVar);
            }
        }).y(mqh.f()).t(oc0.b()).D(sv0.b(ac0.j(this.a, Lifecycle.Event.ON_DESTROY)))).a(new a());
    }

    @MainThread
    public void g() {
        this.c.restartLoader(0, null, this);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    @NonNull
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        FragmentActivity fragmentActivity = this.a;
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        String[] strArr = d;
        return new CursorLoader(fragmentActivity, uri, strArr, null, null, strArr[6] + " DESC");
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(@NonNull Loader<Cursor> loader) {
    }
}
