package com.heytap.health.watchface.provider.nfc;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.provider.nfc.NfcSlotImageScaler;
import com.oplus.aiunit.vision.NfcImageProcessResult;
import com.oplus.aiunit.vision.e4o;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.q1n;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watchface/provider/nfc/NfcTemplateSlotImageLander;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qsc;", "imageResult", "Ljava/io/File;", "scopedRoot", "", "screenWidth", "screenHeight", "", "baseCachePath", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qsc;Ljava/io/File;IILjava/lang/String;)Ljava/util/List;", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "imageItem", "index", "", "allocatedIds", "b", "(Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;ILjava/io/File;Ljava/util/Set;IILjava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "c", "(Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNfcTemplateSlotImageLander.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NfcTemplateSlotImageLander.kt\ncom/heytap/health/watchface/provider/nfc/NfcTemplateSlotImageLander\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,176:1\n1573#2:177\n1604#2,4:178\n2423#2,14:186\n1#3:182\n3829#4:183\n4344#4,2:184\n*S KotlinDebug\n*F\n+ 1 NfcTemplateSlotImageLander.kt\ncom/heytap/health/watchface/provider/nfc/NfcTemplateSlotImageLander\n*L\n43#1:177\n43#1:178,4\n136#1:186,14\n135#1:183\n135#1:184,2\n*E\n"})
/* loaded from: classes2.dex */
public final class NfcTemplateSlotImageLander {

    @NotNull
    public static final NfcTemplateSlotImageLander a = new NfcTemplateSlotImageLander();

    @NotNull
    public final List<TemplateImageItem> a(@NotNull NfcImageProcessResult imageResult, @NotNull File scopedRoot, int screenWidth, int screenHeight, @NotNull String baseCachePath) {
        Intrinsics.checkNotNullParameter(imageResult, "imageResult");
        Intrinsics.checkNotNullParameter(scopedRoot, "scopedRoot");
        Intrinsics.checkNotNullParameter(baseCachePath, "baseCachePath");
        if (imageResult.a().isEmpty()) {
            throw new IllegalStateException("nfc template land: empty image list");
        }
        if (!scopedRoot.exists() && !scopedRoot.mkdirs()) {
            throw new IllegalStateException("nfc template land: cannot create scopedRoot=" + scopedRoot.getAbsolutePath());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<ImageItem> listA = imageResult.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        int i = 0;
        for (Object obj : listA) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            File file = scopedRoot;
            arrayList.add(a.b((ImageItem) obj, i, file, linkedHashSet, screenWidth, screenHeight, baseCachePath));
            scopedRoot = file;
            i = i2;
        }
        return arrayList;
    }

    public final TemplateImageItem b(ImageItem imageItem, int index, File scopedRoot, Set<String> allocatedIds, int screenWidth, int screenHeight, String baseCachePath) throws Throwable {
        File file;
        File file2;
        File file3;
        File file4;
        File file5;
        Object next;
        File file6;
        File[] fileArr;
        File file7;
        int i;
        File file8;
        String str = imageItem.mCutPath;
        if (str != null) {
            File file9 = null;
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                File file10 = new File(str);
                if (!file10.isFile() || !file10.exists()) {
                    throw new IllegalStateException("nfc template land: cut file missing index=" + index + " path=" + str);
                }
                q1n q1nVar = q1n.a;
                String strA = q1nVar.a(allocatedIds);
                allocatedIds.add(strA);
                String absolutePath = scopedRoot.getAbsolutePath();
                Intrinsics.checkNotNull(absolutePath);
                File fileW = q1nVar.w(absolutePath, strA);
                File file11 = new File(fileW, "template_bg.png");
                NfcSlotImageScaler nfcSlotImageScaler = NfcSlotImageScaler.a;
                nfcSlotImageScaler.b(file10, file11, NfcSlotImageScaler.OutputFormat.Png);
                String strC = c(imageItem, baseCachePath);
                if (strC == null) {
                    throw new IllegalStateException("nfc template land: original image missing index=" + index + " uri=" + imageItem.mUriPath);
                }
                File file12 = new File(strC);
                if (!file12.isFile() || !file12.exists()) {
                    throw new IllegalStateException("nfc template land: original file missing index=" + index + " path=" + strC);
                }
                File file13 = new File(fileW, "template_src.jpg");
                nfcSlotImageScaler.b(file12, file13, NfcSlotImageScaler.OutputFormat.Jpeg);
                String str2 = imageItem.mVideoPath;
                if (str2 == null || TextUtils.isEmpty(str2)) {
                    str2 = null;
                }
                if (!imageItem.mIsLivePhoto || str2 == null) {
                    hnp.d("NfcTemplateSlotImageLander", "landed static index=" + index + " widgetId=" + strA + " bg=" + file11.getAbsolutePath() + " src=" + file13.getAbsolutePath());
                    return new TemplateImageItem(file11.getAbsolutePath(), null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, screenWidth, screenHeight, strA, null, null, null, file13.getAbsolutePath(), null, false, null, file13.getAbsolutePath(), true, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -205979650, -1, 3, null);
                }
                File file14 = new File(str2);
                if (!file14.isFile() || !file14.exists() || file14.length() <= 0) {
                    throw new IllegalStateException("nfc template land: livephoto video missing index=" + index + " path=" + str2);
                }
                File file15 = new File(fileW, "template_trim_" + strA + ".mp4");
                FilesKt.copyTo$default(file14, file15, true, 0, 4, null);
                File file16 = (File) BuildersKt__BuildersKt.runBlocking$default(null, new NfcTemplateSlotImageLander$landOne$framesDir$1(file15, q1nVar.P(absolutePath, strA), screenWidth, screenHeight, null), 1, null);
                File[] fileArrListFiles = file16.listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = fileArrListFiles.length;
                    int i2 = 0;
                    while (i2 < length) {
                        File file17 = fileArrListFiles[i2];
                        if (file17.isFile()) {
                            String name = file17.getName();
                            file6 = file16;
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            fileArr = fileArrListFiles;
                            file7 = file13;
                            i = length;
                            file8 = null;
                            if (StringsKt.startsWith$default(name, "frame_", false, 2, (Object) null)) {
                                arrayList.add(file17);
                            }
                        } else {
                            file6 = file16;
                            fileArr = fileArrListFiles;
                            file7 = file13;
                            i = length;
                            file8 = null;
                        }
                        i2++;
                        file16 = file6;
                        fileArrListFiles = fileArr;
                        file9 = file8;
                        length = i;
                        file13 = file7;
                    }
                    file = file16;
                    file2 = file13;
                    file3 = file9;
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            String name2 = ((File) next).getName();
                            do {
                                Object next2 = it.next();
                                String name3 = ((File) next2).getName();
                                if (name2.compareTo(name3) > 0) {
                                    next = next2;
                                    name2 = name3;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next = file3;
                    }
                    file4 = (File) next;
                } else {
                    file = file16;
                    file2 = file13;
                    file3 = null;
                    file4 = null;
                }
                if (file4 != null) {
                    file5 = new File(fileW, "template_fg.png");
                    FilesKt.copyTo$default(file4, file5, true, 0, 4, null);
                } else {
                    file5 = file3;
                }
                hnp.d("NfcTemplateSlotImageLander", "landed livephoto index=" + index + " widgetId=" + strA + " bg=" + file11.getAbsolutePath() + " trim=" + file15.getAbsolutePath() + " frames=" + file.getAbsolutePath() + " fg=" + (file5 != null ? file5.getAbsolutePath() : file3));
                return new TemplateImageItem(file11.getAbsolutePath(), file5 != null ? file5.getAbsolutePath() : file3, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, screenWidth, screenHeight, strA, null, null, null, file15.getAbsolutePath(), file2.getAbsolutePath(), false, null, file15.getAbsolutePath(), true, false, false, false, null, false, false, false, 1.0f, 0.0f, 0.0f, screenWidth, screenHeight, null, null, null, false, null, null, 0L, null, TemplateSlotMediaType.VIDEO, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -214368260, -65785, 3, null);
            }
        }
        throw new IllegalStateException("nfc template land: mCutPath empty at index=" + index);
    }

    public final String c(ImageItem imageItem, String baseCachePath) throws Throwable {
        String str = imageItem.mPath;
        if (str != null) {
            if (StringsKt.isBlank(str) || !new File(str).exists()) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        String strC = e4o.c(contextA, imageItem.mUriPath, baseCachePath);
        if (strC == null || StringsKt.isBlank(strC) || !new File(strC).exists()) {
            return null;
        }
        return strC;
    }
}
