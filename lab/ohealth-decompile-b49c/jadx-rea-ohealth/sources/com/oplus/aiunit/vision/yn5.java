package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.yn5;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 42\u00020\u0001:\u0002,&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0003J\u0084\u0001\u0010\u001b\u001a\u00020\u000b2u\u0010\u001a\u001aq\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u0003J\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010\u0003R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R0\u0010.\u001a\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020*0)j\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020*`+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R$\u00103\u001a\u0012\u0012\u0004\u0012\u00020*0/j\b\u0012\u0004\u0012\u00020*`08\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/yn5;", "", "<init>", "()V", "", "j", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "Lcom/oplus/aiunit/vision/un5;", "incoming", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;)V", "n", "Lkotlin/Function5;", "", "Lkotlin/ParameterName;", "name", "textureId", "", "alpha", "childWidthPx", "childHeightPx", "Landroid/graphics/Matrix;", "hostMatrix", "block", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/jvm/functions/Function5;)V", "e", CmcdData.STREAM_TYPE_LIVE, "", "id", "f", "(J)V", "g", "(I)V", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "pending", "Ljava/util/LinkedHashMap;", "Lcom/oplus/aiunit/vision/yn5$b;", "Lkotlin/collections/LinkedHashMap;", "b", "Ljava/util/LinkedHashMap;", "slots", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "drawOrder", "d", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthTopStaticSprites.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthTopStaticSprites.kt\ncom/heytap/health/video/depth/gl/DepthTopStaticSprites\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,170:1\n1761#2,3:171\n1869#2,2:181\n382#3,7:174\n*S KotlinDebug\n*F\n+ 1 DepthTopStaticSprites.kt\ncom/heytap/health/video/depth/gl/DepthTopStaticSprites\n*L\n57#1:171,3\n125#1:181,2\n70#1:174,7\n*E\n"})
/* loaded from: classes10.dex */
public final class yn5 {

