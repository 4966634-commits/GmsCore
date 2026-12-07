package com.heytap.health.gdxui.stars;

import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;
import com.badlogic.gdx.physics.box2d.World;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.gdxui.stars.StarsGdxRender;
import com.heytap.health.gdxui.stars.a;
import com.heytap.health.gdxui.stars.b;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.oplus.aiunit.vision.a4l;
import com.oplus.aiunit.vision.bv7;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.mib;
import com.oplus.aiunit.vision.mm1;
import com.oplus.aiunit.vision.n4l;
import com.oplus.aiunit.vision.oz3;
import com.oplus.aiunit.vision.pth;
import com.oplus.aiunit.vision.rl0;
import com.oplus.aiunit.vision.uz0;
import com.oplus.aiunit.vision.vo0;
import com.oplus.aiunit.vision.wo0;
import com.oplus.aiunit.vision.z14;
import com.oplus.aiunit.vision.z3l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0002\u0010\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u001d\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00107\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00102R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010=R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010@R\u0016\u0010D\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010CR\u0016\u0010F\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010\u001cR\u0016\u0010I\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001b\u0010T\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010R\u001a\u0004\bE\u0010SR\u001b\u0010W\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010R\u001a\u0004\bN\u0010VR\u001b\u0010X\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010R\u001a\u0004\bG\u0010VR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010\u001cR\u0016\u0010e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010\u001cR\u0016\u0010g\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010\u001cR\u0016\u0010i\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010HR\u0016\u0010k\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010KR$\u0010r\u001a\u0004\u0018\u00010l8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bJ\u0010o\"\u0004\bp\u0010qR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010|\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010H¨\u0006}"}, d2 = {"Lcom/heytap/health/gdxui/stars/StarsGdxRender;", "Lcom/oplus/aiunit/vision/rl0;", "", "physicalInch", "Lcom/oplus/aiunit/vision/n4l;", "callback", "<init>", "(FLcom/oplus/aiunit/vision/n4l;)V", "", "create", "()V", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)V", "b", "dispose", "niceDay", "perfectDay", "k", "r", "t", CmcdData.STREAM_TYPE_LIVE, "", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", CmcdData.STREAMING_FORMAT_SS, UserInfo.SEX_FEMALE, "getPhysicalInch", "()F", "Lcom/oplus/aiunit/vision/n4l;", "getCallback", "()Lcom/oplus/aiunit/vision/n4l;", "", "c", "Ljava/lang/String;", "debugText", "d", "physicalCm", "Lcom/badlogic/gdx/physics/box2d/World;", "e", "Lcom/badlogic/gdx/physics/box2d/World;", "world", "Lcom/badlogic/gdx/physics/box2d/a;", "f", "Lcom/badlogic/gdx/physics/box2d/a;", "debugRender", "Lcom/heytap/health/gdxui/stars/b;", "g", "Lcom/heytap/health/gdxui/stars/b;", "ground", CmcdData.STREAMING_FORMAT_HLS, "wrapper", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "sensor", "Lcom/badlogic/gdx/math/Vector2;", "j", "Lcom/badlogic/gdx/math/Vector2;", "gravity", "Lcom/oplus/aiunit/vision/a4l;", "Lcom/oplus/aiunit/vision/a4l;", "batch", "Lcom/oplus/aiunit/vision/bv7;", "Lcom/oplus/aiunit/vision/bv7;", "viewport", "Lcom/oplus/aiunit/vision/mm1;", "Lcom/oplus/aiunit/vision/mm1;", FontOption.TYPE_FONT, "n", "frameTime", "o", "I", "frameCnt", TtmlNode.TAG_P, "Z", "starChanged", "Lcom/oplus/aiunit/vision/vo0;", "q", "Lcom/oplus/aiunit/vision/vo0;", "assetManagerHelper", "Lcom/oplus/aiunit/vision/uz0;", "Lkotlin/Lazy;", "()Lcom/oplus/aiunit/vision/uz0;", "bg", "Lcom/heytap/health/gdxui/stars/a$b;", "()Lcom/heytap/health/gdxui/stars/a$b;", "smallStarBuilder", "bigStarBuilder", "", "Lcom/heytap/health/gdxui/stars/a;", "u", "Ljava/util/List;", "stars", "Lcom/heytap/health/gdxui/stars/StarsGdxRender$b;", "v", "Lcom/heytap/health/gdxui/stars/StarsGdxRender$b;", "starTotal", "w", "showTimeSum", "x", "gravityTimes", "y", "vibrateFactor", "z", "secondNow", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "secondChange", "Lcom/badlogic/gdx/graphics/Pixmap;", "B", "Lcom/badlogic/gdx/graphics/Pixmap;", "()Lcom/badlogic/gdx/graphics/Pixmap;", "setNoStarPixmap", "(Lcom/badlogic/gdx/graphics/Pixmap;)V", "noStarPixmap", "Lcom/badlogic/gdx/graphics/Texture;", "C", "Lcom/badlogic/gdx/graphics/Texture;", "noStarTexture", "Lcom/oplus/aiunit/vision/z3l;", "D", "Lcom/oplus/aiunit/vision/z3l;", "noStarSprite", ExifInterface.LONGITUDE_EAST, "noStarCount", "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStarsGdxRender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StarsGdxRender.kt\ncom/heytap/health/gdxui/stars/StarsGdxRender\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,320:1\n1761#2,3:321\n1761#2,3:324\n1869#2,2:327\n1869#2,2:330\n1869#2,2:332\n1#3:329\n*S KotlinDebug\n*F\n+ 1 StarsGdxRender.kt\ncom/heytap/health/gdxui/stars/StarsGdxRender\n*L\n183#1:321,3\n189#1:324,3\n192#1:327,2\n211#1:330,2\n243#1:332,2\n*E\n"})
/* loaded from: classes10.dex */
public final class StarsGdxRender extends rl0 {

