package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.heytap.health.watch.watchface.business.outfits.transfor.bean.ColorStatisticsBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeImgBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeVideoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitImgsConfig;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitTimeConfig;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitVideoConfig;
import com.oplus.aiunit.vision.zrd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* loaded from: classes2.dex */
public class jvd extends eu9 {

    public class a implements zrd.b {
        public final /* synthetic */ add a;
        public final /* synthetic */ Bitmap b;

        public a(add addVar, Bitmap bitmap) {
            this.a = addVar;
            this.b = bitmap;
        }

        @Override // com.oplus.aiunit.vision.zrd.b
        public void a() {
            this.a.onError(new Throwable("download ai resource error"));
        }

        @Override // com.oplus.aiunit.vision.zrd.b
        public void onLoadComplete() {
            this.a.onNext(jvd.this.k(this.b));
        }
    }

    public jvd(Context context, czg czgVar) {
        super(context, czgVar);
    }

    public static /* synthetic */ void c(Bitmap bitmap, add addVar) {
        List<ColorStatisticsBean> listA = new tg3().a(bitmap);
        hnp.a("OutfitGenerateImpl", "[extractColors] colors " + listA);
        addVar.onNext(listA);
    }

    @Override // com.oplus.aiunit.vision.eu9
    public ocd<OutfitAlternativeBean> a(Bitmap bitmap) {
        return ocd.W0(f(bitmap), j(bitmap), new mk1() { // from class: com.oplus.aiunit.vision.gvd
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.h((List) obj, (OutfitAlternativeBean) obj2);
            }
        });
    }

    public ocd<List<ColorStatisticsBean>> f(final Bitmap bitmap) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.hvd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                jvd.c(bitmap, addVar);
            }
        });
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final OutfitAlternativeBean h(List<ColorStatisticsBean> list, OutfitAlternativeBean outfitAlternativeBean) {
        int iE;
        int iD;
        int color = Color.parseColor(list.get(0).getColor());
        if (3 == outfitAlternativeBean.category || list.size() == 1) {
            iE = qg3.e(color);
            iD = qg3.d(0.4f, iE);
        } else if (list.size() == 2) {
            iE = Color.parseColor(list.get(1).getColor());
            iD = qg3.e(color);
        } else {
            int color2 = Color.parseColor(list.get(1).getColor());
            iD = Color.parseColor(list.get(2).getColor());
            iE = color2;
        }
        List<OutfitTimeConfig> list2 = outfitAlternativeBean.times;
        for (OutfitAlternativeImgBean outfitAlternativeImgBean : outfitAlternativeBean.imgs) {
            Bitmap bitmapF = ln1.f(outfitAlternativeImgBean.backgroundPath);
            outfitAlternativeImgBean.mainColor = color;
            outfitAlternativeImgBean.secondColor = iE;
            int color3 = outfitAlternativeImgBean.forceWhite ? Color.parseColor("#FFFFFF") : iD;
            outfitAlternativeImgBean.thirdColor = color3;
            Bitmap bitmapT = gz.t(bitmapF, ViewCompat.MEASURED_STATE_MASK, outfitAlternativeImgBean.mainColor, outfitAlternativeImgBean.secondColor, color3, outfitAlternativeImgBean.aiShaderType);
            ArrayList arrayList = new ArrayList();
            for (OutfitTimeConfig outfitTimeConfig : list2) {
                if (outfitAlternativeImgBean.supportTimeMask.contains(outfitTimeConfig.getTimeMark())) {
                    arrayList.add(outfitTimeConfig);
                }
            }
            OutfitTimeConfig outfitTimeConfig2 = (OutfitTimeConfig) arrayList.get(new Random().nextInt(arrayList.size()));
            outfitAlternativeImgBean.timeFileName = outfitTimeConfig2.getConfigFile();
            if (TextUtils.isEmpty(outfitTimeConfig2.getTimePreView())) {
                outfitAlternativeImgBean.backgroundBitmap = bitmapT;
                outfitAlternativeImgBean.previewBitmap = bitmapT;
            } else {
                Bitmap bitmapF2 = ln1.f(this.a.f().c() + "times/" + outfitTimeConfig2.getTimePreView());
                outfitAlternativeImgBean.backgroundBitmap = bitmapT;
                outfitAlternativeImgBean.timeBitmap = bitmapF2;
                outfitAlternativeImgBean.previewBitmap = in1.v(bitmapT, bitmapF2);
            }
            outfitAlternativeImgBean.timeFilePath = this.a.f().c() + "times/" + outfitTimeConfig2.getConfigFile();
        }
        List<OutfitAlternativeVideoBean> list3 = outfitAlternativeBean.videos;
        if (list3 != null) {
            for (OutfitAlternativeVideoBean outfitAlternativeVideoBean : list3) {
                Bitmap bitmapF3 = ln1.f(outfitAlternativeVideoBean.backgroundImgPath);
                outfitAlternativeVideoBean.mainColor = color;
                outfitAlternativeVideoBean.secondColor = iE;
                int color4 = outfitAlternativeVideoBean.forceWhite ? Color.parseColor("#FFFFFF") : iD;
                outfitAlternativeVideoBean.thirdColor = color4;
                int i = iE;
                Bitmap bitmapT2 = gz.t(bitmapF3, ViewCompat.MEASURED_STATE_MASK, outfitAlternativeVideoBean.mainColor, outfitAlternativeVideoBean.secondColor, color4, outfitAlternativeVideoBean.aiShaderType);
                ArrayList arrayList2 = new ArrayList();
                for (OutfitTimeConfig outfitTimeConfig3 : list2) {
                    int i2 = color;
                    if (outfitAlternativeVideoBean.supportTimeMask.contains(outfitTimeConfig3.getTimeMark())) {
                        arrayList2.add(outfitTimeConfig3);
                    }
                    color = i2;
                }
                int i3 = color;
                OutfitTimeConfig outfitTimeConfig4 = (OutfitTimeConfig) arrayList2.get(new Random().nextInt(arrayList2.size()));
                outfitAlternativeVideoBean.timeFileName = outfitTimeConfig4.getConfigFile();
                outfitAlternativeVideoBean.timeFilePath = this.a.f().c() + "times/" + outfitTimeConfig4.getConfigFile();
                Bitmap bitmapF4 = ln1.f(this.a.f().c() + "times/" + outfitTimeConfig4.getTimePreView());
                outfitAlternativeVideoBean.timeBitmap = bitmapF4;
                outfitAlternativeVideoBean.backgroundBitmap = bitmapT2;
                outfitAlternativeVideoBean.previewBitmap = in1.v(bitmapT2, bitmapF4);
                iE = i;
                color = i3;
            }
            outfitAlternativeBean.videos = m(list3);
        }
        return outfitAlternativeBean;
    }

    public final /* synthetic */ void i(Bitmap bitmap, add addVar) throws Throwable {
        if (zrd.p().t()) {
            addVar.onNext(k(bitmap));
        } else {
            iin.e(jf8.a().getResources().getString(com.heytap.health.watch.watchface.R$string.watch_face_ai_res_loading));
            zrd.p().i(new a(addVar, bitmap));
        }
    }

    public ocd<OutfitAlternativeBean> j(final Bitmap bitmap) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ivd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.i(bitmap, addVar);
            }
        });
    }

    public final OutfitAlternativeBean k(Bitmap bitmap) {
        int iE;
        int iA = this.b.a(jf8.a());
        if (iA == 0) {
            iE = j13.d(this.b.b(bitmap));
        } else {
            hnp.g("OutfitGenerateImpl", "[parseResource] --> Stripe init status=" + iA);
            iE = j13.e();
            iin.e(jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_not_support_cpu));
        }
        hnp.d("OutfitGenerateImpl", "[parseResource] --> category=" + iE);
        return l(iE);
    }

    public final OutfitAlternativeBean l(int i) throws Throwable {
        ArrayList arrayList;
        List<OutfitVideoConfig.VideoBean> videos;
        String strC = this.a.f().c();
        OutfitVideoConfig outfitVideoConfigD = bsd.d(strC, i);
        List<OutfitTimeConfig> listC = bsd.c(strC);
        OutfitImgsConfig outfitImgsConfigA = bsd.a(strC, i);
        ArrayList arrayList2 = new ArrayList();
        if (outfitImgsConfigA != null) {
            List<OutfitImgsConfig.ImgBean> imgs = outfitImgsConfigA.getImgs();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            for (OutfitImgsConfig.ImgBean imgBean : imgs) {
                String backgroundName = imgBean.getBackgroundName();
                int iLastIndexOf = backgroundName.lastIndexOf("_");
                String strSubstring = backgroundName.substring(iLastIndexOf - 1, iLastIndexOf);
                strSubstring.getClass();
                switch (strSubstring) {
                    case "A":
                        arrayList3.add(imgBean);
                        break;
                    case "B":
                        arrayList4.add(imgBean);
                        break;
                    case "C":
                        arrayList5.add(imgBean);
                        break;
                    case "D":
                        arrayList6.add(imgBean);
                        break;
                }
            }
            ArrayList arrayList7 = new ArrayList();
            arrayList7.addAll(m(arrayList3));
            arrayList7.addAll(m(arrayList4));
            arrayList7.addAll(m(arrayList5));
            arrayList7.addAll(m(arrayList6));
            ArrayList<OutfitImgsConfig.ImgBean> arrayList8 = new ArrayList();
            for (int i2 = 0; i2 < arrayList7.size(); i2 += 2) {
                arrayList8.add((OutfitImgsConfig.ImgBean) arrayList7.get(i2));
            }
            for (int i3 = 1; i3 < arrayList7.size(); i3 += 2) {
                arrayList8.add((OutfitImgsConfig.ImgBean) arrayList7.get(i3));
            }
            for (OutfitImgsConfig.ImgBean imgBean2 : arrayList8) {
                String backgroundName2 = imgBean2.getBackgroundName();
                String supportTimeMark = imgBean2.getSupportTimeMark();
                boolean zIsForceWhite = imgBean2.isForceWhite();
                int aiShaderType = imgBean2.getAiShaderType();
                String categoryTag = outfitImgsConfigA.getCategoryTag();
                OutfitAlternativeImgBean outfitAlternativeImgBean = new OutfitAlternativeImgBean();
                outfitAlternativeImgBean.backgroundName = backgroundName2;
                outfitAlternativeImgBean.supportTimeMask = supportTimeMark;
                outfitAlternativeImgBean.forceWhite = zIsForceWhite;
                outfitAlternativeImgBean.backgroundPath = this.a.f().c() + OutfitImgsConfig.FOLDER + "/" + categoryTag + "/" + backgroundName2;
                outfitAlternativeImgBean.aiShaderType = aiShaderType;
                arrayList2.add(outfitAlternativeImgBean);
            }
        }
        if (outfitVideoConfigD == null || (videos = outfitVideoConfigD.getVideos()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Iterator it = m(videos).iterator(); it.hasNext(); it = it) {
                OutfitVideoConfig.VideoBean videoBean = (OutfitVideoConfig.VideoBean) it.next();
                String backgroundName3 = videoBean.getBackgroundName();
                String supportTimeMark2 = videoBean.getSupportTimeMark();
                String backgroundImgName = videoBean.getBackgroundImgName();
                int aiShaderType2 = videoBean.getAiShaderType();
                boolean zIsForceWhite2 = videoBean.isForceWhite();
                int repeatTimes = videoBean.getRepeatTimes();
                String categoryTag2 = outfitVideoConfigD.getCategoryTag();
                OutfitAlternativeVideoBean outfitAlternativeVideoBean = new OutfitAlternativeVideoBean();
                outfitAlternativeVideoBean.backgroundName = backgroundName3;
                outfitAlternativeVideoBean.supportTimeMask = supportTimeMark2;
                outfitAlternativeVideoBean.backgroundPath = this.a.f().c() + OutfitVideoConfig.FOLDER + "/" + categoryTag2 + "/" + backgroundName3;
                outfitAlternativeVideoBean.backgroundImgName = backgroundImgName;
                outfitAlternativeVideoBean.backgroundImgPath = this.a.f().c() + OutfitVideoConfig.FOLDER + "/" + categoryTag2 + "/" + backgroundImgName;
                outfitAlternativeVideoBean.forceWhite = zIsForceWhite2;
                outfitAlternativeVideoBean.aiShaderType = aiShaderType2;
                outfitAlternativeVideoBean.repeatTimes = repeatTimes;
                arrayList.add(outfitAlternativeVideoBean);
            }
        }
        OutfitAlternativeBean outfitAlternativeBean = new OutfitAlternativeBean();
        outfitAlternativeBean.category = i;
        outfitAlternativeBean.imgs = arrayList2;
        outfitAlternativeBean.times = listC;
        outfitAlternativeBean.videos = arrayList;
        return outfitAlternativeBean;
    }

    public final <T> List<T> m(List<T> list) {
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
}