    @NotNull
    public static final Comparator<b> e = ComparisonsKt.compareBy(new Function1() { // from class: com.oplus.aiunit.vision.wn5
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return yn5.c((yn5.b) obj);
        }
    }, new Function1() { // from class: com.oplus.aiunit.vision.xn5
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return yn5.d((yn5.b) obj);
        }
    });

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public List<un5> pending;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<Long, b> slots = new LinkedHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<b> drawOrder = new ArrayList<>();

    public static final Comparable c(b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getLayerZ());
    }

    public static final Comparable d(b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getOverlayId());
    }

    public final void e() {
        this.slots.clear();
        this.drawOrder.clear();
    }

    public final void f(long id) {
        b bVarRemove = this.slots.remove(Long.valueOf(id));
        if (bVarRemove == null) {
            return;
        }
        g(bVarRemove.getTextureId());
        bVarRemove.m(0);
    }

    public final void g(int textureId) {
        if (textureId == 0) {
            return;
        }
        GLES20.glDeleteTextures(1, new int[]{textureId}, 0);
    }

    public final void h(@NotNull Function5<? super Integer, ? super Float, ? super Float, ? super Float, ? super Matrix, Unit> block) {
        Function5<? super Integer, ? super Float, ? super Float, ? super Float, ? super Matrix, Unit> function5;
        Intrinsics.checkNotNullParameter(block, "block");
        int size = this.drawOrder.size();
        int i = 0;
        while (i < size) {
            b bVar = this.drawOrder.get(i);
            Intrinsics.checkNotNullExpressionValue(bVar, "get(...)");
            b bVar2 = bVar;
            if (bVar2.getTextureId() != 0) {
                function5 = block;
                function5.invoke(Integer.valueOf(bVar2.getTextureId()), Float.valueOf(bVar2.getAlpha()), Float.valueOf(bVar2.getChildWidthPx()), Float.valueOf(bVar2.getChildHeightPx()), bVar2.getHostMatrix());
            } else {
                function5 = block;
            }
            i++;
            block = function5;
        }
    }

    public final boolean i() {
        int size = this.drawOrder.size();
        for (int i = 0; i < size; i++) {
            if (this.drawOrder.get(i).getTextureId() != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        return this.pending != null;
    }

    public final void k() {
        this.drawOrder.clear();
        this.drawOrder.addAll(this.slots.values());
        CollectionsKt.sortWith(this.drawOrder, e);
    }

    public final void l() {
        List<un5> list = this.pending;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Bitmap bitmap = ((un5) it.next()).getBitmap();
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
        this.pending = null;
        for (b bVar : this.slots.values()) {
            Intrinsics.checkNotNullExpressionValue(bVar, "next(...)");
            b bVar2 = bVar;
            g(bVar2.getTextureId());
            bVar2.m(0);
        }
        this.slots.clear();
        this.drawOrder.clear();
    }

    public final void m(@NotNull List<un5> incoming) {
        Intrinsics.checkNotNullParameter(incoming, "incoming");
        List<un5> list = this.pending;
        if (list == null) {
            this.pending = incoming;
            return;
        }
        HashMap map = new HashMap(list.size());
        for (un5 un5Var : list) {
            map.put(Long.valueOf(un5Var.getOverlayId()), un5Var);
        }
        ArrayList arrayList = new ArrayList(incoming.size());
        ArrayList arrayList2 = new ArrayList(incoming.size());
        for (un5 un5VarH : incoming) {
            Bitmap bitmap = un5VarH.getBitmap();
            if (bitmap == null) {
                un5 un5Var2 = (un5) map.get(Long.valueOf(un5VarH.getOverlayId()));
                bitmap = un5Var2 != null ? un5Var2.getBitmap() : null;
            }
            if (bitmap != null) {
                arrayList2.add(bitmap);
            }
            if (bitmap != un5VarH.getBitmap()) {
                un5VarH = un5VarH.h(bitmap);
            }
            arrayList.add(un5VarH);
        }
        Iterator<un5> it = list.iterator();
        while (it.hasNext()) {
            Bitmap bitmap2 = it.next().getBitmap();
            if (bitmap2 != null) {
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (((Bitmap) it2.next()) == bitmap2) {
                            break;
                        }
                    }
                }
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
            }
        }
        this.pending = arrayList;
    }

    public final void n() {
        List<un5> list = this.pending;
        if (list == null) {
            return;
        }
        this.pending = null;
        HashSet hashSet = new HashSet(list.size());
        for (un5 un5Var : list) {
            hashSet.add(Long.valueOf(un5Var.getOverlayId()));
            LinkedHashMap<Long, b> linkedHashMap = this.slots;
            Long lValueOf = Long.valueOf(un5Var.getOverlayId());
            b bVar = linkedHashMap.get(lValueOf);
            if (bVar == null) {
                b bVar2 = new b(un5Var.getOverlayId(), 0, 0, 0.0f, 0.0f, 0.0f, null, 126, null);
                linkedHashMap.put(lValueOf, bVar2);
                bVar = bVar2;
            }
            b bVar3 = bVar;
            bVar3.l(un5Var.getLayerZ());
            bVar3.h(un5Var.getAlpha());
            bVar3.j(un5Var.getChildWidthPx());
            bVar3.i(un5Var.getChildHeightPx());
            bVar3.k(un5Var.getHostMatrix());
            Bitmap bitmap = un5Var.getBitmap();
            if (bitmap != null) {
                if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
                    tho.b("DepthTopStaticSprites", "top sprite bitmap unusable overlayId=" + un5Var.getOverlayId());
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    f(un5Var.getOverlayId());
                } else {
                    if (bVar3.getTextureId() == 0) {
                        bVar3.m(wm5.a.a());
                    }
                    GLES20.glBindTexture(3553, bVar3.getTextureId());
                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                    GLES20.glBindTexture(3553, 0);
                    bitmap.recycle();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Long l : this.slots.keySet()) {
            Intrinsics.checkNotNullExpressionValue(l, "next(...)");
            long jLongValue = l.longValue();
            if (!hashSet.contains(Long.valueOf(jLongValue))) {
                arrayList.add(Long.valueOf(jLongValue));
            }
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            f(((Number) next).longValue());
        }
        k();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u000f\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e\"\u0004\b!\u0010 R\"\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b\"\u0010 R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010#\u001a\u0004\b\u001c\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/yn5$b;", "", "", "overlayId", "", "textureId", "layerZ", "", "alpha", "childWidthPx", "childHeightPx", "Landroid/graphics/Matrix;", "hostMatrix", "<init>", "(JIIFFFLandroid/graphics/Matrix;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "f", "()J", "b", "I", "g", "()I", CmcdData.OBJECT_TYPE_MANIFEST, "(I)V", "c", "e", CmcdData.STREAM_TYPE_LIVE, "d", UserInfo.SEX_FEMALE, "()F", CmcdData.STREAMING_FORMAT_HLS, "(F)V", "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Matrix;", "()Landroid/graphics/Matrix;", "k", "(Landroid/graphics/Matrix;)V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final long overlayId;

        /* renamed from: b, reason: from kotlin metadata */
        public int textureId;

        /* renamed from: c, reason: from kotlin metadata */
        public int layerZ;

        /* renamed from: d, reason: from kotlin metadata */
        public float alpha;

        /* renamed from: e, reason: from kotlin metadata */
        public float childWidthPx;

        /* renamed from: f, reason: from kotlin metadata */
        public float childHeightPx;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public Matrix hostMatrix;

        public b(long j, int i, int i2, float f, float f2, float f3, @NotNull Matrix hostMatrix) {
            Intrinsics.checkNotNullParameter(hostMatrix, "hostMatrix");
            this.overlayId = j;
            this.textureId = i;
            this.layerZ = i2;
            this.alpha = f;
            this.childWidthPx = f2;
            this.childHeightPx = f3;
            this.hostMatrix = hostMatrix;
        }

        /* renamed from: a, reason: from getter */
        public final float getAlpha() {
            return this.alpha;
        }

        /* renamed from: b, reason: from getter */
        public final float getChildHeightPx() {
            return this.childHeightPx;
        }

        /* renamed from: c, reason: from getter */
        public final float getChildWidthPx() {
            return this.childWidthPx;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Matrix getHostMatrix() {
            return this.hostMatrix;
        }

        /* renamed from: e, reason: from getter */
        public final int getLayerZ() {
            return this.layerZ;
        }

        /* renamed from: f, reason: from getter */
        public final long getOverlayId() {
            return this.overlayId;
        }

        /* renamed from: g, reason: from getter */
        public final int getTextureId() {
            return this.textureId;
        }

        public final void h(float f) {
            this.alpha = f;
        }

        public final void i(float f) {
            this.childHeightPx = f;
        }

        public final void j(float f) {
            this.childWidthPx = f;
        }

        public final void k(@NotNull Matrix matrix) {
            Intrinsics.checkNotNullParameter(matrix, "<set-?>");
            this.hostMatrix = matrix;
        }

        public final void l(int i) {
            this.layerZ = i;
        }

        public final void m(int i) {
            this.textureId = i;
        }

        public /* synthetic */ b(long j, int i, int i2, float f, float f2, float f3, Matrix matrix, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? 1.0f : f, (i3 & 16) != 0 ? 0.0f : f2, (i3 & 32) != 0 ? 0.0f : f3, (i3 & 64) != 0 ? new Matrix() : matrix);
        }
    }
}
