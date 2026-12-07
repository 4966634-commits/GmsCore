package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsColorPatternBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsEngineBackgroundBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsStyleBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsTimeCategory;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsWatchFaceBean;
import com.heytap.health.watch0.watchface.business.outfits.transfor.bean.ColorStatisticsBean;
import com.heytap.health.watch0.watchface.business.outfits.vector.VectorDrawableCompatLocal;
import com.heytap.sporthealth.blib.Consistents;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class fvd extends fu9 {
    public fvd(Context context, bzg bzgVar) {
        super(context, bzgVar);
    }

    @Override // com.oplus.aiunit.vision.fu9
    public ocd<List<OutfitsStyleBean>> e(Bitmap bitmap) {
        return ocd.X0(d(bitmap), k(bitmap), i(), new h98() { // from class: com.oplus.aiunit.vision.bvd
            @Override // com.oplus.aiunit.vision.h98
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.a.o((List) obj, (Integer) obj2, (OutfitsWatchFaceBean) obj3);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<OutfitsStyleBean> n(List<ColorStatisticsBean> list, int i, OutfitsWatchFaceBean outfitsWatchFaceBean) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        List<OutfitsTimeCategory> list2;
        Bitmap bitmapJ;
        int i2 = i;
        int i3 = 1;
        ArrayList arrayList = new ArrayList();
        if (outfitsWatchFaceBean == null || outfitsWatchFaceBean.getBackgroundBeans() == null || outfitsWatchFaceBean.getOutfitsTimeCategories() == null) {
            hnp.b("OutfitsWatchFaceGenerateModelImpl", "[generateOutfitsStyle] --> resources config error");
            return arrayList;
        }
        List<OutfitsEngineBackgroundBean> backgroundBeans = outfitsWatchFaceBean.getBackgroundBeans();
        List<ColorStatisticsBean> listSubList = list;
        if (i2 == 6) {
            listSubList = listSubList.subList(0, 1);
        }
        OutfitsColorPatternBean outfitsColorPatternBeanF = f(listSubList);
        ArrayList<OutfitsEngineBackgroundBean> arrayList2 = new ArrayList();
        for (OutfitsEngineBackgroundBean outfitsEngineBackgroundBean : backgroundBeans) {
            if (outfitsEngineBackgroundBean.getBackgroundCategory() == i2) {
                arrayList2.add(outfitsEngineBackgroundBean);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (OutfitsEngineBackgroundBean outfitsEngineBackgroundBean2 : arrayList2) {
            String engineBackgroundName = outfitsEngineBackgroundBean2.getEngineBackgroundName();
            int iLastIndexOf = engineBackgroundName.lastIndexOf("_");
            int i4 = i3;
            String strSubstring = engineBackgroundName.substring(iLastIndexOf - 1, iLastIndexOf);
            strSubstring.getClass();
            int i5 = -1;
            switch (strSubstring.hashCode()) {
                case 97:
                    if (strSubstring.equals(CmcdData.OBJECT_TYPE_AUDIO_ONLY)) {
                        i5 = 0;
                        break;
                    }
                    break;
                case 98:
                    if (strSubstring.equals("b")) {
                        i5 = i4;
                        break;
                    }
                    break;
                case 99:
                    if (strSubstring.equals("c")) {
                        i5 = 2;
                        break;
                    }
                    break;
                case 100:
                    if (strSubstring.equals("d")) {
                        i5 = 3;
                        break;
                    }
                    break;
            }
            switch (i5) {
                case 0:
                    arrayList3.add(outfitsEngineBackgroundBean2);
                    break;
                case 1:
                    arrayList4.add(outfitsEngineBackgroundBean2);
                    break;
                case 2:
                    arrayList5.add(outfitsEngineBackgroundBean2);
                    break;
                case 3:
                    arrayList6.add(outfitsEngineBackgroundBean2);
                    break;
            }
            i3 = i4;
        }
        int i6 = i3;
        ArrayList arrayList7 = new ArrayList();
        if (i2 == 6) {
            arrayList7.addAll(j(2, arrayList3));
            arrayList7.addAll(j(2, arrayList5));
            arrayList7.addAll(j(2, arrayList4));
            arrayList7.addAll(j(2, arrayList6));
        } else {
            arrayList7.addAll(j(2, arrayList3));
            arrayList7.addAll(j(2, arrayList4));
            arrayList7.addAll(j(2, arrayList5));
            arrayList7.addAll(j(2, arrayList6));
        }
        ArrayList arrayList8 = new ArrayList();
        for (int i7 = 0; i7 < arrayList7.size(); i7 += 2) {
            arrayList8.add((OutfitsEngineBackgroundBean) arrayList7.get(i7));
        }
        for (int i8 = i6; i8 < arrayList7.size(); i8 += 2) {
            arrayList8.add((OutfitsEngineBackgroundBean) arrayList7.get(i8));
        }
        List<OutfitsTimeCategory> outfitsTimeCategories = outfitsWatchFaceBean.getOutfitsTimeCategories();
        ArrayList arrayList9 = new ArrayList();
        int i9 = 0;
        while (i9 < arrayList8.size()) {
            OutfitsEngineBackgroundBean outfitsEngineBackgroundBean3 = (OutfitsEngineBackgroundBean) arrayList8.get(i9);
            VectorDrawableCompatLocal vectorDrawableCompatLocalL = this.b.l(outfitsWatchFaceBean.getPackageName(), outfitsEngineBackgroundBean3.getEngineBackgroundId());
            if (vectorDrawableCompatLocalL == null) {
                hnp.b("OutfitsWatchFaceGenerateModelImpl", "[generateOutfitsStyle] --> backgroundDrawable = null");
                list2 = outfitsTimeCategories;
            } else {
                hnp.d("OutfitsWatchFaceGenerateModelImpl", "[generateOutfitsStyle] --> backgroundDrawable Height " + vectorDrawableCompatLocalL.getIntrinsicHeight() + " Width " + vectorDrawableCompatLocalL.getIntrinsicWidth());
                l(i2, outfitsEngineBackgroundBean3, vectorDrawableCompatLocalL, outfitsColorPatternBeanF);
                String[] strArrSplit = outfitsEngineBackgroundBean3.getSupportTimeCategory().split(Consistents.CONTACT_DOS);
                ArrayList arrayList10 = new ArrayList();
                for (OutfitsTimeCategory outfitsTimeCategory : outfitsTimeCategories) {
                    int length = strArrSplit.length;
                    List<OutfitsTimeCategory> list3 = outfitsTimeCategories;
                    int i10 = 0;
                    while (i10 < length) {
                        int i11 = length;
                        int i12 = i10;
                        if (outfitsTimeCategory.getTimeCategory().equals(strArrSplit[i10])) {
                            arrayList10.add(outfitsTimeCategory);
                        }
                        i10 = i12 + 1;
                        length = i11;
                    }
                    outfitsTimeCategories = list3;
                }
                list2 = outfitsTimeCategories;
                OutfitsTimeCategory outfitsTimeCategory2 = (OutfitsTimeCategory) arrayList10.get(alf.a(arrayList10.size()));
                int timePreViewId = outfitsTimeCategory2.getTimePreViewId();
                Bitmap bitmapH = jn1.h(vectorDrawableCompatLocalL);
                if (timePreViewId > 0) {
                    Bitmap bitmapF = this.b.f(outfitsWatchFaceBean.getPackageName(), timePreViewId);
                    hnp.d("OutfitsWatchFaceGenerateModelImpl", "[generateOutfitsStyle] --> timePreViewBitmap Height " + bitmapF.getHeight() + " Width " + bitmapF.getWidth());
                    bitmapJ = jn1.j(bitmapH, bitmapF);
                } else {
                    bitmapJ = bitmapH;
                }
                OutfitsStyleBean outfitsStyleBean = new OutfitsStyleBean();
                outfitsStyleBean.setPackageName(outfitsWatchFaceBean.getPackageName());
                outfitsStyleBean.setServiceName(outfitsWatchFaceBean.getServiceName());
                outfitsStyleBean.setBackgroundBean(outfitsEngineBackgroundBean3);
                outfitsStyleBean.setOutfitsTimeCategory(outfitsTimeCategory2);
                outfitsStyleBean.setOutfitsColorPatternBean(outfitsColorPatternBeanF);
                outfitsStyleBean.setStyleIndex(outfitsWatchFaceBean.getStyleCount());
                outfitsStyleBean.setBitmap(bitmapJ);
                outfitsStyleBean.setBackGroundBitmap(bitmapH);
                arrayList.add(outfitsStyleBean);
            }
            i9++;
            outfitsTimeCategories = list2;
            i2 = i;
        }
        arrayList9.clear();
        return arrayList;
    }

    public final /* synthetic */ List o(List list, Integer num, OutfitsWatchFaceBean outfitsWatchFaceBean) throws Throwable {
        return n(list, num.intValue(), outfitsWatchFaceBean);
    }
}
