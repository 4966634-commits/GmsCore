package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.oplus.aiunit.vision.iy4;
import com.oplus.aiunit.vision.ky4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\t\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\t\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\t\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00062\u0006\u0010\t\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00062\u0006\u0010\t\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00062\u0006\u0010\t\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020>H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020AH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020DH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020JH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020MH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020PH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020SH\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020VH\u0002¢\u0006\u0004\bW\u0010X¨\u0006Y"}, d2 = {"Lcom/oplus/aiunit/vision/zsh;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ysh;", "element", "Lkotlinx/serialization/json/JsonObject;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ysh;)Lkotlinx/serialization/json/JsonObject;", "e", "x", "Lcom/oplus/aiunit/vision/xs6;", "k", "(Lcom/oplus/aiunit/vision/xs6;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/ra3;", "v", "(Lcom/oplus/aiunit/vision/ra3;)Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "B", "(Lkotlinx/serialization/json/JsonObjectBuilder;Lcom/oplus/aiunit/vision/ysh;)V", "Lcom/oplus/aiunit/vision/xx4;", "z", "(Lkotlinx/serialization/json/JsonObjectBuilder;Lcom/oplus/aiunit/vision/xx4;)V", "Lcom/oplus/aiunit/vision/h78;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lkotlinx/serialization/json/JsonObjectBuilder;Lcom/oplus/aiunit/vision/h78;)V", "Lcom/oplus/aiunit/vision/m83;", "(Lcom/oplus/aiunit/vision/m83;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/o83;", "f", "(Lcom/oplus/aiunit/vision/o83;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/hl3;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/hl3;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/iy4;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/iy4;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/ky4;", "j", "(Lcom/oplus/aiunit/vision/ky4;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/y1i;", "u", "(Lcom/oplus/aiunit/vision/y1i;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/r9b;", "q", "(Lcom/oplus/aiunit/vision/r9b;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/hm0;", "b", "(Lcom/oplus/aiunit/vision/hm0;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/a1a;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/a1a;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/rua;", "o", "(Lcom/oplus/aiunit/vision/rua;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/y5h;", "t", "(Lcom/oplus/aiunit/vision/y5h;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/ikc;", "r", "(Lcom/oplus/aiunit/vision/ikc;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/tua;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/tua;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/jm0;", "c", "(Lcom/oplus/aiunit/vision/jm0;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/r6n;", "w", "(Lcom/oplus/aiunit/vision/r6n;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/lm0;", "d", "(Lcom/oplus/aiunit/vision/lm0;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/ea3;", "g", "(Lcom/oplus/aiunit/vision/ea3;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/a4a;", "n", "(Lcom/oplus/aiunit/vision/a4a;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/r88;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/r88;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/zoo;", "y", "(Lcom/oplus/aiunit/vision/zoo;)Lkotlinx/serialization/json/JsonObject;", "Lcom/oplus/aiunit/vision/jqe;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/jqe;)Lkotlinx/serialization/json/JsonObject;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScreenElementJsonEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenElementJsonEncoder.kt\ncom/heytap/facekit/manifest/ScreenElementJsonEncoder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,400:1\n27#2,4:401\n27#2,4:405\n27#2,4:409\n27#2,4:413\n27#2,4:417\n27#2,4:421\n27#2,3:425\n27#2,4:431\n30#2:436\n27#2,3:437\n27#2,3:443\n30#2:450\n30#2:452\n27#2,3:453\n30#2:460\n27#2,4:461\n27#2,4:465\n27#2,4:469\n27#2,4:473\n27#2,4:477\n27#2,3:481\n30#2:488\n27#2,4:489\n27#2,4:493\n27#2,4:497\n27#2,4:501\n27#2,4:505\n27#2,4:509\n27#2,4:513\n27#2,4:517\n27#2,4:521\n1549#3:428\n1620#3,2:429\n1622#3:435\n1549#3:440\n1620#3,2:441\n1549#3:446\n1620#3,3:447\n1622#3:451\n1549#3:456\n1620#3,3:457\n1549#3:484\n1620#3,3:485\n*S KotlinDebug\n*F\n+ 1 ScreenElementJsonEncoder.kt\ncom/heytap/facekit/manifest/ScreenElementJsonEncoder\n*L\n84#1:401,4\n91#1:405,4\n98#1:409,4\n126#1:413,4\n131#1:417,4\n137#1:421,4\n146#1:425,3\n154#1:431,4\n146#1:436\n169#1:437,3\n175#1:443,3\n175#1:450\n169#1:452\n190#1:453,3\n190#1:460\n198#1:461,4\n203#1:465,4\n213#1:469,4\n219#1:473,4\n225#1:477,4\n235#1:481,3\n235#1:488\n246#1:489,4\n256#1:493,4\n268#1:497,4\n278#1:501,4\n292#1:505,4\n302#1:509,4\n322#1:513,4\n350#1:517,4\n371#1:521,4\n153#1:428\n153#1:429,2\n153#1:435\n174#1:440\n174#1:441,2\n179#1:446\n179#1:447,3\n174#1:451\n194#1:456\n194#1:457,3\n241#1:484\n241#1:485,3\n*E\n"})
/* loaded from: classes8.dex */
public final class zsh {

