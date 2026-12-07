package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateStickerSnapshotState;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J+\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b#\u0010$J+\u0010%\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b%\u0010$J-\u0010'\u001a\u0004\u0018\u00010\u00062\b\u0010&\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u0004\u0018\u00010\u00062\b\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b,\u0010-JO\u00101\u001a\u0004\u0018\u00010\u00062\b\u0010&\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010.\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\r2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020)2\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010+J\u0017\u00104\u001a\u00020)2\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u0010+J/\u00105\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010/\u001a\u0004\u0018\u00010\r2\b\u00100\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b5\u00106J%\u00107\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010.\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b7\u0010-¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/qum;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", DBTableConstants.BreathRateTable.CONFIG, "", "templateRootDir", "packagedRootDir", "n", "(Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "index", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "sourceUri", "userImagePath", "presetImagePath", "bgPath", "Landroid/graphics/Bitmap;", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Bitmap;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "q", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "Lcom/oplus/aiunit/vision/f2n;", "slot", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/f2n;)Lcom/oplus/aiunit/vision/f2n;", "prefix", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;)Ljava/lang/String;", "j", "path", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "c", "(Ljava/lang/String;)Z", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "fallbackInOutImages", "slotIndex", "layerPrefix", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateInstallConfigRestorer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateInstallConfigRestorer.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfigRestorer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,457:1\n1573#2:458\n1604#2,4:459\n1563#2:463\n1634#2,3:464\n1#3:467\n*S KotlinDebug\n*F\n+ 1 TemplateInstallConfigRestorer.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfigRestorer\n*L\n33#1:458\n33#1:459,4\n44#1:463\n44#1:464,3\n*E\n"})
/* loaded from: classes2.dex */
public final class qum {

    @NotNull
    public static final qum a = new qum();

