package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.heytap.health.watch.watchface.base.BaseFlexiblePresenter;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumPhotoBean;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.view.ClipImageView;
import java.io.File;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJI\u0010\u000f\u001a4\u00120\u0012.\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t0\rj\b\u0012\u0004\u0012\u00020\t`\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t0\rj\b\u0012\u0004\u0012\u00020\t`\u000e0\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\t2\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\t0\rj\b\u0012\u0004\u0012\u00020\t`\u000e2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\t0\rj\b\u0012\u0004\u0012\u00020\t`\u000eH\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/hx7;", "Lcom/oplus/aiunit/vision/cx7;", "Lcom/oplus/aiunit/vision/dx7;", "<init>", "()V", "", "Lcom/heytap/health/watch/watchface/business/flexible/bean/b;", "i0", "()Ljava/util/List;", "", "basePath", "Lcom/oplus/aiunit/vision/ocd;", "Lkotlin/Pair;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "g0", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$b;", "j0", "()Lcom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$b;", "", "source", "", "Z0", "(I)V", "Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;", "albumItem", "a1", "(Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;)V", "baseCachePath", "srcArray", "firstFrameSrcArray", "j1", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlexibleHomePresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexibleHomePresenter.kt\ncom/heytap/health/watch/watchface/business/flexible/FlexibleHomePresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,254:1\n1878#2,2:255\n1869#2,2:257\n1869#2,2:259\n1880#2:261\n1869#2,2:262\n1869#2,2:264\n1869#2,2:266\n*S KotlinDebug\n*F\n+ 1 FlexibleHomePresenter.kt\ncom/heytap/health/watch/watchface/business/flexible/FlexibleHomePresenter\n*L\n64#1:255,2\n66#1:257,2\n79#1:259,2\n64#1:261\n131#1:262,2\n189#1:264,2\n237#1:266,2\n*E\n"})
/* loaded from: classes2.dex */
public final class hx7 extends cx7<dx7> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            dx7 dx7Var = (dx7) hx7.this.i.get();
            if (dx7Var != null) {
                dx7Var.E8();
            }
            dx7 dx7Var2 = (dx7) hx7.this.i.get();
            if (dx7Var2 != null) {
                dx7Var2.I6(hx7.this.getMPhotoBean());
            }
            dx7 dx7Var3 = (dx7) hx7.this.i.get();
            if (dx7Var3 != null) {
                dx7Var3.K6(hx7.this.q0());
            }
            hx7.this.c0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            String str = hx7.this.k;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s1493247582(...)");
            hnp.g(str, "onMemoryChange " + e);
            dx7 dx7Var = (dx7) hx7.this.i.get();
            if (dx7Var != null) {
                dx7Var.E8();
            }
        }
    }

    public static final void k1(hx7 hx7Var, String str, add it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        hx7Var.j1(str, arrayList, arrayList2);
        if (arrayList.isEmpty()) {
            String strN = hx7Var.q.n().n();
            Intrinsics.checkNotNullExpressionValue(strN, "getFlexibleCacheResDirPath(...)");
            String str2 = strN + "/default_bg_album.png";
            if (!new File(str2).exists()) {
                in1.K(BitmapFactory.decodeResource(jf8.a().getResources(), com.heytap.health.watch.watchface.R$drawable.watch_face_v4round_starriver_album_default_bg), str2);
            }
            arrayList.add(str2);
            arrayList2.add(str2);
        }
        it.onNext(new Pair(arrayList, arrayList2));
        it.onComplete();
    }

    public static final String l1() {
        return sz3.a.a();
    }

    public static final void m1(AlbumItem albumItem, hx7 hx7Var, String str, add emitter) throws Throwable {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        List<ImageItem> listC = o30.c(jf8.a(), null, albumItem.getKey(), hx7Var.getMPhotoBean().getMaxCount());
        Iterator<ImageItem> it = listC.iterator();
        while (true) {
            if (it.hasNext()) {
                if (TextUtils.equals(it.next().mPath, albumItem.getCoverPath())) {
                    it.remove();
                    break;
                }
            } else {
                break;
            }
        }
        ImageItem imageItem = new ImageItem();
        imageItem.mName = albumItem.getName();
        imageItem.mPath = albumItem.getCoverPath();
        imageItem.mUriPath = albumItem.getCoverUriPath();
        if (listC.size() == hx7Var.getMPhotoBean().getMaxCount()) {
            listC.set(0, imageItem);
        } else {
            listC.add(0, imageItem);
        }
        Intrinsics.checkNotNull(listC);
        for (ImageItem imageItem2 : listC) {
            if (TextUtils.isEmpty(imageItem2.mName)) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                strReplace$default = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
            } else {
                strReplace$default = p6b.b(imageItem2.mName);
            }
            String TAG = hx7Var.k;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.a(TAG, "onMemoryChange imgName " + strReplace$default + " imageItem.mUriPath " + imageItem2.mUriPath);
            String strN = lp7.n(hx7Var.i(), Uri.parse(imageItem2.mUriPath));
            Intrinsics.checkNotNull(strN);
            ClipImageView.CropParams cropParamsE0 = hx7Var.e0(strN, hx7Var.l.getScreenWidth(), hx7Var.l.getScreenHeight());
            if (cropParamsE0 != null) {
                Pair<String, String> pairA = ixa.a.a(strN, str, cropParamsE0.previewWidth, cropParamsE0.previewHeight, cropParamsE0.cropPreviewWidth, cropParamsE0.cropPreviewHeight, cropParamsE0.cropLeft, cropParamsE0.cropTop, 1.0f);
                String TAG2 = hx7Var.k;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                hnp.a(TAG2, "onPhotoCut LivePhotoUtil.crop result " + pairA + " ");
                if (pairA != null) {
                    imageItem2.mCutPath = pairA.getFirst();
                    if (!TextUtils.isEmpty(pairA.getSecond())) {
                        imageItem2.mIsLivePhoto = true;
                        imageItem2.mVideoPath = pairA.getSecond();
                    }
                }
            }
            String TAG3 = hx7Var.k;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            hnp.a(TAG3, "onMemoryChange cropVideo imgName " + strReplace$default);
        }
        hx7Var.getMPhotoBean().getPhotos().clear();
        hx7Var.getMPhotoBean().getPhotos().addAll(listC);
        AlbumPhotoBean mPhotoBean = hx7Var.getMPhotoBean();
        String coverPath = albumItem.getCoverPath();
        Intrinsics.checkNotNullExpressionValue(coverPath, "getCoverPath(...)");
        mPhotoBean.setCoverPath(coverPath);
        AlbumPhotoBean mPhotoBean2 = hx7Var.getMPhotoBean();
        String name = albumItem.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        mPhotoBean2.setName(name);
        AlbumPhotoBean mPhotoBean3 = hx7Var.getMPhotoBean();
        String date = albumItem.getDate();
        Intrinsics.checkNotNullExpressionValue(date, "getDate(...)");
        mPhotoBean3.setDate(date);
        for (d40 d40Var : hx7Var.q0()) {
            String coverPath2 = albumItem.getCoverPath();
            Intrinsics.checkNotNullExpressionValue(coverPath2, "getCoverPath(...)");
            d40Var.l(new MediaSource(coverPath2, null, 2, null));
        }
        emitter.onNext(Boolean.TRUE);
        emitter.onComplete();
    }

    @Override // com.oplus.aiunit.vision.cx7
    public void Z0(int source) {
        dx7 dx7Var;
        if (getMPhotoBean().getSource() == source) {
            return;
        }
        getMPhotoBean().setSource(source);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getMPhotoBean().getPhotos());
        getMPhotoBean().getPhotos().clear();
        getMPhotoBean().getPhotos().addAll(getMPhotoBean().getCaches());
        getMPhotoBean().getCaches().clear();
        getMPhotoBean().getCaches().addAll(arrayList);
        Reference reference = this.i;
        if (reference != null && (dx7Var = (dx7) reference.get()) != null) {
            dx7Var.I6(getMPhotoBean());
        }
        V0();
        c0();
    }

    @Override // com.oplus.aiunit.vision.cx7
    public void a1(@NotNull final AlbumItem albumItem) {
        Intrinsics.checkNotNullParameter(albumItem, "albumItem");
        final String str = this.q.n().n() + "/";
        dx7 dx7Var = (dx7) this.i.get();
        if (dx7Var != null) {
            dx7Var.Y();
        }
        Intrinsics.checkNotNullExpressionValue(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ex7
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                hx7.m1(albumItem, this, str, addVar);
            }
        }).D0(pz8.b("fle_mm")).h0(oc0.b()).b(new a(), new b()), "subscribe(...)");
    }

    @Override // com.heytap.health.watch.watchface.base.BaseFlexiblePresenter
    @NotNull
    public ocd<Pair<ArrayList<String>, ArrayList<String>>> g0(@NotNull final String basePath) {
        Intrinsics.checkNotNullParameter(basePath, "basePath");
        ocd<Pair<ArrayList<String>, ArrayList<String>>> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.gx7
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                hx7.k1(this.a, basePath, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseFlexiblePresenter
    @NotNull
    public List<com.heytap.health.watch.watchface.business.flexible.bean.b> i0() {
        dx7 dx7Var;
        dx7 dx7Var2;
        tz3 tz3Var = tz3.a;
        Bitmap bitmapT0 = t0(tz3Var.f(getMTimeBean().getPosition(), getMTimeBean().getTimeStyle()));
        Bitmap bitmapT02 = t0(tz3Var.d(getMTimeBean().getPosition(), getMTimeBean().getTimeStyle()));
        List<d40> listQ0 = q0();
        listQ0.clear();
        listQ0.add(new d40(null, bitmapT0, null, null, null, null, jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_normal_style), getMTimeBean().getTimeType(), null, TypedValues.AttributesType.TYPE_EASING, null));
        listQ0.add(new d40(null, bitmapT02, null, null, null, null, jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_aod_style), getMTimeBean().getTimeType(), null, TypedValues.AttributesType.TYPE_EASING, null));
        int i = 0;
        for (Object obj : getMComplicationBean().b()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ComplicationSummaryBean complicationSummaryBean = (ComplicationSummaryBean) obj;
            if (complicationSummaryBean.getProviderId() == 0) {
                Iterator<T> it = q0().iterator();
                while (it.hasNext()) {
                    ((d40) it.next()).k(null, i);
                }
            } else {
                sz3 sz3Var = sz3.a;
                ufl uflVarN = this.q.n();
                Intrinsics.checkNotNullExpressionValue(uflVarN, "getStoreHelper(...)");
                String strO = sz3Var.o(uflVarN, complicationSummaryBean.getProviderId(), complicationSummaryBean.getProviderMode());
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = 2;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strO, options);
                Iterator<T> it2 = q0().iterator();
                while (it2.hasNext()) {
                    ((d40) it2.next()).k(bitmapDecodeFile, i);
                }
            }
            i = i2;
        }
        Reference reference = this.i;
        if (reference != null && (dx7Var2 = (dx7) reference.get()) != null) {
            dx7Var2.K6(q0());
        }
        Reference reference2 = this.i;
        if (reference2 != null && (dx7Var = (dx7) reference2.get()) != null) {
            dx7Var.f9(getMTimeBean().getTimeColor());
        }
        ArrayList arrayList = new ArrayList();
        getMPhotoBean().setDeviceSupportMemory(this.q.f().a().f());
        getMPhotoBean().setMaxCount(this.q.f().a().d());
        arrayList.add(getMPhotoBean());
        arrayList.add(getMTimeBean());
        arrayList.add(getMComplicationBean());
        return arrayList;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseFlexiblePresenter
    @NotNull
    public BaseFlexiblePresenter.b j0() {
        return new BaseFlexiblePresenter.b(9, com.heytap.health.watch.watchface.R$string.watch_face_flexible_watch_face, 24, new Function0() { // from class: com.oplus.aiunit.vision.fx7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return hx7.l1();
            }
        });
    }

    public final void j1(String baseCachePath, ArrayList<String> srcArray, ArrayList<String> firstFrameSrcArray) {
        for (ImageItem imageItem : getMPhotoBean().getPhotos()) {
            String TAG = this.k;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.a(TAG, "selectedSource imageItem " + imageItem);
            if (TextUtils.isEmpty(imageItem.mCutPath)) {
                srcArray.add(!TextUtils.isEmpty(imageItem.mVideoPath) ? imageItem.mVideoPath : imageItem.mPath);
                firstFrameSrcArray.add(imageItem.mPath);
            } else {
                srcArray.add(imageItem.mIsLivePhoto ? imageItem.mVideoPath : imageItem.mCutPath);
                firstFrameSrcArray.add(imageItem.mCutPath);
            }
        }
    }
}
