package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.LinkedTreeMap;
import com.heytap.health.watch.watchface.business.flexible.engine.bean.cell.SupportCellType;
import com.heytap.health.watch.watchface.business.flexible.engine.bean.cell.times.NumberTimeCell;
import com.heytap.health.watch.watchface.business.flexible.engine.compress.CompressType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 R2\u00020\u0001:\u00012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u000bJ\u0015\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J1\u0010(\u001a\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b(\u0010)J1\u0010+\u001a\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020*0\u00182\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b+\u0010)J%\u0010-\u001a\u00020\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\u00182\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u00100J\u001d\u00102\u001a\u00020\t2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0002¢\u0006\u0004\b2\u00103J)\u00106\u001a\b\u0012\u0004\u0012\u00020\u0001052\u0012\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00180\u0018H\u0002¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u00108\u001a\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010<R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010AR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010AR\u0016\u0010F\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010ER\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010HR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010HR\u0016\u0010K\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00108R\u0016\u0010L\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00108R\u0016\u0010M\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00108R\u0016\u0010P\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010OR\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010AR\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010AR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010Q¨\u0006S"}, d2 = {"Lcom/oplus/aiunit/vision/vzm;", "", "", "pkgName", "templatePath", "exportNewPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "versionName", "", "n", "(Ljava/lang/String;)V", "path", CmcdData.STREAM_TYPE_LIVE, "f", "Lcom/oplus/aiunit/vision/vqa;", "watchfaceName", "o", "(Lcom/oplus/aiunit/vision/vqa;)V", "", "", "map", "e", "(Ljava/util/Map;)V", "", "src", "firstSrc", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/hae;", "patch", "k", "(Lcom/oplus/aiunit/vision/hae;)V", "color", "j", "Lcom/heytap/health/watch/watchface/business/flexible/engine/compress/CompressType;", "compressType", "c", "(Lcom/heytap/health/watch/watchface/business/flexible/engine/compress/CompressType;)Ljava/lang/String;", "cells", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Ljava/util/Map;)V", "Lcom/oplus/aiunit/vision/o6a;", "g", "styles", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;Ljava/lang/String;)V", "d", "()V", "source", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "list", "", "b", "(Ljava/util/List;)Ljava/util/List;", "Ljava/lang/String;", "getPkgName", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/r8b;", "Lcom/oplus/aiunit/vision/r8b;", "manifestConfig", "Lcom/oplus/aiunit/vision/q6a;", "Lcom/oplus/aiunit/vision/q6a;", "infosConfig", "Ljava/util/List;", "styleCells", "aodStyleCells", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "gson", "", "Ljava/util/Set;", "imageSources", "videoSources", "previewSource", "editPreviewSource", "newBasePkgFullPath", "Lcom/oplus/aiunit/vision/ezg;", "Lcom/oplus/aiunit/vision/ezg;", "resFileHelper", "Lcom/oplus/aiunit/vision/hae;", TtmlNode.TAG_P, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateResModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateResModifier.kt\ncom/heytap/health/watch/watchface/business/flexible/engine/TemplateResModifier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,314:1\n1#2:315\n1869#3:316\n1869#3,2:317\n1870#3:319\n1869#3:320\n1869#3,2:321\n1870#3:323\n1869#3,2:324\n1869#3,2:326\n1869#3,2:328\n1869#3,2:330\n1869#3,2:332\n*S KotlinDebug\n*F\n+ 1 TemplateResModifier.kt\ncom/heytap/health/watch/watchface/business/flexible/engine/TemplateResModifier\n*L\n138#1:316\n140#1:317,2\n138#1:319\n154#1:320\n155#1:321,2\n154#1:323\n219#1:324,2\n246#1:326,2\n259#1:328,2\n279#1:330,2\n291#1:332,2\n*E\n"})
/* loaded from: classes2.dex */
public final class vzm {
    public static final int q = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String pkgName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public ManifestConfig manifestConfig;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public InfosConfig infosConfig;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Object> styleCells;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<Object> aodStyleCells;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Gson gson;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Set<String> imageSources;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Set<String> videoSources;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public String previewSource;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public String editPreviewSource;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String newBasePkgFullPath;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public ezg resFileHelper;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public List<String> src;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public List<String> firstSrc;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Patch patch;

