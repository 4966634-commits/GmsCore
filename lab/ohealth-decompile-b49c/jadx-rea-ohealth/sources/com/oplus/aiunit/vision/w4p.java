package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.watch.watchface.datamanager.base.WatchDetailInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/w4p;", "Lcom/oplus/aiunit/vision/zad;", "Lcom/oplus/aiunit/vision/x0p;", "watchIdHelper", "<init>", "(Lcom/oplus/aiunit/vision/x0p;)V", "", "model", "skuCode", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/oplus/aiunit/vision/y0p;", "g", "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "watchIdInfo", "q", "(Lcom/oplus/aiunit/vision/y0p;)Lcom/oplus/aiunit/vision/ocd;", "Landroid/content/Context;", "appContext", "Lcom/oplus/aiunit/vision/add;", "emitter", "", CmcdData.STREAMING_FORMAT_SS, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/y0p;Lcom/oplus/aiunit/vision/add;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class w4p extends zad {

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0012\u0010\n\u001a\u000e\u0012\b\b\u0000\u0012\u0004\u0018\u00010\u0002\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/w4p$a", "Lcom/oplus/aiunit/vision/vji;", "Landroid/graphics/Bitmap;", "Landroid/graphics/drawable/Drawable;", "errorDrawable", "", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/drawable/Drawable;)V", "resource", "Lcom/oplus/aiunit/vision/utn;", "transition", "j", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/utn;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends vji<Bitmap> {
        public final /* synthetic */ add<y0p> l;
        public final /* synthetic */ y0p m;
        public final /* synthetic */ w4p n;

        public a(add<y0p> addVar, y0p y0pVar, w4p w4pVar) {
            this.l = addVar;
            this.m = y0pVar;
            this.n = w4pVar;
        }

        @Override // com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.ikm
        public void h(Drawable errorDrawable) {
            super.h(errorDrawable);
            hnp.a("WatchIdHelper", "[downloadIdFileObservable] onLoadFailed ");
            this.l.onNext(this.m);
            this.l.onComplete();
        }

        @Override // com.oplus.aiunit.vision.ikm
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void f(Bitmap resource, utn<? super Bitmap> transition) throws Throwable {
            Intrinsics.checkNotNullParameter(resource, "resource");
            String absolutePath = this.n.a.a().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            in1.K(resource, absolutePath);
            this.m.e(absolutePath);
            this.l.onNext(this.m);
            this.l.onComplete();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWearOs4DataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4DataRepository.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataRepository$syncWatchIDInfo$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1869#2,2:99\n*S KotlinDebug\n*F\n+ 1 WearOs4DataRepository.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4DataRepository$syncWatchIDInfo$1\n*L\n37#1:99,2\n*E\n"})
    public static final class b<T, R> implements g98 {
        public final /* synthetic */ String j;

        public b(String str) {
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final udd<? extends y0p> apply(BaseResponse<WatchDetailInfo> response) {
            List<WatchDetailInfo.b> skuList;
            Intrinsics.checkNotNullParameter(response, "response");
            y0p y0pVar = new y0p();
            WatchDetailInfo body = response.getBody();
            if (body != null && (skuList = body.getSkuList()) != null) {
                String str = this.j;
                for (WatchDetailInfo.b bVar : skuList) {
                    if (bVar != null && TextUtils.equals(str, bVar.c())) {
                        y0pVar.f(bVar.b());
                        y0pVar.g(str);
                        List<WatchDetailInfo.a> listA = bVar.a();
                        Intrinsics.checkNotNullExpressionValue(listA, "getImageList(...)");
                        for (WatchDetailInfo.a aVar : listA) {
                            if (TextUtils.equals("device_manage_id", aVar.a())) {
                                y0pVar.d(aVar.b());
                            }
                        }
                    }
                }
            }
            return w4p.this.q(y0pVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4p(@NotNull x0p watchIdHelper) {
        super(watchIdHelper);
        Intrinsics.checkNotNullParameter(watchIdHelper, "watchIdHelper");
    }

    public static final void r(w4p w4pVar, y0p y0pVar, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Context contextA = jf8.a();
        Intrinsics.checkNotNull(contextA);
        w4pVar.s(contextA, y0pVar, emitter);
    }

    @Override // com.oplus.aiunit.vision.zad, com.oplus.aiunit.vision.sq9
    @NotNull
    public ocd<y0p> g(@NotNull String model, @NotNull String skuCode) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(skuCode, "skuCode");
        hnp.a("CloudDataRepository", "[syncWatchID] model = " + model + " skuCode = " + skuCode);
        HashMap map = new HashMap();
        map.put("type", "1");
        map.put("model", model);
        ocd<y0p> ocdVarH0 = ((top) k3h.c(top.class)).k(map).N(new b(skuCode)).D0(mqh.d()).h0(mqh.d());
        Intrinsics.checkNotNullExpressionValue(ocdVarH0, "observeOn(...)");
        return ocdVarH0;
    }

    public final ocd<y0p> q(final y0p watchIdInfo) {
        ocd<y0p> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.v4p
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                w4p.r(this.a, watchIdInfo, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }

    public final void s(Context appContext, y0p watchIdInfo, add<y0p> emitter) {
        String strA = watchIdInfo.a();
        hnh.l().B("tag_sp_sku_id" + watchIdInfo.c(), strA);
        hnp.a("WatchIdHelper", "[saveWatchID] TAG_SP_SKU_ID tag_sp_sku_id" + watchIdInfo.c());
        if8.h(appContext, strA, new a(emitter, watchIdInfo, this));
    }
}