    public static /* synthetic */ String g(qum qumVar, String str, String str2, String str3, String str4, Integer num, String str5, int i, Object obj) {
        if ((i & 16) != 0) {
            num = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        return qumVar.f(str, str2, str3, str4, num, str5);
    }

    public final boolean a(String path) {
        String name = new File(path).getName();
        return Intrinsics.areEqual(name, "template_bg.png") || Intrinsics.areEqual(name, "template_fg.png");
    }

    public final boolean b(String path) {
        String strReplace$default = StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null);
        if (StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "/template/temp/", false, 2, (Object) null)) {
            return true;
        }
        return StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "/slot_", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "/img/", false, 2, (Object) null);
    }

    public final boolean c(String path) {
        String lowerCase = path.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.endsWith$default(lowerCase, ".mp4", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".mov", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".mkv", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".3gp", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".webm", false, 2, (Object) null);
    }

    public final Bitmap d(String sourceUri, String userImagePath, String presetImagePath, String bgPath) {
        Object objM4889constructorimpl;
        for (String str : CollectionsKt.listOfNotNull((Object[]) new String[]{(sourceUri == null || StringsKt.isBlank(sourceUri)) ? null : sourceUri, (userImagePath == null || StringsKt.isBlank(userImagePath)) ? null : userImagePath, (presetImagePath == null || StringsKt.isBlank(presetImagePath)) ? null : presetImagePath, (bgPath == null || StringsKt.isBlank(bgPath)) ? null : bgPath})) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ln1.b(str));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            Bitmap bitmap = (Bitmap) objM4889constructorimpl;
            if (bitmap != null) {
                hnp.d("TemplateInstallConfigRestorer", "rebuildOriginBitmap decoded from=" + str);
                return bitmap;
            }
        }
        hnp.g("TemplateInstallConfigRestorer", "rebuildOriginBitmap failed sourceUri=" + sourceUri + " user=" + userImagePath + " preset=" + presetImagePath + " bg=" + bgPath);
        return null;
    }

    public final String e(String path, String packagedRootDir) {
        String absolutePath;
        if (path != null && !StringsKt.isBlank(path) && !a(path) && !b(path)) {
            String strO = pym.a.o(path, packagedRootDir);
            if (strO != null) {
                hnp.d("TemplateInstallConfigRestorer", "resolveExistingFgPath resolved=" + path + " -> " + strO);
                return strO;
            }
            if (!new File(path).isAbsolute() && packagedRootDir != null) {
                File file = new File(packagedRootDir, path);
                if (!file.exists()) {
                    file = null;
                }
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    hnp.d("TemplateInstallConfigRestorer", "resolveExistingFgPath relative=" + path + " -> " + absolutePath);
                    return absolutePath;
                }
            }
            hnp.g("TemplateInstallConfigRestorer", "resolveExistingFgPath missing path=" + path);
        }
        return null;
    }

    public final String f(String path, String templateRootDir, String packagedRootDir, String fallbackInOutImages, Integer slotIndex, String layerPrefix) {
        String absolutePath;
        if (path == null || StringsKt.isBlank(path)) {
            String strM = m(packagedRootDir, slotIndex, layerPrefix);
            return strM == null ? i(packagedRootDir, fallbackInOutImages) : strM;
        }
        if (a(path) || b(path)) {
            String strM2 = m(packagedRootDir, slotIndex, layerPrefix);
            return strM2 == null ? i(packagedRootDir, fallbackInOutImages) : strM2;
        }
        String strO = pym.a.o(path, packagedRootDir);
        if (strO != null) {
            hnp.d("TemplateInstallConfigRestorer", "resolveExistingPath resolved=" + path + " -> " + strO);
            return strO;
        }
        if (!new File(path).isAbsolute() && packagedRootDir != null) {
            File file = new File(packagedRootDir, path);
            if (!file.exists()) {
                file = null;
            }
            if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                hnp.d("TemplateInstallConfigRestorer", "resolveExistingPath relative=" + path + " -> " + absolutePath);
                return absolutePath;
            }
        }
        String strM3 = m(packagedRootDir, slotIndex, layerPrefix);
        if (strM3 != null) {
            return strM3;
        }
        String strI = i(packagedRootDir, fallbackInOutImages);
        if (strI != null) {
            return strI;
        }
        hnp.g("TemplateInstallConfigRestorer", "resolveExistingPath missing path=" + path);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String h(String path, String templateRootDir, String packagedRootDir) {
        String absolutePath;
        String absolutePath2;
        if (path == null || StringsKt.isBlank(path) || b(path)) {
            return null;
        }
        String strO = pym.a.o(path, packagedRootDir);
        if (strO != null && a.c(strO)) {
            return strO;
        }
        if (!new File(path).isAbsolute() && packagedRootDir != null) {
            File file = new File(packagedRootDir, path);
            if (file.exists()) {
                qum qumVar = a;
                String absolutePath3 = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                if (!qumVar.c(absolutePath3)) {
                    file = null;
                }
                if (file != null && (absolutePath2 = file.getAbsolutePath()) != null) {
                    return absolutePath2;
                }
            }
            return null;
        }
        if (packagedRootDir != null) {
            File file2 = new File(packagedRootDir, "images/" + new File(path).getName());
            if (file2.exists()) {
                qum qumVar2 = a;
                String absolutePath4 = file2.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
                if (!qumVar2.c(absolutePath4)) {
                    file2 = null;
                }
                if (file2 != null && (absolutePath = file2.getAbsolutePath()) != null) {
                    return absolutePath;
                }
            }
        }
        return null;
    }

    public final String i(String packagedRootDir, String fallbackInOutImages) {
        if (packagedRootDir == null || StringsKt.isBlank(packagedRootDir) || fallbackInOutImages == null || StringsKt.isBlank(fallbackInOutImages)) {
            return null;
        }
        File file = new File(packagedRootDir, "images/" + fallbackInOutImages);
        if (!file.exists()) {
            file = null;
        }
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public final String j(TemplateImageItem item, int index, String packagedRootDir) {
        return pym.a.i(packagedRootDir, item.getWidgetId(), index);
    }

    public final String k(TemplateImageItem item, int index, String packagedRootDir, String prefix) {
        return pym.a.j(packagedRootDir, item.getWidgetId(), index, prefix);
    }

    public final String l(TemplateImageItem item, int index, String packagedRootDir) {
        return pym.a.n(packagedRootDir, item.getWidgetId(), index);
    }

    public final String m(String packagedRootDir, Integer slotIndex, String layerPrefix) {
        if (packagedRootDir == null || StringsKt.isBlank(packagedRootDir) || slotIndex == null || layerPrefix == null || StringsKt.isBlank(layerPrefix)) {
            return null;
        }
        File fileI = q1n.a.i(packagedRootDir, slotIndex.intValue(), layerPrefix);
        if (!fileI.exists()) {
            fileI = null;
        }
        if (fileI != null) {
            return fileI.getAbsolutePath();
        }
        return null;
    }

    @NotNull
    public final TemplateInstallConfig n(@NotNull TemplateInstallConfig config, @NotNull String templateRootDir, @Nullable String packagedRootDir) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(templateRootDir, "templateRootDir");
        List<TemplateImageItem> image = config.getImage();
        if (image == null) {
            image = CollectionsKt.emptyList();
        }
        List<TemplateImageItem> list = image;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(a.o((TemplateImageItem) obj, i, templateRootDir, packagedRootDir));
            i = i2;
        }
        List<TemplateImageItem> listJ = vum.a.j(arrayList, packagedRootDir);
        TemplateTimeState templateTimeStateQ = q(config.getTime());
        List<TemplateTextState> textSlots = config.getTextSlots();
        if (textSlots == null) {
            textSlots = CollectionsKt.emptyList();
        }
        List<TemplateTextState> list2 = textSlots;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(a.p((TemplateTextState) it.next()));
        }
        List<TemplateWidgetSlotState> widgetSlots = config.getWidgetSlots();
        if (widgetSlots == null) {
            widgetSlots = CollectionsKt.emptyList();
        }
        List<TemplateWidgetSlotState> list3 = widgetSlots;
        List<TemplateStickerSnapshotState> stickerSnapshots = config.getStickerSnapshots();
        if (stickerSnapshots == null) {
            stickerSnapshots = CollectionsKt.emptyList();
        }
        return config.copy((16351 & 1) != 0 ? config.templateId : null, (16351 & 2) != 0 ? config.configFileName : null, (16351 & 4) != 0 ? config.packageName : null, (16351 & 8) != 0 ? config.dataSourceCategoryId : null, (16351 & 16) != 0 ? config.selectedTextSlotId : null, (16351 & 32) != 0 ? config.image : listJ, (16351 & 64) != 0 ? config.time : templateTimeStateQ, (16351 & 128) != 0 ? config.textSlots : arrayList2, (16351 & 256) != 0 ? config.widgetSlots : list3, (16351 & 512) != 0 ? config.selectedFrameId : null, (16351 & 1024) != 0 ? config.stickerSnapshots : stickerSnapshots, (16351 & 2048) != 0 ? config.fromNfcTouch : false, (16351 & 4096) != 0 ? config.textColorStyleCurrent : null, (16351 & 8192) != 0 ? config.timeColorStyleCurrent : null);
    }

    public final TemplateImageItem o(TemplateImageItem item, int index, String templateRootDir, String packagedRootDir) throws IOException {
        String str;
        String str2;
        String str3;
        String str4;
        qum qumVar;
        String str5;
        String strG;
        String strG2;
        String str6;
        String str7;
        String videoFusedUri;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        boolean zIsVideoType = item.isVideoType();
        boolean zIsVideoSlot = item.isVideoSlot();
        String bgPath = item.getBgPath();
        if (zIsVideoSlot) {
            str = null;
        } else {
            str = "bg_" + index + ".jpg";
        }
        Integer numValueOf = Integer.valueOf(index);
        if (zIsVideoSlot) {
            str2 = null;
            qumVar = this;
            str3 = templateRootDir;
            str4 = packagedRootDir;
        } else {
            str2 = "bg";
            str3 = templateRootDir;
            str4 = packagedRootDir;
            qumVar = this;
        }
        String strF = qumVar.f(bgPath, str3, str4, str, numValueOf, str2);
        String strE = qumVar.e(item.getFgPath(), str4);
        String strE2 = (zIsVideoType || !item.getBehindTime() || item.getLocked()) ? null : jvm.a.e(str4, item);
        if (zIsVideoType) {
            strG = qumVar.h(item.getUserImagePath(), str3, str4);
            if (strG == null) {
                strG = qumVar.l(item, index, str4);
            }
            str5 = "src";
        } else {
            str5 = "src";
            strG = g(qumVar, item.getUserImagePath(), str3, str4, null, null, null, 48, null);
            if (strG == null) {
                strG = qumVar.k(item, index, str4, str5);
            }
        }
        String str13 = strG;
        if (zIsVideoType) {
            strG2 = qumVar.h(item.getSourceUri(), str3, str4);
            if (strG2 == null && (strG2 = qumVar.l(item, index, str4)) == null) {
                strG2 = item.getSourceUri();
            }
        } else {
            strG2 = g(qumVar, item.getSourceUri(), str3, str4, null, null, null, 48, null);
            if (strG2 == null && (strG2 = qumVar.k(item, index, str4, str5)) == null) {
                strG2 = item.getSourceUri();
            }
        }
        String str14 = strG2;
        if (zIsVideoType) {
            str6 = templateRootDir;
            String strG3 = g(qumVar, item.getCover(), str6, str4, null, null, null, 48, null);
            if (strG3 == null) {
                strG3 = qumVar.k(item, index, str4, str5);
            }
            str7 = strG3;
        } else {
            str6 = templateRootDir;
            str7 = null;
        }
        if (zIsVideoType) {
            String strH = qumVar.h(item.getVideoFusedUri(), str6, str4);
            if (strH == null) {
                strH = qumVar.j(item, index, str4);
            }
            videoFusedUri = strH;
        } else {
            videoFusedUri = null;
        }
        if (zIsVideoType) {
            String strH2 = qumVar.h(item.getVideoMaskUri(), str6, str4);
            if (strH2 == null) {
                strH2 = pym.a.g(str4, item.getWidgetId(), index);
            }
            str8 = strH2;
        } else {
            str8 = null;
        }
        if (zIsVideoType) {
            String strH3 = qumVar.h(item.getVideoStrokeMaskUri(), str6, str4);
            if (strH3 == null) {
                strH3 = pym.a.m(str4, item.getWidgetId(), index);
            }
            str9 = strH3;
        } else {
            str9 = null;
        }
        if (zIsVideoType) {
            String strH4 = qumVar.h(item.getStrokeBlackSourceVideoPath(), str6, str4);
            if (strH4 == null) {
                strH4 = pym.a.f(str4, item.getWidgetId(), index);
            }
            str10 = strH4;
        } else {
            str10 = null;
        }
        if (zIsVideoType) {
            String strG4 = g(qumVar, item.getStrokeCoverImagePath(), str6, str4, null, null, null, 48, null);
            if (strG4 == null) {
                strG4 = pym.a.l(str4, item.getWidgetId(), index);
            }
            str11 = strG4;
        } else {
            str11 = null;
        }
        Bitmap bitmapD = qumVar.d(zIsVideoType ? str7 : str14, zIsVideoType ? null : str13, item.getPresetImagePath(), strF);
        if (!zIsVideoSlot && strF == null) {
            strF = strE2;
        }
        if (!zIsVideoSlot && strE == null) {
            strE = strE2;
        }
        if (zIsVideoType) {
            if (videoFusedUri == null) {
                videoFusedUri = item.getVideoFusedUri();
            }
            str12 = videoFusedUri;
        } else {
            str12 = null;
        }
        TemplateImageItem templateImageItemM = e3n.m(TemplateImageItem.copy$default(item, strF, strE, null, null, null, null, null, null, bitmapD, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, str14, str7, false, null, str13, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, g(qumVar, item.getDofBitmapPath(), templateRootDir, str4, null, null, null, 48, null), g(this, item.getDofMaskPath(), templateRootDir, packagedRootDir, null, null, null, 48, null), 0L, null, item.getMediaType(), str8, str9, str12, item.getVideoFusionModeName(), 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, item.getStrokeParams(), g(this, item.getBorderDofBitmapPath(), templateRootDir, packagedRootDir, null, null, null, 48, null), str11, str10, null, null, -79697796, 266358783, 2, null));
        if (!zIsVideoType && !templateImageItemM.isVideoSlot()) {
            return templateImageItemM;
        }
        hnp.d("TemplateInstallConfigRestorer", "fact reeditFields widgetId=" + templateImageItemM.getWidgetId() + " sourceUri=" + templateImageItemM.getSourceUri() + " bgPath=" + templateImageItemM.getBgPath() + " fgPath=" + templateImageItemM.getFgPath() + " cover=" + templateImageItemM.getCover() + " dof=" + templateImageItemM.getDofEnabled() + " dofPath=" + templateImageItemM.getDofBitmapPath());
        return templateImageItemM;
    }

    public final TemplateTextState p(TemplateTextState slot) {
        return slot;
    }

    public final TemplateTimeState q(TemplateTimeState time) {
        return TemplateTimeState.copy$default(time == null ? new TemplateTimeState(null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null) : time, null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 253887, null);
    }
}
