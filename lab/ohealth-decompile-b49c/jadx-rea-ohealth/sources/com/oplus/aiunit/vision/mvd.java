package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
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
public class mvd extends fu9 {
    public mvd(Context context, bzg bzgVar) {
        super(context, bzgVar);
    }

    private List<OutfitsStyleBean> n(List<ColorStatisticsBean> list, int i, OutfitsWatchFaceBean outfitsWatchFaceBean) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList;
        List<OutfitsTimeCategory> list2;
        Bitmap bitmapJ;
        ArrayList arrayList2 = new ArrayList();
        if (outfitsWatchFaceBean == null || outfitsWatchFaceBean.getBackgroundBeans() == null || outfitsWatchFaceBean.getOutfitsTimeCategories() == null) {
            hnp.b("OutfitsWatchFaceGenerateModelImpl", "[generateOutfitsStyle] --> resources config error");
            return arrayList2;
        }
        List<OutfitsEngineBackgroundBean> backgroundBeans = outfitsWatchFaceBean.getBackgroundBeans();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        OutfitsColorPatternBean outfitsColorPatternBeanF = f(list);
        for (OutfitsEngineBackgroundBean outfitsEngineBackgroundBean : backgroundBeans) {
            if (outfitsEngineBackgroundBean.getBackgroundCategory() == 6) {
                arrayList3.add(outfitsEngineBackgroundBean);
            } else if (outfitsEngineBackgroundBean.getBackgroundCategory() == 2) {
                arrayList4.add(outfitsEngineBackgroundBean);
            } else {
                arrayList5.add(outfitsEngineBackgroundBean);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll(j(1, arrayList3));
        arrayList6.addAll(j(4, arrayList4));
        arrayList6.addAll(j(3, arrayList5));
        List<OutfitsTimeCategory> outfitsTimeCategories = outfitsWatchFaceBean.getOutfitsTimeCategories();
        int i2 = 0;
        while (i2 < arrayList6.size()) {
            OutfitsEngineBackgroundBean outfitsEngineBackgroundBean2 = (OutfitsEngineBackgroundBean) arrayList6.get(i2);
            VectorDrawableCompatLocal vectorDrawableCompatLocalL = this.b.l(outfitsWatchFaceBean.getPackageName(), outfitsEngineBackgroundBean2.getEngineBackgroundId());
            if (vectorDrawableCompatLocalL == null) {
                hnp.b("OutfitsWatchFaceGenerateModelImpl", "[generateOutfitsStyle] --> backgroundDrawable = null");
                arrayList = arrayList6;
                list2 = outfitsTimeCategories;
            } else {
                hnp.d("OutfitsWatchFaceGenerateModelImpl", "[generateOutfitsStyle] --> backgroundDrawable Height " + vectorDrawableCompatLocalL.getIntrinsicHeight() + " Width " + vectorDrawableCompatLocalL.getIntrinsicWidth());
                l(i, outfitsEngineBackgroundBean2, vectorDrawableCompatLocalL, outfitsColorPatternBeanF);
                String[] strArrSplit = outfitsEngineBackgroundBean2.getSupportTimeCategory().split(Consistents.CONTACT_DOS);
                ArrayList arrayList7 = new ArrayList();
                for (OutfitsTimeCategory outfitsTimeCategory : outfitsTimeCategories) {
                    int length = strArrSplit.length;
                    ArrayList arrayList8 = arrayList6;
                    int i3 = 0;
                    while (i3 < length) {
                        int i4 = i3;
                        List<OutfitsTimeCategory> list3 = outfitsTimeCategories;
                        if (outfitsTimeCategory.getTimeCategory().equals(strArrSplit[i4])) {
                            arrayList7.add(outfitsTimeCategory);
                        }
                        i3 = i4 + 1;
                        outfitsTimeCategories = list3;
                    }
                    arrayList6 = arrayList8;
                }
                arrayList = arrayList6;
                list2 = outfitsTimeCategories;
                OutfitsTimeCategory outfitsTimeCategory2 = (OutfitsTimeCategory) arrayList7.get(alf.a(arrayList7.size()));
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
                outfitsStyleBean.setBackgroundBean(outfitsEngineBackgroundBean2);
                outfitsStyleBean.setOutfitsTimeCategory(outfitsTimeCategory2);
                outfitsStyleBean.setOutfitsColorPatternBean(outfitsColorPatternBeanF);
                outfitsStyleBean.setStyleIndex(outfitsWatchFaceBean.getStyleCount());
                outfitsStyleBean.setBitmap(bitmapJ);
                outfitsStyleBean.setBackGroundBitmap(bitmapH);
                arrayList2.add(outfitsStyleBean);
            }
            i2++;
            arrayList6 = arrayList;
            outfitsTimeCategories = list2;
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List o(List list, Integer num, OutfitsWatchFaceBean outfitsWatchFaceBean) throws Throwable {
        return n(list, num.intValue(), outfitsWatchFaceBean);
    }

    @Override // com.oplus.aiunit.vision.fu9
    public ocd<List<OutfitsStyleBean>> e(Bitmap bitmap) {
        return ocd.X0(d(bitmap), k(bitmap), i(), new h98() { // from class: com.oplus.aiunit.vision.lvd
            @Override // com.oplus.aiunit.vision.h98
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.a.o((List) obj, (Integer) obj2, (OutfitsWatchFaceBean) obj3);
            }
        });
    }
}
