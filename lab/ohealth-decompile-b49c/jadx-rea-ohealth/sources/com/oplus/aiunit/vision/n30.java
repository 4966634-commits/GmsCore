package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch0.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes2.dex */
public class n30 {
    public static final String[] a = {"_id", DBHealthReviewPlan.TITLE, "mime_type", "latitude", "longitude", "datetaken", "date_added", "date_modified", "_data", "orientation", "bucket_id", "_size", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "duration", "media_type", "resolution"};

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th) {
            hnp.g("AlbumLoader", "[closeSilently] close fail" + th);
        }
    }

    public static String b(Context context, String str) {
        Cursor cursorQuery;
        String string = null;
        try {
            cursorQuery = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), a, "_id IN (" + str + ")", null, "datetaken DESC, _id DESC");
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        hnp.b("AlbumLoader", "[getFilePathFromMediaId], Throwable is " + th);
                        return null;
                    } finally {
                        a(cursorQuery);
                    }
                }
            }
            return string;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }

    public static List<ImageItem> c(Context context, List<ImageItem> list, String str, int i) {
        List<ImageItem> listG = g(context, str);
        if (listG == null || listG.size() == 0) {
            return null;
        }
        return e(listG, list, i);
    }

    public static <T> List<T> d(List<T> list, int i) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int size = list.size();
        while (arrayList.size() != i) {
            int iA = alf.a(size);
            if (hashSet.add(Integer.valueOf(iA))) {
                arrayList.add(list.get(iA));
            }
        }
        return arrayList;
    }

    public static <T> List<T> e(List<T> list, List<T> list2, int i) {
        if (list == null || list.size() == 0) {
            return null;
        }
        int size = list.size();
        if (i > size) {
            i = size;
        }
        if (list2 == null || list2.size() == 0) {
            return d(list, i);
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.removeAll(list2);
        int size2 = arrayList.size();
        if (size2 >= i) {
            return d(arrayList, i);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        arrayList2.addAll(d(list2, i - size2));
        return arrayList2;
    }

    public static List<AlbumItem> f(Context context) {
        Cursor cursorB;
        ArrayList arrayList = null;
        try {
            cursorB = pb8.b(context, null);
        } catch (Exception e) {
            hnp.a("AlbumLoader", "getRecommendMemoriesAlbums Exception " + e.getMessage());
            cursorB = null;
        }
        if (cursorB != null) {
            arrayList = new ArrayList();
            String[] strArr = pb8.b;
            int columnIndex = cursorB.getColumnIndex(strArr[1]);
            int columnIndex2 = cursorB.getColumnIndex(strArr[2]);
            int columnIndex3 = cursorB.getColumnIndex(strArr[3]);
            int columnIndex4 = cursorB.getColumnIndex(strArr[4]);
            int columnIndex5 = cursorB.getColumnIndex(strArr[5]);
            int columnIndex6 = cursorB.getColumnIndex(strArr[6]);
            while (cursorB.moveToNext()) {
                arrayList.add(new AlbumItem(cursorB.getString(columnIndex6), b(context, cursorB.getString(columnIndex3)), cursorB.getInt(columnIndex4), cursorB.getString(columnIndex), cursorB.getString(columnIndex2), cursorB.getString(columnIndex5)));
            }
            cursorB.moveToLast();
            a(cursorB);
        }
        return arrayList;
    }

    public static List<ImageItem> g(Context context, String str) {
        Cursor cursorC;
        ArrayList arrayList = new ArrayList();
        try {
            cursorC = pb8.c(context, str);
        } catch (Exception e) {
            hnp.a("AlbumLoader", "getSearchAlbumsInfo Exception " + e.getMessage());
            cursorC = null;
        }
        if (cursorC != null && cursorC.getCount() > 0) {
            String[] strArr = pb8.c;
            int columnIndex = cursorC.getColumnIndex(strArr[0]);
            int columnIndex2 = cursorC.getColumnIndex(strArr[1]);
            int columnIndex3 = cursorC.getColumnIndex(strArr[2]);
            int columnIndex4 = cursorC.getColumnIndex(strArr[3]);
            int columnIndex5 = cursorC.getColumnIndex(strArr[4]);
            int columnIndex6 = cursorC.getColumnIndex(strArr[5]);
            while (cursorC.moveToNext()) {
                cursorC.getString(columnIndex);
                String string = cursorC.getString(columnIndex2);
                cursorC.getString(columnIndex3);
                long j = cursorC.getLong(columnIndex4);
                String string2 = cursorC.getString(columnIndex5);
                long j2 = cursorC.getLong(columnIndex6);
                ImageItem imageItem = new ImageItem();
                imageItem.mPath = string;
                imageItem.mSize = j;
                imageItem.mMimeType = string2;
                imageItem.mAddTime = j2;
                arrayList.add(imageItem);
            }
        }
        a(cursorC);
        return arrayList;
    }
}
