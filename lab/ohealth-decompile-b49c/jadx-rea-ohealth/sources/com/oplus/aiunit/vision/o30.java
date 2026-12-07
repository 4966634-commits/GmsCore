package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* loaded from: classes2.dex */
public class o30 {
    public static final String[] a = {"_id", DBHealthReviewPlan.TITLE, "mime_type", "latitude", "longitude", "datetaken", "date_added", "date_modified", "_data", "orientation", "bucket_id", "_size", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "duration", "media_type", "resolution"};
    public static final String[] b = {"_id", DBHealthReviewPlan.TITLE, "mime_type", "datetaken", "date_added", "date_modified", "_data", "orientation", "bucket_id", "_size", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "duration", "media_type"};

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th) {
            f2b.v("AlbumLoader", "[closeSilently] close fail" + th);
        }
    }

    public static String b(Context context, int i) {
        Object obj;
        Cursor cursorQuery;
        StringBuilder sb = new StringBuilder();
        String string = null;
        try {
            sb.append("_id IN (");
            sb.append(i);
            sb.append(")");
            cursorQuery = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), b, sb.toString(), null, "datetaken DESC, _id DESC");
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                    }
                } catch (Throwable th) {
                    obj = th;
                    try {
                        f2b.g("AlbumLoader", "[getFilePathFromMediaId], Throwable is " + obj);
                        return null;
                    } finally {
                        a(cursorQuery);
                    }
                }
            }
            return string;
        } catch (Throwable th2) {
            obj = th2;
            cursorQuery = null;
        }
    }

    public static List<ImageItem> c(Context context, List<ImageItem> list, String str, int i) {
        List<ImageItem> listJ = j(context, str);
        if (listJ == null || listJ.size() == 0) {
            return null;
        }
        return e(listJ, list, i);
    }

    public static <T> List<T> d(List<T> list, int i) {
        Random random = new Random();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int size = list.size();
        while (arrayList.size() != i) {
            int iNextInt = random.nextInt(size);
            if (hashSet.add(Integer.valueOf(iNextInt))) {
                arrayList.add(list.get(iNextInt));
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

    public static boolean f(Context context) {
        return h(context) != null;
    }

    public static void g(Context context, List<AlbumItem> list) {
        if (list == null) {
            return;
        }
        Iterator<AlbumItem> it = list.iterator();
        while (it.hasNext()) {
            if (j(context, it.next().getKey()).isEmpty()) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<AlbumItem> h(Context context) throws NumberFormatException {
        Cursor cursorB;
        ArrayList arrayList = null;
        try {
            cursorB = qb8.b(context, null);
            if (cursorB != null) {
                try {
                    f2b.c("AlbumLoader", "getCount " + cursorB.getCount());
                } catch (Exception e) {
                    e = e;
                    f2b.c("AlbumLoader", "getRecommendMemoriesAlbums Exception " + e.getMessage());
                    if (cursorB != null) {
                    }
                    return arrayList;
                }
            }
        } catch (Exception e2) {
            e = e2;
            cursorB = null;
        }
        if (cursorB != null) {
            arrayList = new ArrayList();
            String[] strArr = qb8.b;
            int columnIndex = cursorB.getColumnIndex(strArr[1]);
            int columnIndex2 = cursorB.getColumnIndex(strArr[2]);
            int columnIndex3 = cursorB.getColumnIndex(strArr[3]);
            int columnIndex4 = cursorB.getColumnIndex(strArr[4]);
            int columnIndex5 = cursorB.getColumnIndex(strArr[5]);
            int columnIndex6 = cursorB.getColumnIndex(strArr[6]);
            while (cursorB.moveToNext()) {
                String string = cursorB.getString(columnIndex6);
                String string2 = cursorB.getString(columnIndex);
                String string3 = cursorB.getString(columnIndex2);
                int i = Integer.parseInt(cursorB.getString(columnIndex3));
                arrayList.add(new AlbumItem(string, b(context, i), ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, i).toString(), cursorB.getInt(columnIndex4), string2, string3, cursorB.getString(columnIndex5)));
            }
            cursorB.moveToLast();
            a(cursorB);
        }
        return arrayList;
    }

    public static List<AlbumItem> i(Context context) throws NumberFormatException {
        List<AlbumItem> listH = h(context);
        g(context, listH);
        return listH;
    }

    public static List<ImageItem> j(Context context, String str) {
        Cursor cursorC;
        ArrayList arrayList = new ArrayList();
        try {
            cursorC = qb8.c(context, str);
        } catch (Exception e) {
            f2b.c("AlbumLoader", "getSearchAlbumsInfo Exception " + e.getMessage());
            cursorC = null;
        }
        if (cursorC != null && cursorC.getCount() > 0) {
            String[] strArr = qb8.c;
            int columnIndex = cursorC.getColumnIndex(strArr[0]);
            int columnIndex2 = cursorC.getColumnIndex(strArr[1]);
            int columnIndex3 = cursorC.getColumnIndex(strArr[2]);
            int columnIndex4 = cursorC.getColumnIndex(strArr[3]);
            int columnIndex5 = cursorC.getColumnIndex(strArr[4]);
            int columnIndex6 = cursorC.getColumnIndex(strArr[5]);
            while (cursorC.moveToNext()) {
                String string = cursorC.getString(columnIndex);
                String string2 = cursorC.getString(columnIndex2);
                cursorC.getString(columnIndex3);
                long j = cursorC.getLong(columnIndex4);
                String string3 = cursorC.getString(columnIndex5);
                long j2 = cursorC.getLong(columnIndex6);
                Cursor cursor = cursorC;
                ImageItem imageItem = new ImageItem();
                imageItem.mPath = string2;
                imageItem.mUriPath = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Integer.parseInt(string)).toString();
                imageItem.mSize = j;
                imageItem.mMimeType = string3;
                imageItem.mAddTime = j2;
                f2b.o("AlbumLoader", "id: " + string);
                f2b.o("AlbumLoader", "imageItem: " + imageItem.toString());
                arrayList.add(imageItem);
                cursorC = cursor;
                columnIndex6 = columnIndex6;
                columnIndex = columnIndex;
            }
        }
        a(cursorC);
        return arrayList;
    }
}
