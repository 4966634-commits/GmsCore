package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.heytap.health.watch.watchface.business.outfits.transfor.algorithm.StripeSVMClassifier;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsColorPatternBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsEngineBackgroundBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsStyleBean;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsWatchFaceBean;
import com.heytap.health.watch0.watchface.business.outfits.transfor.bean.ColorStatisticsBean;
import com.heytap.health.watch0.watchface.business.outfits.vector.VectorDrawableCompatLocal;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class fu9 {
    public final StripeSVMClassifier a;
    public final bzg b;

    public fu9(Context context, bzg bzgVar) {
        StripeSVMClassifier stripeSVMClassifierD = StripeSVMClassifier.d();
        this.a = stripeSVMClassifierD;
        stripeSVMClassifierD.e(context);
        this.b = bzgVar;
    }

    public static /* synthetic */ void a(Bitmap bitmap, add addVar) {
        List<ColorStatisticsBean> listA = new sg3().a(bitmap);
        hnp.a("IOutfitsGenerateModel", "[extractColors] colors " + listA);
        addVar.onNext(listA);
    }

    public ocd<List<ColorStatisticsBean>> d(final Bitmap bitmap) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.cu9
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                fu9.a(bitmap, addVar);
            }
        });
    }

    public abstract ocd<List<OutfitsStyleBean>> e(Bitmap bitmap);

    public OutfitsColorPatternBean f(List<ColorStatisticsBean> list) {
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

    public final /* synthetic */ void g(add addVar) throws Throwable {
        hnp.a("IOutfitsGenerateModel", "[loadAiStyleResources] convert to outfits beans.");
        addVar.onNext(this.b.d());
    }

    public final /* synthetic */ void h(Bitmap bitmap, add addVar) throws Throwable {
        int iA = pg3.n(bitmap, 30, 0.7f) ? 6 : i13.a(this.a.f(bitmap));
        hnp.a("IOutfitsGenerateModel", "[recognizeStripe] predictResult category " + iA);
        addVar.onNext(Integer.valueOf(iA));
    }

    public ocd<OutfitsWatchFaceBean> i() {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bu9
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.g(addVar);
            }
        });
    }

    public List<OutfitsEngineBackgroundBean> j(int i, List<OutfitsEngineBackgroundBean> list) {
        if (list.size() <= i) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (i2 < i) {
            int iA = alf.a(list.size());
            if (arrayList2.contains(Integer.valueOf(iA))) {
                i2--;
            } else {
                arrayList2.add(Integer.valueOf(iA));
                arrayList.add(list.get(iA));
            }
            i2++;
        }
        return arrayList;
    }

    public ocd<Integer> k(final Bitmap bitmap) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.du9
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.h(bitmap, addVar);
            }
        });
    }

    public void l(int i, OutfitsEngineBackgroundBean outfitsEngineBackgroundBean, Drawable drawable, OutfitsColorPatternBean outfitsColorPatternBean) {
        hnp.a("IOutfitsGenerateModel", "[setBackgroundDrawableColors] --> current=" + outfitsEngineBackgroundBean.getEngineBackgroundName());
        VectorDrawableCompatLocal vectorDrawableCompatLocal = (VectorDrawableCompatLocal) drawable;
        vectorDrawableCompatLocal.setAllowCaching(false);
        VectorDrawableCompatLocal.VFullPath vFullPath = (VectorDrawableCompatLocal.VFullPath) vectorDrawableCompatLocal.getTargetByName("mainColor");
        VectorDrawableCompatLocal.VFullPath vFullPath2 = (VectorDrawableCompatLocal.VFullPath) vectorDrawableCompatLocal.getTargetByName("secondColor");
        VectorDrawableCompatLocal.VFullPath vFullPath3 = (VectorDrawableCompatLocal.VFullPath) vectorDrawableCompatLocal.getTargetByName("thirdColor");
        if (outfitsColorPatternBean == null) {
            hnp.b("IOutfitsGenerateModel", "[setBackgroundDrawableColors] --> outfitsColorPatternBean==null");
            return;
        }
        if (vFullPath != null && outfitsColorPatternBean.getMainColor() != null) {
            vFullPath.setFillColor(outfitsColorPatternBean.getMainColorInt());
            hnp.a("IOutfitsGenerateModel", "[setBackgroundDrawableColors] --> main = " + outfitsColorPatternBean.getMainColorInt());
            String engineBackgroundName = outfitsEngineBackgroundBean.getEngineBackgroundName();
            if (i == 6) {
                int iE = pg3.e(outfitsColorPatternBean.getMainColorInt());
                if (engineBackgroundName.contains("pure_b")) {
                    hnp.a("IOutfitsGenerateModel", "[setBackgroundDrawableColors] --> category = b");
                    iE = pg3.d(outfitsColorPatternBean.getMainColorInt());
                }
                if (vFullPath2 != null) {
                    vFullPath2.setFillColor(iE);
                }
                if (vFullPath3 != null) {
                    vFullPath3.setFillColor(iE);
                }
                hnp.a("IOutfitsGenerateModel", "[setBackgroundDrawableColors] --> isPure = true . tint finish");
                return;
            }
        }
        if (vFullPath3 != null && outfitsColorPatternBean.getThirdColor() != null) {
            vFullPath3.setFillColor(outfitsColorPatternBean.getThirdColorInt());
            hnp.a("IOutfitsGenerateModel", "[setBackgroundDrawableColors] --> third = " + outfitsColorPatternBean.getThirdColorInt());
        }
        if (vFullPath2 == null || outfitsColorPatternBean.getSecondColor() == null) {
            return;
        }
        vFullPath2.setFillColor(outfitsColorPatternBean.getSecondColorInt());
        hnp.a("IOutfitsGenerateModel", "[setBackgroundDrawableColors] --> second = " + outfitsColorPatternBean.getSecondColorInt());
    }
}
