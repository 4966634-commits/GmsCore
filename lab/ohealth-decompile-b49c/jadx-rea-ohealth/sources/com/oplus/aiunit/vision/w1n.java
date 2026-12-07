package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.motion.widget.Key;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateStickerSnapshotState;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000bJ5\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014JU\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u0004\u0018\u00010\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/w1n;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/qel;", "items", "", "packRoot", "Lcom/oplus/aiunit/vision/x1n;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Ljava/lang/String;)Lcom/oplus/aiunit/vision/x1n;", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateStickerSnapshotState;", "states", "b", "id", "path", "", "index", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "", "scale", Key.ROTATION, "centerX", "centerY", "Lcom/oplus/aiunit/vision/hfl;", "c", "(Ljava/lang/String;Ljava/lang/String;FFFFLjava/lang/String;I)Lcom/oplus/aiunit/vision/hfl;", "snapshots", "e", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/x1n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateStickerContentLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateStickerContentLoader.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateStickerContentLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1583#2,11:133\n1878#2,2:144\n1880#2:147\n1594#2:148\n1583#2,11:149\n1878#2,2:160\n1880#2:163\n1594#2:164\n1#3:146\n1#3:162\n1#3:165\n*S KotlinDebug\n*F\n+ 1 TemplateStickerContentLoader.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateStickerContentLoader\n*L\n28#1:133,11\n28#1:144,2\n28#1:147\n28#1:148\n48#1:149,11\n48#1:160,2\n48#1:163\n48#1:164\n28#1:146\n48#1:162\n*E\n"})
/* loaded from: classes2.dex */
public final class w1n {

    @NotNull
    public static final w1n a = new w1n();

    @Nullable
    public final TemplateStickerLayer a(@NotNull List<StickerContentItem> items, @Nullable String packRoot) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StickerContentItem stickerContentItem = (StickerContentItem) obj;
            String str = packRoot;
            StickerSnapshot stickerSnapshotC = a.c(stickerContentItem.getId(), stickerContentItem.getPath(), stickerContentItem.getScale(), stickerContentItem.getRotation(), stickerContentItem.getCenterX(), stickerContentItem.getCenterY(), str, i);
            if (stickerSnapshotC != null) {
                arrayList.add(stickerSnapshotC);
            }
            packRoot = str;
            i = i2;
        }
        return e(arrayList);
    }

    @Nullable
    public final TemplateStickerLayer b(@NotNull List<TemplateStickerSnapshotState> states, @Nullable String packRoot) {
        Intrinsics.checkNotNullParameter(states, "states");
        if (states.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : states) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateStickerSnapshotState templateStickerSnapshotState = (TemplateStickerSnapshotState) obj;
            String str = packRoot;
            StickerSnapshot stickerSnapshotC = a.c(templateStickerSnapshotState.getId(), templateStickerSnapshotState.getPath(), templateStickerSnapshotState.getScale(), templateStickerSnapshotState.getRotation(), templateStickerSnapshotState.getCenterX(), templateStickerSnapshotState.getCenterY(), str, i);
            if (stickerSnapshotC != null) {
                arrayList.add(stickerSnapshotC);
            }
            packRoot = str;
            i = i2;
        }
        return e(arrayList);
    }

    public final StickerSnapshot c(String id, String path, float scale, float rotation, float centerX, float centerY, String packRoot, int index) {
        Object objM4889constructorimpl;
        String strD = d(id, path, packRoot, index);
        if (strD == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(strD));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        Bitmap bitmap = (Bitmap) objM4889constructorimpl;
        if (bitmap != null) {
            return new StickerSnapshot(id, strD, bitmap, scale, rotation, centerX, centerY);
        }
        hnp.g("TemplateStickerContentLoader", "sticker decode failed id=" + id + " path=" + strD);
        return null;
    }

    @Nullable
    public final String d(@NotNull String id, @Nullable String path, @Nullable String packRoot, int index) {
        String name;
        String absolutePath;
        String absolutePath2;
        Intrinsics.checkNotNullParameter(id, "id");
        String strO = pym.a.o(path, packRoot);
        if (strO != null && !StringsKt.contains$default((CharSequence) strO, (CharSequence) "://", false, 2, (Object) null)) {
            return strO;
        }
        if (path != null && !StringsKt.isBlank(path)) {
            File file = new File(path);
            if (file.isFile() && file.exists()) {
                return file.getAbsolutePath();
            }
        }
        if (packRoot != null && !StringsKt.isBlank(packRoot)) {
            if (path == null || (name = new File(path).getName()) == null || StringsKt.isBlank(name)) {
                name = null;
            }
            if (name != null && !StringsKt.isBlank(name)) {
                File file2 = new File(q1n.a.k(packRoot), name);
                if (!file2.isFile()) {
                    file2 = null;
                }
                if (file2 != null && (absolutePath2 = file2.getAbsolutePath()) != null) {
                    return absolutePath2;
                }
            }
            if (index >= 0) {
                File fileO = q1n.a.o(packRoot, index);
                if (!fileO.isFile()) {
                    fileO = null;
                }
                if (fileO != null && (absolutePath = fileO.getAbsolutePath()) != null) {
                    return absolutePath;
                }
            }
            hnp.g("TemplateStickerContentLoader", "sticker path unresolved id=" + id + " path=" + path + " index=" + index + " packRoot=" + packRoot);
        }
        return null;
    }

    public final TemplateStickerLayer e(List<StickerSnapshot> snapshots) {
        if (snapshots.isEmpty()) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return new TemplateStickerLayer(bitmapCreateBitmap, snapshots);
    }
}
