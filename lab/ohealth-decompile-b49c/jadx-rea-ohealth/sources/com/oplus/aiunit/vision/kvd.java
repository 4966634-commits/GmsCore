package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsColorPatternBean;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsEngineBackgroundBean;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsStyleBean;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsTimeCategory;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsWatchFaceBean;
import com.heytap.health.watch.watchface.business.outfits.transfor.algorithm.StripeSVMClassifier;
import com.heytap.health.watch.watchface.business.outfits.transfor.bean.ColorStatisticsBean;
import com.heytap.health.watch.watchface.business.outfits.vector.VectorDrawableCompatLocal;
import com.heytap.sporthealth.blib.Consistents;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* loaded from: classes2.dex */
public class kvd implements gu9 {
    public final StripeSVMClassifier a;
    public int b = 4;

    public kvd(Context context) {
        StripeSVMClassifier stripeSVMClassifierD = StripeSVMClassifier.d();
        this.a = stripeSVMClassifierD;
        stripeSVMClassifierD.e(context);
    }

    public static /* synthetic */ void c(Bitmap bitmap, add addVar) {
        List<ColorStatisticsBean> listA = new ug3().a(bitmap);
        f2b.c("OutfitsWatchFaceGenerateModelImpl", "[extractColors] colors " + listA);
        addVar.onNext(listA);
    }