    @NotNull
    public static final zsh a = new zsh();

    public final void A(JsonObjectBuilder jsonObjectBuilder, h78 h78Var) {
        z(jsonObjectBuilder, h78Var);
        JsonElementBuildersKt.put(jsonObjectBuilder, "duration", Integer.valueOf(h78Var.getDuration()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "delay", Integer.valueOf(h78Var.getDelay()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "isLoop", Boolean.valueOf(h78Var.getIsLoop()));
    }

    public final void B(JsonObjectBuilder jsonObjectBuilder, ysh yshVar) {
        JsonElementBuildersKt.put(jsonObjectBuilder, "widget", yshVar.getWidgetType());
        if (yshVar.getId().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", yshVar.getId());
        }
        if (yshVar.getMatchId().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "matchID", yshVar.getMatchId());
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "x", Integer.valueOf(yshVar.getX()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "y", Integer.valueOf(yshVar.getY()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "w", Integer.valueOf(yshVar.getW()));
        JsonElementBuildersKt.put(jsonObjectBuilder, CmcdData.STREAMING_FORMAT_HLS, Integer.valueOf(yshVar.getAndroidx.media3.exoplayer.upstream.CmcdData.STREAMING_FORMAT_HLS java.lang.String()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "color", yshVar.getColor());
        if (yshVar.getName().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "name", yshVar.getName());
        }
    }

    @NotNull
    public final JsonObject a(@NotNull ysh element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return element instanceof o83 ? f((o83) element) : element instanceof m83 ? e((m83) element) : element instanceof hl3 ? h((hl3) element) : element instanceof iy4 ? i((iy4) element) : element instanceof ky4 ? j((ky4) element) : element instanceof xs6 ? k((xs6) element) : element instanceof ra3 ? v((ra3) element) : element instanceof y1i ? u((y1i) element) : element instanceof r9b ? q((r9b) element) : element instanceof hm0 ? b((hm0) element) : element instanceof jm0 ? c((jm0) element) : element instanceof r88 ? l((r88) element) : element instanceof jqe ? s((jqe) element) : element instanceof a1a ? m((a1a) element) : element instanceof rua ? o((rua) element) : element instanceof tua ? p((tua) element) : element instanceof ikc ? r((ikc) element) : element instanceof y5h ? t((y5h) element) : element instanceof zoo ? y((zoo) element) : element instanceof lm0 ? d((lm0) element) : element instanceof a4a ? n((a4a) element) : element instanceof r6n ? w((r6n) element) : element instanceof ea3 ? g((ea3) element) : x(element);
    }

    public final JsonObject b(hm0 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (e.getSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "src", e.getSrc());
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "centerX", Integer.valueOf(e.getCenterX()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "centerY", Integer.valueOf(e.getCenterY()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "startAngle", Float.valueOf(e.getStartAngle()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "endAngle", Float.valueOf(e.getEndAngle()));
        return jsonObjectBuilder.build();
    }

    public final JsonObject c(jm0 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (e.getSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "src", e.getSrc());
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "lineWidth", Integer.valueOf(e.getLineWidth()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "startAngle", Float.valueOf(e.getStartAngle()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "sweepAngle", Float.valueOf(e.getSweepAngle()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "startColor", e.getStartColor());
        JsonElementBuildersKt.put(jsonObjectBuilder, "endColor", e.getEndColor());
        JsonElementBuildersKt.put(jsonObjectBuilder, "bgColor", e.getBgColor());
        return jsonObjectBuilder.build();
    }

    public final JsonObject d(lm0 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (e.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_STRING java.lang.String().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, TypedValues.Custom.S_STRING, e.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_STRING java.lang.String());
        }
        if (e.getFont().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, FontOption.TYPE_FONT, e.getFont());
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "textSize", Integer.valueOf(e.getTextSize()));
        if (e.getAlign().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "align", e.getAlign());
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "radius", Integer.valueOf(e.getRadius()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "startAngle", Float.valueOf(e.getStartAngle()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "sweepAngle", Float.valueOf(e.getSweepAngle()));
        return jsonObjectBuilder.build();
    }

    public final JsonObject e(m83 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        a.B(jsonObjectBuilder, e);
        if (e.getAction().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, Constants.EXTRA_INTENT_ACTION, e.getAction());
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject f(o83 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        a.B(jsonObjectBuilder, e);
        if (e.getAction().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, Constants.EXTRA_INTENT_ACTION, e.getAction());
        }
        if (e.getSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "src", e.getSrc());
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject g(ea3 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        JsonElementBuildersKt.put(jsonObjectBuilder, "center_x", Integer.valueOf(e.getCenterX()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "center_y", Integer.valueOf(e.getCenterY()));
        if (e.getHourSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "hourSrc", e.getHourSrc());
        }
        if (e.getMinuteSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "minuteSrc", e.getMinuteSrc());
        }
        if (e.getSecondSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "secondSrc", e.getSecondSrc());
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject h(hl3 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        JsonElementBuildersKt.put(jsonObjectBuilder, "complicationId", Integer.valueOf(e.getComplicationId()));
        if (e.getComplicationType().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "complicationType", e.getComplicationType());
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject i(iy4 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (!e.x().isEmpty()) {
            List<iy4.LinkageSegment> listX = e.x();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listX, 10));
            for (iy4.LinkageSegment linkageSegment : listX) {
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, "pic", linkageSegment.getPic());
                JsonElementBuildersKt.put(jsonObjectBuilder2, "rangeFrom", Integer.valueOf(linkageSegment.getRangeFrom()));
                JsonElementBuildersKt.put(jsonObjectBuilder2, "rangeTo", Integer.valueOf(linkageSegment.getRangeTo()));
                arrayList.add(jsonObjectBuilder2.build());
            }
            jsonObjectBuilder.put("src", new JsonArray(arrayList));
        } else if (e.getSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "src", e.getSrc());
        }
        if (e.getLinkageKey().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "linkageKey", e.getLinkageKey());
        }
        if (e.getLinkageData().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "linkageData", e.getLinkageData());
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject j(ky4 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (!e.w().isEmpty()) {
            List<ky4.SequenceFrameState> listW = e.w();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listW, 10));
            for (ky4.SequenceFrameState sequenceFrameState : listW) {
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, "dataValue", sequenceFrameState.getDataValue());
                List<String> listB = sequenceFrameState.b();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
                Iterator<T> it = listB.iterator();
                while (it.hasNext()) {
                    arrayList2.add(JsonElementKt.JsonPrimitive((String) it.next()));
                }
                jsonObjectBuilder2.put("frames", new JsonArray(arrayList2));
                arrayList.add(jsonObjectBuilder2.build());
            }
            jsonObjectBuilder.put("src", new JsonArray(arrayList));
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "interval", Integer.valueOf(e.getInterval()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "isLoop", Boolean.valueOf(e.getIsLoop()));
        return jsonObjectBuilder.build();
    }

    public final JsonObject k(xs6 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "widget", e.getWidgetType());
        jsonObjectBuilder.put("group", e.getGroup());
        return jsonObjectBuilder.build();
    }

    public final JsonObject l(r88 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        a.B(jsonObjectBuilder, e);
        JsonElementBuildersKt.put(jsonObjectBuilder, "fps", Integer.valueOf(e.getFps()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "loop", Integer.valueOf(e.getLoop()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "align", Integer.valueOf(e.getAlignStyle()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "alian_obj", Integer.valueOf(e.getAlignObj()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "tag_click", Integer.valueOf(e.getTagClick() ? 1 : 0));
        JsonElementBuildersKt.put(jsonObjectBuilder, "tag_wf_enter", Integer.valueOf(e.getTagWfEnter() ? 1 : 0));
        JsonElementBuildersKt.put(jsonObjectBuilder, "composite_folder", e.getCompositeFolder());
        JsonElementBuildersKt.put(jsonObjectBuilder, "fg_folder", e.getFgFolder());
        JsonElementBuildersKt.put(jsonObjectBuilder, "auto_split", Integer.valueOf(e.getAutoSplit() ? 1 : 0));
        JsonElementBuildersKt.put(jsonObjectBuilder, "bound_type", Integer.valueOf(e.getBoundType()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "health_root", e.getHealthRoot());
        JsonElementBuildersKt.put(jsonObjectBuilder, "health_end_values", e.getHealthEndValues());
        if (e.getCompositeStaticFrame().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "composite_static_frame", e.getCompositeStaticFrame());
        }
        if (e.getFgStaticFrame().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "fg_static_frame", e.getFgStaticFrame());
        }
        JsonArray jsonArrayA = i09.a(e.E());
        if (jsonArrayA != null) {
            jsonObjectBuilder.put("health_composite_static_frames", jsonArrayA);
        }
        JsonArray jsonArrayA2 = i09.a(e.G());
        if (jsonArrayA2 != null) {
            jsonObjectBuilder.put("health_fg_static_frames", jsonArrayA2);
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject m(a1a e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (e.getSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "src", e.getSrc());
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject n(a4a e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (!e.getSrc().isEmpty()) {
            jsonObjectBuilder.put("src", e.getSrc());
        }
        jsonObjectBuilder.put("group", e.getGroup());
        JsonElementBuildersKt.put(jsonObjectBuilder, "spacing", Integer.valueOf(e.getSpacing()));
        if (e.getAlign().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "align", e.getAlign());
        }
        Integer aodX = e.getAodX();
        Integer aodY = e.getAodY();
        Integer aodW = e.getAodW();
        Integer aodH = e.getAodH();
        if (aodX != null && aodY != null && aodW != null && aodH != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "aod_x", aodX);
            JsonElementBuildersKt.put(jsonObjectBuilder, "aod_y", aodY);
            JsonElementBuildersKt.put(jsonObjectBuilder, "aod_w", aodW);
            JsonElementBuildersKt.put(jsonObjectBuilder, "aod_h", aodH);
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject o(rua e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (e.getSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "src", e.getSrc());
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject p(tua e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (e.getSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "src", e.getSrc());
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "lineWidth", Integer.valueOf(e.getLineWidth()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "startColor", e.getStartColor());
        JsonElementBuildersKt.put(jsonObjectBuilder, "endColor", e.getEndColor());
        JsonElementBuildersKt.put(jsonObjectBuilder, "bgColor", e.getBgColor());
        return jsonObjectBuilder.build();
    }

    public final JsonObject q(r9b e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        a.B(jsonObjectBuilder, e);
        if (e.getSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "src", e.getSrc());
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject r(ikc e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (!e.w().isEmpty()) {
            List<String> listW = e.w();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listW, 10));
            Iterator<T> it = listW.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder.put("src", new JsonArray(arrayList));
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "spacing", Integer.valueOf(e.getSpacing()));
        return jsonObjectBuilder.build();
    }

    public final JsonObject s(jqe e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        a.B(jsonObjectBuilder, e);
        JsonElementBuildersKt.put(jsonObjectBuilder, "fps", Integer.valueOf(e.getFps()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "loop", Integer.valueOf(e.getLoop()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "align", Integer.valueOf(e.getAlignStyle()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "alian_obj", Integer.valueOf(e.getAlignObj()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "tag_click", Integer.valueOf(e.getTagClick() ? 1 : 0));
        JsonElementBuildersKt.put(jsonObjectBuilder, "tag_wf_enter", Integer.valueOf(e.getTagWfEnter() ? 1 : 0));
        JsonElementBuildersKt.put(jsonObjectBuilder, "frame_folder", e.getFrameFolder());
        JsonElementBuildersKt.put(jsonObjectBuilder, "bound_type", Integer.valueOf(e.getBoundType()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "health_root", e.getHealthRoot());
        JsonElementBuildersKt.put(jsonObjectBuilder, "health_end_values", e.getHealthEndValues());
        if (e.getStaticFrame().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "static_frame", e.getStaticFrame());
        }
        JsonArray jsonArrayA = i09.a(e.z());
        if (jsonArrayA != null) {
            jsonObjectBuilder.put("health_static_frames", jsonArrayA);
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject t(y5h e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (e.getSrc().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "src", e.getSrc());
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "centerX", Integer.valueOf(e.getCenterX()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "centerY", Integer.valueOf(e.getCenterY()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "startAngle", Float.valueOf(e.getStartAngle()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "endAngle", Float.valueOf(e.getEndAngle()));
        return jsonObjectBuilder.build();
    }

    public final JsonObject u(y1i e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.A(jsonObjectBuilder, e);
        if (!e.B().isEmpty()) {
            List<String> listB = e.B();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder.put("src", new JsonArray(arrayList));
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject v(ra3 e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "widget", e.getWidgetType());
        return jsonObjectBuilder.build();
    }

    public final JsonObject w(r6n e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        zsh zshVar = a;
        zshVar.B(jsonObjectBuilder, e);
        zshVar.z(jsonObjectBuilder, e);
        if (e.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_STRING java.lang.String().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, TypedValues.Custom.S_STRING, e.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_STRING java.lang.String());
        }
        if (e.getFont().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, FontOption.TYPE_FONT, e.getFont());
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "textSize", Integer.valueOf(e.getTextSize()));
        jsonObjectBuilder.put("group", e.getGroup());
        if (e.getAlign().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "align", e.getAlign());
        }
        return jsonObjectBuilder.build();
    }

    public final JsonObject x(ysh e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        a.B(jsonObjectBuilder, e);
        return jsonObjectBuilder.build();
    }

    public final JsonObject y(zoo e) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        a.B(jsonObjectBuilder, e);
        JsonElementBuildersKt.put(jsonObjectBuilder, "fps", Integer.valueOf(e.getFps()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "jpeg_quality", Integer.valueOf(e.getJpegQuality()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "loop", Integer.valueOf(e.getLoop()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "align", Integer.valueOf(e.getAlignStyle()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "alian_obj", Integer.valueOf(e.getAlignObj()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "tag_click", Integer.valueOf(e.getTagClick() ? 1 : 0));
        JsonElementBuildersKt.put(jsonObjectBuilder, "tag_wf_enter", Integer.valueOf(e.getTagWfEnter() ? 1 : 0));
        JsonElementBuildersKt.put(jsonObjectBuilder, "frame_folder", e.getFrameFolder());
        JsonElementBuildersKt.put(jsonObjectBuilder, "bound_type", Integer.valueOf(e.getBoundType()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "health_root", e.getHealthRoot());
        JsonElementBuildersKt.put(jsonObjectBuilder, "health_end_values", e.getHealthEndValues());
        if (e.getStaticFrame().length() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "static_frame", e.getStaticFrame());
        }
        JsonArray jsonArrayA = i09.a(e.z());
        if (jsonArrayA != null) {
            jsonObjectBuilder.put("health_static_frames", jsonArrayA);
        }
        return jsonObjectBuilder.build();
    }

    public final void z(JsonObjectBuilder jsonObjectBuilder, xx4 xx4Var) {
        ResolvedAttribute attribute = xx4Var.getAttribute();
        if (attribute == null) {
            return;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", attribute.getCreatorKey());
    }
}
