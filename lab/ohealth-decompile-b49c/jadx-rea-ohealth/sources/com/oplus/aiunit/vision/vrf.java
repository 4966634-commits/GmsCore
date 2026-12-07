package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watchface.business.creation.category.template.fragment.sticker.RecentlyUsedItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0003J\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR0\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f0\u001ej\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 ¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/vrf;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/hfl;", "e", "()Ljava/util/List;", "snapshot", "", "b", "(Lcom/oplus/aiunit/vision/hfl;)V", "d", "", "path", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "bitmap", "g", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "", "activePaths", "f", "(Ljava/util/Set;)V", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Object;", "bitmapCacheLock", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "bitmapCache", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecentlyUsedStickerRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentlyUsedStickerRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/RecentlyUsedStickerRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1563#2:112\n1634#2,3:113\n774#2:116\n865#2,2:117\n1617#2,9:119\n1869#2:128\n1870#2:130\n1626#2:131\n1563#2:132\n1634#2,3:133\n774#2:136\n865#2,2:137\n1869#2,2:139\n1#3:129\n*S KotlinDebug\n*F\n+ 1 RecentlyUsedStickerRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/RecentlyUsedStickerRepository\n*L\n35#1:112\n35#1:113,3\n35#1:116\n35#1:117,2\n36#1:119,9\n36#1:128\n36#1:130\n36#1:131\n62#1:132\n62#1:133,3\n62#1:136\n62#1:137,2\n69#1:139,2\n36#1:129\n*E\n"})
/* loaded from: classes2.dex */
public final class vrf {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object bitmapCacheLock = new Object();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, Bitmap> bitmapCache = new LinkedHashMap<>();

    public static final boolean c(StickerSnapshot stickerSnapshot, RecentlyUsedItem recentlyUsedItem) {
        return Intrinsics.areEqual(recentlyUsedItem.getId(), stickerSnapshot.getId());
    }

    public final void b(@NotNull final StickerSnapshot snapshot) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        String strA = wrf.i.a();
        try {
            Result.Companion companion = Result.INSTANCE;
            List listC = GsonUtil.c(strA, RecentlyUsedItem.class);
            objM4889constructorimpl = Result.m4889constructorimpl(listC != null ? CollectionsKt.toMutableList((Collection) listC) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        List arrayList = (List) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        CollectionsKt.removeAll(arrayList, new Function1() { // from class: com.oplus.aiunit.vision.urf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(vrf.c(snapshot, (RecentlyUsedItem) obj));
            }
        });
        if (arrayList.size() >= 10) {
            arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        }
        arrayList.add(0, new RecentlyUsedItem(snapshot.getId(), snapshot.getPath()));
        wrf wrfVar = wrf.i;
        String strE = GsonUtil.e(arrayList);
        Intrinsics.checkNotNullExpressionValue(strE, "toJson(...)");
        wrfVar.b(strE);
        if (!StringsKt.isBlank(snapshot.getPath()) && !snapshot.getBitmap().isRecycled()) {
            g(snapshot.getPath(), snapshot.getBitmap());
        }
        List list = arrayList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((RecentlyUsedItem) it.next()).getPath());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList3.add(obj);
            }
        }
        f(CollectionsKt.toSet(arrayList3));
        hnp.d("RecentlyUsedStickerRepo", "addSticker to recent. Total count = " + arrayList.size());
    }

    public final void d() {
        synchronized (this.bitmapCacheLock) {
            try {
                Collection<Bitmap> collectionValues = this.bitmapCache.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                for (Bitmap bitmap : collectionValues) {
                    Intrinsics.checkNotNull(bitmap);
                    h(bitmap);
                }
                this.bitmapCache.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public final List<StickerSnapshot> e() {
        Object objM4889constructorimpl;
        String strA = wrf.i.a();
        if (strA == null || StringsKt.isBlank(strA)) {
            f(SetsKt.emptySet());
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(GsonUtil.c(strA, RecentlyUsedItem.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        List listEmptyList = (List) objM4889constructorimpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        hnp.d("RecentlyUsedStickerRepo", "getRecentlyUsed raw size = " + listEmptyList.size());
        List<RecentlyUsedItem> list = listEmptyList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RecentlyUsedItem) it.next()).getPath());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        Set<String> set = CollectionsKt.toSet(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (RecentlyUsedItem recentlyUsedItem : list) {
            Bitmap bitmapI = i(recentlyUsedItem.getPath());
            StickerSnapshot stickerSnapshot = bitmapI == null ? null : new StickerSnapshot(recentlyUsedItem.getId(), recentlyUsedItem.getPath(), bitmapI, 0.0f, 0.0f, 0.0f, 0.0f, 120, null);
            if (stickerSnapshot != null) {
                arrayList3.add(stickerSnapshot);
            }
        }
        f(set);
        return arrayList3;
    }

    public final void f(Set<String> activePaths) {
        synchronized (this.bitmapCacheLock) {
            this.bitmapCache.keySet().retainAll(activePaths);
        }
    }

    public final void g(String path, Bitmap bitmap) {
        synchronized (this.bitmapCacheLock) {
            this.bitmapCache.put(path, bitmap);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void h(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public final Bitmap i(String path) {
        Object objM4889constructorimpl;
        synchronized (this.bitmapCacheLock) {
            Bitmap bitmap = this.bitmapCache.get(path);
            if (bitmap != null) {
                if (!bitmap.isRecycled()) {
                    return bitmap;
                }
                this.bitmapCache.remove(path);
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ln1.b(path));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            Bitmap bitmap2 = (Bitmap) objM4889constructorimpl;
            if (bitmap2 == null) {
                return null;
            }
            g(path, bitmap2);
            return bitmap2;
        }
    }
}