    @Override // com.oplus.aiunit.vision.gu9
    public ocd<List<OutfitsStyleBean>> a(Bitmap bitmap) {
        return ocd.W0(f(bitmap), e(bitmap), new mk1() { // from class: com.oplus.aiunit.vision.cvd
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.j((List) obj, (OutfitsWatchFaceBean) obj2);
            }
        });
    }

    public final ocd<OutfitsWatchFaceBean> e(final Bitmap bitmap) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.evd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.i(bitmap, addVar);
            }
        });
    }

    public final ocd<List<ColorStatisticsBean>> f(final Bitmap bitmap) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.dvd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                kvd.c(bitmap, addVar);
            }
        });
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final List<OutfitsStyleBean> j(List<ColorStatisticsBean> list, OutfitsWatchFaceBean outfitsWatchFaceBean) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        List<OutfitsTimeCategory> list2;
        boolean z;
        kvd kvdVar = this;
        boolean z2 = true;
        ArrayList arrayList = new ArrayList();
        if (outfitsWatchFaceBean == null || outfitsWatchFaceBean.getBackgroundBeans() == null || outfitsWatchFaceBean.getOutfitsTimeCategories() == null) {
            f2b.g("OutfitsWatchFaceGenerateModelImpl", "[generateOutfitsStyle] --> resources config error");
            return arrayList;
        }
        List<OutfitsEngineBackgroundBean> backgroundBeans = outfitsWatchFaceBean.getBackgroundBeans();
        OutfitsColorPatternBean outfitsColorPatternBeanH = kvdVar.h(kvdVar.b == 6 ? list.subList(0, 1) : list);
        ArrayList<OutfitsEngineBackgroundBean> arrayList2 = new ArrayList();
        for (OutfitsEngineBackgroundBean outfitsEngineBackgroundBean : backgroundBeans) {
            if (outfitsEngineBackgroundBean.getBackgroundCategory() == kvdVar.b) {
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
            String strSubstring = engineBackgroundName.substring(iLastIndexOf - 1, iLastIndexOf);
            strSubstring.getClass();
            switch (strSubstring) {
                case "a":
                    arrayList3.add(outfitsEngineBackgroundBean2);
                    break;
                case "b":
                    arrayList4.add(outfitsEngineBackgroundBean2);
                    break;
                case "c":
                    arrayList5.add(outfitsEngineBackgroundBean2);
                    break;
                case "d":
                    arrayList6.add(outfitsEngineBackgroundBean2);
                    break;
            }
        }
        ArrayList arrayList7 = new ArrayList();
        if (kvdVar.b == 6) {
            arrayList7.addAll(kvdVar.k(arrayList3));
            arrayList7.addAll(kvdVar.k(arrayList5));
            arrayList7.addAll(kvdVar.k(arrayList4));
            arrayList7.addAll(kvdVar.k(arrayList6));
        } else {
            arrayList7.addAll(kvdVar.k(arrayList3));
            arrayList7.addAll(kvdVar.k(arrayList4));
            arrayList7.addAll(kvdVar.k(arrayList5));
            arrayList7.addAll(kvdVar.k(arrayList6));
        }
        ArrayList arrayList8 = new ArrayList();
        for (int i = 0; i < arrayList7.size(); i += 2) {
            arrayList8.add((OutfitsEngineBackgroundBean) arrayList7.get(i));
        }
        for (int i2 = 1; i2 < arrayList7.size(); i2 += 2) {
            arrayList8.add((OutfitsEngineBackgroundBean) arrayList7.get(i2));
        }
        List<OutfitsTimeCategory> outfitsTimeCategories = outfitsWatchFaceBean.getOutfitsTimeCategories();
        ArrayList arrayList9 = new ArrayList();
        int i3 = 0;
        while (i3 < arrayList8.size()) {
            OutfitsEngineBackgroundBean outfitsEngineBackgroundBean3 = (OutfitsEngineBackgroundBean) arrayList8.get(i3);
            VectorDrawableCompatLocal vectorDrawableCompatLocalD = bz.f().d(outfitsEngineBackgroundBean3.getEngineBackgroundId());
            if (vectorDrawableCompatLocalD == null) {
                f2b.g("OutfitsWatchFaceGenerateModelImpl", "[generateOutfitsStyle] --> backgroundDrawable = null");
                list2 = outfitsTimeCategories;
                z = z2;
            } else {
                kvdVar.l(outfitsEngineBackgroundBean3, vectorDrawableCompatLocalD, outfitsColorPatternBeanH);
                String[] strArrSplit = outfitsEngineBackgroundBean3.getSupportTimeCategory().split(Consistents.CONTACT_DOS);
                ArrayList arrayList10 = new ArrayList();
                for (OutfitsTimeCategory outfitsTimeCategory : outfitsTimeCategories) {
                    int length = strArrSplit.length;
                    boolean z3 = z2;
                    int i4 = 0;
                    while (i4 < length) {
                        List<OutfitsTimeCategory> list3 = outfitsTimeCategories;
                        if (outfitsTimeCategory.getTimeCategory().equals(strArrSplit[i4])) {
                            arrayList10.add(outfitsTimeCategory);
                        }
                        i4++;
                        outfitsTimeCategories = list3;
                    }
                    z2 = z3;
                }
                list2 = outfitsTimeCategories;
                z = z2;
                OutfitsTimeCategory outfitsTimeCategory2 = (OutfitsTimeCategory) arrayList10.get(new Random().nextInt(arrayList10.size()));
                int timePreViewId = outfitsTimeCategory2.getTimePreViewId();
                Bitmap bitmapV = timePreViewId > 0 ? in1.v(in1.p(vectorDrawableCompatLocalD), bz.f().b(timePreViewId)) : in1.p(vectorDrawableCompatLocalD);
                OutfitsStyleBean outfitsStyleBean = new OutfitsStyleBean();
                outfitsStyleBean.setPackageName(outfitsWatchFaceBean.getPackageName());
                outfitsStyleBean.setServiceName(outfitsWatchFaceBean.getServiceName());
                outfitsStyleBean.setBackgroundBean(outfitsEngineBackgroundBean3);
                outfitsStyleBean.setOutfitsTimeCategory(outfitsTimeCategory2);
                outfitsStyleBean.setOutfitsColorPatternBean(outfitsColorPatternBeanH);
                outfitsStyleBean.setStyleIndex(outfitsWatchFaceBean.getStyleCount());
                outfitsStyleBean.setBitmap(bitmapV);
                arrayList.add(outfitsStyleBean);
            }
            i3++;
            kvdVar = this;
            outfitsTimeCategories = list2;
            z2 = z;
        }
        arrayList9.clear();
        return arrayList;
    }

    public final OutfitsColorPatternBean h(List<ColorStatisticsBean> list) {
        String color;
        String color2;
        String color3;
        if (list.size() > 2) {
            color = list.get(0).getColor();
            color3 = list.get(1).getColor();
            color2 = list.get(2).getColor();
        } else if (list.size() > 1) {
            color = list.get(0).getColor();
            color3 = list.get(1).getColor();
            color2 = null;
        } else {
            if (list.size() > 0) {
                color = list.get(0).getColor();
                color2 = null;
            } else {
                color = null;
                color2 = null;
            }
            color3 = color2;
        }
        return new OutfitsColorPatternBean(color, color3, color2);
    }

    public final /* synthetic */ void i(Bitmap bitmap, add addVar) throws Throwable {
        if (rg3.n(bitmap, 30, 0.7f)) {
            this.b = 6;
        } else {
            this.b = j13.a(this.a.f(bitmap));
        }
        f2b.c("OutfitsWatchFaceGenerateModelImpl", "[classifyStripes]  predictResult mCategory " + this.b);
        addVar.onNext(bz.f().a());
    }

    public final List<OutfitsEngineBackgroundBean> k(List<OutfitsEngineBackgroundBean> list) {
        if (list.size() <= 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Random random = new Random();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (i < 2) {
            int iNextInt = random.nextInt(list.size());
            if (arrayList2.contains(Integer.valueOf(iNextInt))) {
                i--;
            } else {
                arrayList2.add(Integer.valueOf(iNextInt));
                arrayList.add(list.get(iNextInt));
            }
            i++;
        }
        return arrayList;
    }

    public final void l(OutfitsEngineBackgroundBean outfitsEngineBackgroundBean, Drawable drawable, OutfitsColorPatternBean outfitsColorPatternBean) {
        f2b.c("OutfitsWatchFaceGenerateModelImpl", "[setBackgroundDrawableColors] --> current=" + outfitsEngineBackgroundBean.getEngineBackgroundName());
        VectorDrawableCompatLocal vectorDrawableCompatLocal = (VectorDrawableCompatLocal) drawable;
        vectorDrawableCompatLocal.setAllowCaching(false);
        VectorDrawableCompatLocal.VFullPath vFullPath = (VectorDrawableCompatLocal.VFullPath) vectorDrawableCompatLocal.getTargetByName("mainColor");
        VectorDrawableCompatLocal.VFullPath vFullPath2 = (VectorDrawableCompatLocal.VFullPath) vectorDrawableCompatLocal.getTargetByName("secondColor");
        VectorDrawableCompatLocal.VFullPath vFullPath3 = (VectorDrawableCompatLocal.VFullPath) vectorDrawableCompatLocal.getTargetByName("thirdColor");
        if (outfitsColorPatternBean == null) {
            f2b.g("OutfitsWatchFaceGenerateModelImpl", "[setBackgroundDrawableColors] --> outfitsColorPatternBean==null");
            return;
        }
        if (vFullPath != null && outfitsColorPatternBean.getMainColor() != null) {
            vFullPath.setFillColor(outfitsColorPatternBean.getMainColorInt());
            f2b.c("OutfitsWatchFaceGenerateModelImpl", "[setBackgroundDrawableColors] --> main = " + outfitsColorPatternBean.getMainColorInt());
            String engineBackgroundName = outfitsEngineBackgroundBean.getEngineBackgroundName();
            if (engineBackgroundName.contains("pure_")) {
                int iE = rg3.e(outfitsColorPatternBean.getMainColorInt());
                if (engineBackgroundName.contains("pure_b")) {
                    f2b.c("OutfitsWatchFaceGenerateModelImpl", "[setBackgroundDrawableColors] --> category = b or d");
                    iE = rg3.d(outfitsColorPatternBean.getMainColorInt());
                }
                if (vFullPath2 != null) {
                    vFullPath2.setFillColor(iE);
                }
                if (vFullPath3 != null) {
                    vFullPath3.setFillColor(iE);
                }
                f2b.c("OutfitsWatchFaceGenerateModelImpl", "[setBackgroundDrawableColors] --> isPure = true . tint finish");
                return;
            }
        }
        if (vFullPath3 != null && outfitsColorPatternBean.getThirdColor() != null) {
            vFullPath3.setFillColor(outfitsColorPatternBean.getThirdColorInt());
            f2b.c("OutfitsWatchFaceGenerateModelImpl", "[setBackgroundDrawableColors] --> third = " + outfitsColorPatternBean.getThirdColorInt());
        }
        if (vFullPath2 == null || outfitsColorPatternBean.getSecondColor() == null) {
            return;
        }
        vFullPath2.setFillColor(outfitsColorPatternBean.getSecondColorInt());
        f2b.c("OutfitsWatchFaceGenerateModelImpl", "[setBackgroundDrawableColors] --> second = " + outfitsColorPatternBean.getSecondColorInt());
    }
}
