package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.api.common.StaticFrameResolver;
import com.heytap.facekit.converter.animation.AnimationFrameLister;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.btl;
import com.oplus.aiunit.vision.iy4;
import com.oplus.aiunit.vision.jsl;
import com.oplus.aiunit.vision.ky4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000x\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0012\u001a7\u0010\u0018\u001a\u00020\u00002\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00000 2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0000H\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0000H\u0002¢\u0006\u0004\b$\u0010%\u001a%\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b'\u0010\u0012\u001a%\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00000\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u0000H\u0002¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010-\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0017\u00101\u001a\u0002002\u0006\u0010\u0005\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102\u001a\u0017\u00105\u001a\u0002042\u0006\u0010\u0005\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106\"\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00107¨\u00069"}, d2 = {"", "rootPath", "Lcom/oplus/aiunit/vision/ssl;", "templateSkeleton", "Lcom/oplus/aiunit/vision/ctl;", "spec", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/ssl;Lcom/oplus/aiunit/vision/ctl;)Lcom/oplus/aiunit/vision/ssl;", "Lcom/oplus/aiunit/vision/btl;", "res", "Lcom/oplus/aiunit/vision/ysh;", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/btl;)Lcom/oplus/aiunit/vision/ysh;", "Lcom/oplus/aiunit/vision/us8;", "health", "", "Lcom/oplus/aiunit/vision/iy4$b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/us8;)Ljava/util/List;", "n", "explicit", "healthRoot", "", "segmentCount", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "f", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "pics", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/util/List;)V", "", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Set;", "picPath", "k", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/ky4$b;", "j", "frameFolder", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/qa3;", "Lcom/oplus/aiunit/vision/ea3;", "b", "(Lcom/oplus/aiunit/vision/qa3;)Lcom/oplus/aiunit/vision/ea3;", "Lcom/oplus/aiunit/vision/c4a;", "Lcom/oplus/aiunit/vision/a4a;", "e", "(Lcom/oplus/aiunit/vision/c4a;)Lcom/oplus/aiunit/vision/a4a;", "Lcom/oplus/aiunit/vision/v7n;", "Lcom/oplus/aiunit/vision/r6n;", "d", "(Lcom/oplus/aiunit/vision/v7n;)Lcom/oplus/aiunit/vision/r6n;", "Ljava/util/List;", "DLI_FLAT_EXTENSIONS", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleRebuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleRebuilder.kt\ncom/heytap/facekit/api/logic/setstyles/StyleRebuilderKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,467:1\n766#2:468\n857#2,2:469\n800#2,11:471\n1549#2:482\n1620#2,3:483\n1559#2:487\n1590#2,4:488\n1549#2:492\n1620#2,3:493\n1726#2,2:496\n1747#2,3:498\n1728#2:501\n1855#2:502\n2624#2,3:503\n1856#2:506\n1549#2:507\n1620#2,3:508\n2624#2,3:511\n223#2,2:514\n1559#2:516\n1590#2,4:517\n1549#2:521\n1620#2,3:522\n1549#2:525\n1620#2,3:526\n1#3:486\n*S KotlinDebug\n*F\n+ 1 StyleRebuilder.kt\ncom/heytap/facekit/api/logic/setstyles/StyleRebuilderKt\n*L\n64#1:468\n64#1:469,2\n67#1:471,11\n69#1:482\n69#1:483,3\n243#1:487\n243#1:488,4\n262#1:492\n262#1:493,3\n292#1:496,2\n293#1:498,3\n292#1:501\n310#1:502\n312#1:503,3\n310#1:506\n329#1:507\n329#1:508,3\n340#1:511,3\n343#1:514,2\n357#1:516\n357#1:517,4\n386#1:521\n386#1:522,3\n390#1:525\n390#1:526,3\n*E\n"})
/* loaded from: classes8.dex */
public final class atl {

