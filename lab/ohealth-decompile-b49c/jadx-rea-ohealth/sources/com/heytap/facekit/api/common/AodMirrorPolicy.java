package com.heytap.facekit.api.common;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.api.model.style.HealthBoundType;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeStyleOption;
import com.oplus.aiunit.vision.AodMaskGeometry;
import com.oplus.aiunit.vision.ResolvedAttribute;
import com.oplus.aiunit.vision.a1a;
import com.oplus.aiunit.vision.a4a;
import com.oplus.aiunit.vision.bto;
import com.oplus.aiunit.vision.cpp;
import com.oplus.aiunit.vision.ea3;
import com.oplus.aiunit.vision.f1a;
import com.oplus.aiunit.vision.gc4;
import com.oplus.aiunit.vision.iy4;
import com.oplus.aiunit.vision.j09;
import com.oplus.aiunit.vision.jqe;
import com.oplus.aiunit.vision.ky4;
import com.oplus.aiunit.vision.mf0;
import com.oplus.aiunit.vision.r88;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.ssl;
import com.oplus.aiunit.vision.tsl;
import com.oplus.aiunit.vision.y1i;
import com.oplus.aiunit.vision.ysh;
import com.oplus.aiunit.vision.zoo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\r\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010!\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u0004\u0018\u00010\b*\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\u00020\u0013*\u00020\u001d2\u0006\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020.2\u0006\u0010-\u001a\u0002012\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020.2\u0006\u0010-\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u0002082\u0006\u0010-\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020.2\u0006\u0010-\u001a\u00020;2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020.2\u0006\u0010-\u001a\u00020;2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010=J\u001f\u0010?\u001a\u00020.2\u0006\u0010-\u001a\u00020;2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u0010=J\u001f\u0010@\u001a\u0002082\u0006\u0010-\u001a\u00020,2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u0002082\u0006\u0010-\u001a\u0002012\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u0002082\u0006\u0010-\u001a\u00020;2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\bD\u0010EJ;\u0010J\u001a\u0002082\u0006\u0010-\u001a\u00020\u00162\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0F2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\b0F2\u0006\u0010I\u001a\u00020\bH\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010O\u001a\u00020\u00182\u0006\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\bH\u0002¢\u0006\u0004\bO\u0010PJ\u001b\u0010Q\u001a\u00020\u0013*\u00020.2\u0006\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\bQ\u0010R¨\u0006S"}, d2 = {"Lcom/heytap/facekit/api/common/AodMirrorPolicy;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ssl;", ImageElement.CONTENT_TYPE_NORMAL, "Lcom/heytap/facekit/api/common/StaticFrameResolver;", "staticFrameResolver", "", "packageResourceRoot", "", "screenWidth", "screenHeight", "e", "(Lcom/oplus/aiunit/vision/ssl;Lcom/heytap/facekit/api/common/StaticFrameResolver;Ljava/lang/String;II)Lcom/oplus/aiunit/vision/ssl;", "path", "b", "(Ljava/lang/String;)Ljava/lang/String;", "group", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/ssl;)V", "Lcom/oplus/aiunit/vision/ysh;", "element", "", "g", "(Lcom/oplus/aiunit/vision/ysh;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ssl;Ljava/lang/String;II)V", "Lcom/oplus/aiunit/vision/a4a;", "resolver", "", "secondTimeElements", "q", "(Lcom/oplus/aiunit/vision/a4a;Lcom/heytap/facekit/api/common/StaticFrameResolver;Ljava/util/List;)V", "v", "(Lcom/oplus/aiunit/vision/a4a;)Ljava/lang/String;", "newType", "u", "(Lcom/oplus/aiunit/vision/a4a;Ljava/lang/String;)V", "Lkotlinx/serialization/json/JsonObject;", "src", "t", "(Lkotlinx/serialization/json/JsonObject;Lcom/heytap/facekit/api/common/StaticFrameResolver;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/zoo;", "source", "Lcom/oplus/aiunit/vision/a1a;", "r", "(Lcom/oplus/aiunit/vision/zoo;Lcom/heytap/facekit/api/common/StaticFrameResolver;)Lcom/oplus/aiunit/vision/a1a;", "Lcom/oplus/aiunit/vision/jqe;", "o", "(Lcom/oplus/aiunit/vision/jqe;Lcom/heytap/facekit/api/common/StaticFrameResolver;)Lcom/oplus/aiunit/vision/a1a;", "Lcom/oplus/aiunit/vision/y1i;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/y1i;)Lcom/oplus/aiunit/vision/a1a;", "Lcom/oplus/aiunit/vision/ky4;", "Lcom/oplus/aiunit/vision/iy4;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/ky4;)Lcom/oplus/aiunit/vision/iy4;", "Lcom/oplus/aiunit/vision/r88;", "k", "(Lcom/oplus/aiunit/vision/r88;Lcom/heytap/facekit/api/common/StaticFrameResolver;)Lcom/oplus/aiunit/vision/a1a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "n", "(Lcom/oplus/aiunit/vision/zoo;Lcom/heytap/facekit/api/common/StaticFrameResolver;)Lcom/oplus/aiunit/vision/iy4;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/jqe;Lcom/heytap/facekit/api/common/StaticFrameResolver;)Lcom/oplus/aiunit/vision/iy4;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/r88;Lcom/heytap/facekit/api/common/StaticFrameResolver;)Lcom/oplus/aiunit/vision/iy4;", "", "endValues", "segmentPics", "picKey", "c", "(Lcom/oplus/aiunit/vision/ysh;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/oplus/aiunit/vision/iy4;", "boundType", "healthRoot", "healthEndValues", "f", "(ILjava/lang/String;Ljava/lang/String;)Z", "d", "(Lcom/oplus/aiunit/vision/a1a;Lcom/oplus/aiunit/vision/ysh;)V", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAodMirrorPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AodMirrorPolicy.kt\ncom/heytap/facekit/api/common/AodMirrorPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,532:1\n1747#2,3:533\n1549#2:536\n1620#2,3:537\n1559#2:541\n1590#2,4:542\n1559#2:546\n1590#2,4:547\n1559#2:551\n1590#2,4:552\n1#3:540\n*S KotlinDebug\n*F\n+ 1 AodMirrorPolicy.kt\ncom/heytap/facekit/api/common/AodMirrorPolicy\n*L\n201#1:533,3\n260#1:536\n260#1:537,3\n362#1:541\n362#1:542,4\n368#1:546\n368#1:547,4\n495#1:551\n495#1:552,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AodMirrorPolicy {

    @NotNull
    public static final AodMirrorPolicy a = new AodMirrorPolicy();

    public final void a(ssl group, String packageResourceRoot, int screenWidth, int screenHeight) {
        List<ysh> listA = group.a();
        boolean z = false;
        if (!(listA instanceof Collection) || !listA.isEmpty()) {
            Iterator<T> it = listA.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ysh yshVar = (ysh) it.next();
                if ((yshVar instanceof a1a) && mf0.a.d((a1a) yshVar)) {
                    z = true;
                    break;
                }
            }
        }
        AodMaskGeometry aodMaskGeometry = new AodMaskGeometry(screenWidth, screenHeight);
        mf0 mf0Var = mf0.a;
        mf0Var.b(packageResourceRoot, aodMaskGeometry);
        if (z) {
            return;
        }
        group.a().add(mf0Var.a(aodMaskGeometry));
    }

    @NotNull
    public final String b(@NotNull String path) {
        String strSubstring;
        String str;
        Intrinsics.checkNotNullParameter(path, "path");
        int iMax = Math.max(StringsKt.lastIndexOf$default((CharSequence) path, '/', 0, false, 6, (Object) null), StringsKt.lastIndexOf$default((CharSequence) path, AbstractJsonLexerKt.STRING_ESC, 0, false, 6, (Object) null));
        if (iMax >= 0) {
            strSubstring = path.substring(0, iMax + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            strSubstring = "";
        }
        if (iMax >= 0) {
            String strSubstring2 = path.substring(iMax + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            str = strSubstring2;
        } else {
            str = path;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default <= 0) {
            return strSubstring + str + "_aod";
        }
        String strSubstring3 = str.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
        String strSubstring4 = str.substring(iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "this as java.lang.String).substring(startIndex)");
        return strSubstring + strSubstring3 + "_aod" + strSubstring4;
    }

    public final iy4 c(ysh source, List<Integer> endValues, List<String> segmentPics, String picKey) {
        f1a.a.d(segmentPics);
        List<Integer> list = endValues;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new iy4.LinkageSegment(segmentPics.get(i), i == 0 ? 0 : endValues.get(i - 1).intValue(), ((Number) obj).intValue()));
            i = i2;
        }
        iy4 iy4Var = new iy4();
        iy4Var.p(ManifestWidgetType.DATA_LINKAGE_IMAGE.getJsonKey());
        iy4Var.u(bto.a.b(gc4.a(picKey), AttributeTable.PIC));
        iy4Var.z(arrayList);
        iy4Var.q(source.getX());
        iy4Var.r(source.getY());
        iy4Var.o(source.getW());
        iy4Var.m(source.getAndroidx.media3.exoplayer.upstream.CmcdData.STREAMING_FORMAT_HLS java.lang.String());
        iy4Var.n(source.getLayerIndex());
        return iy4Var;
    }

    public final void d(a1a a1aVar, ysh yshVar) {
        a1aVar.q(yshVar.getX());
        a1aVar.r(yshVar.getY());
        a1aVar.o(yshVar.getW());
        a1aVar.m(yshVar.getAndroidx.media3.exoplayer.upstream.CmcdData.STREAMING_FORMAT_HLS java.lang.String());
        a1aVar.n(yshVar.getLayerIndex());
    }

    @NotNull
    public final ssl e(@NotNull ssl normal, @NotNull StaticFrameResolver staticFrameResolver, @NotNull String packageResourceRoot, int screenWidth, int screenHeight) {
        ysh yshVarH;
        Intrinsics.checkNotNullParameter(normal, "normal");
        Intrinsics.checkNotNullParameter(staticFrameResolver, "staticFrameResolver");
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        ssl sslVarA = tsl.a(normal);
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        int size = sslVarA.a().size();
        for (int i = 0; i < size; i++) {
            ysh yshVar = sslVarA.a().get(i);
            if (yshVar instanceof zoo) {
                zoo zooVar = (zoo) yshVar;
                yshVarH = f(zooVar.getBoundType(), zooVar.getHealthRoot(), zooVar.getHealthEndValues()) ? n(zooVar, staticFrameResolver) : r(zooVar, staticFrameResolver);
            } else if (yshVar instanceof r88) {
                r88 r88Var = (r88) yshVar;
                if (f(r88Var.getBoundType(), r88Var.getHealthRoot(), r88Var.getHealthEndValues())) {
                    yshVarH = l(r88Var, staticFrameResolver);
                } else if (r88Var.getAutoSplit()) {
                    yshVarH = i(r88Var, staticFrameResolver);
                } else {
                    if (r88Var.getCompositeFolder().length() > 0) {
                        arrayList.add(j(r88Var, staticFrameResolver));
                    }
                    yshVarH = k(r88Var, staticFrameResolver);
                }
            } else if (yshVar instanceof jqe) {
                jqe jqeVar = (jqe) yshVar;
                yshVarH = f(jqeVar.getBoundType(), jqeVar.getHealthRoot(), jqeVar.getHealthEndValues()) ? m(jqeVar, staticFrameResolver) : o(jqeVar, staticFrameResolver);
            } else if (yshVar instanceof y1i) {
                yshVarH = p((y1i) yshVar);
            } else if (yshVar instanceof ky4) {
                yshVarH = h((ky4) yshVar);
            } else {
                if (yshVar instanceof a4a) {
                    q((a4a) yshVar, staticFrameResolver, arrayList2);
                }
                yshVarH = null;
            }
            if (yshVarH != null) {
                sslVarA.a().set(i, yshVarH);
            }
        }
        sslVarA.a().addAll(0, arrayList);
        CollectionsKt.removeAll((List) sslVarA.a(), (Function1) new Function1<ysh, Boolean>() { // from class: com.heytap.facekit.api.common.AodMirrorPolicy$deriveAod$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull ysh it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf((it instanceof ra3) || CollectionsKt.contains(arrayList2, it));
            }
        });
        a(sslVarA, packageResourceRoot, screenWidth, screenHeight);
        s(sslVarA);
        return sslVarA;
    }

    public final boolean f(int boundType, String healthRoot, String healthEndValues) {
        return cpp.INSTANCE.a(boundType) && healthRoot.length() > 0 && healthEndValues.length() > 0;
    }

    public final boolean g(ysh element) {
        String strV;
        if (element instanceof ea3) {
            return true;
        }
        return (!(element instanceof a4a) || (strV = v((a4a) element)) == null || Intrinsics.areEqual(strV, "SECOND")) ? false : true;
    }

    public final iy4 h(ky4 source) {
        ResolvedAttribute attribute = source.getAttribute();
        if (attribute == null) {
            throw new IllegalStateException("AOD DataLinkageSequenceFrame 镜像失败: attribute 为空");
        }
        List<ky4.SequenceFrameState> listW = source.w();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listW, 10));
        int i = 0;
        for (Object obj : listW) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ky4.SequenceFrameState sequenceFrameState = (ky4.SequenceFrameState) obj;
            Integer intOrNull = StringsKt.toIntOrNull(sequenceFrameState.getDataValue());
            if (intOrNull == null) {
                throw new IllegalStateException("AOD DataLinkageSequenceFrame 镜像失败: state[" + i + "] dataValue 非数字: " + sequenceFrameState.getDataValue());
            }
            arrayList.add(intOrNull);
            i = i2;
        }
        List<ky4.SequenceFrameState> listW2 = source.w();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listW2, 10));
        int i3 = 0;
        for (Object obj2 : listW2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) CollectionsKt.lastOrNull((List) ((ky4.SequenceFrameState) obj2).b());
            if (str == null) {
                throw new IllegalStateException("AOD DataLinkageSequenceFrame 镜像失败: state[" + i3 + "] frames 为空");
            }
            arrayList2.add(new iy4.LinkageSegment(str, i3 == 0 ? 0 : ((Number) arrayList.get(i3 - 1)).intValue(), ((Number) arrayList.get(i3)).intValue()));
            i3 = i4;
        }
        iy4 iy4Var = new iy4();
        iy4Var.p(ManifestWidgetType.DATA_LINKAGE_IMAGE.getJsonKey());
        iy4Var.u(attribute);
        iy4Var.z(arrayList2);
        iy4Var.q(source.getX());
        iy4Var.r(source.getY());
        iy4Var.o(source.getW());
        iy4Var.m(source.getAndroidx.media3.exoplayer.upstream.CmcdData.STREAMING_FORMAT_HLS java.lang.String());
        iy4Var.n(source.getLayerIndex());
        return iy4Var;
    }

    public final a1a i(r88 source, StaticFrameResolver resolver) {
        a1a a1aVar = new a1a();
        a1aVar.p(ManifestWidgetType.IMAGE.getJsonKey());
        String compositeStaticFrame = source.getCompositeStaticFrame();
        if (compositeStaticFrame.length() <= 0) {
            compositeStaticFrame = null;
        }
        String strL = resolver.l(compositeStaticFrame, source.getCompositeFolder(), source.getFgFolder());
        if (strL != null) {
            a1aVar.w(strL);
            a.d(a1aVar, source);
            return a1aVar;
        }
        throw new IllegalStateException("AOD 静态帧解析失败: fs compositeStaticFrame, compositeFolder=" + source.getCompositeFolder());
    }

    public final a1a j(r88 source, StaticFrameResolver resolver) {
        a1a a1aVar = new a1a();
        a1aVar.p(ManifestWidgetType.IMAGE.getJsonKey());
        String compositeStaticFrame = source.getCompositeStaticFrame();
        if (compositeStaticFrame.length() <= 0) {
            compositeStaticFrame = null;
        }
        String strL = resolver.l(compositeStaticFrame, source.getCompositeFolder(), source.getFgFolder());
        if (strL != null) {
            a1aVar.w(strL);
            a.d(a1aVar, source);
            return a1aVar;
        }
        throw new IllegalStateException("AOD 静态帧解析失败: fs compositeStaticFrame bg, compositeFolder=" + source.getCompositeFolder());
    }

    public final a1a k(r88 source, StaticFrameResolver resolver) {
        a1a a1aVar = new a1a();
        a1aVar.p(ManifestWidgetType.IMAGE.getJsonKey());
        String fgStaticFrame = source.getFgStaticFrame();
        if (fgStaticFrame.length() <= 0) {
            fgStaticFrame = null;
        }
        a1aVar.w(resolver.m(fgStaticFrame, source.getFgFolder()));
        a.d(a1aVar, source);
        return a1aVar;
    }

    public final iy4 l(r88 source, StaticFrameResolver resolver) {
        String aodPicKey;
        int boundType = source.getBoundType();
        HealthBoundType healthBoundTypeA = HealthBoundType.INSTANCE.a(boundType);
        if (healthBoundTypeA != null && (aodPicKey = healthBoundTypeA.getAodPicKey()) != null) {
            List<Integer> listC = cpp.INSTANCE.c(source.getHealthEndValues());
            return c(source, listC, resolver.o(j09.a.c(source.G()), source.getHealthRoot(), listC.size()), aodPicKey);
        }
        throw new IllegalStateException("AOD 健康镜像失败: boundType=" + boundType + " 非健康绑定类型");
    }

    public final iy4 m(jqe source, StaticFrameResolver resolver) {
        String aodPicKey;
        int boundType = source.getBoundType();
        HealthBoundType healthBoundTypeA = HealthBoundType.INSTANCE.a(boundType);
        if (healthBoundTypeA != null && (aodPicKey = healthBoundTypeA.getAodPicKey()) != null) {
            List<Integer> listC = cpp.INSTANCE.c(source.getHealthEndValues());
            return c(source, listC, resolver.q(j09.a.c(source.z()), source.getHealthRoot(), listC.size(), true), aodPicKey);
        }
        throw new IllegalStateException("AOD 健康镜像失败: boundType=" + boundType + " 非健康绑定类型");
    }

    public final iy4 n(zoo source, StaticFrameResolver resolver) {
        String aodPicKey;
        int boundType = source.getBoundType();
        HealthBoundType healthBoundTypeA = HealthBoundType.INSTANCE.a(boundType);
        if (healthBoundTypeA != null && (aodPicKey = healthBoundTypeA.getAodPicKey()) != null) {
            List<Integer> listC = cpp.INSTANCE.c(source.getHealthEndValues());
            return c(source, listC, resolver.r(j09.a.c(source.z()), source.getHealthRoot(), listC.size()), aodPicKey);
        }
        throw new IllegalStateException("AOD 健康镜像失败: boundType=" + boundType + " 非健康绑定类型");
    }

    public final a1a o(jqe source, StaticFrameResolver resolver) {
        a1a a1aVar = new a1a();
        a1aVar.p(ManifestWidgetType.IMAGE.getJsonKey());
        String staticFrame = source.getStaticFrame();
        if (staticFrame.length() <= 0) {
            staticFrame = null;
        }
        a1aVar.w(resolver.s(staticFrame, source.getFrameFolder()));
        a.d(a1aVar, source);
        return a1aVar;
    }

    public final a1a p(y1i source) {
        a1a a1aVar = new a1a();
        a1aVar.p(ManifestWidgetType.IMAGE.getJsonKey());
        String str = (String) CollectionsKt.firstOrNull((List) source.B());
        if (str == null) {
            throw new IllegalStateException("AOD 首帧解析失败: SequenceFrame src 为空");
        }
        a1aVar.w(str);
        a.d(a1aVar, source);
        return a1aVar;
    }

    public final void q(a4a element, StaticFrameResolver resolver, List<a4a> secondTimeElements) {
        String strV = v(element);
        if (strV == null) {
            return;
        }
        if (Intrinsics.areEqual(strV, "SECOND")) {
            secondTimeElements.add(element);
            return;
        }
        element.L(t(element.getSrc(), resolver));
        if (Intrinsics.areEqual(strV, "TIME")) {
            u(element, TimeStyleOption.TYPE_HOUR_MINUTE);
        }
        Integer aodX = element.getAodX();
        Integer aodY = element.getAodY();
        Integer aodW = element.getAodW();
        Integer aodH = element.getAodH();
        if (aodX != null && aodY != null && aodW != null && aodH != null) {
            element.q(aodX.intValue());
            element.r(aodY.intValue());
            element.o(aodW.intValue());
            element.m(aodH.intValue());
        }
        element.v();
    }

    public final a1a r(zoo source, StaticFrameResolver resolver) {
        a1a a1aVar = new a1a();
        a1aVar.p(ManifestWidgetType.IMAGE.getJsonKey());
        String staticFrame = source.getStaticFrame();
        if (staticFrame.length() <= 0) {
            staticFrame = null;
        }
        a1aVar.w(resolver.t(staticFrame, source.getFrameFolder()));
        a.d(a1aVar, source);
        return a1aVar;
    }

    public final void s(ssl group) {
        ArrayList arrayList = new ArrayList();
        Iterator<ysh> it = group.a().iterator();
        while (it.hasNext()) {
            ysh next = it.next();
            if (g(next)) {
                arrayList.add(next);
                it.remove();
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        group.a().addAll(arrayList);
    }

    public final JsonObject t(JsonObject src, StaticFrameResolver resolver) {
        if (src.isEmpty()) {
            return src;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(src.size());
        for (Map.Entry<String, JsonElement> entry : src.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            JsonPrimitive jsonPrimitive = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
            String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
            if (content == null || content.length() == 0) {
                linkedHashMap.put(key, value);
            } else {
                String strB = b(content);
                linkedHashMap.put(key, resolver.c(strB) ? JsonElementKt.JsonPrimitive(strB) : (JsonPrimitive) value);
            }
        }
        return new JsonObject(linkedHashMap);
    }

    public final void u(a4a a4aVar, String str) {
        JsonArray group = a4aVar.getGroup();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(group, 10));
        for (JsonElement jsonObject : group) {
            JsonObject jsonObject2 = jsonObject instanceof JsonObject ? (JsonObject) jsonObject : null;
            if (jsonObject2 != null) {
                Object obj = jsonObject2.get((Object) "attribute");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, "TIME")) {
                    Map mutableMap = MapsKt.toMutableMap(jsonObject2);
                    mutableMap.put("type", JsonElementKt.JsonPrimitive(str));
                    jsonObject = new JsonObject(mutableMap);
                }
            }
            arrayList.add(jsonObject);
        }
        a4aVar.J(new JsonArray(arrayList));
    }

    public final String v(a4a a4aVar) {
        Iterator<JsonElement> it = a4aVar.getGroup().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JsonElement next = it.next();
            JsonObject jsonObject = next instanceof JsonObject ? (JsonObject) next : null;
            if (jsonObject != null) {
                Object obj = jsonObject.get((Object) "attribute");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, "TIME")) {
                    Object obj2 = jsonObject.get((Object) "type");
                    JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    if (jsonPrimitive2 != null) {
                        return JsonElementKt.getContentOrNull(jsonPrimitive2);
                    }
                }
            }
        }
        return null;
    }
}