    /* renamed from: A, reason: from kotlin metadata */
    public boolean secondChange;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public Pixmap noStarPixmap;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public Texture noStarTexture;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public z3l noStarSprite;

    /* renamed from: E, reason: from kotlin metadata */
    public int noStarCount;

    /* renamed from: a, reason: from kotlin metadata */
    public final float physicalInch;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final n4l callback;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String debugText;

    /* renamed from: d, reason: from kotlin metadata */
    public final float physicalCm;

    /* renamed from: e, reason: from kotlin metadata */
    public World world;

    /* renamed from: f, reason: from kotlin metadata */
    public com.badlogic.gdx.physics.box2d.a debugRender;

    /* renamed from: g, reason: from kotlin metadata */
    public b ground;

    /* renamed from: h, reason: from kotlin metadata */
    public b wrapper;

    /* renamed from: i, reason: from kotlin metadata */
    public b sensor;

    /* renamed from: j, reason: from kotlin metadata */
    public Vector2 gravity;

    /* renamed from: k, reason: from kotlin metadata */
    public a4l batch;

    /* renamed from: l, reason: from kotlin metadata */
    public bv7 viewport;

    /* renamed from: m, reason: from kotlin metadata */
    public mm1 font;

    /* renamed from: n, reason: from kotlin metadata */
    public float frameTime;

    /* renamed from: o, reason: from kotlin metadata */
    public int frameCnt;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean starChanged;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final vo0 assetManagerHelper;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy bg;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy smallStarBuilder;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy bigStarBuilder;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final List<a> stars;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final StarNum starTotal;

    /* renamed from: w, reason: from kotlin metadata */
    public float showTimeSum;

    /* renamed from: x, reason: from kotlin metadata */
    public float gravityTimes;

    /* renamed from: y, reason: from kotlin metadata */
    public float vibrateFactor;