    @NotNull
    public static final List<String> a = CollectionsKt.listOf((Object[]) new String[]{".png", ".jpeg", ".jpg"});

    @NotNull
    public static final ssl a(@NotNull String rootPath, @NotNull ssl templateSkeleton, @NotNull StyleSpec spec) {
        ysh yshVarD;
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        Intrinsics.checkNotNullParameter(templateSkeleton, "templateSkeleton");
        Intrinsics.checkNotNullParameter(spec, "spec");
        ssl sslVarA = tsl.a(templateSkeleton);
        List<ysh> listB = cqi.b(sslVarA);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            ysh yshVar = (ysh) obj;
            if (!(yshVar instanceof xs6) && !(yshVar instanceof ra3)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listB) {
            if (obj2 instanceof xs6) {
                arrayList2.add(obj2);
            }
        }
        List<jsl> listA = spec.a();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        for (jsl jslVar : listA) {
            if (jslVar instanceof jsl.Resource) {
                yshVarD = c(rootPath, ((jsl.Resource) jslVar).getSpec());
            } else if (jslVar instanceof jsl.Time) {
                yshVarD = e(((jsl.Time) jslVar).getSpec());
            } else if (jslVar instanceof jsl.PointerTime) {
                ((jsl.PointerTime) jslVar).a();
                yshVarD = b(null);
            } else {
                if (!(jslVar instanceof jsl.Text)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((jsl.Text) jslVar).a();
                yshVarD = d(null);
            }
            arrayList3.add(yshVarD);
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size() + arrayList.size());
        arrayList4.addAll(arrayList3);
        arrayList4.addAll(arrayList);
        ra3 ra3Var = new ra3();
        ra3Var.p(ManifestWidgetType.STYLE_ANIM.getJsonKey());
        sslVarA.a().clear();
        sslVarA.a().addAll(arrayList4);
        sslVarA.a().add(ra3Var);
        sslVarA.a().addAll(arrayList2);
        return sslVarA;
    }

    public static final ea3 b(qa3 qa3Var) {
        new ea3().p(ManifestWidgetType.CLOCK.getJsonKey());
        throw null;
    }

    public static final ysh c(String str, btl btlVar) {
        if (btlVar instanceof btl.ImageRes) {
            a1a a1aVar = new a1a();
            a1aVar.p(ManifestWidgetType.IMAGE.getJsonKey());
            btl.ImageRes imageRes = (btl.ImageRes) btlVar;
            a1aVar.w(imageRes.getSrc());
            a1aVar.q(imageRes.getX());
            a1aVar.r(imageRes.getY());
            a1aVar.o(imageRes.getW());
            a1aVar.m(imageRes.getH());
            String attribute = imageRes.getAttribute();
            if (attribute != null) {
                a1aVar.u(bto.a.b(gc4.a(attribute), a1aVar.getAttributeTable()));
            }
            return a1aVar;
        }
        if (btlVar instanceof btl.VjaRes) {
            zoo zooVar = new zoo();
            zooVar.p(ManifestWidgetType.VJA_ANIMATION.getJsonKey());
            btl.VjaRes vjaRes = (btl.VjaRes) btlVar;
            zooVar.H(vjaRes.getFrameFolder());
            Integer fps = vjaRes.getFps();
            if (fps != null) {
                zooVar.G(fps.intValue());
            }
            Integer jpegQuality = vjaRes.getJpegQuality();
            if (jpegQuality != null) {
                zooVar.L(jpegQuality.intValue());
            }
            Integer loop = vjaRes.getLoop();
            if (loop != null) {
                zooVar.M(loop.intValue());
            }
            zooVar.q(vjaRes.getX());
            zooVar.r(vjaRes.getY());
            zooVar.o(vjaRes.getW());
            zooVar.m(vjaRes.getH());
            HealthBindingSpec health = vjaRes.getHealth();
            if (health != null) {
                zooVar.F(health.getBoundType().getAttribute().getValue());
                zooVar.J(health.getRoot());
                zooVar.I(CollectionsKt.joinToString$default(health.c(), Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null));
                if (!health.f().isEmpty()) {
                    zooVar.K(j09.a.a(health.f()));
                }
            }
            String staticFrame = vjaRes.getStaticFrame();
            if (staticFrame != null) {
                zooVar.N(staticFrame);
            }
            return zooVar;
        }
        if (btlVar instanceof btl.FsRes) {
            r88 r88Var = new r88();
            r88Var.p(ManifestWidgetType.FS_ANIMATION.getJsonKey());
            btl.FsRes fsRes = (btl.FsRes) btlVar;
            r88Var.N(fsRes.getCompositeFolder());
            r88Var.P(fsRes.getFgFolder());
            r88Var.L(fsRes.getAutoSplit());
            Integer fps2 = fsRes.getFps();
            if (fps2 != null) {
                r88Var.R(fps2.intValue());
            }
            Integer loop2 = fsRes.getLoop();
            if (loop2 != null) {
                r88Var.W(loop2.intValue());
            }
            r88Var.q(fsRes.getX());
            r88Var.r(fsRes.getY());
            r88Var.o(fsRes.getW());
            r88Var.m(fsRes.getH());
            HealthBindingSpec health2 = fsRes.getHealth();
            if (health2 != null) {
                r88Var.M(health2.getBoundType().getAttribute().getValue());
                r88Var.V(health2.getRoot());
                r88Var.T(CollectionsKt.joinToString$default(health2.c(), Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null));
                if (!health2.b().isEmpty()) {
                    r88Var.S(j09.a.a(health2.b()));
                }
                if (!health2.d().isEmpty()) {
                    r88Var.U(j09.a.a(health2.d()));
                }
            }
            String compositeStaticFrame = fsRes.getCompositeStaticFrame();
            if (compositeStaticFrame != null) {
                r88Var.O(compositeStaticFrame);
            }
            String fgStaticFrame = fsRes.getFgStaticFrame();
            if (fgStaticFrame != null) {
                r88Var.Q(fgStaticFrame);
            }
            return r88Var;
        }
        if (btlVar instanceof btl.PdaRes) {
            jqe jqeVar = new jqe();
            jqeVar.p(ManifestWidgetType.PNG_DELTA_ANIMATION.getJsonKey());
            btl.PdaRes pdaRes = (btl.PdaRes) btlVar;
            jqeVar.G(pdaRes.getFrameFolder());
            Integer fps3 = pdaRes.getFps();
            if (fps3 != null) {
                jqeVar.F(fps3.intValue());
            }
            Integer loop3 = pdaRes.getLoop();
            if (loop3 != null) {
                jqeVar.K(loop3.intValue());
            }
            jqeVar.q(pdaRes.getX());
            jqeVar.r(pdaRes.getY());
            jqeVar.o(pdaRes.getW());
            jqeVar.m(pdaRes.getH());
            HealthBindingSpec health3 = pdaRes.getHealth();
            if (health3 != null) {
                jqeVar.E(health3.getBoundType().getAttribute().getValue());
                jqeVar.I(health3.getRoot());
                jqeVar.H(CollectionsKt.joinToString$default(health3.c(), Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null));
                if (!health3.f().isEmpty()) {
                    jqeVar.J(j09.a.a(health3.f()));
                }
            }
            String staticFrame2 = pdaRes.getStaticFrame();
            if (staticFrame2 != null) {
                jqeVar.L(staticFrame2);
            }
            return jqeVar;
        }
        if (btlVar instanceof btl.SequenceFrameRes) {
            y1i y1iVar = new y1i();
            y1iVar.p(ManifestWidgetType.SEQUENCE_FRAME.getJsonKey());
            btl.SequenceFrameRes sequenceFrameRes = (btl.SequenceFrameRes) btlVar;
            y1iVar.C(m(str, sequenceFrameRes.getFrameFolder()));
            y1iVar.q(sequenceFrameRes.getX());
            y1iVar.r(sequenceFrameRes.getY());
            y1iVar.o(sequenceFrameRes.getW());
            y1iVar.m(sequenceFrameRes.getH());
            Integer duration = sequenceFrameRes.getDuration();
            if (duration != null) {
                y1iVar.z(duration.intValue());
            }
            Integer delay = sequenceFrameRes.getDelay();
            if (delay != null) {
                y1iVar.y(delay.intValue());
            }
            Boolean isLoop = sequenceFrameRes.getIsLoop();
            if (isLoop != null) {
                y1iVar.A(isLoop.booleanValue());
            }
            return y1iVar;
        }
        if (btlVar instanceof btl.DataLinkageSequenceFrameRes) {
            ky4 ky4Var = new ky4();
            ky4Var.p(ManifestWidgetType.DATA_LINKAGE_SEQUENCE_FRAME.getJsonKey());
            btl.DataLinkageSequenceFrameRes dataLinkageSequenceFrameRes = (btl.DataLinkageSequenceFrameRes) btlVar;
            ky4Var.B(j(str, dataLinkageSequenceFrameRes.getHealth()));
            ky4Var.z(dataLinkageSequenceFrameRes.getInterval());
            ky4Var.A(dataLinkageSequenceFrameRes.getIsLoop());
            ky4Var.q(dataLinkageSequenceFrameRes.getX());
            ky4Var.r(dataLinkageSequenceFrameRes.getY());
            ky4Var.o(dataLinkageSequenceFrameRes.getW());
            ky4Var.m(dataLinkageSequenceFrameRes.getH());
            ky4Var.u(bto.a.b(gc4.a(dataLinkageSequenceFrameRes.getHealth().getBoundType().getAodPicKey()), ky4Var.getAttributeTable()));
            return ky4Var;
        }
        if (btlVar instanceof btl.DataLinkageImageRes) {
            btl.DataLinkageImageRes dataLinkageImageRes = (btl.DataLinkageImageRes) btlVar;
            List<iy4.LinkageSegment> listI = i(str, dataLinkageImageRes.getHealth());
            iy4 iy4Var = new iy4();
            iy4Var.p(ManifestWidgetType.DATA_LINKAGE_IMAGE.getJsonKey());
            iy4Var.u(bto.a.b(gc4.a(dataLinkageImageRes.getHealth().getBoundType().getAodPicKey()), iy4Var.getAttributeTable()));
            iy4Var.z(listI);
            iy4Var.A("");
            iy4Var.q(dataLinkageImageRes.getX());
            iy4Var.r(dataLinkageImageRes.getY());
            iy4Var.o(dataLinkageImageRes.getW());
            iy4Var.m(dataLinkageImageRes.getH());
            return iy4Var;
        }
        if (!(btlVar instanceof btl.MultiImageRes)) {
            throw new NoWhenBranchMatchedException();
        }
        ikc ikcVar = new ikc();
        ikcVar.p(ManifestWidgetType.NUMBER_IMAGE.getJsonKey());
        btl.MultiImageRes multiImageRes = (btl.MultiImageRes) btlVar;
        ikcVar.z(multiImageRes.d());
        ikcVar.y(multiImageRes.getSpacing());
        ikcVar.q(multiImageRes.getX());
        ikcVar.r(multiImageRes.getY());
        ikcVar.o(multiImageRes.getW());
        ikcVar.m(multiImageRes.getH());
        ikcVar.u(bto.a.b(gc4.a(multiImageRes.getAttribute()), ikcVar.getAttributeTable()));
        return ikcVar;
    }

    public static final r6n d(v7n v7nVar) {
        throw null;
    }

    public static final a4a e(ImageTimeStyleSpec imageTimeStyleSpec) {
        a4a a4aVar = new a4a();
        a4aVar.p(ManifestWidgetType.IMAGE_TEXT.getJsonKey());
        a4aVar.L(imageTimeStyleSpec.getSrc());
        a4aVar.q(imageTimeStyleSpec.getX());
        a4aVar.r(imageTimeStyleSpec.getY());
        a4aVar.o(imageTimeStyleSpec.getW());
        a4aVar.m(imageTimeStyleSpec.getH());
        String color = imageTimeStyleSpec.getColor();
        if (color == null) {
            color = "";
        }
        a4aVar.l(color);
        String align = imageTimeStyleSpec.getAlign();
        a4aVar.E(align != null ? align : "");
        Integer spacing = imageTimeStyleSpec.getSpacing();
        a4aVar.K(spacing != null ? spacing.intValue() : 0);
        a4aVar.J(new JsonArray(CollectionsKt.listOf(new JsonObject(MapsKt.mapOf(TuplesKt.to("attribute", JsonElementKt.JsonPrimitive("TIME")), TuplesKt.to("type", JsonElementKt.JsonPrimitive(imageTimeStyleSpec.getTimeType().name())))))));
        AodLayout aodLayout = imageTimeStyleSpec.getAodLayout();
        if (aodLayout != null) {
            a4aVar.H(Integer.valueOf(aodLayout.getX()));
            a4aVar.I(Integer.valueOf(aodLayout.getY()));
            a4aVar.G(Integer.valueOf(aodLayout.getW()));
            a4aVar.F(Integer.valueOf(aodLayout.getH()));
        }
        return a4aVar;
    }

    public static final String f(String str, String str2, int i) {
        Set<String> setG = g(str, str2);
        for (String str3 : a) {
            Iterable iterableUntil = RangesKt.until(0, i);
            if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
                return str3;
            }
            Iterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                Set<String> set = setG;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator<T> it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt.equals((String) it2.next(), iNextInt + str3, true)) {
                            break;
                        }
                    }
                }
            }
            return str3;
        }
        throw new IllegalStateException("DLI 分段单图缺失: root=" + str2 + ", 期望 0.." + (i - 1) + " 同名扩展名（.png/.jpeg/.jpg）");
    }

    public static final Set<String> g(String str, String str2) {
        Object objM4889constructorimpl;
        String strD = r0h.a.d(str, str2);
        if (strD.length() == 0) {
            throw new IllegalStateException("DLI 素材根路径为空: root=" + str2);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(PlatformFileIO_androidKt.g(strD));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            Iterable iterable = (Iterable) objM4889constructorimpl;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default((String) it.next(), '/', (String) null, 2, (Object) null), AbstractJsonLexerKt.STRING_ESC, (String) null, 2, (Object) null));
            }
            return CollectionsKt.toSet(arrayList);
        }
        String message = thM4892exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "no message";
        }
        throw new IllegalStateException("DLI 素材根不可读: root=" + str2 + " path=" + strD + ": " + message);
    }

    public static final void h(String str, List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        Set<String> setG = g(str, StringsKt.substringBeforeLast$default((String) CollectionsKt.first((List) list), '/', (String) null, 2, (Object) null));
        for (String str2 : list) {
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str2, '/', (String) null, 2, (Object) null);
            Set<String> set = setG;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (StringsKt.equals((String) it.next(), strSubstringAfterLast$default, true)) {
                        break;
                    }
                }
            }
            throw new IllegalStateException("DLI 段图不存在: " + str2);
        }
    }

    @NotNull
    public static final List<iy4.LinkageSegment> i(@NotNull String rootPath, @NotNull HealthBindingSpec health) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        Intrinsics.checkNotNullParameter(health, "health");
        List<String> listN = n(rootPath, health);
        f1a.a.d(listN);
        List<Integer> listC = health.c();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
        int i = 0;
        for (Object obj : listC) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new iy4.LinkageSegment(listN.get(i), i == 0 ? 0 : health.c().get(i - 1).intValue(), ((Number) obj).intValue()));
            i = i2;
        }
        return arrayList;
    }

    @NotNull
    public static final List<ky4.SequenceFrameState> j(@NotNull String rootPath, @NotNull HealthBindingSpec health) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        Intrinsics.checkNotNullParameter(health, "health");
        StaticFrameResolver staticFrameResolverA = StaticFrameResolver.INSTANCE.a(rootPath);
        List<Integer> listC = health.c();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
        int i = 0;
        for (Object obj : listC) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue();
            List<String> listM = m(rootPath, health.getRoot() + "/" + i);
            String strP = staticFrameResolverA.p((String) CollectionsKt.getOrNull(health.f(), i), health.getRoot(), i, true);
            if (!Intrinsics.areEqual(CollectionsKt.lastOrNull((List) listM), strP)) {
                listM = CollectionsKt.plus((Collection<? extends String>) listM, strP);
            }
            arrayList.add(new ky4.SequenceFrameState(String.valueOf(iIntValue), listM));
            i = i2;
        }
        return arrayList;
    }

    public static final String k(String str) {
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str, '/', (String) null, 2, (Object) null);
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) strSubstringAfterLast$default, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default <= 0 || iLastIndexOf$default == strSubstringAfterLast$default.length() - 1) {
            throw new IllegalStateException("DLI 段图路径缺少扩展名: " + str);
        }
        String strSubstring = strSubstringAfterLast$default.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        String str2 = "." + strSubstring;
        List<String> list = a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.equals((String) it.next(), str2, true)) {
                    for (String str3 : a) {
                        if (StringsKt.equals(str3, str2, true)) {
                            return str3;
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
        }
        throw new IllegalStateException("DLI 段图扩展名不支持: " + str);
    }

    public static final String l(List<String> list, String str, String str2, int i) {
        String strK;
        Iterator<T> it = list.iterator();
        do {
            strK = null;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            if (str3 != null) {
                if (str3.length() <= 0) {
                    str3 = null;
                }
                if (str3 != null) {
                    strK = k(str3);
                }
            }
        } while (strK == null);
        return strK != null ? strK : f(str, str2, i);
    }

    public static final List<String> m(String str, String str2) {
        r0h r0hVar = r0h.a;
        String strB = r0hVar.b(str2);
        if (strB.length() == 0) {
            throw new IllegalArgumentException("帧目录为空");
        }
        String strD = r0hVar.d(str, str2);
        AnimationFrameLister.ListResult listResultC = AnimationFrameLister.a.c(strD);
        if (listResultC.getErrorMessage() != null) {
            throw new IllegalStateException("帧目录扫描失败: frameFolder=" + str2 + " path=" + strD + ": " + listResultC.getErrorMessage());
        }
        List<String> listB = listResultC.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default((String) it.next(), '/', (String) null, 2, (Object) null), AbstractJsonLexerKt.STRING_ESC, (String) null, 2, (Object) null));
        }
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("帧目录无可用帧: frameFolder=" + str2 + " path=" + strD);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(strB + "/" + ((String) it2.next()));
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List<String> n(String str, HealthBindingSpec healthBindingSpec) {
        int size = healthBindingSpec.c().size();
        List<String> listF = healthBindingSpec.f();
        String strL = !listF.isEmpty() ? l(listF, str, healthBindingSpec.getRoot(), size) : f(str, healthBindingSpec.getRoot(), size);
        IntRange intRangeUntil = RangesKt.until(0, size);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            String str2 = (String) CollectionsKt.getOrNull(listF, iNextInt);
            if (str2 == null) {
                str2 = healthBindingSpec.getRoot() + "/" + iNextInt + strL;
            } else {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 == null) {
                }
            }
            arrayList.add(str2);
        }
        h(str, arrayList);
        return arrayList;
    }
}
