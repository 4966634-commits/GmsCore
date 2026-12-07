package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.WatchFaceEncoder;
import com.heytap.facekit.converter.context.pool.FontPool;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JI\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJY\u0010\"\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#JG\u0010%\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b%\u0010&J_\u0010'\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\f2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010(JE\u0010-\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00102\u0006\u0010+\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b-\u0010.J?\u00101\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001c2\u0006\u00100\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00103¨\u00064"}, d2 = {"Lcom/oplus/aiunit/vision/uk1;", "", "Lcom/oplus/aiunit/vision/ksl;", "stylePipeline", "<init>", "(Lcom/oplus/aiunit/vision/ksl;)V", "Lcom/oplus/aiunit/vision/nvo;", "manifest", "Lcom/oplus/aiunit/vision/kto;", "editColors", "", "packageResourceRoot", "", "wfVersionCode", "", "wristRaiseSwitchPic", "", "Lcom/oplus/aiunit/vision/jpp;", "widgetCustomColors", "", "f", "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/kto;Ljava/lang/String;Ljava/lang/Integer;ZLjava/util/List;)V", "Lcom/oplus/aiunit/vision/ud7;", "log", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/ud7;)Ljava/lang/String;", "Lkotlin/Pair;", "Lcom/heytap/facekit/converter/context/pool/FontPool;", "Lcom/oplus/aiunit/vision/npl;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lkotlin/Pair;", "outputRoot", "sharedFontPool", "sharedStringPool", "e", "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/kto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLcom/heytap/facekit/converter/context/pool/FontPool;Lcom/oplus/aiunit/vision/npl;Lcom/oplus/aiunit/vision/ud7;)V", "styleCount", "b", "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/kto;Ljava/lang/String;Lcom/heytap/facekit/converter/context/pool/FontPool;Lcom/oplus/aiunit/vision/npl;ILcom/oplus/aiunit/vision/ud7;)V", "g", "(Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/kto;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/facekit/converter/context/pool/FontPool;Lcom/oplus/aiunit/vision/npl;ILjava/util/List;Lcom/oplus/aiunit/vision/ud7;)V", "Lcom/oplus/aiunit/vision/lkb;", "editWidgets", "version", "isAod", "c", "(Lcom/oplus/aiunit/vision/nvo;Ljava/util/List;ILjava/lang/String;ZLcom/oplus/aiunit/vision/ud7;)V", "Lcom/oplus/aiunit/vision/p5h;", "rootNameTable", "d", "(Lcom/heytap/facekit/converter/context/pool/FontPool;Lcom/oplus/aiunit/vision/npl;Lcom/oplus/aiunit/vision/p5h;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ud7;)V", "Lcom/oplus/aiunit/vision/ksl;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBinPackingPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BinPackingPipeline.kt\ncom/heytap/facekit/converter/BinPackingPipeline\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,429:1\n1#2:430\n800#3,11:431\n800#3,11:442\n*S KotlinDebug\n*F\n+ 1 BinPackingPipeline.kt\ncom/heytap/facekit/converter/BinPackingPipeline\n*L\n327#1:431,11\n328#1:442,11\n*E\n"})
/* loaded from: classes8.dex */
public final class uk1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ksl stylePipeline;

    public uk1(@NotNull ksl stylePipeline) {
        Intrinsics.checkNotNullParameter(stylePipeline, "stylePipeline");
        this.stylePipeline = stylePipeline;
    }

    public final Pair<FontPool, npl> a() {
        return TuplesKt.to(new FontPool(), new npl());
    }

    public final void b(WatchFaceManifest manifest, WatchFaceEditColors editColors, String packageResourceRoot, FontPool sharedFontPool, npl sharedStringPool, int styleCount, ud7 log) {
        for (int i = 0; i < styleCount; i++) {
            g3a g3aVar = new g3a(null, null, null, 7, null);
            WatchFaceEncoder watchFaceEncoder = WatchFaceEncoder.a;
            this.stylePipeline.b(manifest, WatchFaceEncoder.b(watchFaceEncoder, manifest, false, i, editColors, packageResourceRoot, sharedFontPool, sharedStringPool, g3aVar, null, 256, null));
            this.stylePipeline.b(manifest, WatchFaceEncoder.b(watchFaceEncoder, manifest, true, i, editColors, packageResourceRoot, sharedFontPool, sharedStringPool, g3aVar, null, 256, null));
            log.a("stage pool reference collect style" + i + " done");
        }
    }

    public final void c(WatchFaceManifest manifest, List<lkb> editWidgets, int version, String outputRoot, boolean isAod, ud7 log) {
        String str = isAod ? "AOD" : "NORMAL";
        if (editWidgets.isEmpty()) {
            return;
        }
        if (version != 2) {
            ud7.d(log, "skip " + str + " widget.bin: editWidgetVersion=" + version + " unsupported, only 2 (config_5)", null, 2, null);
            return;
        }
        if (manifest.getUuid().length() < 32) {
            ud7.d(log, "skip " + str + " widget.bin: manifest.uuid length=" + manifest.getUuid().length() + " < 32", null, 2, null);
            return;
        }
        alb albVar = new alb(null, 1, null);
        Iterator<lkb> it = editWidgets.iterator();
        while (it.hasNext()) {
            albVar.d(it.next().d(version));
        }
        bkb bkbVar = new bkb(manifest.getUuid(), editWidgets.size(), version, albVar.b());
        String str2 = isAod ? "bin/aod" : "bin";
        String str3 = StringsKt.trimEnd(outputRoot, '/', AbstractJsonLexerKt.STRING_ESC) + "/" + str2 + "/widget.bin";
        PlatformFileIO_androidKt.e(str3);
        PlatformFileIO_androidKt.j(str3, bkbVar.a());
        log.a("stage " + str + " widget.bin done num=" + editWidgets.size() + " version=" + version);
    }

    public final void d(FontPool sharedFontPool, npl sharedStringPool, RootNameLocaleTable rootNameTable, String packageResourceRoot, String outputRoot, ud7 log) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(nm1.d(nm1.a, sharedFontPool, sharedStringPool, packageResourceRoot, outputRoot, true, null, null, 96, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            log.a("stage bitmap font bins done count=" + ((List) objM4889constructorimpl).size());
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            log.c("BitmapFontBinGenerator.generateAll failed", thM4892exceptionOrNullimpl);
        }
        dgl.a.d(sharedStringPool, rootNameTable, outputRoot, true);
        log.a("stage string bins done");
    }

    public final void e(WatchFaceManifest manifest, WatchFaceEditColors editColors, String packageResourceRoot, String outputRoot, Integer wfVersionCode, boolean wristRaiseSwitchPic, FontPool sharedFontPool, npl sharedStringPool, ud7 log) {
        WatchFaceEncoder watchFaceEncoder = WatchFaceEncoder.a;
        EncodingContext encodingContextB = WatchFaceEncoder.b(watchFaceEncoder, manifest, false, 0, editColors, packageResourceRoot, sharedFontPool, sharedStringPool, new g3a(null, null, null, 7, null), null, 256, null);
        gkb gkbVar = gkb.a;
        gkbVar.a(manifest, encodingContextB, editColors, packageResourceRoot, outputRoot, wfVersionCode, wristRaiseSwitchPic);
        log.a("stage NORMAL resource bins done");
        gkbVar.a(manifest, WatchFaceEncoder.b(watchFaceEncoder, manifest, true, 0, editColors, packageResourceRoot, sharedFontPool, sharedStringPool, new g3a(null, null, null, 7, null), null, 256, null), editColors, packageResourceRoot, outputRoot, wfVersionCode, wristRaiseSwitchPic);
        log.a("stage AOD resource bins done");
    }

    public final void f(@NotNull WatchFaceManifest manifest, @NotNull WatchFaceEditColors editColors, @NotNull String packageResourceRoot, @Nullable Integer wfVersionCode, boolean wristRaiseSwitchPic, @NotNull List<WidgetCustomColorSpec> widgetCustomColors) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(editColors, "editColors");
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        Intrinsics.checkNotNullParameter(widgetCustomColors, "widgetCustomColors");
        if (StringsKt.isBlank(packageResourceRoot)) {
            throw new IllegalArgumentException("packageResourceRoot must not be blank for packAllBins");
        }
        ud7 ud7Var = new ud7("WatchFaceEncoder", "packAllBins", "uuid=" + manifest.getUuid() + " root=" + packageResourceRoot);
        long jM6325markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m6325markNowz9LOYto();
        int size = manifest.i().size();
        if (size == 0) {
            throw new IllegalArgumentException("manifest.parsedStyle must not be empty for packAllBins");
        }
        int size2 = manifest.h().size();
        if (size2 != size) {
            throw new IllegalArgumentException("manifest.parsedAodStyle.size (" + size2 + ") must equal manifest.parsedStyle.size (" + size + ") for packAllBins");
        }
        ud7Var.a("begin styleCount=" + size);
        String strH = h(packageResourceRoot, ud7Var);
        Pair<FontPool, npl> pairA = a();
        FontPool fontPoolComponent1 = pairA.component1();
        npl nplVarComponent2 = pairA.component2();
        RootNameLocaleTable rootNameLocaleTableC = WatchFaceEncoder.a.c(packageResourceRoot, manifest);
        q5h.a.b(rootNameLocaleTableC, nplVarComponent2);
        e(manifest, editColors, packageResourceRoot, strH, wfVersionCode, wristRaiseSwitchPic, fontPoolComponent1, nplVarComponent2, ud7Var);
        b(manifest, editColors, packageResourceRoot, fontPoolComponent1, nplVarComponent2, size, ud7Var);
        fontPoolComponent1.c();
        nplVarComponent2.a();
        ud7Var.a("stage pools frozen normalFonts=" + fontPoolComponent1.getFonts().size() + " aodFonts=" + fontPoolComponent1.getAodFonts().size());
        g(manifest, editColors, packageResourceRoot, strH, fontPoolComponent1, nplVarComponent2, size, widgetCustomColors, ud7Var);
        d(fontPoolComponent1, nplVarComponent2, rootNameLocaleTableC, packageResourceRoot, strH, ud7Var);
        try {
            Result.Companion companion = Result.INSTANCE;
            woe.a.c(packageResourceRoot);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            ud7Var.c("Failed to delete pic dir at end of packAll", thM4892exceptionOrNullimpl);
        }
        ud7Var.a("end ok cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(jM6325markNowz9LOYto)) + "ms outputRoot=" + strH);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0113 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(WatchFaceManifest manifest, WatchFaceEditColors editColors, String packageResourceRoot, String outputRoot, FontPool sharedFontPool, npl sharedStringPool, int styleCount, List<WidgetCustomColorSpec> widgetCustomColors, ud7 log) {
        String str;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        List<lkb> listEmptyList = CollectionsKt.emptyList();
        List<lkb> listEmptyList2 = CollectionsKt.emptyList();
        int editWidgetVersion = 2;
        for (int i = 0; i < styleCount; i++) {
            try {
                Result.Companion companion = Result.INSTANCE;
                str = packageResourceRoot;
                try {
                    woe.a.b(str);
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                    g3a g3aVar = new g3a(null, null, null, 7, null);
                    WidgetCustomColorSpec widgetCustomColorSpec = (WidgetCustomColorSpec) CollectionsKt.getOrNull(widgetCustomColors, i);
                    WatchFaceEncoder watchFaceEncoder = WatchFaceEncoder.a;
                    EncodingContext encodingContextA = watchFaceEncoder.a(manifest, false, i, editColors, str, sharedFontPool, sharedStringPool, g3aVar, widgetCustomColorSpec);
                    List<at9> listJ = this.stylePipeline.j(manifest, encodingContextA, outputRoot);
                    log.a("stage NORMAL style" + i + ".bin done");
                    List<at9> listJ2 = this.stylePipeline.j(manifest, watchFaceEncoder.a(manifest, true, i, editColors, packageResourceRoot, sharedFontPool, sharedStringPool, g3aVar, widgetCustomColorSpec), outputRoot);
                    log.a("stage AOD style" + i + ".bin done");
                    if (i != 0) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                str = packageResourceRoot;
            }
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                log.c("Failed to clear pic dir at styleIndex=" + i, thM4892exceptionOrNullimpl);
            }
            g3a g3aVar2 = new g3a(null, null, null, 7, null);
            WidgetCustomColorSpec widgetCustomColorSpec2 = (WidgetCustomColorSpec) CollectionsKt.getOrNull(widgetCustomColors, i);
            WatchFaceEncoder watchFaceEncoder2 = WatchFaceEncoder.a;
            EncodingContext encodingContextA2 = watchFaceEncoder2.a(manifest, false, i, editColors, str, sharedFontPool, sharedStringPool, g3aVar2, widgetCustomColorSpec2);
            List<at9> listJ3 = this.stylePipeline.j(manifest, encodingContextA2, outputRoot);
            log.a("stage NORMAL style" + i + ".bin done");
            List<at9> listJ22 = this.stylePipeline.j(manifest, watchFaceEncoder2.a(manifest, true, i, editColors, packageResourceRoot, sharedFontPool, sharedStringPool, g3aVar2, widgetCustomColorSpec2), outputRoot);
            log.a("stage AOD style" + i + ".bin done");
            if (i != 0) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listJ3) {
                    if (obj instanceof lkb) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listJ22) {
                    if (obj2 instanceof lkb) {
                        arrayList2.add(obj2);
                    }
                }
                listEmptyList = arrayList;
                editWidgetVersion = encodingContextA2.getDeviceProfile().getEditWidgetVersion();
                listEmptyList2 = arrayList2;
            }
        }
        int i2 = editWidgetVersion;
        c(manifest, listEmptyList, i2, outputRoot, false, log);
        c(manifest, listEmptyList2, i2, outputRoot, true, log);
    }

    public final String h(String packageResourceRoot, ud7 log) {
        Object objM4889constructorimpl;
        String strB = vk1.b(packageResourceRoot);
        try {
            Result.Companion companion = Result.INSTANCE;
            PlatformFileIO_androidKt.a(strB);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            log.c("Failed to clear bin dir " + strB, thM4892exceptionOrNullimpl);
        }
        PlatformFileIO_androidKt.d(strB);
        log.a("stage outputDir ready outputRoot=" + strB);
        return strB;
    }
}
