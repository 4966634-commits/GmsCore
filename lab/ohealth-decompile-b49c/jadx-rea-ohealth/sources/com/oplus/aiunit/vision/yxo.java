package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class yxo {
    public String a;
    public Map<String, List<b>> b;
    public Map<String, Bitmap> c;

    public static class a {
        public static final yxo a = new yxo();
    }

    public interface b {
        void a(String str, Bitmap bitmap);
    }

    public static yxo e() {
        return a.a;
    }

    public final synchronized void a(String str, b bVar) {
        try {
            hnp.a("WatchFacePreviewManager", "[addAsyncLoad] async load " + str + " onResult " + bVar);
            if (bVar == null) {
                return;
            }
            List<b> arrayList = this.b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.b.put(str, arrayList);
            }
            arrayList.add(bVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b(String str) {
        try {
            List<b> list = this.b.get(str);
            if (list != null && list.size() != 0) {
                String str2 = this.a + "/" + str;
                if (new File(str2).exists()) {
                    Bitmap bitmapC = c(str2, BitmapFactory.decodeFile(str2));
                    this.c.put(str, bitmapC);
                    for (b bVar : list) {
                        if (bVar != null) {
                            bVar.a(str2, bitmapC);
                        }
                        hnp.a("WatchFacePreviewManager", "[addUpdate] fileName " + str + " from onResult:" + bVar);
                    }
                    this.b.remove(str);
                }
                return;
            }
            hnp.a("WatchFacePreviewManager", "[addUpdate] onResults == null or onResults.size() == 0, from fileName = " + str);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public final Bitmap c(String str, Bitmap bitmap) throws Throwable {
        if (bitmap == null || bitmap.getWidth() == 402 || bitmap.getHeight() == 476) {
            return bitmap;
        }
        hnp.a("WatchFacePreviewManager", "[checkToAdjustBitmap] need adjust bitmap size. origin bitmap width " + bitmap.getWidth() + " height " + bitmap.getHeight());
        Bitmap bitmapB = in1.b(bitmap, 402, 476);
        in1.K(bitmapB, str);
        return bitmapB;
    }

    public void d(List<String> list) {
        File[] fileArrListFiles;
        boolean zDelete;
        if (list == null || list.size() == 0) {
            return;
        }
        File file = new File(this.a);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.exists() && !file2.isDirectory()) {
                    String name = file2.getName();
                    if (list.contains(name.substring(0, name.lastIndexOf("."))) && !(zDelete = file2.delete())) {
                        hnp.g("WatchFacePreviewManager", "[delPreviewImage] delete file " + name + "  status " + zDelete);
                    }
                }
            }
        }
    }

    public List<String> f() {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        File file = new File(this.a);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.exists() && !file2.isDirectory()) {
                    String name = file2.getName();
                    if (!name.contains("temp")) {
                        String strSubstring = name.substring(0, name.lastIndexOf("."));
                        if (!TextUtils.isEmpty(strSubstring)) {
                            arrayList.add(strSubstring);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void g(ComponentName componentName, b bVar) {
        try {
            hnp.a("WatchFacePreviewManager", "[loadPreview] componentName " + componentName + " onResult " + bVar);
            if (componentName != null) {
                String packageName = componentName.getPackageName();
                String className = componentName.getClassName();
                if (!TextUtils.isEmpty(packageName) && !TextUtils.isEmpty(className)) {
                    int iT = hto.k().t();
                    String str = p6b.b(packageName + className + iT) + ".png";
                    String str2 = this.a + "/" + str;
                    hnp.a("WatchFacePreviewManager", "packageName " + packageName + " className " + className + " versionCode " + iT + " previewResName " + str);
                    Bitmap bitmap = this.c.get(str);
                    if (bitmap == null) {
                        File file = new File(str2);
                        hnp.a("WatchFacePreviewManager", "[loadPreview] check file exists " + str2);
                        if (file.exists()) {
                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str2);
                            this.c.put(str, bitmapDecodeFile);
                            hnp.a("WatchFacePreviewManager", "[loadPreview] file exists " + str2 + " bitmap " + bitmapDecodeFile);
                            if (bVar != null) {
                                bVar.a(str2, bitmapDecodeFile);
                            }
                        } else {
                            hnp.a("WatchFacePreviewManager", "[loadPreview] addAsyncLoad " + str);
                            a(str, bVar);
                        }
                    } else if (bVar != null) {
                        hnp.a("WatchFacePreviewManager", "[loadPreview] load from cache");
                        bVar.a(str2, bitmap);
                    }
                }
                if (bVar != null) {
                    hnp.a("WatchFacePreviewManager", "[loadPreview] packageName = null or className =null return ");
                    bVar.a(null, null);
                }
                return;
            }
            if (bVar != null) {
                hnp.a("WatchFacePreviewManager", "[loadPreview] componentName = null ");
                bVar.a(null, null);
            }
        } finally {
        }
    }

    public yxo() {
        this.a = hto.k().n();
        this.b = new HashMap();
        this.c = new HashMap();
    }
}