    /* renamed from: z, reason: from kotlin metadata */
    public int secondNow;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/gdxui/stars/StarsGdxRender$b;", "", "", "small", "big", "<init>", "(II)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/Boolean;", Vo2MaxRecord.MeasurementMethod.OTHER, "c", "(Lcom/heytap/health/gdxui/stars/StarsGdxRender$b;)Lcom/heytap/health/gdxui/stars/StarsGdxRender$b;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "I", "getSmall", "e", "(I)V", "b", "getBig", "d", Element.ELEMENT_NAME_TOTAL, "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.gdxui.stars.StarsGdxRender$b, reason: from toString */
    public static final /* data */ class StarNum {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int small;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public int big;

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/gdxui/stars/StarsGdxRender$b$a;", "", "<init>", "()V", "", "Lcom/heytap/health/gdxui/stars/a;", "stars", "Lcom/heytap/health/gdxui/stars/StarsGdxRender$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Lcom/heytap/health/gdxui/stars/StarsGdxRender$b;", "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nStarsGdxRender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StarsGdxRender.kt\ncom/heytap/health/gdxui/stars/StarsGdxRender$StarNum$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,320:1\n1788#2,4:321\n*S KotlinDebug\n*F\n+ 1 StarsGdxRender.kt\ncom/heytap/health/gdxui/stars/StarsGdxRender$StarNum$Companion\n*L\n308#1:321,4\n*E\n"})
        /* renamed from: com.heytap.health.gdxui.stars.StarsGdxRender$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final StarNum a(@NotNull List<a> stars) {
                Intrinsics.checkNotNullParameter(stars, "stars");
                List<a> list = stars;
                int i = 0;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((a) it.next()).getIsBigStar() && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                return new StarNum(stars.size() - i, i);
            }

            public Companion() {
            }
        }

        public StarNum(int i, int i2) {
            this.small = i;
            this.big = i2;
        }

        @Nullable
        public final Boolean a() {
            int iB = b();
            if (iB <= 0) {
                return null;
            }
            return Boolean.valueOf(Random.INSTANCE.nextFloat() > ((float) this.small) / ((float) iB));
        }

        public final int b() {
            return this.small + this.big;
        }

        @NotNull
        public final StarNum c(@NotNull StarNum other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return new StarNum(this.small - other.small, this.big - other.big);
        }

        public final void d(int i) {
            this.big = i;
        }

        public final void e(int i) {
            this.small = i;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StarNum)) {
                return false;
            }
            StarNum starNum = (StarNum) other;
            return this.small == starNum.small && this.big == starNum.big;
        }

        public int hashCode() {
            return (Integer.hashCode(this.small) * 31) + Integer.hashCode(this.big);
        }

        @NotNull
        public String toString() {
            return "StarNum(small=" + this.small + ", big=" + this.big + ")";
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J#\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/health/gdxui/stars/StarsGdxRender$c", "Lcom/oplus/aiunit/vision/z14;", "Lcom/badlogic/gdx/physics/box2d/Contact;", "contact", "", "d", "(Lcom/badlogic/gdx/physics/box2d/Contact;)V", "b", "Lcom/badlogic/gdx/physics/box2d/Manifold;", "oldManifold", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/badlogic/gdx/physics/box2d/Contact;Lcom/badlogic/gdx/physics/box2d/Manifold;)V", "Lcom/badlogic/gdx/physics/box2d/ContactImpulse;", "impulse", "c", "(Lcom/badlogic/gdx/physics/box2d/Contact;Lcom/badlogic/gdx/physics/box2d/ContactImpulse;)V", "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStarsGdxRender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StarsGdxRender.kt\ncom/heytap/health/gdxui/stars/StarsGdxRender$create$3$1\n+ 2 Box2dUtils.kt\ncom/heytap/health/gdxui/utils/Box2dUtilsKt\n*L\n1#1,320:1\n22#2:321\n40#2:322\n22#2:323\n30#2,3:324\n26#2:327\n40#2:328\n*S KotlinDebug\n*F\n+ 1 StarsGdxRender.kt\ncom/heytap/health/gdxui/stars/StarsGdxRender$create$3$1\n*L\n123#1:321\n124#1:322\n127#1:323\n128#1:324,3\n131#1:327\n132#1:328\n*E\n"})
    public static final class c implements z14 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.z14
        public void a(Contact contact, Manifold oldManifold) {
        }

        @Override // com.oplus.aiunit.vision.z14
        public void b(Contact contact) {
            Intrinsics.checkNotNullParameter(contact, "contact");
        }

        @Override // com.oplus.aiunit.vision.z14
        public void c(Contact contact, ContactImpulse impulse) {
        }

        @Override // com.oplus.aiunit.vision.z14
        public void d(Contact contact) {
            Intrinsics.checkNotNullParameter(contact, "contact");
            Body bodyA = contact.a().a();
            Intrinsics.checkNotNullExpressionValue(bodyA, "getBody(...)");
            Object objH = bodyA.h();
            b bVar = objH instanceof b ? (b) objH : null;
            boolean zAreEqual = Intrinsics.areEqual(bVar != null ? bVar.getTag() : null, "ground");
            Body bodyA2 = contact.b().a();
            Intrinsics.checkNotNullExpressionValue(bodyA2, "getBody(...)");
            Object objH2 = bodyA2.h();
            b bVar2 = objH2 instanceof b ? (b) objH2 : null;
            if (zAreEqual || Intrinsics.areEqual(bVar2 != null ? bVar2.getTag() : null, "ground")) {
                StarsGdxRender starsGdxRender = StarsGdxRender.this;
                float f = starsGdxRender.vibrateFactor;
                Body bodyA3 = contact.a().a();
                Intrinsics.checkNotNullExpressionValue(bodyA3, "getBody(...)");
                Vector2 vector2F = bodyA3.f();
                Body bodyA4 = contact.b().a();
                Intrinsics.checkNotNullExpressionValue(bodyA4, "getBody(...)");
                starsGdxRender.vibrateFactor = f + vector2F.sub(bodyA4.f()).len();
                return;
            }
            Body bodyA5 = contact.a().a();
            Intrinsics.checkNotNullExpressionValue(bodyA5, "getBody(...)");
            Object objH3 = bodyA5.h();
            b bVar3 = objH3 instanceof b ? (b) objH3 : null;
            boolean zAreEqual2 = Intrinsics.areEqual(bVar3 != null ? bVar3.getTag() : null, "sensor");
            Body bodyA6 = contact.b().a();
            Intrinsics.checkNotNullExpressionValue(bodyA6, "getBody(...)");
            Object objH4 = bodyA6.h();
            b bVar4 = objH4 instanceof b ? (b) objH4 : null;
            if (zAreEqual2 || Intrinsics.areEqual(bVar4 != null ? bVar4.getTag() : null, "sensor")) {
                Fixture fixtureA = contact.a();
                Intrinsics.checkNotNullExpressionValue(fixtureA, "getFixtureA(...)");
                Object objH5 = fixtureA.a().h();
                a aVar = objH5 instanceof a ? (a) objH5 : null;
                if (aVar != null) {
                    aVar.f(true);
                }
                Fixture fixtureB = contact.b();
                Intrinsics.checkNotNullExpressionValue(fixtureB, "getFixtureB(...)");
                Object objH6 = fixtureB.a().h();
                a aVar2 = objH6 instanceof a ? (a) objH6 : null;
                if (aVar2 != null) {
                    aVar2.f(true);
                    return;
                }
                return;
            }
            Body bodyA7 = contact.a().a();
            Intrinsics.checkNotNullExpressionValue(bodyA7, "getBody(...)");
            boolean z = bodyA7.h() instanceof a;
            Body bodyA8 = contact.b().a();
            Intrinsics.checkNotNullExpressionValue(bodyA8, "getBody(...)");
            if (z || (bodyA8.h() instanceof a)) {
                StarsGdxRender starsGdxRender2 = StarsGdxRender.this;
                float f2 = starsGdxRender2.vibrateFactor;
                Body bodyA9 = contact.a().a();
                Intrinsics.checkNotNullExpressionValue(bodyA9, "getBody(...)");
                Vector2 vector2F2 = bodyA9.f();
                Body bodyA10 = contact.b().a();
                Intrinsics.checkNotNullExpressionValue(bodyA10, "getBody(...)");
                starsGdxRender2.vibrateFactor = f2 + (vector2F2.sub(bodyA10.f()).len() / 2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.gdxui.stars.StarsGdxRender$create$1", f = "StarsGdxRender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.gdxui.stars.StarsGdxRender$create$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StarsGdxRender.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            vo0 vo0Var = StarsGdxRender.this.assetManagerHelper;
            vo0Var.b("bg_cover.png");
            vo0Var.b(wo0.a.a(0));
            vo0Var.c("common.atlas");
            for (int i = 0; i < 120; i++) {
                vo0Var.b(wo0.a.a(i));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public StarsGdxRender(float f, @NotNull n4l callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.physicalInch = f;
        this.callback = callback;
        this.debugText = "";
        float f2 = f * 2.54f;
        this.physicalCm = f2;
        this.assetManagerHelper = new vo0();
        this.bg = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.o4l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StarsGdxRender.i(this.i);
            }
        });
        this.smallStarBuilder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.p4l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StarsGdxRender.u(this.i);
            }
        });
        this.bigStarBuilder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q4l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StarsGdxRender.j(this.i);
            }
        });
        this.stars = new ArrayList();
        this.starTotal = new StarNum(0, 0);
        this.gravityTimes = 18.64f / f2;
        this.noStarCount = -6;
    }

    public static final uz0 i(StarsGdxRender starsGdxRender) {
        return new uz0(starsGdxRender.assetManagerHelper);
    }

    public static final a.b j(StarsGdxRender starsGdxRender) {
        return a.INSTANCE.a(starsGdxRender.assetManagerHelper);
    }

    public static final a.b u(StarsGdxRender starsGdxRender) {
        return a.INSTANCE.b(starsGdxRender.assetManagerHelper);
    }

    @Override // com.oplus.aiunit.vision.rl0, com.oplus.aiunit.vision.ul0
    public void a(int width, int height) {
        super.a(width, height);
        bv7 bv7Var = this.viewport;
        if (bv7Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewport");
            bv7Var = null;
        }
        bv7Var.h(width, height, true);
    }

    @Override // com.oplus.aiunit.vision.ul0
    public void b() {
        r();
        t();
        m();
    }

    @Override // com.oplus.aiunit.vision.rl0, com.oplus.aiunit.vision.ul0
    public void create() {
        super.create();
        bv7 bv7Var = null;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(null), 3, null);
        this.batch = new a4l();
        this.viewport = new bv7(4.66f, 4.66f);
        this.gravity = new Vector2();
        mm1 mm1Var = new mm1();
        mm1Var.o(false);
        mm1.a aVarH = mm1Var.h();
        bv7 bv7Var2 = this.viewport;
        if (bv7Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewport");
        } else {
            bv7Var = bv7Var2;
        }
        aVarH.h(bv7Var.c() / ec8.b.getWidth());
        this.font = mm1Var;
        World world = new World(new Vector2(0.0f, 0.0f), true);
        this.world = world;
        b.Companion companion = b.INSTANCE;
        this.ground = companion.a(world);
        this.wrapper = companion.c(world);
        this.sensor = companion.b(world);
        this.debugRender = new com.badlogic.gdx.physics.box2d.a();
        world.o(new c());
    }

    @Override // com.oplus.aiunit.vision.ul0
    public void dispose() throws InterruptedException {
        a4l a4lVar = this.batch;
        World world = null;
        if (a4lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("batch");
            a4lVar = null;
        }
        a4lVar.dispose();
        q().b();
        o().b();
        Texture texture = this.noStarTexture;
        if (texture != null) {
            texture.dispose();
        }
        this.assetManagerHelper.d();
        b bVar = this.sensor;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensor");
            bVar = null;
        }
        World world2 = this.world;
        if (world2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("world");
            world2 = null;
        }
        bVar.b(world2);
        b bVar2 = this.ground;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ground");
            bVar2 = null;
        }
        World world3 = this.world;
        if (world3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("world");
            world3 = null;
        }
        bVar2.b(world3);
        World world4 = this.world;
        if (world4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("world");
        } else {
            world = world4;
        }
        world.dispose();
    }

    public final void k(int niceDay, int perfectDay) {
        this.starTotal.e(niceDay);
        this.starTotal.d(perfectDay);
        this.starChanged = true;
    }

    public final void l() {
        b bVar;
        Iterator<T> it = this.stars.iterator();
        while (true) {
            bVar = null;
            World world = null;
            if (!it.hasNext()) {
                break;
            }
            a aVar = (a) it.next();
            World world2 = this.world;
            if (world2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("world");
            } else {
                world = world2;
            }
            world.h(aVar.getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_BODY java.lang.String());
        }
        this.stars.clear();
        int iB = this.starTotal.b();
        b bVar2 = this.ground;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ground");
        } else {
            bVar = bVar2;
        }
        bVar.getFixture().e(iB < 2 ? 0.2f : iB < 10 ? 0.5f : iB < 20 ? 0.6f : 0.7f);
        this.starChanged = false;
    }

    public final boolean m() {
        z3l z3lVar;
        s();
        if (this.frameCnt % 3 == 0) {
            float f = this.vibrateFactor;
            if (f > 0.0f) {
                float fMax = Math.max(0.0f, f - 0.2f);
                this.vibrateFactor = fMax;
                int iD = mib.d((int) (((float) Math.sqrt(fMax)) * 7), 0, 255);
                if (iD > 0) {
                    ec8.d.b(16, iD, false);
                }
                this.vibrateFactor = 0.0f;
            }
        }
        pth.c(oz3.a());
        a4l a4lVar = this.batch;
        a4l a4lVar2 = null;
        if (a4lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("batch");
            a4lVar = null;
        }
        bv7 bv7Var = this.viewport;
        if (bv7Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewport");
            bv7Var = null;
        }
        a4lVar.q(bv7Var.b().f);
        a4l a4lVar3 = this.batch;
        if (a4lVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("batch");
            a4lVar3 = null;
        }
        a4lVar3.b();
        uz0 uz0VarN = n();
        a4l a4lVar4 = this.batch;
        if (a4lVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("batch");
            a4lVar4 = null;
        }
        this.callback.b(uz0VarN.a(a4lVar4).getFirst().booleanValue());
        for (a aVar : this.stars) {
            a4l a4lVar5 = this.batch;
            if (a4lVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("batch");
                a4lVar5 = null;
            }
            aVar.b(a4lVar5);
        }
        if (this.stars.isEmpty() && (z3lVar = this.noStarSprite) != null) {
            z3lVar.u(Math.max(this.noStarCount, 0) / 30.0f);
            a4l a4lVar6 = this.batch;
            if (a4lVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("batch");
                a4lVar6 = null;
            }
            z3lVar.k(a4lVar6);
            int i = this.noStarCount;
            if (i < 30) {
                this.noStarCount = i + 1;
            }
        }
        a4l a4lVar7 = this.batch;
        if (a4lVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("batch");
        } else {
            a4lVar2 = a4lVar7;
        }
        a4lVar2.n();
        return true;
    }

    public final uz0 n() {
        return (uz0) this.bg.getValue();
    }

    public final a.b o() {
        return (a.b) this.bigStarBuilder.getValue();
    }

    @Nullable
    /* renamed from: p, reason: from getter */
    public final Pixmap getNoStarPixmap() {
        return this.noStarPixmap;
    }

    public final a.b q() {
        return (a.b) this.smallStarBuilder.getValue();
    }

    public final void r() {
        this.frameTime = ec8.b.g();
        this.frameCnt++;
        int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        if (seconds != this.secondNow) {
            this.secondNow = seconds;
            this.secondChange = true;
        } else {
            this.secondChange = false;
        }
        Vector2 vector2 = this.gravity;
        Vector2 vector22 = null;
        if (vector2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gravity");
            vector2 = null;
        }
        vector2.set(0.0f, 0.0f);
        Vector2 vector23 = this.gravity;
        if (vector23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gravity");
            vector23 = null;
        }
        vector23.x -= ec8.d.c();
        Vector2 vector24 = this.gravity;
        if (vector24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gravity");
        } else {
            vector22 = vector24;
        }
        vector22.y -= ec8.d.d();
        this.debugText = String.valueOf(ec8.b.f());
        if (ec8.d.a()) {
            this.callback.a();
        }
    }

    public final void s() {
        if (this.noStarPixmap == null || this.noStarSprite != null) {
            this.assetManagerHelper.h();
            return;
        }
        Texture texture = new Texture(this.noStarPixmap);
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
        texture.r(textureFilter, textureFilter);
        this.noStarTexture = texture;
        z3l z3lVar = new z3l(texture);
        z3lVar.E(4.66f, 4.66f);
        z3lVar.C(0.0f, 0.0f);
        this.noStarSprite = z3lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        a aVarA;
        if (this.starChanged) {
            l();
        }
        if (this.stars.isEmpty()) {
            this.gravity = new Vector2(0.0f, -3.0f);
            break;
        }
        List<a> list = this.stars;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((a) it.next()).get_collision()) {
                    this.gravity = new Vector2(0.0f, -3.0f);
                    break;
                }
            }
        }
        Vector2 vector2 = this.gravity;
        World world = null;
        if (vector2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gravity");
            vector2 = null;
        }
        if (vector2.len() < 0.3f) {
            Vector2 vector22 = this.gravity;
            if (vector22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gravity");
                vector22 = null;
            }
            vector22.set(0.0f, -0.3f);
        }
        Vector2 vector23 = this.gravity;
        if (vector23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gravity");
            vector23 = null;
        }
        vector23.m4760scl(this.gravityTimes);
        List<a> list2 = this.stars;
        boolean z = false;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (((a) it2.next()).getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_BODY java.lang.String().i()) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            World world2 = this.world;
            if (world2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("world");
                world2 = null;
            }
            Vector2 vector24 = this.gravity;
            if (vector24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gravity");
                vector24 = null;
            }
            world2.p(vector24);
            if (!z) {
                Iterator<T> it3 = this.stars.iterator();
                while (it3.hasNext()) {
                    ((a) it3.next()).getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_BODY java.lang.String().l(true);
                }
            }
        } else {
            World world3 = this.world;
            if (world3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("world");
                world3 = null;
            }
            Vector2 vector2N = world3.n();
            Vector2 vector25 = this.gravity;
            if (vector25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gravity");
                vector25 = null;
            }
            if (vector2N.sub(vector25).len2() > 10.0f) {
            }
        }
        if (this.stars.size() < this.starTotal.b()) {
            float f = this.showTimeSum + this.frameTime;
            this.showTimeSum = f;
            if (f > 0.1f) {
                this.showTimeSum = f - 0.1f;
                Boolean boolA = this.starTotal.c(StarNum.INSTANCE.a(this.stars)).a();
                if (Intrinsics.areEqual(boolA, Boolean.TRUE)) {
                    a.b bVarO = o();
                    World world4 = this.world;
                    if (world4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("world");
                        world4 = null;
                    }
                    aVarA = bVarO.a(world4);
                } else if (Intrinsics.areEqual(boolA, Boolean.FALSE)) {
                    a.b bVarQ = q();
                    World world5 = this.world;
                    if (world5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("world");
                        world5 = null;
                    }
                    aVarA = bVarQ.a(world5);
                } else {
                    aVarA = null;
                }
                if (aVarA != null) {
                    this.stars.add(aVarA);
                }
            }
        }
        World world6 = this.world;
        if (world6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("world");
        } else {
            world = world6;
        }
        world.q(0.016666668f, 6, 2);
    }
}