    public vzm(@NotNull String pkgName, @NotNull String templatePath, @NotNull String exportNewPath) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(templatePath, "templatePath");
        Intrinsics.checkNotNullParameter(exportNewPath, "exportNewPath");
        this.pkgName = pkgName;
        this.gson = new Gson();
        this.imageSources = new LinkedHashSet();
        this.videoSources = new LinkedHashSet();
        this.previewSource = "";
        this.editPreviewSource = "";
        this.newBasePkgFullPath = "";
        String str = exportNewPath + "/" + pkgName;
        this.newBasePkgFullPath = str;
        dp7.a.e(templatePath, str, false);
        fzg fzgVar = new fzg(this.newBasePkgFullPath);
        this.resFileHelper = fzgVar.getResFileHelper();
        this.manifestConfig = fzgVar.getManifestConfig();
        this.infosConfig = fzgVar.getInfosConfig();
        ManifestConfig manifestConfig = this.manifestConfig;
        manifestConfig.d(CollectionsKt.arrayListOf(b(manifestConfig.b())));
        ManifestConfig manifestConfig2 = this.manifestConfig;
        manifestConfig2.c(CollectionsKt.arrayListOf(b(manifestConfig2.a())));
        this.styleCells = this.manifestConfig.b().get(0);
        this.aodStyleCells = this.manifestConfig.a().get(0);
        ManifestConfig manifestConfig3 = this.manifestConfig;
        String strA = c4e.a.a(pkgName);
        Intrinsics.checkNotNull(strA);
        manifestConfig3.e(strA);
        this.infosConfig.d(pkgName);
    }

    public final void a(List<String> source) {
        for (String str : source) {
            if (StringsKt.endsWith$default(str, ".mp4", false, 2, (Object) null)) {
                this.videoSources.add(str);
            } else if (StringsKt.endsWith$default(str, ".png", false, 2, (Object) null)) {
                this.imageSources.add(str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Object> b(List<? extends List<? extends Object>> list) throws JsonSyntaxException {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list.get(0)) {
            hnp.a("TemplateResModifier", "it " + obj);
            if (obj != null) {
                LinkedTreeMap linkedTreeMap = (LinkedTreeMap) obj;
                V v = linkedTreeMap.get("widget");
                Intrinsics.checkNotNull(v, "null cannot be cast to non-null type kotlin.String");
                String str = (String) v;
                Class<?> clsA = SupportCellType.INSTANCE.a(str);
                if (clsA == null) {
                    throw new RuntimeException("Not find category and not support." + str);
                }
                Gson gson = this.gson;
                Object objFromJson = gson.fromJson(gson.toJson(linkedTreeMap), (Class<Object>) clsA);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                arrayList.add(objFromJson);
            }
        }
        return arrayList;
    }

    @NotNull
    public final String c(@NotNull CompressType compressType) throws Throwable {
        Intrinsics.checkNotNullParameter(compressType, "compressType");
        hnp.a("TemplateResModifier", "export pkgName " + this.pkgName + " infosConfig.isPatch " + this.infosConfig.getIsPatch() + " patch " + this.infosConfig.getPatch());
        if (this.infosConfig.getIsPatch() == 1) {
            Patch patch = this.patch;
            Intrinsics.checkNotNull(patch);
            List<String> listA = patch.a();
            Intrinsics.checkNotNull(listA);
            a(listA);
        } else {
            d();
        }
        String strD = this.resFileHelper.d();
        String strH = this.resFileHelper.h();
        ArrayList<Pair> arrayList = new ArrayList();
        arrayList.add(new Pair(this.imageSources, strD));
        arrayList.add(new Pair(this.videoSources, strH));
        for (Pair pair : arrayList) {
            dp7.a.f((Set) pair.getFirst(), (String) pair.getSecond());
        }
        dp7 dp7Var = dp7.a;
        dp7Var.b(this.previewSource, strD, "preview.png");
        dp7Var.b(this.editPreviewSource, strD, "edit.png");
        ArrayList<Pair> arrayList2 = new ArrayList();
        arrayList2.add(new Pair(this.manifestConfig, "manifest.json"));
        arrayList2.add(new Pair(this.infosConfig, "infos.json"));
        for (Pair pair2 : arrayList2) {
            dp7.a.n(this.gson, pair2.getFirst(), this.resFileHelper.a(), (String) pair2.getSecond());
        }
        return (compressType == CompressType.ZIP ? new r1q() : new tk1()).a(this.resFileHelper);
    }

    public final void d() {
        this.infosConfig.e(0);
        List<String> list = this.src;
        Intrinsics.checkNotNull(list);
        a(list);
        Set<String> set = this.imageSources;
        List<String> list2 = this.firstSrc;
        Intrinsics.checkNotNull(list2);
        set.addAll(list2);
    }

    public final void e(@NotNull Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        hnp.a("TemplateResModifier", "setWidgetToSlots map " + map + " ");
        h(this.styleCells, map);
        h(this.aodStyleCells, map);
        g(this.infosConfig.a(), map);
    }

    public final void f(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.editPreviewSource = path;
    }

    public final void g(List<InfoStyles> cells, Map<Integer, Integer> map) {
        Iterator<T> it = cells.iterator();
        while (it.hasNext()) {
            for (ComplicationConfigs complicationConfigs : ((InfoStyles) it.next()).a()) {
                if (map.containsKey(Integer.valueOf(complicationConfigs.getProviderMode()))) {
                    Integer num = map.get(Integer.valueOf(complicationConfigs.getProviderMode()));
                    Intrinsics.checkNotNull(num);
                    complicationConfigs.c(num.intValue());
                    hnp.g("TemplateResModifier", "setInfoStyleWidgets set id " + complicationConfigs.getProviderMode() + " -> providerId " + complicationConfigs.getProviderId());
                }
            }
        }
    }

    public final void h(List<? extends Object> cells, Map<Integer, Integer> map) {
        for (Object obj : cells) {
            if (obj instanceof EditWidget) {
                for (Widget widget : ((EditWidget) obj).d()) {
                    if (map.containsKey(Integer.valueOf(widget.getId()))) {
                        Integer num = map.get(Integer.valueOf(widget.getId()));
                        Intrinsics.checkNotNull(num);
                        widget.c(num.intValue());
                        hnp.g("TemplateResModifier", "setInfoStyleWidgets set id " + widget.getId() + " -> providerId " + widget.getProviderId());
                    }
                }
            }
        }
    }

    public final void i(@NotNull List<String> src, @NotNull List<String> firstSrc) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(firstSrc, "firstSrc");
        hnp.g("TemplateResModifier", "src " + src + " firstSrc " + firstSrc);
        this.src = src;
        this.firstSrc = firstSrc;
        Iterator<T> it = src.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (StringsKt.endsWith$default((String) next, ".mp4", false, 2, (Object) null)) {
                    break;
                }
            }
        }
        this.infosConfig.g(next != null ? "9" : "1");
        Iterator<T> it2 = this.styleCells.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it2.next();
                if (next2 instanceof MultiMediaCell) {
                    break;
                }
            }
        }
        if (next2 == null) {
            hnp.g("TemplateResModifier", "Normal mode style not found MultiMediaCell.");
            return;
        }
        MultiMediaCell multiMediaCell = (MultiMediaCell) next2;
        dp7 dp7Var = dp7.a;
        multiMediaCell.d(dp7Var.k(src));
        List<String> listK = dp7Var.k(firstSrc);
        multiMediaCell.e(listK);
        Iterator<T> it3 = this.aodStyleCells.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (next3 instanceof eeo) {
                obj = next3;
                break;
            }
        }
        if (obj == null) {
            hnp.g("TemplateResModifier", "Aod Style not found VideoCoverCell.");
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.flexible.engine.bean.cell.VideoCoverCell");
        ((eeo) obj).d(listK);
    }

    public final void j(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        m(this.styleCells, color);
        m(this.aodStyleCells, color);
    }

    public final void k(@NotNull Patch patch) {
        Intrinsics.checkNotNullParameter(patch, "patch");
        hnp.a("TemplateResModifier", "setPatchSource patch " + patch);
        this.patch = patch;
        if (patch.a() == null || patch.b() == null) {
            this.infosConfig.e(0);
            return;
        }
        this.infosConfig.e(1);
        InfosConfig infosConfig = this.infosConfig;
        dp7 dp7Var = dp7.a;
        List<String> listA = patch.a();
        Intrinsics.checkNotNull(listA);
        List<String> listK = dp7Var.k(listA);
        List<String> listB = patch.b();
        Intrinsics.checkNotNull(listB);
        infosConfig.f(new Patch(listK, dp7Var.k(listB)));
    }

    public final void l(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.previewSource = path;
    }

    public final void m(List<? extends Object> styles, String color) {
        for (Object obj : styles) {
            if (obj instanceof NumberTimeCell) {
                ((NumberTimeCell) obj).e(color);
            } else {
                if (obj instanceof ImageCell) {
                    ImageCell imageCell = (ImageCell) obj;
                    if (Intrinsics.areEqual(imageCell.getAttribute(), "TIME")) {
                        imageCell.e(color);
                    }
                }
                if (obj instanceof TextCell) {
                    TextCell textCell = (TextCell) obj;
                    if (Intrinsics.areEqual(textCell.getAttribute(), "TIME")) {
                        textCell.e(color);
                    }
                }
            }
        }
    }

    public final void n(@NotNull String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        this.infosConfig.i(versionName);
        this.infosConfig.h(c4e.a.b(versionName));
    }

    public final void o(@NotNull LangDesc watchfaceName) {
        Intrinsics.checkNotNullParameter(watchfaceName, "watchfaceName");
        this.infosConfig.j(watchfaceName);
        this.manifestConfig.f(watchfaceName);
    }
}
