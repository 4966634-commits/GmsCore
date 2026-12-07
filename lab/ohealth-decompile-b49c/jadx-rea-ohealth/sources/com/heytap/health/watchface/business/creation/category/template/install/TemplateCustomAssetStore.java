package com.heytap.health.watchface.business.creation.category.template.install;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateCustomAssetStore;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.f3n;
import com.oplus.aiunit.vision.fom;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.k3n;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.q1n;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u001aJ=\u0010\"\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J3\u0010'\u001a\u0004\u0018\u00010\u00042\b\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J9\u0010)\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b)\u0010*J+\u0010+\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b+\u0010,J+\u0010-\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b-\u0010,J\u0019\u0010/\u001a\u00020\u00132\b\u0010.\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\u00132\b\u0010.\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b1\u00100J)\u00102\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b2\u00103J5\u00105\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00042\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b5\u00106J5\u00107\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00042\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b7\u00106J)\u0010:\u001a\u0004\u0018\u00010\u00172\u0016\u00109\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000408\"\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b:\u0010;J)\u0010<\u001a\u0004\u0018\u00010\u00172\u0016\u00109\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000408\"\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b<\u0010;J\u0019\u0010>\u001a\u0004\u0018\u00010\u00172\u0006\u0010=\u001a\u00020\u0004H\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\u00132\u0006\u0010A\u001a\u00020@2\u0006\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u00132\u0006\u0010D\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\u00132\u0006\u0010D\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\bG\u0010FJ3\u0010J\u001a\u00020\u00132\u0006\u0010D\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u00172\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00130HH\u0002¢\u0006\u0004\bJ\u0010KJ\u0013\u0010L\u001a\u00020\u0013*\u00020\u0017H\u0002¢\u0006\u0004\bL\u00100J\u0013\u0010M\u001a\u00020\u0013*\u00020\u0017H\u0002¢\u0006\u0004\bM\u00100J\u0017\u0010P\u001a\u00020N2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0004H\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010W\u001a\u00020V2\u0006\u0010U\u001a\u00020\u0004H\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020V2\u0006\u0010U\u001a\u00020\u0004H\u0002¢\u0006\u0004\bY\u0010X¨\u0006Z"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateCustomAssetStore;", "", "<init>", "()V", "", "packagedRootDir", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "editableWorkspaceRoot", "y", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "C", "packRoot", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "k", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "item", "", "x", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "key", "Ljava/io/File;", "targetDir", "G", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/io/File;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "index", "N", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "M", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "J", "K", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;I)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", Constant.SOURCE_PATH, TypedValues.AttributesType.S_TARGET, "label", "D", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/io/File;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Q", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;)Ljava/io/File;", "P", "file", "r", "(Ljava/io/File;)Z", CmcdData.STREAMING_FORMAT_SS, ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;", "extraStill", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;", "H", "", "paths", CmcdData.OBJECT_TYPE_MANIFEST, "([Ljava/lang/String;)Ljava/io/File;", "o", ResourcesUtil.ResourceType.RAW, "R", "(Ljava/lang/String;)Ljava/io/File;", "Landroid/graphics/Bitmap;", "bitmap", "S", "(Landroid/graphics/Bitmap;Ljava/io/File;)Z", "source", "g", "(Ljava/io/File;Ljava/io/File;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Function1;", "validate", "f", "(Ljava/io/File;Ljava/io/File;Lkotlin/jvm/functions/Function1;)Z", "q", "t", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "mediaType", UserInfo.SEX_OTHER, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "path", "u", "(Ljava/lang/String;)Z", "message", "", "v", "(Ljava/lang/String;)V", "w", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateCustomAssetStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateCustomAssetStore.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateCustomAssetStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,699:1\n1573#2:700\n1604#2,4:701\n1573#2:705\n1604#2,4:706\n1573#2:710\n1604#2,4:711\n1999#2,14:719\n1999#2,14:736\n1#3:715\n3829#4:716\n4344#4,2:717\n3829#4:733\n4344#4,2:734\n183#5,2:750\n183#5,2:752\n*S KotlinDebug\n*F\n+ 1 TemplateCustomAssetStore.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateCustomAssetStore\n*L\n80#1:700\n80#1:701,4\n111#1:705\n111#1:706,4\n157#1:710\n157#1:711,4\n511#1:719,14\n538#1:736,14\n506#1:716\n506#1:717,2\n533#1:733\n533#1:734,2\n607#1:750,2\n614#1:752,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateCustomAssetStore {

    @NotNull
    public static final TemplateCustomAssetStore a = new TemplateCustomAssetStore();

    public static /* synthetic */ String B(TemplateCustomAssetStore templateCustomAssetStore, TemplateImageItem templateImageItem, File file, String str, File file2, int i, Object obj) {
        if ((i & 8) != 0) {
            file2 = null;
        }
        return templateCustomAssetStore.A(templateImageItem, file, str, file2);
    }

    public static /* synthetic */ String I(TemplateCustomAssetStore templateCustomAssetStore, TemplateImageItem templateImageItem, File file, String str, File file2, int i, Object obj) {
        if ((i & 8) != 0) {
            file2 = null;
        }
        return templateCustomAssetStore.H(templateImageItem, file, str, file2);
    }

    public static /* synthetic */ TemplateImageItem L(TemplateCustomAssetStore templateCustomAssetStore, TemplateImageItem templateImageItem, String str, File file, String str2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i2 & 16) != 0) {
            i = 0;
        }
        return templateCustomAssetStore.K(templateImageItem, str, file, str3, i);
    }

    public static final boolean h(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return a.q(it);
    }

    public static final boolean j(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return a.t(it);
    }

    public static final boolean n(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !StringsKt.isBlank(it);
    }

    public static final boolean p(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !StringsKt.isBlank(it);
    }

    public static /* synthetic */ List z(TemplateCustomAssetStore templateCustomAssetStore, String str, List list, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return templateCustomAssetStore.y(str, list, str2);
    }

    public final String A(TemplateImageItem item, File target, String key, File extraStill) {
        File fileM = m(item.getDofBitmapPath(), extraStill != null ? extraStill.getAbsolutePath() : null);
        if (fileM == null || !g(fileM, target)) {
            return null;
        }
        v("persist dof(file) key=" + key + " from=" + fileM.getAbsolutePath());
        return target.getAbsolutePath();
    }

    @NotNull
    public final List<TemplateImageItem> C(@Nullable String packagedRootDir, @NotNull List<TemplateImageItem> items, @Nullable String editableWorkspaceRoot) throws IOException {
        String str;
        String str2;
        TemplateImageItem templateImageItemG;
        Intrinsics.checkNotNullParameter(items, "items");
        if (packagedRootDir == null || StringsKt.isBlank(packagedRootDir) || items.isEmpty()) {
            return items;
        }
        File fileK = q1n.a.k(packagedRootDir);
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            if (templateImageItem.getLocked()) {
                str = packagedRootDir;
                str2 = editableWorkspaceRoot;
            } else {
                String strJ = q1n.a.J(templateImageItem, i);
                if (templateImageItem.isVideoType()) {
                    str = packagedRootDir;
                    str2 = editableWorkspaceRoot;
                    templateImageItemG = a.N(templateImageItem, i, strJ, str, fileK, str2);
                } else {
                    str = packagedRootDir;
                    str2 = editableWorkspaceRoot;
                    templateImageItemG = a.G(templateImageItem, strJ, fileK);
                }
                templateImageItem = templateImageItemG;
            }
            arrayList.add(templateImageItem);
            packagedRootDir = str;
            editableWorkspaceRoot = str2;
            i = i2;
        }
        return l(packagedRootDir, arrayList);
    }

    public final String D(String sourcePath, File target, String key, String label) {
        File fileO = o(sourcePath);
        if (fileO == null) {
            w("persist " + label + " skip key=" + key + " source missing path=" + sourcePath);
            return null;
        }
        if (i(fileO, target)) {
            v("persist " + label + " key=" + key + " -> " + target.getAbsolutePath());
            return target.getAbsolutePath();
        }
        w("persist " + label + " copy failed key=" + key + " from=" + fileO.getAbsolutePath());
        return null;
    }

    public final String E(TemplateImageItem item, File target, String key) {
        File fileM = m(item.getSourceUri(), item.getUserImagePath());
        if (fileM != null && g(fileM, target)) {
            v("persist origin(file) key=" + key + " from=" + fileM.getAbsolutePath());
            return target.getAbsolutePath();
        }
        Bitmap origin = item.getOrigin();
        if (origin != null) {
            if (origin.isRecycled()) {
                origin = null;
            }
            if (origin != null) {
                TemplateCustomAssetStore templateCustomAssetStore = a;
                if (templateCustomAssetStore.S(origin, target)) {
                    templateCustomAssetStore.v("persist origin(bitmap) key=" + key + " -> " + target.getAbsolutePath());
                    return target.getAbsolutePath();
                }
                templateCustomAssetStore.w("persist origin(bitmap) failed key=" + key);
            }
        }
        w("persist origin miss key=" + key + " sourceUri=" + item.getSourceUri() + " user=" + item.getUserImagePath());
        return null;
    }

    public final TemplateImageItem F(TemplateImageItem item, int index, String key, File targetDir, String editableWorkspaceRoot) {
        if (!item.getCutoutEnabled() && !item.getDofEnabled() && !item.getStrokeParams().getEnabled()) {
            String videoFusedUri = item.getVideoFusedUri();
            return (videoFusedUri == null || StringsKt.isBlank(videoFusedUri)) ? item : TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -524289, 3, null);
        }
        File file = new File(targetDir, "portrait_video_" + key + ".mp4");
        File fileP = P(item, index, editableWorkspaceRoot);
        if (fileP == null) {
            w("persist portrait miss key=" + key + " cutout=" + item.getCutoutEnabled() + " dof=" + item.getDofEnabled() + " stroke=" + item.getStrokeParams().getEnabled() + " path=" + item.getVideoFusedUri());
            return item;
        }
        if (i(fileP, file)) {
            v("persist portrait key=" + key + " -> " + file.getAbsolutePath());
            return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, file.getAbsolutePath(), null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -524289, 3, null);
        }
        w("persist portrait copy failed key=" + key + " from=" + fileP.getAbsolutePath());
        return item;
    }

    public final TemplateImageItem G(TemplateImageItem item, String key, File targetDir) {
        String strE;
        if (item.getUserImageReplaced()) {
            strE = E(item, new File(targetDir, "src_" + key + ".png"), key);
        } else {
            strE = null;
        }
        String sourceUri = strE;
        String strB = B(this, item, new File(targetDir, "dof_" + key + ".png"), key, null, 8, null);
        String strI = I(this, item, new File(targetDir, "stroke_border_" + key + ".png"), key, null, 8, null);
        if (sourceUri == null && strB == null && strI == null) {
            return item;
        }
        if (sourceUri == null) {
            sourceUri = item.getSourceUri();
        }
        String str = sourceUri;
        if (strB == null) {
            strB = item.getDofBitmapPath();
        }
        String str2 = strB;
        if (strI == null) {
            strI = item.getBorderDofBitmapPath();
        }
        return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, str, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, str2, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, strI, null, null, null, null, -4194305, -536875009, 3, null);
    }

    public final String H(TemplateImageItem item, File target, String key, File extraStill) {
        if (!item.getStrokeParams().getEnabled()) {
            return null;
        }
        File fileM = m(item.getBorderDofBitmapPath(), extraStill != null ? extraStill.getAbsolutePath() : null);
        if (fileM != null) {
            if (g(fileM, target)) {
                v("persist strokeBorder(file) key=" + key + " from=" + fileM.getAbsolutePath());
                return target.getAbsolutePath();
            }
            w("persist strokeBorder(file) failed key=" + key + " from=" + fileM.getAbsolutePath());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem J(TemplateImageItem item, String key, File targetDir) {
        String str;
        File fileM = m(item.getCover());
        if (fileM == null) {
            w("persist video cover miss key=" + key + " cover=" + item.getCover() + " keep as-is");
            return item;
        }
        String extension = FilesKt.getExtension(fileM);
        if (StringsKt.isBlank(extension)) {
            extension = null;
        }
        if (extension != null) {
            String lowerCase = extension.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                str = "." + lowerCase;
                if (str == null) {
                    str = ".jpg";
                }
            }
        }
        File file = new File(targetDir, "src_" + key + str);
        if (g(fileM, file)) {
            v("persist video cover key=" + key + " -> " + file.getAbsolutePath());
            return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, file.getAbsolutePath(), false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -8388609, -1, 3, null);
        }
        w("persist video cover copy failed key=" + key + " from=" + fileM.getAbsolutePath());
        return item;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x04d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem K(TemplateImageItem item, String key, File targetDir, String editableWorkspaceRoot, int index) {
        TemplateImageItem templateImageItem;
        File fileW;
        String str;
        TemplateImageItem templateImageItemCopy$default;
        String str2;
        TemplateImageItem templateImageItem2;
        String str3;
        String strA = null;
        if (editableWorkspaceRoot == null) {
            templateImageItem = item;
            fileW = null;
        } else {
            String str4 = !StringsKt.isBlank(editableWorkspaceRoot) ? editableWorkspaceRoot : null;
            if (str4 != null) {
                q1n q1nVar = q1n.a;
                templateImageItem = item;
                fileW = q1nVar.w(str4, q1nVar.C(templateImageItem, index));
            }
        }
        if (templateImageItem.getDofEnabled() || templateImageItem.getCutoutEnabled()) {
            String strD = D(templateImageItem.getVideoMaskUri(), new File(targetDir, "mask_video_" + key + ".mp4"), key, "mask");
            if (strD != null) {
                str = ".mp4";
                templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, strD, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -131073, 3, null);
            } else {
                str = ".mp4";
                templateImageItemCopy$default = item;
            }
        }
        if (item.getStrokeParams().getEnabled()) {
            String strD2 = D(item.getVideoStrokeMaskUri(), new File(targetDir, "stroke_mask_video_" + key + str), key, "strokeMask");
            if (strD2 != null) {
                str2 = ".png";
                templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, strD2, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -262145, 3, null);
            } else {
                str2 = ".png";
            }
            TemplateImageItem templateImageItemCopy$default2 = templateImageItemCopy$default;
            String strD3 = D(item.getStrokeBlackSourceVideoPath(), new File(targetDir, "black_source_video_" + key + str), key, "blackSource");
            if (strD3 != null) {
                templateImageItemCopy$default2 = TemplateImageItem.copy$default(templateImageItemCopy$default2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, strD3, null, null, -1, Integer.MAX_VALUE, 3, null);
            }
            TemplateImageItem templateImageItemCopy$default3 = templateImageItemCopy$default2;
            File fileM = m(item.getStrokeCoverImagePath());
            File file = new File(targetDir, "stroke_cover_" + key + str2);
            if (fileM != null && g(fileM, file)) {
                v("persist strokeCover key=" + key + " -> " + file.getAbsolutePath());
                templateImageItemCopy$default3 = TemplateImageItem.copy$default(templateImageItemCopy$default3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, file.getAbsolutePath(), null, null, null, -1, -1073741825, 3, null);
            }
            TemplateImageItem templateImageItem3 = templateImageItemCopy$default3;
            String strH = H(templateImageItem3, new File(targetDir, "stroke_border_" + key + str2), key, fileW != null ? new File(fileW, "template_matting_outline.png") : null);
            if (strH == null) {
                w("persist strokeBorder miss key=" + key + " path=" + templateImageItem3.getBorderDofBitmapPath());
                templateImageItem2 = templateImageItem3;
                if (!item.getDofEnabled() || item.getCutoutEnabled()) {
                    strA = A(templateImageItem2, new File(targetDir, "dof_" + key + str2), key, fileW != null ? new File(fileW, "template_matting_fg.png") : null);
                }
                str3 = strA;
                if (str3 == null) {
                    return TemplateImageItem.copy$default(templateImageItem2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, str3, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -4097, 3, null);
                }
                if (!templateImageItem2.getDofEnabled() && !templateImageItem2.getCutoutEnabled()) {
                    return templateImageItem2;
                }
                w("persist dof miss key=" + key + " dofEnabled=" + templateImageItem2.getDofEnabled() + " cutoutEnabled=" + templateImageItem2.getCutoutEnabled() + " path=" + templateImageItem2.getDofBitmapPath());
                return templateImageItem2;
            }
            templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItem3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, strH, null, null, null, null, -1, -536870913, 3, null);
        } else {
            str2 = ".png";
        }
        templateImageItem2 = templateImageItemCopy$default;
        if (!item.getDofEnabled()) {
            strA = A(templateImageItem2, new File(targetDir, "dof_" + key + str2), key, fileW != null ? new File(fileW, "template_matting_fg.png") : null);
        }
        str3 = strA;
        if (str3 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem M(TemplateImageItem item, int index, String packRoot) {
        File fileR;
        if (!f3n.a.b(item)) {
            return item;
        }
        File fileI = q1n.a.i(packRoot, index, "bg");
        File parentFile = fileI.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        String bgPath = item.getBgPath();
        if (bgPath == null) {
            fileR = null;
        } else {
            if (StringsKt.isBlank(bgPath)) {
                bgPath = null;
            }
            if (bgPath != null) {
                fileR = R(bgPath);
            }
        }
        if (fileR != null && q(fileR) && Intrinsics.areEqual(fileR.getAbsolutePath(), fileI.getAbsolutePath())) {
            return item;
        }
        File fileM = m(item.getBgPath());
        if (fileM != null) {
            TemplateCustomAssetStore templateCustomAssetStore = a;
            String absolutePath = fileM.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            if (templateCustomAssetStore.u(absolutePath)) {
                fileM = null;
            }
        }
        if (fileM != null && g(fileM, fileI)) {
            v("persist video shade bg copy index=" + index + " -> " + fileI.getAbsolutePath());
            return TemplateImageItem.copy$default(item, fileI.getAbsolutePath(), null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -2, -1, 3, null);
        }
        Integer numValueOf = item.getBgShadeNotTint() ? Integer.valueOf(fom.a.i(item)) : otm.a.c(item.getBgColor());
        String strD = numValueOf != null ? fom.d(fom.a, item, numValueOf.intValue(), fileI.getParent(), packRoot, null, null, fileI, 48, null) : null;
        if (strD != null && !StringsKt.isBlank(strD) && q(fileI)) {
            v("persist video shade bg bake index=" + index + " -> " + strD);
            return TemplateImageItem.copy$default(item, strD, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -2, -1, 3, null);
        }
        if (q(fileI)) {
            v("persist video shade bg reuse index=" + index + " -> " + fileI.getAbsolutePath());
            return TemplateImageItem.copy$default(item, fileI.getAbsolutePath(), null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -2, -1, 3, null);
        }
        w("persist video shade bg miss index=" + index + " bgPath=" + item.getBgPath());
        return item;
    }

    public final TemplateImageItem N(TemplateImageItem item, int index, String key, String packRoot, File targetDir, String editableWorkspaceRoot) {
        TemplateImageItem templateImageItemCopy$default;
        File file = new File(targetDir, "video_" + key + ".mp4");
        File fileQ = Q(item, index, editableWorkspaceRoot);
        if (fileQ == null) {
            w("persist video miss key=" + key + " sourceUri=" + item.getSourceUri() + " cover=" + item.getCover());
        } else {
            if (i(fileQ, file)) {
                v("persist video key=" + key + " -> " + file.getAbsolutePath());
                templateImageItemCopy$default = TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, file.getAbsolutePath(), null, false, null, file.getAbsolutePath(), true, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, O(item.getMediaType()), null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -205520897, -65537, 3, null);
                TemplateImageItem templateImageItemF = F(J(templateImageItemCopy$default, key, targetDir), index, key, targetDir, editableWorkspaceRoot);
                TemplateCustomAssetStore templateCustomAssetStore = a;
                return templateCustomAssetStore.M(templateCustomAssetStore.K(templateImageItemF, key, targetDir, editableWorkspaceRoot, index), index, packRoot);
            }
            w("persist video copy failed key=" + key + " from=" + fileQ.getAbsolutePath());
        }
        templateImageItemCopy$default = item;
        TemplateImageItem templateImageItemF2 = F(J(templateImageItemCopy$default, key, targetDir), index, key, targetDir, editableWorkspaceRoot);
        TemplateCustomAssetStore templateCustomAssetStore2 = a;
        return templateCustomAssetStore2.M(templateCustomAssetStore2.K(templateImageItemF2, key, targetDir, editableWorkspaceRoot, index), index, packRoot);
    }

    public final TemplateSlotMediaType O(TemplateSlotMediaType mediaType) {
        if (!mediaType.isVideoLike()) {
            mediaType = null;
        }
        return mediaType == null ? TemplateSlotMediaType.VIDEO : mediaType;
    }

    public final File P(TemplateImageItem item, int index, String editableWorkspaceRoot) {
        Object next;
        File fileO = o(item.getVideoFusedUri());
        if (fileO != null && a.s(fileO)) {
            return fileO;
        }
        if (editableWorkspaceRoot != null && !StringsKt.isBlank(editableWorkspaceRoot)) {
            q1n q1nVar = q1n.a;
            String strC = q1nVar.C(item, index);
            File fileD = q1nVar.D(editableWorkspaceRoot, strC, d.INSTANCE.e(strC), Integer.valueOf(index));
            if (fileD != null) {
                if (!a.s(fileD)) {
                    fileD = null;
                }
                if (fileD != null) {
                    return fileD;
                }
            }
            File[] fileArrListFiles = q1nVar.w(editableWorkspaceRoot, strC).listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt.startsWith(name, "template_fused_video_", true)) {
                            String name2 = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            if (StringsKt.endsWith(name2, ".mp4", true)) {
                                arrayList.add(file);
                            }
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long jLastModified = ((File) next).lastModified();
                        do {
                            Object next2 = it.next();
                            long jLastModified2 = ((File) next2).lastModified();
                            if (jLastModified < jLastModified2) {
                                next = next2;
                                jLastModified = jLastModified2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                File file2 = (File) next;
                if (file2 != null && a.s(file2)) {
                    return file2;
                }
            }
        }
        return null;
    }

    public final File Q(TemplateImageItem item, int index, String editableWorkspaceRoot) {
        Object next;
        File fileO = o(item.getSourceUri(), item.getUserImagePath());
        if (fileO != null) {
            return fileO;
        }
        if (editableWorkspaceRoot != null && !StringsKt.isBlank(editableWorkspaceRoot)) {
            q1n q1nVar = q1n.a;
            String strC = q1nVar.C(item, index);
            File fileD = q1nVar.D(editableWorkspaceRoot, strC, "template_trim_" + strC + ".mp4", Integer.valueOf(index));
            if (fileD != null) {
                if (!a.t(fileD)) {
                    fileD = null;
                }
                if (fileD != null) {
                    return fileD;
                }
            }
            File[] fileArrListFiles = q1nVar.w(editableWorkspaceRoot, strC).listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt.startsWith(name, "template_trim_", true)) {
                            String name2 = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            if (StringsKt.endsWith(name2, ".mp4", true)) {
                                arrayList.add(file);
                            }
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long jLastModified = ((File) next).lastModified();
                        do {
                            Object next2 = it.next();
                            long jLastModified2 = ((File) next2).lastModified();
                            if (jLastModified < jLastModified2) {
                                next = next2;
                                jLastModified = jLastModified2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                File file2 = (File) next;
                if (file2 != null && a.t(file2)) {
                    return file2;
                }
            }
        }
        return null;
    }

    public final File R(String raw) {
        String string = StringsKt.trim((CharSequence) raw).toString();
        if (StringsKt.startsWith$default(string, "content://", false, 2, (Object) null)) {
            return null;
        }
        if (!StringsKt.startsWith$default(string, "file://", false, 2, (Object) null)) {
            return new File(string);
        }
        String path = Uri.parse(string).getPath();
        if (path != null) {
            if (StringsKt.isBlank(path)) {
                path = null;
            }
            if (path != null) {
                return new File(path);
            }
        }
        return null;
    }

    public final boolean S(Bitmap bitmap, File target) {
        Object objM4889constructorimpl;
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(target.getParentFile(), target.getName() + ".tmp");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (file.exists()) {
                file.delete();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                boolean z = false;
                if (q(file) && ((!target.exists() || target.delete()) && file.renameTo(target) && q(target))) {
                    z = true;
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(z));
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            a.w("writeBitmap failed target=" + target.getAbsolutePath() + " " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = Boolean.FALSE;
        }
        Boolean bool = (Boolean) objM4889constructorimpl;
        bool.getClass();
        if (file.exists()) {
            file.delete();
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(File source, File target, Function1<? super File, Boolean> validate) {
        Object objM4889constructorimpl;
        File file;
        Throwable th;
        Object objM4889constructorimpl2;
        Throwable thM4892exceptionOrNullimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(Intrinsics.areEqual(source.getCanonicalPath(), target.getCanonicalPath())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        if (((Boolean) objM4889constructorimpl).booleanValue()) {
            return validate.invoke(target).booleanValue();
        }
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file2 = new File(target.getParentFile(), target.getName() + ".tmp");
        try {
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable th3) {
                    th = th3;
                    file = source;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                    Boolean bool2 = (Boolean) objM4889constructorimpl2;
                    bool2.getClass();
                    if (file2.exists()) {
                    }
                    return bool2.booleanValue();
                }
            }
            file = source;
        } catch (Throwable th4) {
            th = th4;
            file = source;
        }
        try {
            FilesKt.copyTo$default(file, file2, true, 0, 4, null);
            boolean z = false;
            if (validate.invoke(file2).booleanValue() && ((!target.exists() || target.delete()) && file2.renameTo(target) && validate.invoke(target).booleanValue())) {
                z = true;
            }
            objM4889constructorimpl2 = Result.m4889constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th5) {
            th = th5;
            th = th;
            Result.Companion companion32 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
            if (thM4892exceptionOrNullimpl != null) {
            }
            Boolean bool22 = (Boolean) objM4889constructorimpl2;
            bool22.getClass();
            if (file2.exists()) {
            }
            return bool22.booleanValue();
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
        if (thM4892exceptionOrNullimpl != null) {
            a.w("copyFileToTargetSafely failed source=" + file.getAbsolutePath() + " target=" + target.getAbsolutePath() + " " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl2 = Boolean.FALSE;
        }
        Boolean bool222 = (Boolean) objM4889constructorimpl2;
        bool222.getClass();
        if (file2.exists()) {
            file2.delete();
        }
        return bool222.booleanValue();
    }

    public final boolean g(File source, File target) {
        return f(source, target, new Function1() { // from class: com.oplus.aiunit.vision.wom
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateCustomAssetStore.h((File) obj));
            }
        });
    }

    public final boolean i(File source, File target) {
        return f(source, target, new Function1() { // from class: com.oplus.aiunit.vision.vom
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateCustomAssetStore.j((File) obj));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<TemplateImageItem> k(@NotNull List<TemplateImageItem> items, @Nullable String editableWorkspaceRoot) {
        String str;
        TemplateImageItem templateImageItemCopy$default;
        File fileP;
        Intrinsics.checkNotNullParameter(items, "items");
        if (editableWorkspaceRoot == null || StringsKt.isBlank(editableWorkspaceRoot) || items.isEmpty()) {
            return items;
        }
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItemCopy$default2 = (TemplateImageItem) obj;
            if (templateImageItemCopy$default2.isVideoType()) {
                String sourceUri = templateImageItemCopy$default2.getSourceUri();
                if (sourceUri == null || StringsKt.isBlank(sourceUri)) {
                    TemplateCustomAssetStore templateCustomAssetStore = a;
                    File fileQ = templateCustomAssetStore.Q(templateImageItemCopy$default2, i, editableWorkspaceRoot);
                    if (fileQ != null) {
                        templateCustomAssetStore.v("enrichMissingVideo widgetId=" + templateImageItemCopy$default2.getWidgetId() + " -> " + fileQ.getAbsolutePath());
                        TemplateSlotMediaType templateSlotMediaTypeO = templateCustomAssetStore.O(templateImageItemCopy$default2.getMediaType());
                        str = " -> ";
                        templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, fileQ.getAbsolutePath(), null, false, null, fileQ.getAbsolutePath(), true, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, templateSlotMediaTypeO, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -205520897, -65537, 3, null);
                    } else {
                        str = " -> ";
                        templateImageItemCopy$default = templateImageItemCopy$default2;
                    }
                    TemplateCustomAssetStore templateCustomAssetStore2 = a;
                    if (!templateCustomAssetStore2.x(templateImageItemCopy$default) || (fileP = templateCustomAssetStore2.P(templateImageItemCopy$default, i, editableWorkspaceRoot)) == null) {
                        templateImageItemCopy$default2 = templateImageItemCopy$default;
                    } else {
                        templateCustomAssetStore2.v("enrichMissingPortrait widgetId=" + templateImageItemCopy$default2.getWidgetId() + str + fileP.getAbsolutePath());
                        templateImageItemCopy$default2 = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, fileP.getAbsolutePath(), null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -524289, 3, null);
                    }
                } else {
                    TemplateCustomAssetStore templateCustomAssetStore3 = a;
                    if (!templateCustomAssetStore3.r(templateCustomAssetStore3.R(sourceUri))) {
                    }
                }
            }
            arrayList.add(templateImageItemCopy$default2);
            i = i2;
        }
        return arrayList;
    }

    @NotNull
    public final List<TemplateImageItem> l(@Nullable String packRoot, @NotNull List<TemplateImageItem> items) throws IOException {
        String videoFusedUri;
        Intrinsics.checkNotNullParameter(items, "items");
        if (packRoot == null || StringsKt.isBlank(packRoot) || items.isEmpty()) {
            return items;
        }
        File fileK = q1n.a.k(packRoot);
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItemM = (TemplateImageItem) obj;
            if (!templateImageItemM.getLocked() && templateImageItemM.isVideoType()) {
                String strJ = q1n.a.J(templateImageItemM, i);
                String sourceUri = templateImageItemM.getSourceUri();
                if (sourceUri != null && !StringsKt.isBlank(sourceUri)) {
                    TemplateCustomAssetStore templateCustomAssetStore = a;
                    String strD = templateCustomAssetStore.D(templateImageItemM.getSourceUri(), new File(fileK, "video_" + strJ + ".mp4"), strJ, MimeTypes.BASE_TYPE_VIDEO);
                    if (strD != null) {
                        templateImageItemM = TemplateImageItem.copy$default(templateImageItemM, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, strD, null, false, null, strD, true, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, templateCustomAssetStore.O(templateImageItemM.getMediaType()), null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -205520897, -65537, 3, null);
                    }
                }
                TemplateImageItem templateImageItemCopy$default = templateImageItemM;
                if ((templateImageItemCopy$default.getCutoutEnabled() || templateImageItemCopy$default.getDofEnabled() || templateImageItemCopy$default.getStrokeParams().getEnabled()) && (videoFusedUri = templateImageItemCopy$default.getVideoFusedUri()) != null && !StringsKt.isBlank(videoFusedUri)) {
                    String strD2 = a.D(templateImageItemCopy$default.getVideoFusedUri(), new File(fileK, "portrait_video_" + strJ + ".mp4"), strJ, "portrait");
                    if (strD2 != null) {
                        templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, strD2, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -524289, 3, null);
                    }
                }
                TemplateCustomAssetStore templateCustomAssetStore2 = a;
                templateImageItemM = templateCustomAssetStore2.M(L(templateCustomAssetStore2, templateImageItemCopy$default, strJ, fileK, null, 0, 24, null), i, packRoot);
            }
            arrayList.add(templateImageItemM);
            i = i2;
        }
        return arrayList;
    }

    public final File m(String... paths) {
        Object next;
        Iterator it = SequencesKt.mapNotNull(SequencesKt.filter(SequencesKt.filterNotNull(ArraysKt.asSequence(paths)), new Function1() { // from class: com.oplus.aiunit.vision.xom
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateCustomAssetStore.n((String) obj));
            }
        }), new TemplateCustomAssetStore$firstLocalImageFile$2(this)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (a.q((File) next)) {
                break;
            }
        }
        return (File) next;
    }

    public final File o(String... paths) {
        Object next;
        Iterator it = SequencesKt.mapNotNull(SequencesKt.filter(SequencesKt.filterNotNull(ArraysKt.asSequence(paths)), new Function1() { // from class: com.oplus.aiunit.vision.uom
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateCustomAssetStore.p((String) obj));
            }
        }), new TemplateCustomAssetStore$firstLocalVideoFile$2(this)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (a.t((File) next)) {
                break;
            }
        }
        return (File) next;
    }

    public final boolean q(File file) {
        return file.exists() && file.isFile() && file.length() > 0;
    }

    public final boolean r(File file) {
        return file != null && t(file);
    }

    public final boolean s(File file) {
        return file != null && k3n.a.a(file.getAbsolutePath());
    }

    public final boolean t(File file) {
        return file.exists() && file.isFile() && file.length() > 0;
    }

    public final boolean u(String path) {
        String lowerCase = StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(path, '/', (String) null, 2, (Object) null), AbstractJsonLexerKt.STRING_ESC, (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.endsWith$default(lowerCase, ".mp4", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".webm", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".mkv", false, 2, (Object) null);
    }

    public final void v(String message) {
        try {
            Result.Companion companion = Result.INSTANCE;
            hnp.d("TemplateCustomAssetStore", message);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void w(String message) {
        try {
            Result.Companion companion = Result.INSTANCE;
            hnp.g("TemplateCustomAssetStore", message);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean x(TemplateImageItem item) {
        if (!item.getCutoutEnabled() && !item.getDofEnabled() && !item.getStrokeParams().getEnabled()) {
            return false;
        }
        String videoFusedUri = item.getVideoFusedUri();
        return videoFusedUri == null || StringsKt.isBlank(videoFusedUri) || !s(R(videoFusedUri));
    }

    @NotNull
    public final List<TemplateImageItem> y(@Nullable String packagedRootDir, @NotNull List<TemplateImageItem> items, @Nullable String editableWorkspaceRoot) {
        Intrinsics.checkNotNullParameter(items, "items");
        return C(packagedRootDir, items, editableWorkspaceRoot);
    }
}
