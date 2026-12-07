package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean.HandPaintAnimationPathBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean.HandPaintBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean.HandPaintFrame;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean.HandPaintSilk;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes2.dex */
public class yn8 {
    public static String a = "finishBitmap.jpg";
    public static String b = "data.json";
    public static String c = "config.json";

    public static String a() {
        return UUID.randomUUID().toString().replaceAll("-", "") + ".jpg";
    }

    @Nullable
    public static Bitmap b(String str) {
        File file = new File(onp.l().g().n().z(str), a);
        if (file.exists()) {
            return BitmapFactory.decodeFile(file.getPath());
        }
        return null;
    }

    @Nullable
    public static Bitmap c() {
        File file = new File(onp.l().g().n().y(), a);
        if (file.exists()) {
            return BitmapFactory.decodeFile(file.getPath());
        }
        return null;
    }

    public static void d(HandPaintBean handPaintBean) throws Throwable {
        File file = new File(onp.l().g().n().y());
        File file2 = new File(file, a);
        if (file2.exists()) {
            file2.delete();
        }
        Bitmap bitmapFinished = handPaintBean.getBitmapFinished();
        int height = bitmapFinished.getHeight();
        int width = bitmapFinished.getWidth();
        hnp.a("HandPaintHelper", "origin width*height: " + width + "*" + height);
        in1.I(in1.U(bitmapFinished, 500, 500), file2.getPath());
        File file3 = new File(file, b);
        if (file3.exists()) {
            file3.delete();
        }
        if (onp.l().g().p()) {
            hnp.d("HandPaintHelper", "[saveTempHandPaint] --> Rtos device, just save finishBitmap.jpg");
            return;
        }
        try {
            HandPaintAnimationPathBean handPaintAnimationPathBean = (HandPaintAnimationPathBean) new Gson().fromJson(handPaintBean.getAnimationPath(), HandPaintAnimationPathBean.class);
            if (handPaintAnimationPathBean.CanvasWidth == 0) {
                handPaintAnimationPathBean.CanvasWidth = width;
            }
            if (handPaintAnimationPathBean.CanvasHeight == 0) {
                handPaintAnimationPathBean.CanvasHeight = height;
            }
            e(handPaintAnimationPathBean, 75);
            String json = new Gson().toJson(handPaintAnimationPathBean);
            if (TextUtils.isEmpty(json)) {
                return;
            }
            hnp.a("HandPaintHelper", "save json object: " + hp7.y(file3.getPath(), json));
        } catch (Exception e) {
            hnp.b("HandPaintHelper", e.getMessage());
            hnp.a("HandPaintHelper", "jsonSuccess: " + hp7.y(file3.getPath(), handPaintBean.getAnimationPath()));
        }
    }

    public static void e(HandPaintAnimationPathBean handPaintAnimationPathBean, int i) {
        List<HandPaintSilk> list = handPaintAnimationPathBean.Silks;
        int i2 = 0;
        if (list != null && !list.isEmpty()) {
            List<HandPaintSilk> list2 = handPaintAnimationPathBean.Silks;
            ArrayList arrayList = new ArrayList();
            int size = list2.size();
            int i3 = 0;
            boolean z = false;
            while (i2 < size) {
                HandPaintSilk handPaintSilk = list2.get(i2);
                int i4 = handPaintSilk.TotalFrames;
                int i5 = handPaintSilk.Accelerate;
                int iCeil = (int) Math.ceil((i4 * 1.0d) / i5);
                i3 += iCeil;
                if (!z) {
                    if (i3 > i) {
                        int i6 = (iCeil - (i3 - i)) * i5;
                        List<HandPaintFrame> list3 = handPaintSilk.Frames;
                        int size2 = list3.size();
                        int i7 = i6 + 1;
                        if (size2 > i7) {
                            list3.subList(i7, size2).clear();
                        }
                        handPaintSilk.TotalFrames = i6;
                        z = true;
                    }
                    arrayList.add(i2, handPaintSilk);
                }
                i2++;
            }
            handPaintAnimationPathBean.Silks = arrayList;
            i2 = i3;
        }
        if (handPaintAnimationPathBean.TotalFrameCount == 0) {
            handPaintAnimationPathBean.TotalFrameCount = i2;
        }
    }
}
